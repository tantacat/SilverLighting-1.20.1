package com.tantacat.silverlighting.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;


public class ExtraPropertiesDefinition {
	
	public static final Codec<ExtraPropertiesDefinition> CODEC = RecordCodecBuilder
            .create(instance -> instance
                    .group(Codec.BOOL.optionalFieldOf("destructable", false)
                    		.forGetter(ExtraPropertiesDefinition::isDestructable)
                    )
                    .apply(instance, ExtraPropertiesDefinition::new));
    
	
    private final boolean destructable;
	
    
	protected ExtraPropertiesDefinition(boolean destructable) {
        this.destructable = destructable;
	}
    
    public boolean isDestructable() {
    	return destructable;
    }
    
    public static class Builder {

        private boolean destructable;
        
        private Builder() {
            this.destructable = false;
        }

        public static Builder newInstance() {
            return new Builder();
        }

        public Builder setDestructable(boolean destructable) {
        	this.destructable = destructable;
        	return this;
        }
        
        public ExtraPropertiesDefinition build() {
            return new ExtraPropertiesDefinition(destructable);
        }
    }
}
