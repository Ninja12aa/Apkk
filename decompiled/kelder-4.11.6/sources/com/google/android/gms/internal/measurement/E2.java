package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class E2 implements A2 {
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
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof E2;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 j(String str, G3 g32, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final A2 p() {
        return A2.f6728I;
    }

    @Override // com.google.android.gms.internal.measurement.A2
    public final String zzc() {
        return "undefined";
    }
}
