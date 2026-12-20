package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class zzfm extends zzgj {
    private static final AtomicLong zzj = new AtomicLong(Long.MIN_VALUE);
    private zzfl zza;
    private zzfl zzb;
    private final PriorityBlockingQueue<zzfk<?>> zzc;
    private final BlockingQueue<zzfk<?>> zzd;
    private final Thread.UncaughtExceptionHandler zze;
    private final Thread.UncaughtExceptionHandler zzf;
    private final Object zzg;
    private final Semaphore zzh;
    private volatile boolean zzi;

    zzfm(zzfp zzfpVar) {
        super(zzfpVar);
        this.zzg = new Object();
        this.zzh = new Semaphore(2);
        this.zzc = new PriorityBlockingQueue<>();
        this.zzd = new LinkedBlockingQueue();
        this.zze = new zzfj(this, "Thread death: Uncaught exception on worker thread");
        this.zzf = new zzfj(this, "Thread death: Uncaught exception on network thread");
    }

    static /* synthetic */ boolean zzm(zzfm zzfmVar) {
        boolean z10 = zzfmVar.zzi;
        return false;
    }

    static /* synthetic */ zzfl zzp(zzfm zzfmVar, zzfl zzflVar) {
        zzfmVar.zza = null;
        return null;
    }

    static /* synthetic */ zzfl zzr(zzfm zzfmVar, zzfl zzflVar) {
        zzfmVar.zzb = null;
        return null;
    }

    private final void zzt(zzfk<?> zzfkVar) {
        synchronized (this.zzg) {
            try {
                this.zzc.add(zzfkVar);
                zzfl zzflVar = this.zza;
                if (zzflVar == null) {
                    zzfl zzflVar2 = new zzfl(this, "Measurement Worker", this.zzc);
                    this.zza = zzflVar2;
                    zzflVar2.setUncaughtExceptionHandler(this.zze);
                    this.zza.start();
                } else {
                    zzflVar.zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzgj
    protected final boolean zza() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzgi
    public final void zzaw() {
        if (Thread.currentThread() != this.zzb) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final boolean zzd() {
        return Thread.currentThread() == this.zza;
    }

    public final <V> Future<V> zze(Callable<V> callable) {
        zzv();
        Preconditions.checkNotNull(callable);
        zzfk<?> zzfkVar = new zzfk<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.zza) {
            if (!this.zzc.isEmpty()) {
                this.zzs.zzau().zze().zza("Callable skipped the worker queue.");
            }
            zzfkVar.run();
        } else {
            zzt(zzfkVar);
        }
        return zzfkVar;
    }

    public final <V> Future<V> zzf(Callable<V> callable) {
        zzv();
        Preconditions.checkNotNull(callable);
        zzfk<?> zzfkVar = new zzfk<>(this, (Callable<?>) callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.zza) {
            zzfkVar.run();
        } else {
            zzt(zzfkVar);
        }
        return zzfkVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzgi
    public final void zzg() {
        if (Thread.currentThread() != this.zza) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final void zzh(Runnable runnable) {
        zzv();
        Preconditions.checkNotNull(runnable);
        zzt(new zzfk<>(this, runnable, false, "Task exception on worker thread"));
    }

    final <T> T zzi(AtomicReference<T> atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.zzs.zzav().zzh(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                this.zzs.zzau().zze().zza(str.length() != 0 ? "Interrupted waiting for ".concat(str) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t10 = atomicReference.get();
        if (t10 == null) {
            this.zzs.zzau().zze().zza(str.length() != 0 ? "Timed out waiting for ".concat(str) : new String("Timed out waiting for "));
        }
        return t10;
    }

    public final void zzj(Runnable runnable) {
        zzv();
        Preconditions.checkNotNull(runnable);
        zzt(new zzfk<>(this, runnable, true, "Task exception on worker thread"));
    }

    public final void zzk(Runnable runnable) {
        zzv();
        Preconditions.checkNotNull(runnable);
        zzfk<?> zzfkVar = new zzfk<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.zzg) {
            try {
                this.zzd.add(zzfkVar);
                zzfl zzflVar = this.zzb;
                if (zzflVar == null) {
                    zzfl zzflVar2 = new zzfl(this, "Measurement Network", this.zzd);
                    this.zzb = zzflVar2;
                    zzflVar2.setUncaughtExceptionHandler(this.zzf);
                    this.zzb.start();
                } else {
                    zzflVar.zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
