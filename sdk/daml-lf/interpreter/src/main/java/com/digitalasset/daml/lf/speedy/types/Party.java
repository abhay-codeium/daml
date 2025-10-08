// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0

package com.digitalasset.daml.lf.speedy.types;

public record Party(String value) {
    public Party {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Party cannot be null or empty");
        }
    }
    
    @Override
    public String toString() {
        return value;
    }
}

