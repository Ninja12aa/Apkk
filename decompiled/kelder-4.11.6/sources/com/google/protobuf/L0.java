package com.google.protobuf;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class L0 implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public Iterator f8286S;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8286S.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f8286S.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
