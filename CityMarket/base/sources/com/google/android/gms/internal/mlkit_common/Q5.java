package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;
import p275r5.C3246o;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M5 f18714a;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof Q5) && C3246o.a(this.f18714a, ((Q5) obj).f18714a) && C3246o.a(null, null) && C3246o.a(null, null) && C3246o.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18714a, null, null, null});
    }
}
