package com.google.protobuf;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class p0 implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public Iterator f11385a;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11385a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.f11385a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
