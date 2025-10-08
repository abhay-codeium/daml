// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0

package com.digitalasset.daml.lf.speedy.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ImmArray<T> {
  private final List<T> elements;

  private ImmArray(List<T> elements) {
    this.elements = Collections.unmodifiableList(new ArrayList<>(elements));
  }

  public static <T> ImmArray<T> empty() {
    return new ImmArray<>(Collections.emptyList());
  }

  public static <T> ImmArray<T> of(List<T> elements) {
    return new ImmArray<>(elements);
  }

  @SafeVarargs
  public static <T> ImmArray<T> of(T... elements) {
    return new ImmArray<>(List.of(elements));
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

