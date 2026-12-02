package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r0 extends AbstractList implements RandomAccess, S {

    /* renamed from: H, reason: collision with root package name */
    public final Q f6666H;

    public r0(Q q6) {
        this.f6666H = q6;
    }

    @Override // com.google.android.gms.internal.auth.S
    public final List N() {
        return Collections.unmodifiableList(this.f6666H.f6575L);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i6) {
        return this.f6666H.get(i6);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new q0(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i6) {
        return new p0(this, i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6666H.f6575L.size();
    }

    @Override // com.google.android.gms.internal.auth.S
    public final S a() {
        return this;
    }
}
