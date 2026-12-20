package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzlf;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
final class zzik implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ zzjf zzc;

    zzik(zzjf zzjfVar, AtomicReference atomicReference, zzp zzpVar) {
        this.zzc = zzjfVar;
        this.zza = atomicReference;
        this.zzb = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzed zzedVar;
        synchronized (this.zza) {
            try {
                try {
                    zzlf.zzb();
                } catch (RemoteException e10) {
                    this.zzc.zzs.zzau().zzb().zzb("Failed to get app instance id", e10);
                    atomicReference = this.zza;
                }
                if (this.zzc.zzs.zzc().zzn(null, zzea.zzau) && !this.zzc.zzs.zzd().zzi().zzh()) {
                    this.zzc.zzs.zzau().zzh().zza("Analytics storage consent denied; will not get app instance id");
                    this.zzc.zzs.zzk().zzE(null);
                    this.zzc.zzs.zzd().zze.zzb(null);
                    this.zza.set(null);
                    return;
                }
                zzedVar = this.zzc.zzb;
                if (zzedVar == null) {
                    this.zzc.zzs.zzau().zzb().zza("Failed to get app instance id");
                    return;
                }
                Preconditions.checkNotNull(this.zzb);
                this.zza.set(zzedVar.zzl(this.zzb));
                String str = (String) this.zza.get();
                if (str != null) {
                    this.zzc.zzs.zzk().zzE(str);
                    this.zzc.zzs.zzd().zze.zzb(str);
                }
                this.zzc.zzP();
                atomicReference = this.zza;
                atomicReference.notify();
            } finally {
                this.zza.notify();
            }
        }
    }
}
