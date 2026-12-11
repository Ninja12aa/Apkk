package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.measurement.y2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1003y2 implements A2 {
    @Override // com.google.android.gms.internal.measurement.A2
    public final Boolean a() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Iterator b() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final Double c() {
        return Double.valueOf(0.0d);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof C1003y2;
    }

    public final int hashCode() {
        return 1;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        throw new IllegalStateException("null has no function ".concat(str));
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        return A2.f6729J;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        return "null";
    }
}
