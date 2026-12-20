package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1670h1 extends AbstractC1687i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1754m1 f18038c;

    public C1670h1(AbstractC1754m1 abstractC1754m1) {
        Objects.requireNonNull(abstractC1754m1);
        this.f18038c = abstractC1754m1;
        this.f18036a = 0;
        this.f18037b = abstractC1754m1.c();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1687i1
    public final byte a() {
        int i10 = this.f18036a;
        if (i10 >= this.f18037b) {
            throw new NoSuchElementException();
        }
        this.f18036a = i10 + 1;
        return this.f18038c.b(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18036a < this.f18037b;
    }
}
