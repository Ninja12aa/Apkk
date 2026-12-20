package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzjb;
import com.google.android.gms.internal.mlkit_common.zzje;
import com.google.android.gms.internal.mlkit_common.zzjo;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;

@KeepForSdk
/* loaded from: classes2.dex */
public class RemoteModelLoader {
    private static final GmsLogger zza = new GmsLogger("RemoteModelLoader", "");
    private static final Map<String, RemoteModelLoader> zzb = new HashMap();
    private final MlKitContext zzc;
    private final RemoteModel zzd;
    private final RemoteModelDownloadManager zze;
    private final RemoteModelFileManager zzf;
    private final RemoteModelLoaderHelper zzg;
    private final zzjb zzh;
    private boolean zzi;

    private RemoteModelLoader(MlKitContext mlKitContext, RemoteModel remoteModel, ModelValidator modelValidator, RemoteModelLoaderHelper remoteModelLoaderHelper, RemoteModelFileMover remoteModelFileMover) {
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(mlKitContext, remoteModel, modelValidator, new ModelFileHelper(mlKitContext), remoteModelFileMover);
        this.zzf = remoteModelFileManager;
        this.zzi = true;
        this.zze = RemoteModelDownloadManager.getInstance(mlKitContext, remoteModel, new ModelFileHelper(mlKitContext), remoteModelFileManager, (ModelInfoRetrieverInterop) mlKitContext.get(ModelInfoRetrieverInterop.class));
        this.zzg = remoteModelLoaderHelper;
        this.zzc = mlKitContext;
        this.zzd = remoteModel;
        this.zzh = zzjo.zza("common");
    }

    @RecentlyNonNull
    @KeepForSdk
    public static synchronized RemoteModelLoader getInstance(@RecentlyNonNull MlKitContext mlKitContext, @RecentlyNonNull RemoteModel remoteModel, @RecentlyNonNull ModelValidator modelValidator, @RecentlyNonNull RemoteModelLoaderHelper remoteModelLoaderHelper, @RecentlyNonNull RemoteModelFileMover remoteModelFileMover) {
        RemoteModelLoader remoteModelLoader;
        synchronized (RemoteModelLoader.class) {
            try {
                String uniqueModelNameForPersist = remoteModel.getUniqueModelNameForPersist();
                Map<String, RemoteModelLoader> map = zzb;
                if (!map.containsKey(uniqueModelNameForPersist)) {
                    map.put(uniqueModelNameForPersist, new RemoteModelLoader(mlKitContext, remoteModel, modelValidator, remoteModelLoaderHelper, remoteModelFileMover));
                }
                remoteModelLoader = map.get(uniqueModelNameForPersist);
            } catch (Throwable th) {
                throw th;
            }
        }
        return remoteModelLoader;
    }

    private final MappedByteBuffer zza(File file) {
        try {
            return zzb(file.getAbsolutePath());
        } catch (Exception e10) {
            this.zzf.zzb(file);
            throw new MlKitException("Failed to load newly downloaded model.", 14, e10);
        }
    }

    private final MappedByteBuffer zzb(String str) {
        return this.zzg.loadModelAtPath(str);
    }

    @RecentlyNonNull
    @KeepForSdk
    public RemoteModel getRemoteModel() {
        return this.zzd;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00d2 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:7:0x0020, B:9:0x0028, B:10:0x002a, B:13:0x00d2, B:15:0x00e1, B:20:0x00e9, B:23:0x00ef, B:24:0x010d, B:25:0x010e, B:27:0x0033, B:29:0x005b, B:32:0x0064, B:34:0x0078, B:35:0x0082, B:37:0x008e, B:39:0x0096, B:40:0x007d, B:41:0x00a8, B:43:0x00b0, B:44:0x00c5), top: B:2:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010e A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0001, B:7:0x0020, B:9:0x0028, B:10:0x002a, B:13:0x00d2, B:15:0x00e1, B:20:0x00e9, B:23:0x00ef, B:24:0x010d, B:25:0x010e, B:27:0x0033, B:29:0x005b, B:32:0x0064, B:34:0x0078, B:35:0x0082, B:37:0x008e, B:39:0x0096, B:40:0x007d, B:41:0x00a8, B:43:0x00b0, B:44:0x00c5), top: B:2:0x0001, inners: #1 }] */
    @RecentlyNullable
    @KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized MappedByteBuffer load() {
        MappedByteBuffer mappedByteBuffer;
        RemoteModelDownloadManager remoteModelDownloadManager;
        MappedByteBuffer mappedByteBuffer2;
        try {
            GmsLogger gmsLogger = zza;
            gmsLogger.d("RemoteModelLoader", "Try to load newly downloaded model file.");
            boolean z10 = this.zzi;
            Long downloadingId = this.zze.getDownloadingId();
            String downloadingModelHash = this.zze.getDownloadingModelHash();
            mappedByteBuffer = null;
            if (downloadingId != null && downloadingModelHash != null) {
                Integer downloadingModelStatusCode = this.zze.getDownloadingModelStatusCode();
                if (downloadingModelStatusCode == null) {
                    remoteModelDownloadManager = this.zze;
                } else {
                    String valueOf = String.valueOf(downloadingModelStatusCode);
                    StringBuilder sb2 = new StringBuilder(valueOf.length() + 22);
                    sb2.append("Download Status code: ");
                    sb2.append(valueOf);
                    gmsLogger.d("RemoteModelLoader", sb2.toString());
                    if (downloadingModelStatusCode.intValue() == 8) {
                        File zzb2 = this.zze.zzb(downloadingModelHash);
                        if (zzb2 != null) {
                            mappedByteBuffer2 = zza(zzb2);
                            String valueOf2 = String.valueOf(zzb2.getParent());
                            gmsLogger.d("RemoteModelLoader", valueOf2.length() != 0 ? "Moved the downloaded model to private folder successfully: ".concat(valueOf2) : new String("Moved the downloaded model to private folder successfully: "));
                            this.zze.updateLatestModelHashAndType(downloadingModelHash);
                            if (z10 && this.zzf.zza(zzb2)) {
                                gmsLogger.d("RemoteModelLoader", "All old models are deleted.");
                                mappedByteBuffer2 = zza(this.zzf.zzc(zzb2));
                            }
                            if (mappedByteBuffer2 != null) {
                                gmsLogger.d("RemoteModelLoader", "Loading existing model file.");
                                String zzd = this.zzf.zzd();
                                if (zzd == null) {
                                    gmsLogger.d("RemoteModelLoader", "No existing model file");
                                } else {
                                    try {
                                        mappedByteBuffer = zzb(zzd);
                                    } catch (Exception e10) {
                                        this.zzf.zzb(new File(zzd));
                                        SharedPrefManager.getInstance(this.zzc).clearLatestModelHash(this.zzd);
                                        throw new MlKitException("Failed to load an already downloaded model.", 14, e10);
                                    }
                                }
                            } else {
                                this.zzi = false;
                                mappedByteBuffer = mappedByteBuffer2;
                            }
                        }
                    } else if (downloadingModelStatusCode.intValue() == 16) {
                        this.zzh.zzc(zzje.zzg(), this.zzd, false, this.zze.getFailureReason(downloadingId));
                        remoteModelDownloadManager = this.zze;
                    }
                    mappedByteBuffer2 = null;
                    if (mappedByteBuffer2 != null) {
                    }
                }
                remoteModelDownloadManager.removeOrCancelDownload();
                mappedByteBuffer2 = null;
                if (mappedByteBuffer2 != null) {
                }
            }
            gmsLogger.d("RemoteModelLoader", "No new model is downloading.");
            remoteModelDownloadManager = this.zze;
            remoteModelDownloadManager.removeOrCancelDownload();
            mappedByteBuffer2 = null;
            if (mappedByteBuffer2 != null) {
            }
        } catch (Throwable th) {
            throw th;
        }
        return mappedByteBuffer;
    }
}
