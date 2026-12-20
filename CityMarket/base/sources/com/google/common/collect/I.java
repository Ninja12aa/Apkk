package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Maps.java */
/* JADX INFO: loaded from: classes.dex */
public class I extends i0<Map.Entry<Object, Object>, Object> {
    public I(Iterator it) {
        super(it);
    }

    @Override // com.google.common.collect.i0
    public final Object a(Map.Entry<Object, Object> entry) {
        return entry.getKey();
    }
}
