package com.google.common.base;

import java.io.Serializable;

/* JADX INFO: compiled from: Predicates.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements p<Object>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f20536a;

    private r(Object obj) {
        this.f20536a = obj;
    }

    @Override // com.google.common.base.p
    public final boolean apply(Object obj) {
        return this.f20536a.equals(obj);
    }

    @Override // com.google.common.base.p
    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f20536a.equals(((r) obj).f20536a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20536a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f20536a);
        return androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 20, "Predicates.equalTo(", strValueOf, ")");
    }
}
