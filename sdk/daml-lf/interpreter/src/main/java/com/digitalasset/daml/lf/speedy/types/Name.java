package com.digitalasset.daml.lf.speedy.types;

public record Name(String value) {
    public Name {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
    }
    
    @Override
    public String toString() {
        return value;
    }
}
