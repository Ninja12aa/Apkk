package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1652g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N0 f18017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18018b;

    public C1652g0(N0 n10, String str) {
        R0.a(n10, "parser");
        this.f18017a = n10;
        this.f18018b = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1652g0) {
            C1652g0 c1652g0 = (C1652g0) obj;
            if (this.f18017a.equals(c1652g0.f18017a) && this.f18018b.equals(c1652g0.f18018b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f18017a.hashCode() ^ this.f18018b.hashCode();
    }
}
