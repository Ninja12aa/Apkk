package com.google.android.gms.internal.play_billing;

import java.io.IOException;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzhf {
    private final zzhe zza;

    private zzhf(zzjb zzjbVar, Object obj, zzjb zzjbVar2, Object obj2) {
        this.zza = new zzhe(zzjbVar, "", zzjbVar2, obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int zzb(zzhe zzheVar, Object obj, Object obj2) {
        return zzfy.zza(zzheVar.zza, 1, obj) + zzfy.zza(zzheVar.zzc, 2, obj2);
    }

    public static zzhf zzd(zzjb zzjbVar, Object obj, zzjb zzjbVar2, Object obj2) {
        return new zzhf(zzjbVar, "", zzjbVar2, obj2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zze(zzfo zzfoVar, zzhe zzheVar, Object obj, Object obj2) throws IOException {
        zzfy.zzi(zzfoVar, zzheVar.zza, 1, obj);
        zzfy.zzi(zzfoVar, zzheVar.zzc, 2, obj2);
    }

    public final int zza(int i, Object obj, Object obj2) {
        zzhe zzheVar = this.zza;
        int zzy = zzfo.zzy(i << 3);
        int zzb = zzb(zzheVar, obj, obj2);
        return zzy + zzfo.zzy(zzb) + zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzhe zzc() {
        return this.zza;
    }
}
