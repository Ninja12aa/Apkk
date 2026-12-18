package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzdm implements Runnable {
    zzdp zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdm(zzdp zzdpVar) {
        this.zza = zzdpVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
    
        r2 = r1.zzd;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        zzdk zzdkVar;
        ScheduledFuture scheduledFuture;
        zzdp zzdpVar = this.zza;
        if (zzdpVar == null || zzdkVar == null) {
            return;
        }
        this.zza = null;
        if (zzdkVar.isDone()) {
            zzdpVar.zzj(zzdkVar);
            return;
        }
        try {
            scheduledFuture = zzdpVar.zze;
            zzdpVar.zze = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (abs > 10) {
                        str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    zzdpVar.zzi(new zzdn(str, null));
                    throw th;
                }
            }
            zzdpVar.zzi(new zzdn(str + ": " + zzdkVar.toString(), null));
        } finally {
            zzdkVar.cancel(true);
        }
    }
}
