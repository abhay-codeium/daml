// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0

package com.digitalasset.daml.lf.speedy.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class FrontStackWrapper<T> {
  private final List<T> elements;

  private FrontStackWrapper(List<T> elements) {
    this.elements = Collections.unmodifiableList(new ArrayList<>(elements));
  }

  public static <T> FrontStackWrapper<T> empty() {
    return new FrontStackWrapper<>(Collections.emptyList());
  }

  public static <T> FrontStackWrapper<T> of(List<T> elements) {
    return new FrontStackWrapper<>(elements);
  }

  @SafeVarargs
  public static <T> FrontStackWrapper<T> of(T... elements) {
    return new FrontStackWrapper<>(List.of(elements));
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

  public FrontStackWrapper<T> cons(T element) {
    List<T> newList = new ArrayList<>();
    newList.add(element);
    newList.addAll(elements);
    return new FrontStackWrapper<>(newList);
  }
}

