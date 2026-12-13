package com.google.crypto.tink.internal;

import java.util.Objects;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Class f10772a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f10773b;

    public p(Class cls, Class cls2) {
        this.f10772a = cls;
        this.f10773b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return pVar.f10772a.equals(this.f10772a) && pVar.f10773b.equals(this.f10773b);
    }

    public final int hashCode() {
        return Objects.hash(this.f10772a, this.f10773b);
    }

    public final String toString() {
        return this.f10772a.getSimpleName() + " with primitive type: " + this.f10773b.getSimpleName();
    }
}
