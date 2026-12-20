package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H2 f17402b;

    public /* synthetic */ F2(H2 h10, byte[] bArr) {
        Objects.requireNonNull(h10);
        this.f17402b = h10;
        this.f17401a = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        H2 h10 = this.f17402b;
        h10.d();
        return this.f17401a + 1 < h10.f17455b;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        H2 h10 = this.f17402b;
        h10.d();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f17401a + 1;
        this.f17401a = i10;
        return (E2) h10.f17454a[i10];
    }
}
