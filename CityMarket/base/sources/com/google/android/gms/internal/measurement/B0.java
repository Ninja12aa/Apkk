package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X0 f17287b;

    public B0(X0 x10) {
        Objects.requireNonNull(x10);
        this.f17287b = x10;
        this.f17286a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17286a < this.f17287b.i();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i10 = this.f17286a;
        X0 x10 = this.f17287b;
        if (i10 >= x10.i()) {
            int i11 = this.f17286a;
            throw new NoSuchElementException(p183l7.h.i(new StringBuilder(String.valueOf(i11).length() + 21), "Out of bounds index: ", i11));
        }
        int i12 = this.f17286a;
        this.f17286a = i12 + 1;
        return x10.p(i12);
    }
}
