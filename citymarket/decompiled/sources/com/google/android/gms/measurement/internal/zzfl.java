package com.google.android.gms.measurement.internal;

import android.os.Process;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

/* loaded from: classes2.dex */
final class zzfl extends Thread {
    final /* synthetic */ zzfm zza;
    private final Object zzb;
    private final BlockingQueue<zzfk<?>> zzc;
    private boolean zzd = false;

    public zzfl(zzfm zzfmVar, String str, BlockingQueue<zzfk<?>> blockingQueue) {
        this.zza = zzfmVar;
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(blockingQueue);
        this.zzb = new Object();
        this.zzc = blockingQueue;
        setName(str);
    }

    private final void zzb() {
        Object obj;
        Semaphore semaphore;
        Object obj2;
        zzfl zzflVar;
        zzfl zzflVar2;
        obj = this.zza.zzg;
        synchronized (obj) {
            try {
                if (!this.zzd) {
                    semaphore = this.zza.zzh;
                    semaphore.release();
                    obj2 = this.zza.zzg;
                    obj2.notifyAll();
                    zzflVar = this.zza.zza;
                    if (this == zzflVar) {
                        zzfm.zzp(this.zza, null);
                    } else {
                        zzflVar2 = this.zza.zzb;
                        if (this == zzflVar2) {
                            zzfm.zzr(this.zza, null);
                        } else {
                            this.zza.zzs.zzau().zzb().zza("Current scheduler thread is neither worker nor network");
                        }
                    }
                    this.zzd = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzc(InterruptedException interruptedException) {
        this.zza.zzs.zzau().zze().zzb(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Semaphore semaphore;
        Object obj;
        boolean z10 = false;
        while (!z10) {
            try {
                semaphore = this.zza.zzh;
                semaphore.acquire();
                z10 = true;
            } catch (InterruptedException e10) {
                zzc(e10);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                zzfk<?> poll = this.zzc.poll();
                if (poll != null) {
                    Process.setThreadPriority(true != poll.zza ? 10 : threadPriority);
                    poll.run();
                } else {
                    synchronized (this.zzb) {
                        if (this.zzc.peek() == null) {
                            zzfm.zzm(this.zza);
                            try {
                                this.zzb.wait(30000L);
                            } catch (InterruptedException e11) {
                                zzc(e11);
                            }
                        }
                    }
                    obj = this.zza.zzg;
                    synchronized (obj) {
                        try {
                            if (this.zzc.peek() == null) {
                                break;
                            }
                        } finally {
                        }
                    }
                }
            }
            if (this.zza.zzs.zzc().zzn(null, zzea.zzao)) {
                zzb();
            }
            zzb();
        } catch (Throwable th) {
            zzb();
            throw th;
        }
    }

    public final void zza() {
        synchronized (this.zzb) {
            this.zzb.notifyAll();
        }
    }
}
