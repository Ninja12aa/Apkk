package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: ReverseOrdering.java */
/* JADX INFO: loaded from: classes.dex */
public final class a0<T> extends U<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U<? super T> f20832a;

    public a0(U<? super T> u10) {
        u10.getClass();
        this.f20832a = u10;
    }

    @Override // com.google.common.collect.U
    public final <S extends T> U<S> a() {
        return this.f20832a;
    }

    @Override // java.util.Comparator
    public final int compare(T t10, T t11) {
        return this.f20832a.compare(t11, t10);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a0) {
            return this.f20832a.equals(((a0) obj).f20832a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f20832a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f20832a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 10);
        sb2.append(strValueOf);
        sb2.append(".reverse()");
        return sb2.toString();
    }
}
