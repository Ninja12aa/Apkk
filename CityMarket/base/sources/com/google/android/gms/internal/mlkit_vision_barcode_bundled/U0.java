package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U0 f19192b = new U0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f19193a;

    public U0() {
        this.f19193a = new HashMap();
    }

    public U0(boolean z10) {
        this.f19193a = Collections.emptyMap();
    }

    public final C2267h1 a(int i10, N1 n10) {
        return (C2267h1) this.f19193a.get(new T0(n10, i10));
    }
}
