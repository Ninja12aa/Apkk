package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: classes.dex */
public class h<E> implements g<Object, E>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f20525a;

    public h(E e10) {
        this.f20525a = e10;
    }

    @Override // com.google.common.base.g
    public final E apply(Object obj) {
        return this.f20525a;
    }

    @Override // com.google.common.base.g
    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return l.a(this.f20525a, ((h) obj).f20525a);
        }
        return false;
    }

    public final int hashCode() {
        E e10 = this.f20525a;
        if (e10 == null) {
            return 0;
        }
        return e10.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f20525a);
        return androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 20, "Functions.constant(", strValueOf, ")");
    }
}
