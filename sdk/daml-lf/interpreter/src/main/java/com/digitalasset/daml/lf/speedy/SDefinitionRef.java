// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0


package com.digitalasset.daml.lf.speedy;

import com.digitalasset.daml.lf.speedy.types.Identifier;
import com.digitalasset.daml.lf.speedy.types.Name;

public sealed interface SDefinitionRef permits
    SDefinitionRef.LfDefRef,
    SDefinitionRef.TemplateChoiceDefRef,
    SDefinitionRef.InterfaceChoiceDefRef,
    SDefinitionRef.ChoiceByKeyDefRef,
    SDefinitionRef.CreateDefRef,
    SDefinitionRef.TemplatePreConditionDefRef,
    SDefinitionRef.FetchTemplateDefRef,
    SDefinitionRef.FetchInterfaceDefRef,
    SDefinitionRef.FetchByKeyDefRef,
    SDefinitionRef.LookupByKeyDefRef,
    SDefinitionRef.ExceptionMessageDefRef,
    SDefinitionRef.ThrowExceptionAsFailureStatusDefRef,
    SDefinitionRef.SignatoriesDefRef,
    SDefinitionRef.ObserversDefRef,
    SDefinitionRef.ContractKeyWithMaintainersDefRef,
    SDefinitionRef.ToContractInfoDefRef,
    SDefinitionRef.ChoiceControllerDefRef,
    SDefinitionRef.ChoiceObserverDefRef,
    SDefinitionRef.InterfaceInstanceDefRef,
    SDefinitionRef.InterfaceInstanceMethodDefRef,
    SDefinitionRef.InterfaceInstanceViewDefRef {
    
    Identifier ref();
    
    record LfDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record TemplateChoiceDefRef(Identifier ref, Name choiceName) implements SDefinitionRef {
    }
    
    record InterfaceChoiceDefRef(Identifier ref, Name choiceName) implements SDefinitionRef {
    }
    
    record ChoiceByKeyDefRef(Identifier ref, Name choiceName) implements SDefinitionRef {
    }
    
    record CreateDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record TemplatePreConditionDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record FetchTemplateDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record FetchInterfaceDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record FetchByKeyDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record LookupByKeyDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record ExceptionMessageDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record ThrowExceptionAsFailureStatusDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record SignatoriesDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record ObserversDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record ContractKeyWithMaintainersDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record ToContractInfoDefRef(Identifier ref) implements SDefinitionRef {
    }
    
    record ChoiceControllerDefRef(Identifier ref, Name choiceName) implements SDefinitionRef {
    }
    
    record ChoiceObserverDefRef(Identifier ref, Name choiceName) implements SDefinitionRef {
    }
    
    record InterfaceInstanceDefRef(
        Identifier parent,
        Identifier interfaceId,
        Identifier templateId
    ) implements SDefinitionRef {
        @Override
        public Identifier ref() {
            return parent;
        }
    }
    
    record InterfaceInstanceMethodDefRef(
        InterfaceInstanceDefRef interfaceInstance,
        Name methodName
    ) implements SDefinitionRef {
        @Override
        public Identifier ref() {
            return interfaceInstance.ref();
        }
    }
    
    record InterfaceInstanceViewDefRef(
        InterfaceInstanceDefRef interfaceInstance
    ) implements SDefinitionRef {
        @Override
        public Identifier ref() {
            return interfaceInstance.ref();
        }
    }
}

