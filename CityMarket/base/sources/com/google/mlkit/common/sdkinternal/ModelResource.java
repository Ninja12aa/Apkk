package com.google.mlkit.common.sdkinternal;

import W5.AbstractC1236a;
import W5.C1237b;
import W5.C1246k;
import W5.K;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.B8;
import com.google.android.gms.internal.mlkit_common.Y7;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ModelResource {

    @NonNull
    protected final TaskQueue taskQueue;
    private final AtomicInteger zza;
    private final AtomicBoolean zzb;

    public ModelResource() {
        this.zza = new AtomicInteger(0);
        this.zzb = new AtomicBoolean(false);
        this.taskQueue = new TaskQueue();
    }

    public ModelResource(@NonNull TaskQueue taskQueue) {
        this.zza = new AtomicInteger(0);
        this.zzb = new AtomicBoolean(false);
        this.taskQueue = taskQueue;
    }

    @NonNull
    public <T> Task<T> callAfterLoad(@NonNull final Executor executor, @NonNull final Callable<T> callable, @NonNull final AbstractC1236a abstractC1236a) {
        C3247p.k(this.zza.get() > 0);
        if (abstractC1236a.a()) {
            K k10 = new K();
            k10.q();
            return k10;
        }
        final C1237b c1237b = new C1237b();
        final C1246k c1246k = new C1246k(c1237b.f8919a);
        this.taskQueue.submit(new Executor() { // from class: com.google.mlkit.common.sdkinternal.zzm
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e10) {
                    if (abstractC1236a.a()) {
                        c1237b.a();
                    } else {
                        c1246k.a(e10);
                    }
                    throw e10;
                }
            }
        }, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzn
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(abstractC1236a, c1237b, callable, c1246k);
            }
        });
        return c1246k.f8920a;
    }

    public boolean isLoaded() {
        return this.zzb.get();
    }

    public abstract void load();

    public void pin() {
        this.zza.incrementAndGet();
    }

    public abstract void release();

    public void unpin(@NonNull Executor executor) {
        unpinWithTask(executor);
    }

    @NonNull
    public Task<Void> unpinWithTask(@NonNull Executor executor) {
        C3247p.k(this.zza.get() > 0);
        final C1246k c1246k = new C1246k();
        this.taskQueue.submit(executor, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzl
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(c1246k);
            }
        });
        return c1246k.f8920a;
    }

    public final /* synthetic */ void zza(AbstractC1236a abstractC1236a, C1237b c1237b, Callable callable, C1246k c1246k) {
        try {
            if (abstractC1236a.a()) {
                c1237b.a();
                return;
            }
            try {
                if (!this.zzb.get()) {
                    load();
                    this.zzb.set(true);
                }
                if (abstractC1236a.a()) {
                    c1237b.a();
                    return;
                }
                Object objCall = callable.call();
                if (abstractC1236a.a()) {
                    c1237b.a();
                } else {
                    c1246k.b(objCall);
                }
            } catch (RuntimeException e10) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e10);
            }
        } catch (Exception e11) {
            if (abstractC1236a.a()) {
                c1237b.a();
            } else {
                c1246k.a(e11);
            }
        }
    }

    public final void zzb(C1246k c1246k) {
        int iDecrementAndGet = this.zza.decrementAndGet();
        C3247p.k(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            release();
            this.zzb.set(false);
        }
        Y7.f18751a.clear();
        B8.f18577a.clear();
        c1246k.b(null);
    }
}
