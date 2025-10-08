// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0


package com.digitalasset.daml.lf.speedy;

import com.digitalasset.daml.lf.speedy.types.Identifier;
import com.digitalasset.daml.lf.speedy.types.Name;
import com.digitalasset.daml.lf.speedy.types.Party;
import com.digitalasset.daml.lf.speedy.collections.ImmArray;
import com.digitalasset.daml.lf.speedy.collections.ArraySeqWrapper;
import com.digitalasset.daml.lf.speedy.collections.FrontStackWrapper;
import com.digitalasset.daml.lf.value.Value;
import com.digitalasset.daml.lf.language.Ast;
import scala.collection.immutable.TreeMap;

import java.math.BigDecimal;
import java.util.Optional;

public sealed interface SValue permits
    SValue.SInt64,
    SValue.SNumeric,
    SValue.SText,
    SValue.STimestamp,
    SValue.SParty,
    SValue.SBool,
    SValue.SUnit,
    SValue.SDate,
    SValue.SContractId,
    SValue.SBigNumeric,
    SValue.SRecord,
    SValue.SStruct,
    SValue.SVariant,
    SValue.SEnum,
    SValue.SOptional,
    SValue.SList,
    SValue.SMap,
    SValue.SPAP,
    SValue.SAny,
    SValue.STypeRep,
    SValue.SToken {
    
    Value toUnnormalizedValue();
    Value toNormalizedValue();
    
    record SInt64(long value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return new Value.ValueInt64(value);
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SNumeric(BigDecimal value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return new Value.ValueNumeric(value);
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SText(String value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return new Value.ValueText(value);
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record STimestamp(com.digitalasset.daml.lf.data.Time.Timestamp value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return new Value.ValueTimestamp(value);
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SParty(Party value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return new Value.ValueParty(value.value());
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SBool(boolean value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return new Value.ValueBool(value);
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SUnit() implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return Value.ValueUnit$.MODULE$;
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SDate(com.digitalasset.daml.lf.data.Time.Date value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return new Value.ValueDate(value);
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SContractId(Value.ContractId value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return new Value.ValueContractId(value);
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    final class SBigNumeric implements SValue {
        private final BigDecimal value;
        
        public SBigNumeric(BigDecimal value) {
            this.value = value;
        }
        
        public BigDecimal value() {
            return value;
        }
        
        @Override
        public Value toUnnormalizedValue() {
            throw new RuntimeException("SBigNumeric cannot be converted to Value");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new RuntimeException("SBigNumeric cannot be converted to Value");
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof SBigNumeric)) return false;
            SBigNumeric that = (SBigNumeric) obj;
            return this.value.compareTo(that.value) == 0;
        }
        
        @Override
        public int hashCode() {
            return value.hashCode();
        }
    }
    
    record SRecord(
        Identifier id,
        ImmArray<Name> fields,
        ArraySeqWrapper<SValue> values
    ) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            throw new UnsupportedOperationException("SRecord.toUnnormalizedValue not yet implemented");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new UnsupportedOperationException("SRecord.toNormalizedValue not yet implemented");
        }
    }
    
    record SStruct(
        Object fieldNames,
        ArraySeqWrapper<SValue> values
    ) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            throw new UnsupportedOperationException("SStruct.toUnnormalizedValue not yet implemented");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new UnsupportedOperationException("SStruct.toNormalizedValue not yet implemented");
        }
    }
    
    record SVariant(
        Identifier id,
        Name variant,
        int constructorRank,
        SValue value
    ) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            throw new UnsupportedOperationException("SVariant.toUnnormalizedValue not yet implemented");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new UnsupportedOperationException("SVariant.toNormalizedValue not yet implemented");
        }
    }
    
    record SEnum(
        Identifier id,
        Name constructor,
        int constructorRank
    ) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            throw new UnsupportedOperationException("SEnum.toUnnormalizedValue not yet implemented");
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SOptional(Optional<SValue> value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            throw new UnsupportedOperationException("SOptional.toUnnormalizedValue not yet implemented");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new UnsupportedOperationException("SOptional.toNormalizedValue not yet implemented");
        }
    }
    
    record SList(FrontStackWrapper<SValue> list) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            throw new UnsupportedOperationException("SList.toUnnormalizedValue not yet implemented");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new UnsupportedOperationException("SList.toNormalizedValue not yet implemented");
        }
    }
    
    final class SMap implements SValue {
        private final boolean isTextMap;
        private final TreeMap<SValue, SValue> entries;
        
        private SMap(boolean isTextMap, TreeMap<SValue, SValue> entries) {
            this.isTextMap = isTextMap;
            this.entries = entries;
        }
        
        public boolean isTextMap() {
            return isTextMap;
        }
        
        public TreeMap<SValue, SValue> entries() {
            return entries;
        }
        
        public SMap insert(SValue key, SValue value) {
            TreeMap<SValue, SValue> newEntries = entries.updated(key, value);
            return new SMap(isTextMap, newEntries);
        }
        
        public SMap delete(SValue key) {
            @SuppressWarnings("unchecked")
            TreeMap<SValue, SValue> newEntries = (TreeMap<SValue, SValue>) entries.$minus(key);
            return new SMap(isTextMap, newEntries);
        }
        
        public Optional<SValue> get(SValue key) {
            scala.Option<SValue> scalaOpt = entries.get(key);
            return scalaOpt.isDefined() ? Optional.of(scalaOpt.get()) : Optional.empty();
        }
        
        public static SMap empty(boolean isTextMap, scala.math.Ordering<SValue> ordering) {
            return new SMap(isTextMap, scala.collection.immutable.TreeMap$.MODULE$.empty(ordering));
        }
        
        @Override
        public Value toUnnormalizedValue() {
            throw new UnsupportedOperationException("SMap.toUnnormalizedValue not yet implemented");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new UnsupportedOperationException("SMap.toNormalizedValue not yet implemented");
        }
    }
    
    sealed interface Prim permits PBuiltin, PClosure {
    }
    
    final class PBuiltin implements Prim {
        private final SBuiltinFun builtin;
        
        public PBuiltin(SBuiltinFun builtin) {
            this.builtin = builtin;
        }
        
        public SBuiltinFun builtin() {
            return builtin;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof PBuiltin)) return false;
            return this.builtin.equals(((PBuiltin) obj).builtin);
        }
        
        @Override
        public int hashCode() {
            return builtin.hashCode();
        }
    }
    
    final class PClosure implements Prim {
        private final Object label;
        private final SExpr expr;
        private final ArraySeqWrapper<SValue> frame;
        
        public PClosure(Object label, SExpr expr, ArraySeqWrapper<SValue> frame) {
            this.label = label;
            this.expr = expr;
            this.frame = frame;
        }
        
        public Object label() {
            return label;
        }
        
        public SExpr expr() {
            return expr;
        }
        
        public ArraySeqWrapper<SValue> frame() {
            return frame;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof PClosure)) return false;
            PClosure that = (PClosure) obj;
            return this.label == that.label && 
                   this.expr.equals(that.expr) && 
                   this.frame.equals(that.frame);
        }
        
        @Override
        public int hashCode() {
            int result = label != null ? label.hashCode() : 0;
            result = 31 * result + expr.hashCode();
            result = 31 * result + frame.hashCode();
            return result;
        }
    }
    
    record SPAP(
        Prim prim,
        ArraySeqWrapper<SValue> actuals,
        int arity
    ) implements SValue {
        public SPAP {
            if (actuals.size() >= arity) {
                throw new IllegalArgumentException(
                    "SPAP: unexpected actuals.size >= arity"
                );
            }
        }
        
        @Override
        public Value toUnnormalizedValue() {
            throw new RuntimeException("SPAP.toUnnormalizedValue: Unexpected SPAP in value conversion");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new RuntimeException("SPAP.toNormalizedValue: Unexpected SPAP in value conversion");
        }
    }
    
    record SAny(Object ty, SValue value) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            throw new UnsupportedOperationException("SAny.toUnnormalizedValue not yet implemented");
        }
        
        @Override
        public Value toNormalizedValue() {
            throw new UnsupportedOperationException("SAny.toNormalizedValue not yet implemented");
        }
    }
    
    record STypeRep(Object ty) implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return Value.ValueUnit$.MODULE$;
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
    
    record SToken() implements SValue {
        @Override
        public Value toUnnormalizedValue() {
            return Value.ValueUnit$.MODULE$;
        }
        
        @Override
        public Value toNormalizedValue() {
            return toUnnormalizedValue();
        }
    }
}

