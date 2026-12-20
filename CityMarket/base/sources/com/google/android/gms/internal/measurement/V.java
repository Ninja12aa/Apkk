package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f17751b;

    public V(W w10) {
        Objects.requireNonNull(w10);
        this.f17751b = w10;
        this.f17750a = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f17750a < this.f17751b.f17786a.f17830e;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        int i10 = this.f17750a;
        this.f17750a = i10 + 1;
        Y y10 = this.f17751b.f17786a;
        return y10.d(y10.f17829d[i10] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
