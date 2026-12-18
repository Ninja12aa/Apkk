package com.google.android.gms.internal.fido;

import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes3.dex */
final class zzdx extends zzea {
    private final Map zza;
    private final Map zzb;
    private final zzdz zzc;
    private final zzdy zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzdx(zzdv zzdvVar, zzdw zzdwVar) {
        HashMap hashMap = new HashMap();
        this.zza = hashMap;
        HashMap hashMap2 = new HashMap();
        this.zzb = hashMap2;
        hashMap.putAll(zzdv.zzf(zzdvVar));
        hashMap2.putAll(zzdv.zze(zzdvVar));
        this.zzc = zzdv.zzc(zzdvVar);
        this.zzd = zzdv.zzb(zzdvVar);
    }
}
