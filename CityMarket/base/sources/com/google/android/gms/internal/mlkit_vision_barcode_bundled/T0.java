package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import okhttp3.internal.http2.Settings;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19185b;

    public T0(Object obj, int i10) {
        this.f19184a = obj;
        this.f19185b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof T0)) {
            return false;
        }
        T0 t10 = (T0) obj;
        return this.f19184a == t10.f19184a && this.f19185b == t10.f19185b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f19184a) * Settings.DEFAULT_INITIAL_WINDOW_SIZE) + this.f19185b;
    }
}
