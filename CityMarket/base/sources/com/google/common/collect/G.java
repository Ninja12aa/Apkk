package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Iterators.java */
/* JADX INFO: loaded from: classes.dex */
public class G extends l0<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20704b;

    public G(Object obj) {
        this.f20704b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f20703a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f20703a) {
            throw new NoSuchElementException();
        }
        this.f20703a = true;
        return this.f20704b;
    }
}
