package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.common.collect.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ByFunctionOrdering.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2384h<F, T> extends U<F> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.common.base.g<F, ? extends T> f20850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U<T> f20851b;

    public C2384h(com.google.common.base.g<F, ? extends T> gVar, U<T> u10) {
        gVar.getClass();
        this.f20850a = gVar;
        u10.getClass();
        this.f20851b = u10;
    }

    @Override // java.util.Comparator
    public final int compare(F f10, F f11) {
        com.google.common.base.g<F, ? extends T> gVar = this.f20850a;
        return this.f20851b.compare(gVar.apply(f10), gVar.apply(f11));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2384h)) {
            return false;
        }
        C2384h c2384h = (C2384h) obj;
        return this.f20850a.equals(c2384h.f20850a) && this.f20851b.equals(c2384h.f20851b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20850a, this.f20851b});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f20851b);
        String strValueOf2 = String.valueOf(this.f20850a);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 13);
        sb2.append(strValueOf);
        sb2.append(".onResultOf(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
