package com.google.android.gms.internal.tflite;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-tflite-impl@@16.3.0 */
/* loaded from: classes2.dex */
public final class zzs {
    private static final Object zza = new Object();

    @Nullable
    private static volatile zzr zzb = null;
    private static volatile boolean zzc = false;
    private static final AtomicInteger zzd;

    static {
        new AtomicReference();
        zzd = new AtomicInteger();
    }

    public static void zza(final Context context) {
        if (zzb != null || context == null) {
            return;
        }
        Object obj = zza;
        synchronized (obj) {
            if (zzb == null) {
                synchronized (obj) {
                    zzr zzrVar = zzb;
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    if (zzrVar == null || zzrVar.zza() != context) {
                        if (zzrVar != null) {
                            zzp.zza();
                            zzt.zza();
                        }
                        zzb = new zzo(context, zzx.zza(new zzu(context) { // from class: com.google.android.gms.internal.tflite.zzq
                        }));
                        zzd.incrementAndGet();
                    }
                }
            }
        }
    }
}
