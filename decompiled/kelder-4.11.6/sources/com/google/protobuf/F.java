package com.google.protobuf;

/* loaded from: classes.dex */
public final class F implements Comparable {

    /* renamed from: S, reason: collision with root package name */
    public final int f8259S;

    /* renamed from: T, reason: collision with root package name */
    public final Z0 f8260T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f8261U;

    public F(N n4, int i5, Z0 z02, boolean z2, boolean z6) {
        this.f8259S = i5;
        this.f8260T = z02;
        this.f8261U = z2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f8259S - ((F) obj).f8259S;
    }
}
