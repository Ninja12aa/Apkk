package com.google.mlkit.common.internal.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzbc;
import com.google.common.primitives.UnsignedBytes;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONException;
import org.json.JSONObject;
import org.locationtech.spatial4j.io.PolyshapeWriter;

@KeepForSdk
/* loaded from: classes2.dex */
public class ModelUtils {
    private static final GmsLogger zza = new GmsLogger("ModelUtils", "");

    @KeepForSdk
    public static abstract class AutoMLManifest {
        @RecentlyNonNull
        @KeepForSdk
        public abstract String getLabelsFile();

        @RecentlyNonNull
        @KeepForSdk
        public abstract String getModelFile();

        @RecentlyNonNull
        @KeepForSdk
        public abstract String getModelType();
    }

    @KeepForSdk
    public static abstract class ModelLoggingInfo {
        static ModelLoggingInfo zza(long j10, String str, boolean z10) {
            return new AutoValue_ModelUtils_ModelLoggingInfo(j10, zzaa.zza(str), z10);
        }

        @RecentlyNonNull
        @KeepForSdk
        public abstract String getHash();

        @KeepForSdk
        public abstract long getSize();

        @KeepForSdk
        public abstract boolean isManifestModel();
    }

    private ModelUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @RecentlyNullable
    @KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ModelLoggingInfo getModelLoggingInfo(@RecentlyNonNull Context context, @RecentlyNonNull LocalModel localModel) {
        long length;
        Throwable th;
        IOException e10;
        InputStream inputStream;
        String zzc;
        String assetFilePath = localModel.getAssetFilePath();
        String absoluteFilePath = localModel.getAbsoluteFilePath();
        Uri uri = localModel.getUri();
        ?? r52 = 0;
        if (assetFilePath != null) {
            if (localModel.isManifestFile() && (assetFilePath = zzb(assetFilePath, true, context)) == null) {
                return null;
            }
            try {
                AssetFileDescriptor openFd = context.getAssets().openFd(assetFilePath);
                try {
                    length = openFd.getLength();
                    openFd.close();
                } finally {
                }
            } catch (IOException e11) {
                zza.e("ModelUtils", "Failed to open model file", e11);
                return null;
            }
        } else if (absoluteFilePath != null) {
            if (localModel.isManifestFile() && (absoluteFilePath = zzb(absoluteFilePath, false, context)) == null) {
                return null;
            }
            length = new File(absoluteFilePath).length();
        } else {
            if (uri == null) {
                zza.e("ModelUtils", "Local model doesn't have any valid path.");
                return null;
            }
            try {
                AssetFileDescriptor zza2 = com.google.android.gms.internal.mlkit_common.zzg.zza(context, uri, "r");
                try {
                    length = zza2.getLength();
                    zza2.close();
                } finally {
                }
            } catch (IOException e12) {
                zza.e("ModelUtils", "Failed to open model file", e12);
                return null;
            }
        }
        SharedPrefManager sharedPrefManager = (SharedPrefManager) MlKitContext.getInstance().get(SharedPrefManager.class);
        String uri2 = assetFilePath != null ? assetFilePath : absoluteFilePath != null ? absoluteFilePath : ((Uri) Preconditions.checkNotNull(uri)).toString();
        String zza3 = sharedPrefManager.zza(uri2, length);
        if (zza3 != null) {
            return ModelLoggingInfo.zza(length, zza3, localModel.isManifestFile());
        }
        try {
            try {
                inputStream = assetFilePath != null ? context.getAssets().open(assetFilePath) : absoluteFilePath != null ? new FileInputStream(new File(absoluteFilePath)) : com.google.android.gms.internal.mlkit_common.zzg.zzb(context, (Uri) Preconditions.checkNotNull(uri));
                if (inputStream != null) {
                    try {
                        zzc = zzc(inputStream);
                    } catch (IOException e13) {
                        e10 = e13;
                        zza.e("ModelUtils", "Failed to open model file", e10);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e14) {
                                zza.e("ModelUtils", "Failed to close model file", e14);
                            }
                        }
                        return null;
                    }
                } else {
                    zzc = null;
                }
                if (zzc != null) {
                    sharedPrefManager.zzb(uri2, length, zzc);
                }
                ModelLoggingInfo zza4 = ModelLoggingInfo.zza(length, zzc, localModel.isManifestFile());
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e15) {
                        zza.e("ModelUtils", "Failed to close model file", e15);
                    }
                }
                return zza4;
            } catch (Throwable th2) {
                th = th2;
                r52 = context;
                if (r52 != 0) {
                    try {
                        r52.close();
                    } catch (IOException e16) {
                        zza.e("ModelUtils", "Failed to close model file", e16);
                    }
                }
                throw th;
            }
        } catch (IOException e17) {
            e10 = e17;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (r52 != 0) {
            }
            throw th;
        }
    }

    @RecentlyNullable
    @KeepForSdk
    public static String getSHA256(@RecentlyNonNull File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String zzc = zzc(fileInputStream);
                fileInputStream.close();
                return zzc;
            } finally {
            }
        } catch (IOException e10) {
            GmsLogger gmsLogger = zza;
            String valueOf = String.valueOf(e10);
            StringBuilder sb2 = new StringBuilder(valueOf.length() + 44);
            sb2.append("Failed to create FileInputStream for model: ");
            sb2.append(valueOf);
            gmsLogger.e("ModelUtils", sb2.toString());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0037, code lost:
    
        if (new java.io.File(r5).exists() == false) goto L14;
     */
    @RecentlyNullable
    @KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AutoMLManifest parseManifestFile(@RecentlyNonNull String str, boolean z10, @RecentlyNonNull Context context) {
        byte[] bArr;
        GmsLogger gmsLogger = zza;
        String valueOf = String.valueOf(str);
        gmsLogger.d("ModelUtils", valueOf.length() != 0 ? "Manifest file path: ".concat(valueOf) : new String("Manifest file path: "));
        if (z10) {
            try {
                InputStream open = context.getAssets().open(str);
                if (open != null) {
                    open.close();
                }
            } catch (IOException unused) {
                zza.e("ModelUtils", "Manifest file does not exist.");
                return null;
            }
        }
        try {
            if (str.isEmpty()) {
                bArr = new byte[0];
            } else {
                InputStream open2 = z10 ? context.getAssets().open(str) : new FileInputStream(new File(str));
                try {
                    int available = open2.available();
                    byte[] bArr2 = new byte[available];
                    open2.read(bArr2, 0, available);
                    open2.close();
                    bArr = bArr2;
                } catch (Throwable th) {
                    if (open2 != null) {
                        try {
                            open2.close();
                        } catch (Throwable th2) {
                            zzbc.zza(th, th2);
                        }
                    }
                    throw th;
                }
            }
            String str2 = new String(bArr, "UTF-8");
            gmsLogger.d("ModelUtils", str2.length() != 0 ? "Json string from the manifest file: ".concat(str2) : new String("Json string from the manifest file: "));
            JSONObject jSONObject = new JSONObject(str2);
            return new AutoValue_ModelUtils_AutoMLManifest(jSONObject.getString("modelType"), jSONObject.getString("modelFile"), jSONObject.getString("labelsFile"));
        } catch (IOException e10) {
            e = e10;
            zza.e("ModelUtils", "Error parsing the manifest file.", e);
            return null;
        } catch (JSONException e11) {
            e = e11;
            zza.e("ModelUtils", "Error parsing the manifest file.", e);
            return null;
        }
    }

    public static boolean zza(@RecentlyNonNull File file, @RecentlyNonNull String str) {
        String sha256 = getSHA256(file);
        GmsLogger gmsLogger = zza;
        String valueOf = String.valueOf(sha256);
        gmsLogger.d("ModelUtils", valueOf.length() != 0 ? "Calculated hash value is: ".concat(valueOf) : new String("Calculated hash value is: "));
        return str.equals(sha256);
    }

    private static String zzb(String str, boolean z10, Context context) {
        AutoMLManifest parseManifestFile = parseManifestFile(str, z10, context);
        if (parseManifestFile != null) {
            return new File(new File(str).getParent(), parseManifestFile.getModelFile()).toString();
        }
        zza.e("ModelUtils", "Failed to parse manifest file.");
        return null;
    }

    private static String zzc(InputStream inputStream) {
        GmsLogger gmsLogger;
        String str;
        int i10;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bArr = new byte[1048576];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, read);
            }
            byte[] digest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : digest) {
                String hexString = Integer.toHexString(b10 & UnsignedBytes.MAX_VALUE);
                if (hexString.length() == 1) {
                    sb2.append(PolyshapeWriter.KEY_POINT);
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (IOException unused) {
            gmsLogger = zza;
            str = "Failed to read model file";
            gmsLogger.e("ModelUtils", str);
            return null;
        } catch (NoSuchAlgorithmException unused2) {
            gmsLogger = zza;
            str = "Do not have SHA-256 algorithm";
            gmsLogger.e("ModelUtils", str);
            return null;
        }
    }
}
