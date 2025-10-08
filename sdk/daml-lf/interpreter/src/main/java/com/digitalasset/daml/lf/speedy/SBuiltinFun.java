// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0


package com.digitalasset.daml.lf.speedy;

import com.digitalasset.daml.lf.speedy.types.Identifier;
import com.digitalasset.daml.lf.speedy.types.Name;
import com.digitalasset.daml.lf.speedy.collections.ImmArray;

public sealed interface SBuiltinFun permits
    SBuiltinFun.SBRecCon,
    SBuiltinFun.SBOther {
    
    int arity();
    
    record SBRecCon(Identifier id, ImmArray<Name> fields) implements SBuiltinFun {
        @Override
        public int arity() {
            return fields.size();
        }
    }
    
    final class SBOther implements SBuiltinFun {
        private final Object builtin;
        private final int arityValue;
        
        public SBOther(Object builtin, int arity) {
            this.builtin = builtin;
            this.arityValue = arity;
        }
        
        public Object builtin() {
            return builtin;
        }
        
        @Override
        public int arity() {
            return arityValue;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof SBOther)) return false;
            SBOther that = (SBOther) obj;
            return this.arityValue == that.arityValue && this.builtin.equals(that.builtin);
        }
        
        @Override
        public int hashCode() {
            return 31 * builtin.hashCode() + arityValue;
        }
    }
}

