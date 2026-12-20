package com.google.common.collect;

import java.util.Comparator;

/* JADX INFO: compiled from: Ordering.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class U<T> implements Comparator<T> {
    public <S extends T> U<S> a() {
        return new a0(this);
    }
}
