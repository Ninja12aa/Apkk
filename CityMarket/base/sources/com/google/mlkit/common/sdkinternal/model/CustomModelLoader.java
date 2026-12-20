package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.o8;
import com.google.android.gms.internal.mlkit_common.r8;
import com.google.android.gms.internal.mlkit_common.z8;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.Constants;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import p275r5.C3241j;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public class CustomModelLoader {
    private static final C3241j zza = new C3241j("CustomModelLoader", "");
    private static final Map zzb = new HashMap();
    private final MlKitContext zzc;
    private final LocalModel zzd;
    private final CustomRemoteModel zze;
    private final RemoteModelDownloadManager zzf;
    private final RemoteModelFileManager zzg;
    private final o8 zzh;
    private boolean zzi;

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public interface CustomModelLoaderHelper {
        void logLoad();

        boolean tryLoad(@NonNull LocalModel localModel);
    }

    private CustomModelLoader(@NonNull MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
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
        this.zzh = z8.l();
    }

    @NonNull
    public static synchronized CustomModelLoader getInstance(@NonNull MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        String uniqueModelNameForPersist;
        Map map;
        try {
            if (customRemoteModel == null) {
                C3247p.h(localModel);
                uniqueModelNameForPersist = localModel.toString();
            } else {
                uniqueModelNameForPersist = customRemoteModel.getUniqueModelNameForPersist();
            }
            map = zzb;
            if (!map.containsKey(uniqueModelNameForPersist)) {
                map.put(uniqueModelNameForPersist, new CustomModelLoader(mlKitContext, localModel, customRemoteModel));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (CustomModelLoader) map.get(uniqueModelNameForPersist);
    }

    private final File zza() {
        RemoteModelFileManager remoteModelFileManager = this.zzg;
        C3247p.h(remoteModelFileManager);
        String strZzb = remoteModelFileManager.zzb();
        if (strZzb == null) {
            zza.a("CustomModelLoader", "No existing model file");
            return null;
        }
        File file = new File(strZzb);
        File[] fileArrListFiles = file.listFiles();
        C3247p.h(fileArrListFiles);
        return fileArrListFiles.length == 1 ? fileArrListFiles[0] : file;
    }

    private final void zzb() {
        RemoteModelDownloadManager remoteModelDownloadManager = this.zzf;
        C3247p.h(remoteModelDownloadManager);
        remoteModelDownloadManager.removeOrCancelDownload();
    }

    private static final LocalModel zzc(File file) {
        if (file.isDirectory()) {
            LocalModel.Builder builder = new LocalModel.Builder();
            builder.setAbsoluteManifestFilePath(new File(file.getAbsolutePath(), Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME).toString());
            return builder.build();
        }
        LocalModel.Builder builder2 = new LocalModel.Builder();
        builder2.setAbsoluteFilePath(file.getAbsolutePath());
        return builder2.build();
    }

    public synchronized LocalModel createLocalModelByLatestExistingModel() {
        zza.a("CustomModelLoader", "Try to get the latest existing model file.");
        File fileZza = zza();
        if (fileZza == null) {
            return null;
        }
        return zzc(fileZza);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0094 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:27:0x0096 A[Catch: all -> 0x002c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x002c, blocks: (B:3:0x0001, B:7:0x001f, B:9:0x0027, B:27:0x0096, B:13:0x002e, B:15:0x0045, B:18:0x004e, B:19:0x0067, B:21:0x006f, B:22:0x0087), top: B:32:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0094, please report this as an issue */
    public synchronized LocalModel createLocalModelByNewlyDownloadedModel() {
        File fileZzi;
        try {
            C3241j c3241j = zza;
            c3241j.a("CustomModelLoader", "Try to get newly downloaded model file.");
            RemoteModelDownloadManager remoteModelDownloadManager = this.zzf;
            C3247p.h(remoteModelDownloadManager);
            Long downloadingId = remoteModelDownloadManager.getDownloadingId();
            String downloadingModelHash = this.zzf.getDownloadingModelHash();
            if (downloadingId == null || downloadingModelHash == null) {
                c3241j.a("CustomModelLoader", "No new model is downloading.");
                zzb();
            } else {
                Integer downloadingModelStatusCode = this.zzf.getDownloadingModelStatusCode();
                if (downloadingModelStatusCode == null) {
                    zzb();
                } else {
                    c3241j.a("CustomModelLoader", "Download Status code: ".concat(downloadingModelStatusCode.toString()));
                    if (downloadingModelStatusCode.intValue() == 8) {
                        fileZzi = this.zzf.zzi(downloadingModelHash);
                        if (fileZzi != null) {
                            c3241j.a("CustomModelLoader", "Moved the downloaded model to private folder successfully: ".concat(String.valueOf(fileZzi.getParent())));
                            this.zzf.updateLatestModelHashAndType(downloadingModelHash);
                        }
                        if (fileZzi == null) {
                            return null;
                        }
                        return zzc(fileZzi);
                    }
                    if (downloadingModelStatusCode.intValue() == 16) {
                        o8 o8Var = this.zzh;
                        CustomRemoteModel customRemoteModel = this.zze;
                        r8 r8VarB = r8.b();
                        C3247p.h(customRemoteModel);
                        o8Var.a(r8VarB, customRemoteModel, this.zzf.getFailureReason(downloadingId));
                        zzb();
                    }
                }
            }
            fileZzi = null;
            if (fileZzi == null) {
                return null;
            }
            return zzc(fileZzi);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void deleteLatestExistingModel() {
        File fileZza = zza();
        if (fileZza != null) {
            RemoteModelFileManager remoteModelFileManager = this.zzg;
            C3247p.h(remoteModelFileManager);
            remoteModelFileManager.zzc(fileZza);
            MlKitContext mlKitContext = this.zzc;
            CustomRemoteModel customRemoteModel = this.zze;
            SharedPrefManager sharedPrefManager = SharedPrefManager.getInstance(mlKitContext);
            C3247p.h(customRemoteModel);
            sharedPrefManager.clearLatestModelHash(customRemoteModel);
        }
    }

    public void deleteOldModels(@NonNull LocalModel localModel) {
        String absoluteFilePath = localModel.getAbsoluteFilePath();
        C3247p.h(absoluteFilePath);
        File parentFile = new File(absoluteFilePath).getParentFile();
        RemoteModelFileManager remoteModelFileManager = this.zzg;
        C3247p.h(remoteModelFileManager);
        C3247p.h(parentFile);
        if (!remoteModelFileManager.zzd(parentFile)) {
            zza.b("CustomModelLoader", "Failed to delete old models");
        } else {
            zza.a("CustomModelLoader", "All old models are deleted.");
            this.zzg.zza(parentFile);
        }
    }

    public synchronized void load(@NonNull CustomModelLoaderHelper customModelLoaderHelper) {
        try {
            LocalModel localModelCreateLocalModelByLatestExistingModel = this.zzd;
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                localModelCreateLocalModelByLatestExistingModel = createLocalModelByNewlyDownloadedModel();
            }
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                localModelCreateLocalModelByLatestExistingModel = createLocalModelByLatestExistingModel();
            }
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                throw new MlKitException("Model is not available.", 14);
            }
            while (!customModelLoaderHelper.tryLoad(localModelCreateLocalModelByLatestExistingModel)) {
                if (this.zze != null) {
                    deleteLatestExistingModel();
                    localModelCreateLocalModelByLatestExistingModel = createLocalModelByLatestExistingModel();
                } else {
                    localModelCreateLocalModelByLatestExistingModel = null;
                }
                if (localModelCreateLocalModelByLatestExistingModel == null) {
                    customModelLoaderHelper.logLoad();
                    return;
                }
            }
            if (this.zze != null && this.zzi) {
                deleteOldModels(localModelCreateLocalModelByLatestExistingModel);
                this.zzi = false;
            }
            customModelLoaderHelper.logLoad();
        } catch (Throwable th) {
            throw th;
        }
    }
}
