package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
final class zzde implements Runnable {
    final zzdk zza;
    final zzdd zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzde(zzdk zzdkVar, zzdd zzddVar) {
        this.zza = zzdkVar;
        this.zzb = zzddVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable zza;
        zzdk zzdkVar = this.zza;
        if (!(zzdkVar instanceof zzdq) || (zza = zzdr.zza((zzdq) zzdkVar)) == null) {
            try {
                boolean isDone = zzdkVar.isDone();
                boolean z = false;
                Future future = zzdkVar;
                if (isDone) {
                    while (true) {
                        try {
                            obj = future.get();
                            break;
                        } catch (InterruptedException unused) {
                            z = true;
                            future = future;
                        } catch (Throwable th) {
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    this.zzb.zzb(obj);
                    return;
                }
                throw new IllegalStateException(zzbo.zzb("Future was expected to be done: %s", zzdkVar));
            } catch (ExecutionException e) {
                this.zzb.zza(e.getCause());
                return;
            } catch (Throwable th2) {
                this.zzb.zza(th2);
                return;
            }
        }
        this.zzb.zza(zza);
    }

    public final String toString() {
        zzbh zza = zzbj.zza(this);
        zza.zza(this.zzb);
        return zza.toString();
    }
}
