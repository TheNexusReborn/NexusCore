package com.thenexusreborn.api.server;

import com.stardevllc.registry.HashRegistry;
import com.stardevllc.starlib.objects.key.Keys;

public class ServerRegistry<T extends NexusServer> extends HashRegistry<T> {
    public ServerRegistry(String key, String name) {
        super(Keys.of(key), name);
    }
}