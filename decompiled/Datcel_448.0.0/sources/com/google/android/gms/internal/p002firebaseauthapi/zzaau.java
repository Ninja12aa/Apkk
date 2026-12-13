package com.google.android.gms.internal.p002firebaseauthapi;

import X4.K;
import android.text.TextUtils;
import java.util.List;

/* loaded from: classes.dex */
final class zzaau implements zzafn<zzahd> {
    private final /* synthetic */ zzafk zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ Boolean zzd;
    private final /* synthetic */ K zze;
    private final /* synthetic */ zzaeg zzf;
    private final /* synthetic */ zzahn zzg;

    public zzaau(zzaam zzaamVar, zzafk zzafkVar, String str, String str2, Boolean bool, K k2, zzaeg zzaegVar, zzahn zzahnVar) {
        this.zza = zzafkVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bool;
        this.zze = k2;
        this.zzf = zzaegVar;
        this.zzg = zzahnVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafk
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafn
    public final /* synthetic */ void zza(zzahd zzahdVar) {
        List<zzahc> zza = zzahdVar.zza();
        if (zza == null || zza.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        zzahc zzahcVar = zza.get(0);
        zzahs zzf = zzahcVar.zzf();
        List<zzaht> zza2 = zzf != null ? zzf.zza() : null;
        if (zza2 != null && !zza2.isEmpty()) {
            if (TextUtils.isEmpty(this.zzb)) {
                zza2.get(0).zza(this.zzc);
            } else {
                int i9 = 0;
                while (true) {
                    if (i9 >= zza2.size()) {
                        break;
                    }
                    if (zza2.get(i9).zzf().equals(this.zzb)) {
                        zza2.get(i9).zza(this.zzc);
                        break;
                    }
                    i9++;
                }
            }
        }
        Boolean bool = this.zzd;
        if (bool != null) {
            zzahcVar.zza(bool.booleanValue());
        } else {
            zzahcVar.zza(zzahcVar.zzb() - zzahcVar.zza() < 1000);
        }
        zzahcVar.zza(this.zze);
        this.zzf.zza(this.zzg, zzahcVar);
    }
}
