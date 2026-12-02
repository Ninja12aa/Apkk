package com.google.crypto.tink.shaded.protobuf;

import java.util.Map;

/* loaded from: classes2.dex */
public abstract class LazyField extends LazyFieldLite {

    /* loaded from: classes2.dex */
    static class LazyEntry implements Map.Entry {
        public abstract LazyField getField();
    }
}
