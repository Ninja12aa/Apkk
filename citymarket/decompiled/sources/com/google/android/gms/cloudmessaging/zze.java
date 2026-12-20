package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class zze {
    private static zze zza;
    private final Context zzb;
    private final ScheduledExecutorService zzc;
    private zzf zzd = new zzf(this);
    private int zze = 1;

    private zze(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.zzc = scheduledExecutorService;
        this.zzb = context.getApplicationContext();
    }

    private final synchronized int zza() {
        int i10;
        i10 = this.zze;
        this.zze = i10 + 1;
        return i10;
    }

    public final Task<Bundle> zzb(int i10, Bundle bundle) {
        return zza(new zzs(zza(), 1, bundle));
    }

    public static synchronized zze zza(Context context) {
        zze zzeVar;
        synchronized (zze.class) {
            try {
                if (zza == null) {
                    zza = new zze(context, com.google.android.gms.internal.cloudmessaging.zza.zza().zza(1, new NamedThreadFactory("MessengerIpcClient"), com.google.android.gms.internal.cloudmessaging.zzf.zzb));
                }
                zzeVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzeVar;
    }

    public final Task<Void> zza(int i10, Bundle bundle) {
        return zza(new zzn(zza(), 2, bundle));
    }

    private final synchronized <T> Task<T> zza(zzq<T> zzqVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String valueOf = String.valueOf(zzqVar);
                StringBuilder sb2 = new StringBuilder(valueOf.length() + 9);
                sb2.append("Queueing ");
                sb2.append(valueOf);
                Log.d("MessengerIpcClient", sb2.toString());
            }
            if (!this.zzd.zza((zzq<?>) zzqVar)) {
                zzf zzfVar = new zzf(this);
                this.zzd = zzfVar;
                zzfVar.zza((zzq<?>) zzqVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzqVar.zzb.getTask();
    }
}
