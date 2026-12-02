package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.common.internal.LibraryVersion;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzjl {
    private static zzaj<String> zza;
    private final String zzb;
    private final String zzc;
    private final zzjk zzd;
    private final SharedPrefManager zze;
    private final Task<String> zzf;
    private final Task<String> zzg;
    private final String zzh;
    private final Map<zzgv, Long> zzi = new HashMap();
    private final Map<zzgv, Object> zzj = new HashMap();

    public zzjl(Context context, final SharedPrefManager sharedPrefManager, zzjk zzjkVar, final String str) {
        this.zzb = context.getPackageName();
        this.zzc = CommonUtils.getAppVersion(context);
        this.zze = sharedPrefManager;
        this.zzd = zzjkVar;
        this.zzh = str;
        this.zzf = MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.zzjj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LibraryVersion.getInstance().getVersion(str);
            }
        });
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        sharedPrefManager.getClass();
        this.zzg = mLTaskExecutor.scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_common.zzji
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return SharedPrefManager.this.getMlSdkInstanceId();
            }
        });
    }

    private static synchronized zzaj<String> zzg() {
        synchronized (zzjl.class) {
            zzaj<String> zzajVar = zza;
            if (zzajVar != null) {
                return zzajVar;
            }
            LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
            zzag zzagVar = new zzag();
            for (int i = 0; i < locales.size(); i++) {
                zzagVar.zzb((zzag) CommonUtils.languageTagFromLocale(locales.get(i)));
            }
            zzaj<String> zzc = zzagVar.zzc();
            zza = zzc;
            return zzc;
        }
    }

    private final zzir zzh(String str, String str2) {
        String mlSdkInstanceId;
        zzir zzirVar = new zzir();
        zzirVar.zzb(this.zzb);
        zzirVar.zzc(this.zzc);
        zzirVar.zzh(zzg());
        zzirVar.zzg(true);
        zzirVar.zzk(str);
        zzirVar.zzj(str2);
        if (this.zzg.isSuccessful()) {
            mlSdkInstanceId = this.zzg.getResult();
        } else {
            mlSdkInstanceId = this.zze.getMlSdkInstanceId();
        }
        zzirVar.zzi(mlSdkInstanceId);
        zzirVar.zzd(10);
        return zzirVar;
    }

    private final String zzi() {
        if (this.zzf.isSuccessful()) {
            return this.zzf.getResult();
        }
        return LibraryVersion.getInstance().getVersion(this.zzh);
    }

    public final /* synthetic */ void zza(zzjc zzjcVar, zzgv zzgvVar, String str) {
        zzjcVar.zza(zzgvVar);
        zzjcVar.zzc(zzh(zzjcVar.zzd(), str));
        this.zzd.zza(zzjcVar);
    }

    public final /* synthetic */ void zzb(zzjc zzjcVar, zzjn zzjnVar, RemoteModel remoteModel) {
        zzjcVar.zza(zzgv.MODEL_DOWNLOAD);
        zzjcVar.zzc(zzh(zzjnVar.zze(), zzi()));
        zzjcVar.zzb(zzjx.zza(remoteModel, this.zze, zzjnVar));
        this.zzd.zza(zzjcVar);
    }

    public final void zzc(final zzjc zzjcVar, final zzgv zzgvVar) {
        final String zzi = zzi();
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_common.zzjg
            @Override // java.lang.Runnable
            public final void run() {
                zzjl.this.zza(zzjcVar, zzgvVar, zzi);
            }
        });
    }

    public final void zzd(zzjc zzjcVar, RemoteModel remoteModel, boolean z, int i) {
        zzjm zzh = zzjn.zzh();
        zzh.zzf(false);
        zzh.zzd(remoteModel.getModelType());
        zzh.zza(zzhb.FAILED);
        zzh.zzb(zzgu.DOWNLOAD_FAILED);
        zzh.zzc(i);
        zzf(zzjcVar, remoteModel, zzh.zzh());
    }

    public final void zze(zzjc zzjcVar, RemoteModel remoteModel, zzgu zzguVar, boolean z, ModelType modelType, zzhb zzhbVar) {
        zzjm zzh = zzjn.zzh();
        zzh.zzf(z);
        zzh.zzd(modelType);
        zzh.zzb(zzguVar);
        zzh.zza(zzhbVar);
        zzf(zzjcVar, remoteModel, zzh.zzh());
    }

    public final void zzf(final zzjc zzjcVar, final RemoteModel remoteModel, final zzjn zzjnVar) {
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_common.zzjh
            @Override // java.lang.Runnable
            public final void run() {
                zzjl.this.zzb(zzjcVar, zzjnVar, remoteModel);
            }
        });
    }
}
