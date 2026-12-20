package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: Predicates.java */
/* JADX INFO: loaded from: classes.dex */
public class s<T> implements p<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p<T> f20537a;

    public s(p<T> pVar) {
        pVar.getClass();
        this.f20537a = pVar;
    }

    @Override // com.google.common.base.p
    public final boolean apply(T t10) {
        return !this.f20537a.apply(t10);
    }

    @Override // com.google.common.base.p
    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f20537a.equals(((s) obj).f20537a);
        }
        return false;
    }

    public final int hashCode() {
        return ~this.f20537a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f20537a);
        return androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 16, "Predicates.not(", strValueOf, ")");
    }
}
