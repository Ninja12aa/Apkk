package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class zzan {
    final String zza;
    final String zzb;
    final String zzc;
    final long zzd;
    final long zze;
    final zzaq zzf;

    zzan(zzfp zzfpVar, String str, String str2, String str3, long j10, long j11, Bundle bundle) {
        zzaq zzaqVar;
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        this.zza = str2;
        this.zzb = str3;
        this.zzc = true == TextUtils.isEmpty(str) ? null : str;
        this.zzd = j10;
        this.zze = j11;
        if (j11 != 0 && j11 > j10) {
            zzfpVar.zzau().zze().zzb("Event created with reverse previous/current timestamps. appId", zzem.zzl(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzaqVar = new zzaq(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    zzfpVar.zzau().zzb().zza("Param name can't be null");
                } else {
                    Object zzE = zzfpVar.zzl().zzE(next, bundle2.get(next));
                    if (zzE == null) {
                        zzfpVar.zzau().zze().zzb("Param value can't be null", zzfpVar.zzm().zzd(next));
                    } else {
                        zzfpVar.zzl().zzL(bundle2, next, zzE);
                    }
                }
                it.remove();
            }
            zzaqVar = new zzaq(bundle2);
        }
        this.zzf = zzaqVar;
    }

    public final String toString() {
        String str = this.zza;
        String str2 = this.zzb;
        String valueOf = String.valueOf(this.zzf);
        int length = String.valueOf(str).length();
        StringBuilder sb2 = new StringBuilder(length + 33 + String.valueOf(str2).length() + valueOf.length());
        sb2.append("Event{appId='");
        sb2.append(str);
        sb2.append("', name='");
        sb2.append(str2);
        sb2.append("', params=");
        sb2.append(valueOf);
        sb2.append('}');
        return sb2.toString();
    }

    final zzan zza(zzfp zzfpVar, long j10) {
        return new zzan(zzfpVar, this.zzc, this.zza, this.zzb, this.zzd, j10, this.zzf);
    }

    private zzan(zzfp zzfpVar, String str, String str2, String str3, long j10, long j11, zzaq zzaqVar) {
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzaqVar);
        this.zza = str2;
        this.zzb = str3;
        this.zzc = true == TextUtils.isEmpty(str) ? null : str;
        this.zzd = j10;
        this.zze = j11;
        if (j11 != 0 && j11 > j10) {
            zzfpVar.zzau().zze().zzc("Event created with reverse previous/current timestamps. appId, name", zzem.zzl(str2), zzem.zzl(str3));
        }
        this.zzf = zzaqVar;
    }
}
