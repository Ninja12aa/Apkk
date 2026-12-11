package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0832g {

    /* renamed from: a, reason: collision with root package name */
    public final D f7329a = C.f6763U;

    /* renamed from: b, reason: collision with root package name */
    public final String f7330b;

    public C0832g(String str) {
        this.f7330b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0832g)) {
            return false;
        }
        C0832g c0832g = (C0832g) obj;
        return this.f7329a.equals(c0832g.f7329a) && this.f7330b.equals(c0832g.f7330b);
    }

    public final int hashCode() {
        return this.f7329a.hashCode() ^ this.f7330b.hashCode();
    }
}
