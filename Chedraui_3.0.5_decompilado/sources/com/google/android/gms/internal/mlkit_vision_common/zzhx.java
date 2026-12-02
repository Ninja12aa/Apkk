package com.google.android.gms.internal.mlkit_vision_common;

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
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.mlkit:vision-common@@16.5.0 */
/* loaded from: classes.dex */
public final class zzhx {
    private static zzo<String> zza;
    private final String zzb;
    private final String zzc;
    private final zzhw zzd;
    private final SharedPrefManager zze;
    private final Task<String> zzf;
    private final Task<String> zzg;
    private final String zzh;
    private final Map<zzfs, Long> zzi = new HashMap();
    private final Map<zzfs, Object> zzj = new HashMap();

    public zzhx(Context context, final SharedPrefManager sharedPrefManager, zzhw zzhwVar, final String str) {
        this.zzb = context.getPackageName();
        this.zzc = CommonUtils.getAppVersion(context);
        this.zze = sharedPrefManager;
        this.zzd = zzhwVar;
        this.zzh = str;
        this.zzf = MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_common.zzhv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LibraryVersion.getInstance().getVersion(str);
            }
        });
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        sharedPrefManager.getClass();
        this.zzg = mLTaskExecutor.scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_common.zzhu
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SharedPrefManager.this.getMlSdkInstanceId();
            }
        });
    }

    private static synchronized zzo<String> zzc() {
        synchronized (zzhx.class) {
            zzo<String> zzoVar = zza;
            if (zzoVar != null) {
                return zzoVar;
            }
            LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
            zzl zzlVar = new zzl();
            for (int i = 0; i < locales.size(); i++) {
                zzlVar.zzb((zzl) CommonUtils.languageTagFromLocale(locales.get(i)));
            }
            zzo<String> zzc = zzlVar.zzc();
            zza = zzc;
            return zzc;
        }
    }

    public final /* synthetic */ void zza(zzhy zzhyVar, zzfs zzfsVar, String str) {
        String mlSdkInstanceId;
        zzhyVar.zzd(zzfsVar);
        String zza2 = zzhyVar.zza();
        zzhf zzhfVar = new zzhf();
        zzhfVar.zzb(this.zzb);
        zzhfVar.zzc(this.zzc);
        zzhfVar.zzh(zzc());
        zzhfVar.zzg(true);
        zzhfVar.zzk(zza2);
        zzhfVar.zzj(str);
        if (this.zzg.isSuccessful()) {
            mlSdkInstanceId = this.zzg.getResult();
        } else {
            mlSdkInstanceId = this.zze.getMlSdkInstanceId();
        }
        zzhfVar.zzi(mlSdkInstanceId);
        zzhfVar.zzd(10);
        zzhyVar.zze(zzhfVar);
        this.zzd.zza(zzhyVar);
    }

    public final void zzb(zzih zzihVar, final zzfs zzfsVar) {
        zzfg zzfgVar;
        zzfm zzfmVar;
        String version;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzi.get(zzfsVar) != null && elapsedRealtime - this.zzi.get(zzfsVar).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.zzi.put(zzfsVar, Long.valueOf(elapsedRealtime));
        int i = zzihVar.zza;
        int i2 = zzihVar.zzb;
        int i3 = zzihVar.zzc;
        int i4 = zzihVar.zzd;
        int i5 = zzihVar.zze;
        long j = zzihVar.zzf;
        int i6 = zzihVar.zzg;
        zzfl zzflVar = new zzfl();
        if (i == -1) {
            zzfgVar = zzfg.BITMAP;
        } else if (i == 35) {
            zzfgVar = zzfg.YUV_420_888;
        } else if (i == 842094169) {
            zzfgVar = zzfg.YV12;
        } else if (i == 16) {
            zzfgVar = zzfg.NV16;
        } else if (i == 17) {
            zzfgVar = zzfg.NV21;
        } else {
            zzfgVar = zzfg.UNKNOWN_FORMAT;
        }
        zzflVar.zzd(zzfgVar);
        if (i2 == 1) {
            zzfmVar = zzfm.BITMAP;
        } else if (i2 == 2) {
            zzfmVar = zzfm.BYTEARRAY;
        } else if (i2 == 3) {
            zzfmVar = zzfm.BYTEBUFFER;
        } else if (i2 != 4) {
            zzfmVar = zzfm.ANDROID_MEDIA_IMAGE;
        } else {
            zzfmVar = zzfm.FILEPATH;
        }
        zzflVar.zzf(zzfmVar);
        zzflVar.zzc(Integer.valueOf(i3));
        zzflVar.zze(Integer.valueOf(i4));
        zzflVar.zzg(Integer.valueOf(i5));
        zzflVar.zzb(Long.valueOf(j));
        zzflVar.zzh(Integer.valueOf(i6));
        zzfn zzj = zzflVar.zzj();
        zzfu zzfuVar = new zzfu();
        zzfuVar.zzd(zzj);
        final zzhy zzc = zzhy.zzc(zzfuVar);
        if (this.zzf.isSuccessful()) {
            version = this.zzf.getResult();
        } else {
            version = LibraryVersion.getInstance().getVersion(this.zzh);
        }
        final String str = version;
        final byte[] bArr = null;
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable(zzc, zzfsVar, str, bArr) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzht
            public final /* synthetic */ zzfs zzb;
            public final /* synthetic */ String zzc;
            public final /* synthetic */ zzhy zzd;

            @Override // java.lang.Runnable
            public final void run() {
                zzhx.this.zza(this.zzd, this.zzb, this.zzc);
            }
        });
    }
}
