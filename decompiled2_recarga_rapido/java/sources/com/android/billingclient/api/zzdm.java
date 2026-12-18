package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzje;
import com.google.android.gms.internal.play_billing.zzjg;
import com.google.android.gms.internal.play_billing.zzji;
import com.google.android.gms.internal.play_billing.zzjk;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjs;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjv;
import com.google.android.gms.internal.play_billing.zzjy;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzkb;
import com.google.android.gms.internal.play_billing.zzkj;
import com.google.android.gms.internal.play_billing.zzkp;
import com.google.android.gms.internal.play_billing.zzkr;
import com.google.android.gms.internal.play_billing.zzky;
import com.google.android.gms.internal.play_billing.zzlb;
import com.google.android.gms.internal.play_billing.zzlf;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
final class zzdm implements zzcz {
    private zzkb zzb;
    private final zzdo zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdm(Context context, zzkb zzkbVar) {
        this.zzc = new zzdo(context);
        this.zzb = zzkbVar;
    }

    private final void zzo(zzjg zzjgVar, zzkb zzkbVar) {
        if (zzjgVar == null) {
            return;
        }
        try {
            zzkp zza = zzkr.zza();
            zza.zzp(zzkbVar);
            zza.zza(zzjgVar);
            this.zzc.zza((zzkr) zza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    private final void zzp(zzjk zzjkVar, zzkb zzkbVar) {
        if (zzjkVar == null) {
            return;
        }
        try {
            zzkp zza = zzkr.zza();
            zza.zzp(zzkbVar);
            zza.zzb(zzjkVar);
            this.zzc.zza((zzkr) zza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zza(zzjg zzjgVar) {
        try {
            zzo(zzjgVar, this.zzb);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzb(zzjg zzjgVar, int i) {
        try {
            zzjz zzjzVar = (zzjz) this.zzb.zzq();
            zzjzVar.zzc(i);
            this.zzb = (zzkb) zzjzVar.zzi();
            zza(zzjgVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzc(zzjg zzjgVar, int i, long j) {
        try {
            zzjz zzjzVar = (zzjz) this.zzb.zzq();
            zzjzVar.zzc(i);
            zzkb zzkbVar = (zzkb) zzjzVar.zzi();
            this.zzb = zzkbVar;
            if (j != 0) {
                zzjz zzjzVar2 = (zzjz) zzkbVar.zzq();
                zzjzVar2.zze(j);
                zzkbVar = (zzkb) zzjzVar2.zzi();
            }
            zzo(zzjgVar, zzkbVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzd(zzjg zzjgVar, long j, boolean z) {
        zzkb zzkbVar;
        try {
            zzje zzjeVar = (zzje) zzjgVar.zzq();
            zzkj zzkjVar = (zzkj) zzjgVar.zze().zzq();
            zzkjVar.zza(z);
            zzjeVar.zzd(zzkjVar);
            zzjg zzjgVar2 = (zzjg) zzjeVar.zzi();
            if (j == 0) {
                zzkbVar = this.zzb;
            } else {
                zzjz zzjzVar = (zzjz) this.zzb.zzq();
                zzjzVar.zze(j);
                zzkbVar = (zzkb) zzjzVar.zzi();
            }
            zzo(zzjgVar2, zzkbVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zze(zzjg zzjgVar, int i, long j, boolean z) {
        zzkb zzkbVar;
        try {
            zzjz zzjzVar = (zzjz) this.zzb.zzq();
            zzjzVar.zzc(i);
            this.zzb = (zzkb) zzjzVar.zzi();
            zzje zzjeVar = (zzje) zzjgVar.zzq();
            zzkj zzkjVar = (zzkj) zzjgVar.zze().zzq();
            zzkjVar.zza(z);
            zzjeVar.zzd(zzkjVar);
            zzjg zzjgVar2 = (zzjg) zzjeVar.zzi();
            if (j == 0) {
                zzkbVar = this.zzb;
            } else {
                zzjz zzjzVar2 = (zzjz) this.zzb.zzq();
                zzjzVar2.zze(j);
                zzkbVar = (zzkb) zzjzVar2.zzi();
            }
            zzo(zzjgVar2, zzkbVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzf(zzjk zzjkVar) {
        try {
            zzp(zzjkVar, this.zzb);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzg(zzjk zzjkVar, int i) {
        try {
            zzjz zzjzVar = (zzjz) this.zzb.zzq();
            zzjzVar.zzc(i);
            this.zzb = (zzkb) zzjzVar.zzi();
            zzf(zzjkVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzh(zzjk zzjkVar, long j, boolean z) {
        zzkb zzkbVar;
        try {
            zzji zzjiVar = (zzji) zzjkVar.zzq();
            zzkj zzkjVar = (zzkj) zzjkVar.zzc().zzq();
            zzkjVar.zza(z);
            zzjiVar.zzc(zzkjVar);
            zzjk zzjkVar2 = (zzjk) zzjiVar.zzi();
            if (j == 0) {
                zzkbVar = this.zzb;
            } else {
                zzjz zzjzVar = (zzjz) this.zzb.zzq();
                zzjzVar.zze(j);
                zzkbVar = (zzkb) zzjzVar.zzi();
            }
            zzp(zzjkVar2, zzkbVar);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzi(zzjs zzjsVar) {
        try {
            zzkp zza = zzkr.zza();
            zza.zzp(this.zzb);
            zza.zzc(zzjsVar);
            this.zzc.zza((zzkr) zza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzj(BillingResult billingResult, long j) {
        zzkb zzkbVar;
        try {
            zzjv zza = zzjy.zza();
            zza.zze(4);
            zza.zza(zzju.IN_APP_BILLING_RESULT_UPDATE_ACTION);
            if (billingResult != null) {
                zzjl zza2 = zzjp.zza();
                zza2.zzp(billingResult.getResponseCode());
                zza2.zzb(billingResult.getDebugMessage());
                zza.zzb(zza2);
            }
            zzkp zza3 = zzkr.zza();
            if (j == 0) {
                zzkbVar = this.zzb;
            } else {
                zzjz zzjzVar = (zzjz) this.zzb.zzq();
                zzjzVar.zze(j);
                zzkbVar = (zzkb) zzjzVar.zzi();
            }
            zza3.zzp(zzkbVar);
            zza3.zzd(zza);
            this.zzc.zza((zzkr) zza3.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzk(long j) {
        zzkb zzkbVar;
        try {
            zzjv zza = zzjy.zza();
            zza.zze(4);
            zza.zza(zzju.PLAY_BILLING_ACTIVITY_CREATED_ACTION);
            zzjy zzjyVar = (zzjy) zza.zzi();
            zzkp zza2 = zzkr.zza();
            if (j == 0) {
                zzkbVar = this.zzb;
            } else {
                zzjz zzjzVar = (zzjz) this.zzb.zzq();
                zzjzVar.zze(j);
                zzkbVar = (zzkb) zzjzVar.zzi();
            }
            zza2.zzp(zzkbVar);
            zza2.zze(zzjyVar);
            this.zzc.zza((zzkr) zza2.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzl(zzky zzkyVar) {
        try {
            zzkp zza = zzkr.zza();
            zza.zzp(this.zzb);
            zzjv zza2 = zzjy.zza();
            zza2.zzc("ProxyBillingBroadcastReceiver");
            zza2.zze(2);
            zza2.zzd(zzkyVar);
            zza.zzd(zza2);
            this.zzc.zza((zzkr) zza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzm(zzlb zzlbVar) {
        try {
            zzdo zzdoVar = this.zzc;
            zzkp zza = zzkr.zza();
            zza.zzp(this.zzb);
            zza.zzq(zzlbVar);
            zzdoVar.zza((zzkr) zza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // com.android.billingclient.api.zzcz
    public final void zzn(zzlf zzlfVar) {
        if (zzlfVar == null) {
            return;
        }
        try {
            zzkp zza = zzkr.zza();
            zza.zzp(this.zzb);
            zza.zzr(zzlfVar);
            this.zzc.zza((zzkr) zza.zzi());
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }
}
