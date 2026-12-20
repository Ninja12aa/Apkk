package com.google.android.gms.internal.mlkit_vision_barcode;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.core.os.f;
import androidx.core.os.i;
import com.google.android.gms.common.internal.LibraryVersion;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class zzld {
    private static zzcb<String> zza;
    private final String zzb;
    private final String zzc;
    private final zzlc zzd;
    private final SharedPrefManager zze;
    private final Task<String> zzf;
    private final Task<String> zzg;
    private final String zzh;
    private final Map<zziy, Long> zzi = new HashMap();
    private final Map<zziy, zzcf<Object, Long>> zzj = new HashMap();

    public zzld(Context context, SharedPrefManager sharedPrefManager, zzlc zzlcVar, final String str) {
        this.zzb = context.getPackageName();
        this.zzc = CommonUtils.getAppVersion(context);
        this.zze = sharedPrefManager;
        this.zzd = zzlcVar;
        this.zzh = str;
        this.zzf = MLTaskExecutor.getInstance().scheduleCallable(new Callable(str) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzkx
            private final String zza;

            {
                this.zza = str;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LibraryVersion.getInstance().getVersion(this.zza);
            }
        });
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        sharedPrefManager.getClass();
        this.zzg = mLTaskExecutor.scheduleCallable(zzky.zza(sharedPrefManager));
    }

    static long zzc(List<Long> list, double d10) {
        return list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * list.size())) - 1, 0)).longValue();
    }

    private final boolean zzf(zziy zziyVar, long j10, long j11) {
        return this.zzi.get(zziyVar) == null || j10 - this.zzi.get(zziyVar).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    private static synchronized zzcb<String> zzg() {
        synchronized (zzld.class) {
            try {
                zzcb<String> zzcbVar = zza;
                if (zzcbVar != null) {
                    return zzcbVar;
                }
                i a10 = f.a(Resources.getSystem().getConfiguration());
                zzby zzbyVar = new zzby();
                for (int i10 = 0; i10 < a10.h(); i10++) {
                    zzbyVar.zzd((zzby) CommonUtils.languageTagFromLocale(a10.d(i10)));
                }
                zzcb<String> zzf = zzbyVar.zzf();
                zza = zzf;
                return zzf;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zza(zzlb zzlbVar, zziy zziyVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zzf(zziyVar, elapsedRealtime, 30L)) {
            this.zzi.put(zziyVar, Long.valueOf(elapsedRealtime));
            zzd(zzlbVar.zza(), zziyVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K> void zzb(K k10, long j10, zziy zziyVar, zzla<K> zzlaVar) {
        if (!this.zzj.containsKey(zziyVar)) {
            this.zzj.put(zziyVar, zzbh.zzr());
        }
        zzcf<Object, Long> zzcfVar = this.zzj.get(zziyVar);
        zzcfVar.zzd(k10, Long.valueOf(j10));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zzf(zziyVar, elapsedRealtime, 30L)) {
            this.zzi.put(zziyVar, Long.valueOf(elapsedRealtime));
            for (Object obj : zzcfVar.zzp()) {
                List<Long> zzb = zzcfVar.zzb(obj);
                Collections.sort(zzb);
                zzij zzijVar = new zzij();
                Iterator<Long> it = zzb.iterator();
                long j11 = 0;
                while (it.hasNext()) {
                    j11 += it.next().longValue();
                }
                zzijVar.zzc(Long.valueOf(j11 / zzb.size()));
                zzijVar.zza(Long.valueOf(zzc(zzb, 100.0d)));
                zzijVar.zzf(Long.valueOf(zzc(zzb, 75.0d)));
                zzijVar.zze(Long.valueOf(zzc(zzb, 50.0d)));
                zzijVar.zzd(Long.valueOf(zzc(zzb, 25.0d)));
                zzijVar.zzb(Long.valueOf(zzc(zzb, 0.0d)));
                zzd(zzlaVar.zza(obj, zzcfVar.zzb(obj).size(), zzijVar.zzg()), zziyVar);
            }
            this.zzj.remove(zziyVar);
        }
    }

    public final void zzd(final zzle zzleVar, final zziy zziyVar) {
        final byte[] bArr = null;
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable(this, zzleVar, zziyVar, bArr) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzkz
            private final zzld zza;
            private final zziy zzb;
            private final zzle zzc;

            {
                this.zza = this;
                this.zzc = zzleVar;
                this.zzb = zziyVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zze(this.zzc, this.zzb);
            }
        });
    }

    final /* synthetic */ void zze(zzle zzleVar, zziy zziyVar) {
        zzleVar.zze(zziyVar);
        String zzb = zzleVar.zzb();
        zzkj zzkjVar = new zzkj();
        zzkjVar.zza(this.zzb);
        zzkjVar.zzb(this.zzc);
        zzkjVar.zze(zzg());
        zzkjVar.zzh(Boolean.TRUE);
        zzkjVar.zzd(zzb);
        zzkjVar.zzc(this.zzf.isSuccessful() ? this.zzf.getResult() : LibraryVersion.getInstance().getVersion(this.zzh));
        zzkjVar.zzf(this.zzg.isSuccessful() ? this.zzg.getResult() : this.zze.getMlSdkInstanceId());
        zzkjVar.zzj(10);
        zzleVar.zzd(zzkjVar);
        this.zzd.zza(zzleVar);
    }
}
