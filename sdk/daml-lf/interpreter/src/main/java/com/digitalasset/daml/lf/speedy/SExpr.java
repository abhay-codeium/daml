// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0


package com.digitalasset.daml.lf.speedy;

import com.digitalasset.daml.lf.language.Ast;
import com.digitalasset.daml.lf.speedy.collections.ArraySeqWrapper;

public sealed interface SExpr {
    
    <Q> Object execute(Object machine);
    
    sealed interface SExprAtomic extends SExpr {
        
        SValue lookupValue(Object machine);
        
        @Override
        default <Q> Object execute(Object machine) {
            return lookupValue(machine);
        }
    }
    
    record SEDelayedCrash(String location, String reason) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new RuntimeException("SEDelayedCrash: " + location + ": " + reason);
        }
    }
    
    final class SEVal implements SExprAtomic {
        private final SDefinitionRef ref;
        private volatile scala.Option<SValue> cached = scala.Option.empty();
        
        public SEVal(SDefinitionRef ref) {
            this.ref = ref;
        }
        
        public SDefinitionRef ref() {
            return ref;
        }
        
        public scala.Option<SValue> cached() {
            return cached;
        }
        
        public void setCached(SValue value) {
            this.cached = scala.Option.apply(value);
        }
        
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SEVal.execute not yet implemented");
        }
        
        @Override
        public SValue lookupValue(Object machine) {
            throw new UnsupportedOperationException("SEVal.lookupValue should not be called directly");
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof SEVal)) return false;
            return this.ref.equals(((SEVal) obj).ref);
        }
        
        @Override
        public int hashCode() {
            return ref.hashCode();
        }
    }
    
    record SEBuiltinFun(SBuiltinFun b) implements SExprAtomic {
        @Override
        public SValue lookupValue(Object machine) {
            if (b instanceof SBuiltinFun.SBRecCon recCon && b.arity() == 0) {
                return new SValue.SRecord(recCon.id(), recCon.fields(), ArraySeqWrapper.empty());
            } else {
                return new SValue.SPAP(
                    new SValue.PBuiltin(b),
                    ArraySeqWrapper.empty(),
                    b.arity()
                );
            }
        }
    }
    
    record SEValue(SValue v) implements SExprAtomic {
        @Override
        public SValue lookupValue(Object machine) {
            return v;
        }
    }
    
    record SELocS(int n) implements SELoc {
        @Override
        public SValue lookupValue(Object machine) {
            throw new UnsupportedOperationException("SELocS.lookupValue not yet implemented");
        }
    }
    
    record SELocA(int n) implements SELoc {
        @Override
        public SValue lookupValue(Object machine) {
            throw new UnsupportedOperationException("SELocA.lookupValue not yet implemented");
        }
    }
    
    record SELocF(int n) implements SELoc {
        @Override
        public SValue lookupValue(Object machine) {
            throw new UnsupportedOperationException("SELocF.lookupValue not yet implemented");
        }
    }
    
    record SEAppAtomicGeneral(SExprAtomic fun, ArraySeqWrapper<SExprAtomic> args) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SEAppAtomicGeneral.execute not yet implemented");
        }
    }
    
    record SEAppAtomicSaturatedBuiltin(SBuiltinFun builtin, ArraySeqWrapper<SExprAtomic> args) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SEAppAtomicSaturatedBuiltin.execute not yet implemented");
        }
    }
    
    record SEMakeClo(
        ArraySeqWrapper<SELoc> fvs,
        int arity,
        SExpr body
    ) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SEMakeClo.execute not yet implemented");
        }
    }
    
    record SECaseAtomic(SExprAtomic scrut, ArraySeqWrapper<SCaseAlt> alts) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SECaseAtomic.execute not yet implemented");
        }
    }
    
    record SELet1General(SExpr rhs, SExpr body) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SELet1General.execute not yet implemented");
        }
    }
    
    record SELet1Builtin(SBuiltinFun builtin, ArraySeqWrapper<SExprAtomic> args, SExpr body) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SELet1Builtin.execute not yet implemented");
        }
    }
    
    record SELet1BuiltinArithmetic(SBuiltinFun builtin, ArraySeqWrapper<SExprAtomic> args, SExpr body) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SELet1BuiltinArithmetic.execute not yet implemented");
        }
    }
    
    record SELocation(Object loc, SExpr expr) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SELocation.execute not yet implemented");
        }
    }
    
    record SELabelClosure(Object label, SExpr expr) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SELabelClosure.execute not yet implemented");
        }
    }
    
    record SETryCatch(SExpr body, SExpr handler) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SETryCatch.execute not yet implemented");
        }
    }
    
    record SEScopeExercise(SExpr body) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SEScopeExercise.execute not yet implemented");
        }
    }
    
    record SEPreventCatch(SExpr body) implements SExpr {
        @Override
        public <Q> Object execute(Object machine) {
            throw new UnsupportedOperationException("SEPreventCatch.execute not yet implemented");
        }
    }
    
    sealed interface SELoc extends SExprAtomic permits SELocS, SELocA, SELocF {
    }
}

