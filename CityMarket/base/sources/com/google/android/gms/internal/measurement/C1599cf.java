package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.cf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1599cf extends S2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1599cf(Bf bf, String str) {
        super("getVersion");
        Objects.requireNonNull(bf);
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        return new C1839r2(Double.valueOf(0.0d));
    }
}
