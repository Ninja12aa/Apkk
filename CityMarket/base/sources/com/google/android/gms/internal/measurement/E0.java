package com.google.android.gms.internal.measurement;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E0 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F0 f17371b;

    public E0(F0 f10, int i10) {
        Objects.requireNonNull(f10);
        this.f17371b = f10;
        this.f17370a = i10;
    }

    public final int b() {
        int i10 = this.f17370a;
        if (i10 == -1) {
            return 0;
        }
        return this.f17371b.f17393b[i10];
    }

    public final int c() {
        return this.f17371b.f17393b[this.f17370a + 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.f17371b.f17392a, b(), c(), obj, this.f17370a == -1 ? F0.f17391f : G0.f17416b) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new D0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return c() - b();
    }
}
