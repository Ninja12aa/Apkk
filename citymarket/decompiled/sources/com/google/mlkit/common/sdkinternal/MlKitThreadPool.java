package com.google.mlkit.common.sdkinternal;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzau;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* loaded from: classes2.dex */
public class MlKitThreadPool extends zzau {
    private static final ThreadLocal<Deque<Runnable>> zza = new ThreadLocal<>();
    private final ThreadPoolExecutor zzb;

    public MlKitThreadPool() {
        final ThreadFactory defaultThreadFactory = Executors.defaultThreadFactory();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(availableProcessors, availableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(defaultThreadFactory) { // from class: com.google.mlkit.common.sdkinternal.zzi
            private final ThreadFactory zza;

            {
                this.zza = defaultThreadFactory;
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return this.zza.newThread(new Runnable(runnable) { // from class: com.google.mlkit.common.sdkinternal.zzk
                    private final Runnable zza;

                    {
                        this.zza = runnable;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        MlKitThreadPool.zzd(this.zza);
                    }
                });
            }
        });
        this.zzb = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    static final /* synthetic */ void zzd(Runnable runnable) {
        zza.set(new ArrayDeque());
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zze(Deque<Runnable> deque, Runnable runnable) {
        Preconditions.checkNotNull(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzau, java.util.concurrent.Executor
    public final void execute(@RecentlyNonNull final Runnable runnable) {
        Deque<Runnable> deque = zza.get();
        if (deque == null || deque.size() > 1) {
            this.zzb.execute(new Runnable(runnable) { // from class: com.google.mlkit.common.sdkinternal.zzj
                private final Runnable zza;

                {
                    this.zza = runnable;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    MlKitThreadPool.zze(MlKitThreadPool.zza.get(), this.zza);
                }
            });
        } else {
            zze(deque, runnable);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzau, com.google.android.gms.internal.mlkit_common.zzac
    @RecentlyNonNull
    protected final /* bridge */ /* synthetic */ Object zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzau
    @RecentlyNonNull
    protected final ExecutorService zzb() {
        return this.zzb;
    }
}
