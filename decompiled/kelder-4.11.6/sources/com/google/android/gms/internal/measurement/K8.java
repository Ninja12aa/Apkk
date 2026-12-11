package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class K8 implements Iterator {

    /* renamed from: S, reason: collision with root package name */
    public final r8 f7010S;

    /* renamed from: T, reason: collision with root package name */
    public int f7011T;

    /* renamed from: U, reason: collision with root package name */
    public int f7012U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ L8 f7013V;

    public /* synthetic */ K8(L8 l8, r8 r8Var, int i5) {
        Objects.requireNonNull(l8);
        this.f7013V = l8;
        this.f7010S = r8Var;
        int i6 = i5 & 31;
        this.f7011T = i6;
        this.f7012U = i5 >>> (i6 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7011T >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i5 = this.f7011T;
        L8 l8 = this.f7013V;
        AbstractC0842h abstractC0842h = l8.f7029b;
        int a3 = abstractC0842h.a();
        Object cast = this.f7010S.f7538b.cast(i5 >= a3 ? l8.f7030c.i(i5 - a3) : abstractC0842h.i(i5));
        int i6 = this.f7012U;
        if (i6 == 0) {
            this.f7011T = -1;
            return cast;
        }
        int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i6) + 1;
        this.f7012U >>>= numberOfTrailingZeros;
        this.f7011T += numberOfTrailingZeros;
        return cast;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
