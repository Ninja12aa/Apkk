package com.google.android.gms.internal.auth;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q0 implements Iterator {

    /* renamed from: H, reason: collision with root package name */
    public final Iterator f6664H;

    public q0(r0 r0Var) {
        this.f6664H = r0Var.f6666H.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6664H.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f6664H.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
