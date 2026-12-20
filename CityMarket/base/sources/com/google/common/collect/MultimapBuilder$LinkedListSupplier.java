package com.google.common.collect;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
enum MultimapBuilder$LinkedListSupplier implements com.google.common.base.A<List<?>> {
    INSTANCE;

    public static <V> com.google.common.base.A<List<V>> instance() {
        return INSTANCE;
    }

    @Override // com.google.common.base.A
    public List<?> get() {
        return new LinkedList();
    }
}
