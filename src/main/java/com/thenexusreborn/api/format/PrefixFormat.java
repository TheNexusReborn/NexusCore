package com.thenexusreborn.api.format;

import com.stardevllc.starlib.objects.builder.AbstractBuilder;

/**
 * Format class for prefifxes names
 */
public record PrefixFormat(String color, boolean bold, boolean italics) {
    
    public String format(String str) {
        return color + (bold ? "&l" : "") + (italics ? "&o" : "") + str;
    }
    
    public static class Builder extends AbstractBuilder<PrefixFormat, Builder> {
        
        private String color;
        private boolean bold, italics;
        
        public Builder() {}
        
        public Builder(Builder builder) {
            this.color = builder.color;
            this.bold = builder.bold;
            this.italics = builder.italics;
        }
        
        @Override
        public PrefixFormat newInstance() {
            return new PrefixFormat(color, bold, italics);
        }
        
        public Builder color(String color) {
            this.color = color;
            return self();
        }
        
        public Builder bold() {
            this.bold = true;
            return self();
        }
        
        public Builder notBold() {
            this.bold = false;
            return self();
        }
        
        public Builder italics() {
            this.italics = true;
            return self();
        }
        
        public Builder notItalics() {
            this.italics = false;
            return self();
        }
        
        @Override
        public Builder clone() {
            return new Builder(this);
        }
    }
}