package com.google.android.gms.internal.p002firebaseauthapi;

import X4.C0305e;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
final class zzaaq implements zzafn<zzahn> {
    private final /* synthetic */ C0305e zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzaeg zzc;
    private final /* synthetic */ zzaam zzd;

    public zzaaq(zzaam zzaamVar, C0305e c0305e, String str, zzaeg zzaegVar) {
        this.zza = c0305e;
        this.zzb = str;
        this.zzc = zzaegVar;
        this.zzd = zzaamVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafk
    public final void zza(String str) {
        this.zzc.zza(AbstractC1195i.w(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafn
    public final /* synthetic */ void zza(zzahn zzahnVar) {
        this.zzd.zza(new zzagp(this.zza, zzahnVar.zzc(), this.zzb), this.zzc);
    }
}
