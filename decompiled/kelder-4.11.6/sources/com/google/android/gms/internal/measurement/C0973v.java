package com.google.android.gms.internal.measurement;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0973v extends AbstractSet {

    /* renamed from: S, reason: collision with root package name */
    public final int f7602S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0982w f7603T;

    public C0973v(C0982w c0982w, int i5) {
        Objects.requireNonNull(c0982w);
        this.f7603T = c0982w;
        this.f7602S = i5;
    }

    public final int a() {
        int i5 = this.f7602S;
        if (i5 == -1) {
            return 0;
        }
        return this.f7603T.f7628T[i5];
    }

    public final int b() {
        return this.f7603T.f7628T[this.f7602S + 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.f7603T.f7627S, a(), b(), obj, this.f7602S == -1 ? C0982w.f7626X : C0991x.f7655b) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0964u(this, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return b() - a();
    }
}
