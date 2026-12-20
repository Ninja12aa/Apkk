package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;
import p275r5.C3246o;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zznf f18691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zzne f18693d;

    public /* synthetic */ M5(K5 k10, L5 l9) {
        this.f18690a = k10.f18678a;
        this.f18691b = k10.f18679b;
        this.f18692c = k10.f18680c;
        this.f18693d = k10.f18681d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof M5)) {
            return false;
        }
        M5 m10 = (M5) obj;
        return C3246o.a(this.f18690a, m10.f18690a) && C3246o.a(null, null) && C3246o.a(this.f18691b, m10.f18691b) && C3246o.a(null, null) && C3246o.a(this.f18692c, m10.f18692c) && C3246o.a(this.f18693d, m10.f18693d) && C3246o.a(null, null) && C3246o.a(null, null) && C3246o.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18690a, null, this.f18691b, null, this.f18692c, this.f18693d, null, null, null});
    }
}
