// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0


package com.digitalasset.daml.lf.speedy;

import com.digitalasset.daml.lf.speedy.types.Identifier;
import com.digitalasset.daml.lf.speedy.types.Name;

public sealed interface SCasePat permits
    SCasePat.SCPVariant,
    SCasePat.SCPEnum,
    SCasePat.SCPBuiltinCon,
    SCasePat.SCPNil,
    SCasePat.SCPCons,
    SCasePat.SCPDefault,
    SCasePat.SCPNone,
    SCasePat.SCPSome {
    
    int numArgs();
    
    record SCPVariant(Identifier id, Name variant, int constructorRank) implements SCasePat {
        @Override
        public int numArgs() {
            return 1;
        }
    }
    
    record SCPEnum(Identifier id, Name constructor, int constructorRank) implements SCasePat {
        @Override
        public int numArgs() {
            return 0;
        }
    }
    
    record SCPBuiltinCon(Object pc) implements SCasePat {
        @Override
        public int numArgs() {
            return 0;
        }
    }
    
    record SCPNil() implements SCasePat {
        @Override
        public int numArgs() {
            return 0;
        }
    }
    
    record SCPCons() implements SCasePat {
        @Override
        public int numArgs() {
            return 2;
        }
    }
    
    record SCPDefault() implements SCasePat {
        @Override
        public int numArgs() {
            return 0;
        }
    }
    
    record SCPNone() implements SCasePat {
        @Override
        public int numArgs() {
            return 0;
        }
    }
    
    record SCPSome() implements SCasePat {
        @Override
        public int numArgs() {
            return 1;
        }
    }
}

