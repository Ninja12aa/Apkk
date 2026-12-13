package com.google.crypto.tink.internal;

import java.util.Objects;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Class f10785a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f10786b;

    public u(Class cls, Class cls2) {
        this.f10785a = cls;
        this.f10786b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return uVar.f10785a.equals(this.f10785a) && uVar.f10786b.equals(this.f10786b);
    }

    public final int hashCode() {
        return Objects.hash(this.f10785a, this.f10786b);
    }

    public final String toString() {
        return this.f10785a.getSimpleName() + " with serialization type: " + this.f10786b.getSimpleName();
    }
}
