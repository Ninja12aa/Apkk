package com.google.mlkit.common.internal.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.C2053g3;
import com.google.android.gms.internal.mlkit_common.F2;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p275r5.C3241j;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public class ModelUtils {
    private static final C3241j zza = new C3241j("ModelUtils", "");

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static abstract class AutoMLManifest {
        @NonNull
        public abstract String getLabelsFile();

        @NonNull
        public abstract String getModelFile();

        @NonNull
        public abstract String getModelType();
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public static abstract class ModelLoggingInfo {
        public static ModelLoggingInfo zza(long j10, String str, boolean z10) {
            if (str == null) {
                str = "";
            }
            return new AutoValue_ModelUtils_ModelLoggingInfo(j10, str, z10);
        }

        @NonNull
        public abstract String getHash();

        public abstract long getSize();

        public abstract boolean isManifestModel();
    }

    private ModelUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public static ModelLoggingInfo getModelLoggingInfo(@NonNull Context context, @NonNull LocalModel localModel) throws Throwable {
        long length;
        String string;
        Throwable th;
        IOException e10;
        InputStream inputStreamB;
        String strZzc;
        String assetFilePath = localModel.getAssetFilePath();
        String absoluteFilePath = localModel.getAbsoluteFilePath();
        Uri uri = localModel.getUri();
        ?? r10 = 0;
        if (assetFilePath != null) {
            if (localModel.isManifestFile() && (assetFilePath = zzb(context, assetFilePath, true)) == null) {
                return null;
            }
            try {
                AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(assetFilePath);
                try {
                    length = assetFileDescriptorOpenFd.getLength();
                    assetFileDescriptorOpenFd.close();
                } catch (Throwable th2) {
                    if (assetFileDescriptorOpenFd != null) {
                        try {
                            assetFileDescriptorOpenFd.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (IOException e11) {
                zza.c("ModelUtils", "Failed to open model file", e11);
                return null;
            }
        } else if (absoluteFilePath != null) {
            if (localModel.isManifestFile() && (absoluteFilePath = zzb(context, absoluteFilePath, false)) == null) {
                return null;
            }
            length = new File(absoluteFilePath).length();
        } else {
            if (uri == null) {
                zza.b("ModelUtils", "Local model doesn't have any valid path.");
                return null;
            }
            try {
                AssetFileDescriptor assetFileDescriptorA = C2053g3.a(context, uri);
                try {
                    length = assetFileDescriptorA.getLength();
                    assetFileDescriptorA.close();
                } catch (Throwable th4) {
                    if (assetFileDescriptorA != null) {
                        try {
                            assetFileDescriptorA.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                    }
                    throw th4;
                }
            } catch (IOException e12) {
                zza.c("ModelUtils", "Failed to open model file", e12);
                return null;
            }
        }
        SharedPrefManager sharedPrefManager = (SharedPrefManager) MlKitContext.getInstance().get(SharedPrefManager.class);
        if (assetFilePath != null) {
            string = assetFilePath;
        } else if (absoluteFilePath != null) {
            string = absoluteFilePath;
        } else {
            C3247p.h(uri);
            string = uri.toString();
        }
        String strZzb = sharedPrefManager.zzb(string, length);
        if (strZzb != null) {
            return ModelLoggingInfo.zza(length, strZzb, localModel.isManifestFile());
        }
        try {
            try {
                if (assetFilePath != null) {
                    inputStreamB = context.getAssets().open(assetFilePath);
                } else if (absoluteFilePath != null) {
                    inputStreamB = new FileInputStream(new File(absoluteFilePath));
                } else {
                    C3247p.h(uri);
                    String[] strArr = C2053g3.f18812a;
                    inputStreamB = C2053g3.b(context, uri, F2.f18624c);
                }
                if (inputStreamB != null) {
                    try {
                        strZzc = zzc(inputStreamB);
                    } catch (IOException e13) {
                        e10 = e13;
                        zza.c("ModelUtils", "Failed to open model file", e10);
                        if (inputStreamB != null) {
                            try {
                                inputStreamB.close();
                            } catch (IOException e14) {
                                zza.c("ModelUtils", "Failed to close model file", e14);
                            }
                        }
                        return null;
                    }
                } else {
                    strZzc = null;
                }
                if (strZzc != null) {
                    sharedPrefManager.zzc(string, length, strZzc);
                }
                ModelLoggingInfo modelLoggingInfoZza = ModelLoggingInfo.zza(length, strZzc, localModel.isManifestFile());
                if (inputStreamB != null) {
                    try {
                        inputStreamB.close();
                    } catch (IOException e15) {
                        zza.c("ModelUtils", "Failed to close model file", e15);
                    }
                }
                return modelLoggingInfoZza;
            } catch (Throwable th6) {
                th = th6;
                r10 = context;
                if (r10 != 0) {
                    try {
                        r10.close();
                    } catch (IOException e16) {
                        zza.c("ModelUtils", "Failed to close model file", e16);
                    }
                }
                throw th;
            }
        } catch (IOException e17) {
            e10 = e17;
            inputStreamB = null;
        } catch (Throwable th7) {
            th = th7;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
    }

    public static String getSHA256(@NonNull File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String strZzc = zzc(fileInputStream);
                fileInputStream.close();
                return strZzc;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            zza.b("ModelUtils", "Failed to create FileInputStream for model: ".concat(e10.toString()));
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (new java.io.File(r6).exists() == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.mlkit.common.internal.model.ModelUtils.AutoMLManifest parseManifestFile(@androidx.annotation.NonNull java.lang.String r6, boolean r7, @androidx.annotation.NonNull android.content.Context r8) {
        /*
            java.lang.String r0 = "Json string from the manifest file: "
            java.lang.String r1 = java.lang.String.valueOf(r6)
            r5.j r2 = com.google.mlkit.common.internal.model.ModelUtils.zza
            java.lang.String r3 = "Manifest file path: "
            java.lang.String r1 = r3.concat(r1)
            java.lang.String r3 = "ModelUtils"
            r2.a(r3, r1)
            r1 = 0
            if (r7 == 0) goto L24
            android.content.res.AssetManager r4 = r8.getAssets()     // Catch: java.io.IOException -> L2f
            java.io.InputStream r4 = r4.open(r6)     // Catch: java.io.IOException -> L2f
            if (r4 == 0) goto L37
            r4.close()     // Catch: java.io.IOException -> L2f
            goto L37
        L24:
            java.io.File r4 = new java.io.File
            r4.<init>(r6)
            boolean r4 = r4.exists()
            if (r4 != 0) goto L37
        L2f:
            r5.j r6 = com.google.mlkit.common.internal.model.ModelUtils.zza
            java.lang.String r7 = "Manifest file does not exist."
            r6.b(r3, r7)
            return r1
        L37:
            boolean r4 = r6.isEmpty()     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            r5 = 0
            if (r4 == 0) goto L45
            byte[] r6 = new byte[r5]     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            goto L68
        L41:
            r6 = move-exception
            goto L9f
        L43:
            r6 = move-exception
            goto L9f
        L45:
            if (r7 == 0) goto L50
            android.content.res.AssetManager r7 = r8.getAssets()     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            java.io.InputStream r6 = r7.open(r6)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            goto L5b
        L50:
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            java.io.File r8 = new java.io.File     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            r8.<init>(r6)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            r7.<init>(r8)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            r6 = r7
        L5b:
            int r7 = r6.available()     // Catch: java.lang.Throwable -> L93
            byte[] r8 = new byte[r7]     // Catch: java.lang.Throwable -> L93
            r6.read(r8, r5, r7)     // Catch: java.lang.Throwable -> L93
            r6.close()     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            r6 = r8
        L68:
            java.lang.String r7 = new java.lang.String     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            java.lang.String r8 = "UTF-8"
            r7.<init>(r6, r8)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            java.lang.String r6 = r0.concat(r7)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            r2.a(r3, r6)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            r6.<init>(r7)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            java.lang.String r7 = "modelType"
            java.lang.String r7 = r6.getString(r7)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            java.lang.String r8 = "modelFile"
            java.lang.String r8 = r6.getString(r8)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            java.lang.String r0 = "labelsFile"
            java.lang.String r6 = r6.getString(r0)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            com.google.mlkit.common.internal.model.AutoValue_ModelUtils_AutoMLManifest r0 = new com.google.mlkit.common.internal.model.AutoValue_ModelUtils_AutoMLManifest     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            r0.<init>(r7, r8, r6)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
            return r0
        L93:
            r7 = move-exception
            if (r6 == 0) goto L9e
            r6.close()     // Catch: java.lang.Throwable -> L9a
            goto L9e
        L9a:
            r6 = move-exception
            r7.addSuppressed(r6)     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
        L9e:
            throw r7     // Catch: java.io.IOException -> L41 org.json.JSONException -> L43
        L9f:
            r5.j r7 = com.google.mlkit.common.internal.model.ModelUtils.zza
            java.lang.String r8 = "Error parsing the manifest file."
            r7.c(r3, r8, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.mlkit.common.internal.model.ModelUtils.parseManifestFile(java.lang.String, boolean, android.content.Context):com.google.mlkit.common.internal.model.ModelUtils$AutoMLManifest");
    }

    public static boolean zza(@NonNull File file, @NonNull String str) {
        String sha256 = getSHA256(file);
        zza.a("ModelUtils", "Calculated hash value is: ".concat(String.valueOf(sha256)));
        return str.equals(sha256);
    }

    private static String zzb(Context context, String str, boolean z10) {
        AutoMLManifest manifestFile = parseManifestFile(str, z10, context);
        if (manifestFile != null) {
            return new File(new File(str).getParent(), manifestFile.getModelFile()).toString();
        }
        zza.b("ModelUtils", "Failed to parse manifest file.");
        return null;
    }

    private static String zzc(InputStream inputStream) {
        int i10;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[1048576];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i11);
            }
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                String hexString = Integer.toHexString(b10 & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            return sb2.toString();
        } catch (IOException unused) {
            zza.b("ModelUtils", "Failed to read model file");
            return null;
        } catch (NoSuchAlgorithmException unused2) {
            zza.b("ModelUtils", "Do not have SHA-256 algorithm");
            return null;
        }
    }
}
