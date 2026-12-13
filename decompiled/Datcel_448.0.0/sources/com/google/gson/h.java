package com.google.gson;

/* loaded from: classes.dex */
public final class h extends e {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.gson.internal.j f11107a = new com.google.gson.internal.j(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof h) && ((h) obj).f11107a.equals(this.f11107a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f11107a.hashCode();
    }

    public final void w(String str, e eVar) {
        if (eVar == null) {
            eVar = g.f11106a;
        }
        this.f11107a.put(str, eVar);
    }
}
