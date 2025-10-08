// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0

package com.digitalasset.daml.lf.speedy.types;

public record Identifier(String packageId, String moduleName, String name) {
    public static Identifier fromString(String s) {
        String[] parts = s.split(":");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid identifier format: " + s);
        }
        return new Identifier(parts[0], parts[1], parts[2]);
    }
    
    @Override
    public String toString() {
        return packageId + ":" + moduleName + ":" + name;
    }
}

