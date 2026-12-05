package com.thenexusreborn.api.server;

import com.stardevllc.registry.IRegistry;
import com.stardevllc.starlib.objects.key.Keys;
import com.stardevllc.starlib.values.property.ObjectProperty;
import com.thenexusreborn.api.NexusReborn;

import java.util.*;

public abstract non-sealed class InstanceServer extends NexusServer {

    protected final ObjectProperty<VirtualServer> primaryVirtualServer;
    private final IRegistry<VirtualServer> childServers;
    
    public InstanceServer(String name, String mode, int maxPlayers) {
        super(name, ServerType.INSTANCE, mode, maxPlayers);
        
        childServers = NexusReborn.getServerRegistry().createChild(Keys.of(name + "_childservers"), "");
        
        this.primaryVirtualServer = new ObjectProperty<>(this, "primaryVirtualServer", VirtualServer.class);
        this.primaryVirtualServer.addChangeListener((v, o, n) -> {
            if (o != null) {
                childServers.unregister(Keys.of(name + ":" + o.getName()));
            } 
            
            if (n != null) {
                childServers.register(Keys.of(name + ":" + n.getName()), n);
            }
        });
    }

    public IRegistry<VirtualServer> getChildServers() {
        return childServers;
    }

    public VirtualServer getPrimaryVirtualServer() {
        return primaryVirtualServer.get();
    }

    public void setPrimaryVirtualServer(VirtualServer primaryVirtualServer) {
        this.primaryVirtualServer.set(primaryVirtualServer);
    }

    @Override
    public Set<UUID> getPlayers() {
        Set<UUID> players = new HashSet<>(this.players);
        this.childServers.values().forEach(server -> players.addAll(server.getPlayers()));
        return players;
    }
}
