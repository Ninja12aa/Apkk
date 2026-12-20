package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1786o f17803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f17806d;

    public /* synthetic */ X(Y y10, C1786o c1786o, int i10, byte[] bArr) {
        Objects.requireNonNull(y10);
        this.f17806d = y10;
        this.f17803a = c1786o;
        int i11 = i10 & 31;
        this.f17804b = i11;
        this.f17805c = i10 >>> (i11 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17804b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f17804b;
        Y y10 = this.f17806d;
        I i11 = y10.f17827b;
        int iA = i11.a();
        Object objCast = this.f17803a.f18190b.cast(i10 >= iA ? y10.f17828c.c(i10 - iA) : i11.c(i10));
        int i12 = this.f17805c;
        if (i12 != 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i12) + 1;
            this.f17805c >>>= iNumberOfTrailingZeros;
            this.f17804b += iNumberOfTrailingZeros;
        } else {
            this.f17804b = -1;
        }
        return objCast;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
