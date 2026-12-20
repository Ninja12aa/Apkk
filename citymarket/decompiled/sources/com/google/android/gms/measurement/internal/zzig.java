package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* loaded from: classes2.dex */
final class zzig implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzp zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ com.google.android.gms.internal.measurement.zzt zze;
    final /* synthetic */ zzjf zzf;

    zzig(zzjf zzjfVar, String str, String str2, zzp zzpVar, boolean z10, com.google.android.gms.internal.measurement.zzt zztVar) {
        this.zzf = zzjfVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzpVar;
        this.zzd = z10;
        this.zze = zztVar;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x009d: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:44:0x009c */
    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        RemoteException e10;
        Bundle bundle2;
        zzed zzedVar;
        Bundle bundle3 = new Bundle();
        try {
            try {
                zzedVar = this.zzf.zzb;
                if (zzedVar == null) {
                    this.zzf.zzs.zzau().zzb().zzc("Failed to get user properties; not connected to service", this.zza, this.zzb);
                    this.zzf.zzs.zzl().zzai(this.zze, bundle3);
                    return;
                }
                Preconditions.checkNotNull(this.zzc);
                List<zzkl> zzo = zzedVar.zzo(this.zza, this.zzb, this.zzd, this.zzc);
                bundle = new Bundle();
                if (zzo != null) {
                    for (zzkl zzklVar : zzo) {
                        String str = zzklVar.zze;
                        if (str != null) {
                            bundle.putString(zzklVar.zzb, str);
                        } else {
                            Long l10 = zzklVar.zzd;
                            if (l10 != null) {
                                bundle.putLong(zzklVar.zzb, l10.longValue());
                            } else {
                                Double d10 = zzklVar.zzg;
                                if (d10 != null) {
                                    bundle.putDouble(zzklVar.zzb, d10.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.zzf.zzP();
                    this.zzf.zzs.zzl().zzai(this.zze, bundle);
                } catch (RemoteException e11) {
                    e10 = e11;
                    this.zzf.zzs.zzau().zzb().zzc("Failed to get user properties; remote exception", this.zza, e10);
                    this.zzf.zzs.zzl().zzai(this.zze, bundle);
                }
            } catch (Throwable th) {
                th = th;
                bundle3 = bundle2;
                this.zzf.zzs.zzl().zzai(this.zze, bundle3);
                throw th;
            }
        } catch (RemoteException e12) {
            bundle = bundle3;
            e10 = e12;
        } catch (Throwable th2) {
            th = th2;
            this.zzf.zzs.zzl().zzai(this.zze, bundle3);
            throw th;
        }
    }
}
