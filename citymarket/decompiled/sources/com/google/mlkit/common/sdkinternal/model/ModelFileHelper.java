package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.Constants;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.medallia.digital.mobilesdk.o2;
import java.io.File;

@KeepForSdk
/* loaded from: classes2.dex */
public class ModelFileHelper {

    @KeepForSdk
    public static final int INVALID_INDEX = -1;
    private final MlKitContext zze;
    private static final GmsLogger zzd = new GmsLogger("ModelFileHelper", "");

    @RecentlyNonNull
    public static final String zza = String.format("com.google.mlkit.%s.models", "translate");

    @RecentlyNonNull
    public static final String zzb = String.format("com.google.mlkit.%s.models", "custom");
    static final String zzc = String.format("com.google.mlkit.%s.models", "base");

    public ModelFileHelper(@RecentlyNonNull MlKitContext mlKitContext) {
        this.zze = mlKitContext;
    }

    private final File zzc(String str, ModelType modelType, boolean z10) {
        File modelDirUnsafe = getModelDirUnsafe(str, modelType, z10);
        if (!modelDirUnsafe.exists()) {
            GmsLogger gmsLogger = zzd;
            String valueOf = String.valueOf(modelDirUnsafe.getAbsolutePath());
            gmsLogger.d("ModelFileHelper", valueOf.length() != 0 ? "model folder does not exist, creating one: ".concat(valueOf) : new String("model folder does not exist, creating one: "));
            if (!modelDirUnsafe.mkdirs()) {
                String valueOf2 = String.valueOf(modelDirUnsafe);
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 31);
                sb2.append("Failed to create model folder: ");
                sb2.append(valueOf2);
                throw new MlKitException(sb2.toString(), 13);
            }
        } else if (!modelDirUnsafe.isDirectory()) {
            String valueOf3 = String.valueOf(modelDirUnsafe);
            StringBuilder sb3 = new StringBuilder(valueOf3.length() + 71);
            sb3.append("Can not create model folder, since an existing file has the same name: ");
            sb3.append(valueOf3);
            throw new MlKitException(sb3.toString(), 6);
        }
        return modelDirUnsafe;
    }

    @KeepForSdk
    public synchronized void deleteAllModels(@RecentlyNonNull ModelType modelType, @RecentlyNonNull String str) {
        deleteRecursively(getModelDirUnsafe(str, modelType, false));
        deleteRecursively(getModelDirUnsafe(str, modelType, true));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002a, code lost:
    
        if (r5 != false) goto L17;
     */
    @KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean deleteRecursively(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            boolean z10 = true;
            for (File file2 : (File[]) Preconditions.checkNotNull(file.listFiles())) {
                z10 = z10 && deleteRecursively(file2);
            }
        }
        return file.delete();
    }

    @KeepForSdk
    public void deleteTempFilesInPrivateFolder(@RecentlyNonNull String str, @RecentlyNonNull ModelType modelType) {
        File zzc2 = zzc(str, modelType, true);
        if (deleteRecursively(zzc2)) {
            return;
        }
        GmsLogger gmsLogger = zzd;
        String valueOf = String.valueOf(zzc2 != null ? zzc2.getAbsolutePath() : null);
        gmsLogger.e("ModelFileHelper", valueOf.length() != 0 ? "Failed to delete the temp labels file directory: ".concat(valueOf) : new String("Failed to delete the temp labels file directory: "));
    }

    @KeepForSdk
    public int getLatestCachedModelVersion(@RecentlyNonNull File file) {
        File[] listFiles = file.listFiles();
        int i10 = -1;
        if (listFiles != null && (listFiles.length) != 0) {
            for (File file2 : listFiles) {
                try {
                    i10 = Math.max(i10, Integer.parseInt(file2.getName()));
                } catch (NumberFormatException unused) {
                    GmsLogger gmsLogger = zzd;
                    String valueOf = String.valueOf(file2.getName());
                    gmsLogger.d("ModelFileHelper", valueOf.length() != 0 ? "Contains non-integer file name ".concat(valueOf) : new String("Contains non-integer file name "));
                }
            }
        }
        return i10;
    }

    @RecentlyNonNull
    @KeepForSdk
    public File getModelDir(@RecentlyNonNull String str, @RecentlyNonNull ModelType modelType) {
        return zzc(str, modelType, false);
    }

    @RecentlyNonNull
    @KeepForSdk
    public File getModelDirUnsafe(@RecentlyNonNull String str, @RecentlyNonNull ModelType modelType, boolean z10) {
        String str2;
        ModelType modelType2 = ModelType.UNKNOWN;
        int ordinal = modelType.ordinal();
        if (ordinal == 1) {
            str2 = zzc;
        } else if (ordinal == 2) {
            str2 = zza;
        } else {
            if (ordinal != 4) {
                String name = modelType.name();
                StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 69);
                sb2.append("Unknown model type ");
                sb2.append(name);
                sb2.append(". Cannot find a dir to store the downloaded model.");
                throw new IllegalArgumentException(sb2.toString());
            }
            str2 = zzb;
        }
        File file = new File(this.zze.getApplicationContext().getNoBackupFilesDir(), str2);
        if (z10) {
            file = new File(file, "temp");
        }
        return new File(file, str);
    }

    @RecentlyNonNull
    @KeepForSdk
    public File getModelTempDir(@RecentlyNonNull String str, @RecentlyNonNull ModelType modelType) {
        return zzc(str, modelType, true);
    }

    @RecentlyNonNull
    @KeepForSdk
    public File getTempFileInPrivateFolder(@RecentlyNonNull String str, @RecentlyNonNull ModelType modelType, @RecentlyNonNull String str2) {
        File zzc2 = zzc(str, modelType, true);
        if (zzc2.exists() && zzc2.isFile() && !zzc2.delete()) {
            String valueOf = String.valueOf(zzc2.getAbsolutePath());
            throw new MlKitException(valueOf.length() != 0 ? "Failed to delete the temp labels file: ".concat(valueOf) : new String("Failed to delete the temp labels file: "), 13);
        }
        if (!zzc2.exists()) {
            GmsLogger gmsLogger = zzd;
            String valueOf2 = String.valueOf(zzc2.getAbsolutePath());
            gmsLogger.d("ModelFileHelper", valueOf2.length() != 0 ? "Temp labels folder does not exist, creating one: ".concat(valueOf2) : new String("Temp labels folder does not exist, creating one: "));
            if (!zzc2.mkdirs()) {
                throw new MlKitException("Failed to create a directory to hold the AutoML model's labels file.", 13);
            }
        }
        return new File(zzc2, str2);
    }

    @KeepForSdk
    public boolean modelExistsLocally(@RecentlyNonNull String str, @RecentlyNonNull ModelType modelType) {
        String zza2;
        if (modelType == ModelType.UNKNOWN || (zza2 = zza(str, modelType)) == null) {
            return false;
        }
        File file = new File(zza2);
        if (!file.exists()) {
            return false;
        }
        File file2 = new File(file, Constants.MODEL_FILE_NAME);
        GmsLogger gmsLogger = zzd;
        String valueOf = String.valueOf(file2.getAbsolutePath());
        gmsLogger.i("ModelFileHelper", valueOf.length() != 0 ? "Model file path: ".concat(valueOf) : new String("Model file path: "));
        return file2.exists();
    }

    @RecentlyNullable
    public final String zza(@RecentlyNonNull String str, @RecentlyNonNull ModelType modelType) {
        File modelDir = getModelDir(str, modelType);
        int latestCachedModelVersion = getLatestCachedModelVersion(modelDir);
        if (latestCachedModelVersion == -1) {
            return null;
        }
        String absolutePath = modelDir.getAbsolutePath();
        StringBuilder sb2 = new StringBuilder(String.valueOf(absolutePath).length() + 12);
        sb2.append(absolutePath);
        sb2.append(o2.f23978c);
        sb2.append(latestCachedModelVersion);
        return sb2.toString();
    }

    @RecentlyNonNull
    public final File zzb(@RecentlyNonNull String str, @RecentlyNonNull ModelType modelType) {
        return zzc(str, modelType, true);
    }
}
