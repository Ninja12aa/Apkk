package com.google.android.gms.internal.mlkit_vision_face;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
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

/* compiled from: com.google.android.gms:play-services-mlkit-face-detection@@16.2.0 */
/* loaded from: classes.dex */
public final class zzla {
    private static zzbm<String> zza;
    private final String zzb;
    private final String zzc;
    private final zzkz zzd;
    private final SharedPrefManager zze;
    private final Task<String> zzf;
    private final Task<String> zzg;
    private final String zzh;
    private final Map<zzit, Long> zzi = new HashMap();
    private final Map<zzit, zzbo<Object, Long>> zzj = new HashMap();

    public zzla(Context context, final SharedPrefManager sharedPrefManager, zzkz zzkzVar, final String str) {
        this.zzb = context.getPackageName();
        this.zzc = CommonUtils.getAppVersion(context);
        this.zze = sharedPrefManager;
        this.zzd = zzkzVar;
        this.zzh = str;
        this.zzf = MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_face.zzkx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LibraryVersion.getInstance().getVersion(str);
            }
        });
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        sharedPrefManager.getClass();
        this.zzg = mLTaskExecutor.scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_face.zzkw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SharedPrefManager.this.getMlSdkInstanceId();
            }
        });
    }

    static long zza(List<Long> list, double d) {
        return list.get(Math.max(((int) Math.ceil((d / 100.0d) * list.size())) - 1, 0)).longValue();
    }

    private static synchronized zzbm<String> zzg() {
        synchronized (zzla.class) {
            zzbm<String> zzbmVar = zza;
            if (zzbmVar != null) {
                return zzbmVar;
            }
            LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
            zzbj zzbjVar = new zzbj();
            for (int i = 0; i < locales.size(); i++) {
                zzbjVar.zzb((zzbj) CommonUtils.languageTagFromLocale(locales.get(i)));
            }
            zzbm<String> zzc = zzbjVar.zzc();
            zza = zzc;
            return zzc;
        }
    }

    private final String zzh() {
        if (this.zzf.isSuccessful()) {
            return this.zzf.getResult();
        }
        return LibraryVersion.getInstance().getVersion(this.zzh);
    }

    private final boolean zzi(zzit zzitVar, long j, long j2) {
        return this.zzi.get(zzitVar) == null || j - this.zzi.get(zzitVar).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    public final void zzb(zzky zzkyVar, zzit zzitVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zzi(zzitVar, elapsedRealtime, 30L)) {
            this.zzi.put(zzitVar, Long.valueOf(elapsedRealtime));
            zze(zzkyVar.zza(), zzitVar, zzh());
        }
    }

    public final /* synthetic */ void zzc(zzld zzldVar, zzit zzitVar, String str) {
        String mlSdkInstanceId;
        zzldVar.zzf(zzitVar);
        String zzb = zzldVar.zzb();
        zzkk zzkkVar = new zzkk();
        zzkkVar.zzb(this.zzb);
        zzkkVar.zzc(this.zzc);
        zzkkVar.zzh(zzg());
        zzkkVar.zzg(true);
        zzkkVar.zzk(zzb);
        zzkkVar.zzj(str);
        if (this.zzg.isSuccessful()) {
            mlSdkInstanceId = this.zzg.getResult();
        } else {
            mlSdkInstanceId = this.zze.getMlSdkInstanceId();
        }
        zzkkVar.zzi(mlSdkInstanceId);
        zzkkVar.zzd(10);
        zzldVar.zzg(zzkkVar);
        this.zzd.zza(zzldVar);
    }

    public final void zzd(zzld zzldVar, zzit zzitVar) {
        zze(zzldVar, zzitVar, zzh());
    }

    public final void zze(final zzld zzldVar, final zzit zzitVar, final String str) {
        final byte[] bArr = null;
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable(zzldVar, zzitVar, str, bArr) { // from class: com.google.android.gms.internal.mlkit_vision_face.zzkv
            public final /* synthetic */ zzit zzb;
            public final /* synthetic */ String zzc;
            public final /* synthetic */ zzld zzd;

            @Override // java.lang.Runnable
            public final void run() {
                zzla.this.zzc(this.zzd, this.zzb, this.zzc);
            }
        });
    }

    public final <K> void zzf(K k, long j, zzit zzitVar, com.google.mlkit.vision.face.internal.zzf zzfVar) {
        if (!this.zzj.containsKey(zzitVar)) {
            this.zzj.put(zzitVar, zzas.zzr());
        }
        zzbo<Object, Long> zzboVar = this.zzj.get(zzitVar);
        zzboVar.zzo(k, Long.valueOf(j));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zzi(zzitVar, elapsedRealtime, 30L)) {
            this.zzi.put(zzitVar, Long.valueOf(elapsedRealtime));
            for (Object obj : zzboVar.zzq()) {
                List<Long> zzc = zzboVar.zzc(obj);
                Collections.sort(zzc);
                zzhv zzhvVar = new zzhv();
                Iterator<Long> it = zzc.iterator();
                long j2 = 0;
                while (it.hasNext()) {
                    j2 += it.next().longValue();
                }
                zzhvVar.zza(Long.valueOf(j2 / zzc.size()));
                zzhvVar.zzc(Long.valueOf(zza(zzc, 100.0d)));
                zzhvVar.zzf(Long.valueOf(zza(zzc, 75.0d)));
                zzhvVar.zzd(Long.valueOf(zza(zzc, 50.0d)));
                zzhvVar.zzb(Long.valueOf(zza(zzc, 25.0d)));
                zzhvVar.zze(Long.valueOf(zza(zzc, 0.0d)));
                zze(zzfVar.zza.zzf((zzdc) obj, zzboVar.zzc(obj).size(), zzhvVar.zzg()), zzitVar, zzh());
            }
            this.zzj.remove(zzitVar);
        }
    }
}
