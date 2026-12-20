package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzjb;
import com.google.android.gms.internal.mlkit_common.zzje;
import com.google.android.gms.internal.mlkit_common.zzjo;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.Constants;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
/* loaded from: classes2.dex */
public class CustomModelLoader {
    private static final GmsLogger zza = new GmsLogger("CustomModelLoader", "");
    private static final Map<String, CustomModelLoader> zzb = new HashMap();
    private final MlKitContext zzc;
    private final LocalModel zzd;
    private final CustomRemoteModel zze;
    private final RemoteModelDownloadManager zzf;
    private final RemoteModelFileManager zzg;
    private final zzjb zzh;
    private boolean zzi;

    @KeepForSdk
    public interface CustomModelLoaderHelper {
        @KeepForSdk
        void logLoad();

        @KeepForSdk
        boolean tryLoad(@RecentlyNonNull LocalModel localModel);
    }

    private CustomModelLoader(MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        if (customRemoteModel != null) {
            RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(mlKitContext, customRemoteModel, null, new ModelFileHelper(mlKitContext), new com.google.mlkit.common.internal.model.zza(mlKitContext, customRemoteModel.getUniqueModelNameForPersist()));
            this.zzg = remoteModelFileManager;
            this.zzf = RemoteModelDownloadManager.getInstance(mlKitContext, customRemoteModel, new ModelFileHelper(mlKitContext), remoteModelFileManager, (ModelInfoRetrieverInterop) mlKitContext.get(ModelInfoRetrieverInterop.class));
            this.zzi = true;
        } else {
            this.zzg = null;
            this.zzf = null;
        }
        this.zzc = mlKitContext;
        this.zzd = localModel;
        this.zze = customRemoteModel;
        this.zzh = zzjo.zza("common");
    }

    @RecentlyNonNull
    @KeepForSdk
    public static synchronized CustomModelLoader getInstance(@RecentlyNonNull MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        CustomModelLoader customModelLoader;
        synchronized (CustomModelLoader.class) {
            try {
                String localModel2 = customRemoteModel == null ? ((LocalModel) Preconditions.checkNotNull(localModel)).toString() : customRemoteModel.getUniqueModelNameForPersist();
                Map<String, CustomModelLoader> map = zzb;
                if (!map.containsKey(localModel2)) {
                    map.put(localModel2, new CustomModelLoader(mlKitContext, localModel, customRemoteModel));
                }
                customModelLoader = map.get(localModel2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return customModelLoader;
    }

    private final void zza() {
        ((RemoteModelDownloadManager) Preconditions.checkNotNull(this.zzf)).removeOrCancelDownload();
    }

    private final File zzb() {
        String zzd = ((RemoteModelFileManager) Preconditions.checkNotNull(this.zzg)).zzd();
        if (zzd == null) {
            zza.d("CustomModelLoader", "No existing model file");
            return null;
        }
        File file = new File(zzd);
        File[] listFiles = file.listFiles();
        return ((File[]) Preconditions.checkNotNull(listFiles)).length == 1 ? listFiles[0] : file;
    }

    private static final LocalModel zzc(File file) {
        LocalModel.Builder builder;
        if (file.isDirectory()) {
            builder = new LocalModel.Builder();
            builder.setAbsoluteManifestFilePath(new File(file.getAbsolutePath(), Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME).toString());
        } else {
            builder = new LocalModel.Builder();
            builder.setAbsoluteFilePath(file.getAbsolutePath());
        }
        return builder.build();
    }

    @RecentlyNullable
    @KeepForSdk
    public synchronized LocalModel createLocalModelByLatestExistingModel() {
        zza.d("CustomModelLoader", "Try to get the latest existing model file.");
        File zzb2 = zzb();
        if (zzb2 == null) {
            return null;
        }
        return zzc(zzb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b6 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b8 A[Catch: all -> 0x0031, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:3:0x0001, B:7:0x0023, B:9:0x002b, B:15:0x00b8, B:19:0x0034, B:21:0x005c, B:24:0x0065, B:26:0x0075, B:27:0x007f, B:28:0x007a, B:29:0x008a, B:31:0x0092, B:32:0x00ab), top: B:2:0x0001 }] */
    @RecentlyNullable
    @KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized LocalModel createLocalModelByNewlyDownloadedModel() {
        File file;
        try {
            GmsLogger gmsLogger = zza;
            gmsLogger.d("CustomModelLoader", "Try to get newly downloaded model file.");
            Long downloadingId = ((RemoteModelDownloadManager) Preconditions.checkNotNull(this.zzf)).getDownloadingId();
            String downloadingModelHash = this.zzf.getDownloadingModelHash();
            if (downloadingId != null && downloadingModelHash != null) {
                Integer downloadingModelStatusCode = this.zzf.getDownloadingModelStatusCode();
                if (downloadingModelStatusCode != null) {
                    String valueOf = String.valueOf(downloadingModelStatusCode);
                    StringBuilder sb2 = new StringBuilder(valueOf.length() + 22);
                    sb2.append("Download Status code: ");
                    sb2.append(valueOf);
                    gmsLogger.d("CustomModelLoader", sb2.toString());
                    if (downloadingModelStatusCode.intValue() == 8) {
                        file = this.zzf.zzb(downloadingModelHash);
                        if (file != null) {
                            String valueOf2 = String.valueOf(file.getParent());
                            gmsLogger.d("CustomModelLoader", valueOf2.length() != 0 ? "Moved the downloaded model to private folder successfully: ".concat(valueOf2) : new String("Moved the downloaded model to private folder successfully: "));
                            this.zzf.updateLatestModelHashAndType(downloadingModelHash);
                            if (file != null) {
                                return null;
                            }
                            return zzc(file);
                        }
                    } else if (downloadingModelStatusCode.intValue() == 16) {
                        this.zzh.zzc(zzje.zzg(), (RemoteModel) Preconditions.checkNotNull(this.zze), false, this.zzf.getFailureReason(downloadingId));
                    }
                    file = null;
                    if (file != null) {
                    }
                }
                zza();
                file = null;
                if (file != null) {
                }
            }
            gmsLogger.d("CustomModelLoader", "No new model is downloading.");
            zza();
            file = null;
            if (file != null) {
            }
        } finally {
        }
    }

    @KeepForSdk
    public void deleteLatestExistingModel() {
        File zzb2 = zzb();
        if (zzb2 != null) {
            ((RemoteModelFileManager) Preconditions.checkNotNull(this.zzg)).zzb(zzb2);
            SharedPrefManager.getInstance(this.zzc).clearLatestModelHash((RemoteModel) Preconditions.checkNotNull(this.zze));
        }
    }

    @KeepForSdk
    public void deleteOldModels(@RecentlyNonNull LocalModel localModel) {
        File parentFile = new File((String) Preconditions.checkNotNull(localModel.getAbsoluteFilePath())).getParentFile();
        if (!((RemoteModelFileManager) Preconditions.checkNotNull(this.zzg)).zza((File) Preconditions.checkNotNull(parentFile))) {
            zza.e("CustomModelLoader", "Failed to delete old models");
        } else {
            zza.d("CustomModelLoader", "All old models are deleted.");
            this.zzg.zzc(parentFile);
        }
    }

    @KeepForSdk
    public synchronized void load(@RecentlyNonNull CustomModelLoaderHelper customModelLoaderHelper) {
        try {
            LocalModel localModel = this.zzd;
            if (localModel == null) {
                localModel = createLocalModelByNewlyDownloadedModel();
            }
            if (localModel == null) {
                localModel = createLocalModelByLatestExistingModel();
            }
            if (localModel == null) {
                throw new MlKitException("Model is not available.", 14);
            }
            while (!customModelLoaderHelper.tryLoad(localModel)) {
                if (this.zze != null) {
                    deleteLatestExistingModel();
                    localModel = createLocalModelByLatestExistingModel();
                } else {
                    localModel = null;
                }
                if (localModel == null) {
                    customModelLoaderHelper.logLoad();
                    return;
                }
            }
            if (this.zze != null && this.zzi) {
                deleteOldModels((LocalModel) Preconditions.checkNotNull(localModel));
                this.zzi = false;
            }
            customModelLoaderHelper.logLoad();
        } catch (Throwable th) {
            throw th;
        }
    }
}
