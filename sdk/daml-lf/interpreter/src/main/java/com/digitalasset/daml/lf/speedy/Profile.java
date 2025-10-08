// Copyright (c) 2025 Digital Asset (Switzerland) GmbH and/or its affiliates. All rights reserved.
// SPDX-License-Identifier: Apache-2.0

package com.digitalasset.daml.lf.speedy;

public final class Profile {
  public static final class Label {
    private final Object value;

    public Label(Object value) {
      this.value = value;
    }

    public Object value() {
      return value;
    }

    @Override
    public boolean equals(Object obj) {
      if (this == obj) return true;
      if (!(obj instanceof Label)) return false;
      return this.value.equals(((Label) obj).value);
    }

    @Override
    public int hashCode() {
      return value != null ? value.hashCode() : 0;
    }
  }

  public static final Label LabelUnset = new Label(null);
}

