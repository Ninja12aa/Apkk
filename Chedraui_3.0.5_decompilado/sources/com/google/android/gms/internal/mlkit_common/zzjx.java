package com.google.android.gms.internal.mlkit_common;

import android.os.SystemClock;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzjx {
    private static final GmsLogger zza = new GmsLogger("RemoteModelUtils", "");

    public static zzhc zza(RemoteModel remoteModel, SharedPrefManager sharedPrefManager, zzjn zzjnVar) {
        zzhf zzhfVar;
        ModelType zzb = zzjnVar.zzb();
        String modelHash = remoteModel.getModelHash();
        zzhj zzhjVar = new zzhj();
        zzhe zzheVar = new zzhe();
        zzheVar.zzc(remoteModel.getModelNameForBackend());
        zzheVar.zzd(zzhg.CLOUD);
        zzheVar.zza(zzaa.zzb(modelHash));
        ModelType modelType = ModelType.UNKNOWN;
        int ordinal = zzb.ordinal();
        if (ordinal == 2) {
            zzhfVar = zzhf.BASE_TRANSLATE;
        } else if (ordinal == 4) {
            zzhfVar = zzhf.CUSTOM;
        } else if (ordinal == 5) {
            zzhfVar = zzhf.BASE_DIGITAL_INK;
        } else {
            zzhfVar = zzhf.TYPE_UNKNOWN;
        }
        zzheVar.zzb(zzhfVar);
        zzhjVar.zzb(zzheVar.zzg());
        zzhl zzc = zzhjVar.zzc();
        zzha zzhaVar = new zzha();
        zzhaVar.zzd(zzjnVar.zzc());
        zzhaVar.zzc(zzjnVar.zzd());
        zzhaVar.zzb(Long.valueOf(zzjnVar.zza()));
        zzhaVar.zzf(zzc);
        if (zzjnVar.zzg()) {
            long modelDownloadBeginTimeMs = sharedPrefManager.getModelDownloadBeginTimeMs(remoteModel);
            if (modelDownloadBeginTimeMs == 0) {
                zza.w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                long modelFirstUseTimeMs = sharedPrefManager.getModelFirstUseTimeMs(remoteModel);
                if (modelFirstUseTimeMs == 0) {
                    modelFirstUseTimeMs = SystemClock.elapsedRealtime();
                    sharedPrefManager.setModelFirstUseTimeMs(remoteModel, modelFirstUseTimeMs);
                }
                zzhaVar.zzg(Long.valueOf(modelFirstUseTimeMs - modelDownloadBeginTimeMs));
            }
        }
        if (zzjnVar.zzf()) {
            long modelDownloadBeginTimeMs2 = sharedPrefManager.getModelDownloadBeginTimeMs(remoteModel);
            if (modelDownloadBeginTimeMs2 == 0) {
                zza.w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                zzhaVar.zze(Long.valueOf(SystemClock.elapsedRealtime() - modelDownloadBeginTimeMs2));
            }
        }
        return zzhaVar.zzi();
    }
}
