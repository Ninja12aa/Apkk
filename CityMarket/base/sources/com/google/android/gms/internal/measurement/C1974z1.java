package com.google.android.gms.internal.measurement;

import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1974z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18519b;

    public C1974z1(Object obj, int i10) {
        this.f18518a = obj;
        this.f18519b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1974z1)) {
            return false;
        }
        C1974z1 c1974z1 = (C1974z1) obj;
        return this.f18518a == c1974z1.f18518a && this.f18519b == c1974z1.f18519b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f18518a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f18519b;
    }
}
