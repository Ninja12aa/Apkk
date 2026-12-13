package com.google.crypto.tink.internal;

import java.util.Objects;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final Class f10783a;

    /* renamed from: b, reason: collision with root package name */
    public final P4.a f10784b;

    public t(Class cls, P4.a aVar) {
        this.f10783a = cls;
        this.f10784b = aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return tVar.f10783a.equals(this.f10783a) && tVar.f10784b.equals(this.f10784b);
    }

    public final int hashCode() {
        return Objects.hash(this.f10783a, this.f10784b);
    }

    public final String toString() {
        return this.f10783a.getSimpleName() + ", object identifier: " + this.f10784b;
    }
}
