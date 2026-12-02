package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class ea implements zzgy {

    /* renamed from: a, reason: collision with root package name */
    public final zzci f8238a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8239b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ea(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.f8239b = appMeasurementDynamiteService;
        this.f8238a = zzciVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgy
    public final void a(String str, String str2, Bundle bundle, long j6) {
        try {
            this.f8238a.zze(str, str2, bundle, j6);
        } catch (RemoteException e6) {
            v4 v4Var = this.f8239b.f8020b;
            if (v4Var != null) {
                v4Var.b().w().b("Event interceptor threw exception", e6);
            }
        }
    }
}
