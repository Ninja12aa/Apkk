package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.C2200w5;
import com.google.android.gms.internal.mlkit_common.C2218y5;
import com.google.android.gms.internal.mlkit_common.D5;
import com.google.android.gms.internal.mlkit_common.k8;
import com.google.android.gms.internal.mlkit_common.o8;
import com.google.android.gms.internal.mlkit_common.r8;
import com.google.android.gms.internal.mlkit_common.z8;
import com.google.android.gms.internal.mlkit_common.zzmm;
import com.google.android.gms.internal.mlkit_common.zzmv;
import com.google.android.gms.tasks.Task;
import java.io.Closeable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import p275r5.C3244m;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public class CloseGuard implements Closeable {
    public static final int API_TRANSLATE = 1;
    private final AtomicBoolean zza = new AtomicBoolean();
    private final String zzb;
    private final Cleaner.Cleanable zzc;

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static class Factory {
        private final Cleaner zza;

        public Factory(@NonNull Cleaner cleaner) {
            this.zza = cleaner;
        }

        @NonNull
        public CloseGuard create(@NonNull Object obj, int i10, @NonNull Runnable runnable) {
            return new CloseGuard(obj, i10, this.zza, runnable, z8.l());
        }
    }

    public CloseGuard(Object obj, final int i10, Cleaner cleaner, final Runnable runnable, final o8 o8Var) {
        this.zzb = obj.toString();
        this.zzc = cleaner.register(obj, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zze
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(i10, o8Var, runnable);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.zza.set(true);
        this.zzc.clean();
    }

    public final void zza(int i10, o8 o8Var, Runnable runnable) {
        if (!this.zza.get()) {
            String str = this.zzb;
            Locale locale = Locale.ENGLISH;
            Log.e("MlKitCloseGuard", str + " has not been closed");
            D5 d10 = new D5();
            C2200w5 c2200w5 = new C2200w5();
            c2200w5.f19100a = zzmm.zzb(i10);
            d10.f18602f = new C2218y5(c2200w5, null);
            r8 r8VarA = r8.a(d10);
            zzmv zzmvVar = zzmv.HANDLE_LEAKED;
            Task task = o8Var.f18887e;
            MLTaskExecutor.workerThreadExecutor().execute(new k8(o8Var, r8VarA, zzmvVar, task.isSuccessful() ? (String) task.getResult() : C3244m.f35614c.a(o8Var.f18889g)));
        }
        runnable.run();
    }
}
