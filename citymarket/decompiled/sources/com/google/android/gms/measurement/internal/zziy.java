package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
final class zziy implements Runnable {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzp zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ zzjf zzf;

    zziy(zzjf zzjfVar, AtomicReference atomicReference, String str, String str2, String str3, zzp zzpVar, boolean z10) {
        this.zzf = zzjfVar;
        this.zza = atomicReference;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = zzpVar;
        this.zze = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzed zzedVar;
        AtomicReference atomicReference2;
        List<zzkl> zzp;
        synchronized (this.zza) {
            try {
                try {
                    zzedVar = this.zzf.zzb;
                } catch (RemoteException e10) {
                    this.zzf.zzs.zzau().zzb().zzd("(legacy) Failed to get user properties; remote exception", null, this.zzb, e10);
                    this.zza.set(Collections.emptyList());
                    atomicReference = this.zza;
                }
                if (zzedVar == null) {
                    this.zzf.zzs.zzau().zzb().zzd("(legacy) Failed to get user properties; not connected to service", null, this.zzb, this.zzc);
                    this.zza.set(Collections.emptyList());
                    return;
                }
                if (TextUtils.isEmpty(null)) {
                    Preconditions.checkNotNull(this.zzd);
                    atomicReference2 = this.zza;
                    zzp = zzedVar.zzo(this.zzb, this.zzc, this.zze, this.zzd);
                } else {
                    atomicReference2 = this.zza;
                    zzp = zzedVar.zzp(null, this.zzb, this.zzc, this.zze);
                }
                atomicReference2.set(zzp);
                this.zzf.zzP();
                atomicReference = this.zza;
                atomicReference.notify();
            } finally {
                this.zza.notify();
            }
        }
    }
}
