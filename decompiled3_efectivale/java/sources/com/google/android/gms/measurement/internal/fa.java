package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class fa implements zzgz {

    /* renamed from: a, reason: collision with root package name */
    public final zzci f8267a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8268b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public fa(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.f8268b = appMeasurementDynamiteService;
        this.f8267a = zzciVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final void a(String str, String str2, Bundle bundle, long j6) {
        try {
            this.f8267a.zze(str, str2, bundle, j6);
        } catch (RemoteException e6) {
            v4 v4Var = this.f8268b.f8020b;
            if (v4Var != null) {
                v4Var.b().w().b("Event listener threw exception", e6);
            }
        }
    }
}
