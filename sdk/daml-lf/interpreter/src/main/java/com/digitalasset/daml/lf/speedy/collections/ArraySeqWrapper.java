package com.digitalasset.daml.lf.speedy.collections;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public final class ArraySeqWrapper<T> {
    private final List<T> elements;
    
    private ArraySeqWrapper(List<T> elements) {
        this.elements = Collections.unmodifiableList(new ArrayList<>(elements));
    }
    
    public static <T> ArraySeqWrapper<T> empty() {
        return new ArraySeqWrapper<>(Collections.emptyList());
    }
    
    public static <T> ArraySeqWrapper<T> of(List<T> elements) {
        return new ArraySeqWrapper<>(elements);
    }
    
    @SafeVarargs
    public static <T> ArraySeqWrapper<T> of(T... elements) {
        return new ArraySeqWrapper<>(List.of(elements));
    }
    
    public int size() {
        return elements.size();
    }
    
    public T get(int index) {
        return elements.get(index);
    }
    
    public List<T> toList() {
        return elements;
    }
}
