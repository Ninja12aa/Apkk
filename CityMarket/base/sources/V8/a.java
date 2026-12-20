package V8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.common.PackageConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f8549a = Uri.parse("content://com.huawei.hwid");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f8550b = {"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05", PackageConstants.SERVICES_SIGNATURE_V3};

    private a() {
    }

    public static String a(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.createDeviceProtectedStorageContext().getFilesDir());
        return p246p8.a.h(File.separator, "aegis", sb2);
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void c(ByteArrayInputStream byteArrayInputStream, Context context) throws Throwable {
        if (context == null) {
            return;
        }
        String strA = a(context);
        if (!new File(strA).exists() && !TextUtils.isEmpty(strA)) {
            File file = new File(strA);
            if (file.exists()) {
                Log.w(e.a("BksUtil"), "The directory  has already exists");
            } else if (!file.mkdirs()) {
                e.b("BksUtil", "create directory  failed");
            }
        }
        File file2 = new File(strA, "hmsrootcas.bks");
        if (file2.exists()) {
            file2.delete();
        }
        ?? r10 = 0;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                e.c("BksUtil", "write output stream ");
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                r10 = 2048;
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i10 = byteArrayInputStream.read(bArr, 0, 2048);
                        if (i10 == -1) {
                            break;
                        } else {
                            fileOutputStream2.write(bArr, 0, i10);
                        }
                    }
                    d.a(fileOutputStream2);
                } catch (IOException unused) {
                    fileOutputStream = fileOutputStream2;
                    e.b("BksUtil", " IOException");
                    d.a(fileOutputStream);
                    r10 = fileOutputStream;
                } catch (Throwable th) {
                    th = th;
                    r10 = fileOutputStream2;
                    d.a(r10);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused2) {
        }
    }

    public static byte[] d(Context context, String str) {
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str)) {
            Log.e("BksUtil", "packageName is null or context is null");
            return new byte[0];
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                return packageInfo.signatures[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("BksUtil", "PackageManager.NameNotFoundException : " + e10.getMessage());
        } catch (Exception e11) {
            Log.e("BksUtil", "get pm exception : " + e11.getMessage());
        }
        return new byte[0];
    }

    public static String e(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return b(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            e.b("BksUtil", "inputstraem exception");
            return "";
        }
    }

    public static void f(Context context) throws Throwable {
        InputStream inputStreamOpenInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.withAppendedPath(f8549a, "files/hmsrootcas.bks"));
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i10 = inputStreamOpenInputStream.read(bArr);
                            if (i10 <= -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i10);
                            }
                            e.b("BksUtil", "Get bks from HMS_VERSION_CODE exception : No content provider" + e.getMessage());
                            d.a(inputStreamOpenInputStream);
                            d.a(byteArrayOutputStream);
                            d.a(byteArrayInputStream);
                            return;
                        }
                        byteArrayOutputStream.flush();
                        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                        try {
                            String string = g.a(context).getString("bks_hash", "");
                            String strE = e(byteArrayOutputStream.toByteArray());
                            if (i(context) && string.equals(strE)) {
                                e.c("BksUtil", "bks not update");
                            } else {
                                e.c("BksUtil", "update bks and sp");
                                c(byteArrayInputStream2, context);
                                g.a(context).edit().putString("bks_hash", strE).apply();
                            }
                            d.a(inputStreamOpenInputStream);
                            d.a(byteArrayOutputStream);
                            d.a(byteArrayInputStream2);
                        } catch (Exception e10) {
                            e = e10;
                            byteArrayInputStream = byteArrayInputStream2;
                        } catch (Throwable th) {
                            th = th;
                            byteArrayInputStream = byteArrayInputStream2;
                            d.a(inputStreamOpenInputStream);
                            d.a(byteArrayOutputStream);
                            d.a(byteArrayInputStream);
                            throw th;
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Exception e12) {
                    e = e12;
                    byteArrayOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                    d.a(inputStreamOpenInputStream);
                    d.a(byteArrayOutputStream);
                    d.a(byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e13) {
            e = e13;
            inputStreamOpenInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpenInputStream = null;
        }
    }

    public static boolean g(String str) {
        int i10;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        e.c("BksUtil", "hms version code is : " + str);
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = "4.0.2.300".split("\\.");
        int length = strArrSplit.length;
        int length2 = strArrSplit2.length;
        int iMax = Math.max(length, length2);
        int i11 = 0;
        while (i11 < iMax) {
            if (i11 < length) {
                try {
                    i10 = Integer.parseInt(strArrSplit[i11]);
                } catch (Exception e10) {
                    e.b("BksUtil", " exception : " + e10.getMessage());
                    return i11 >= length2;
                }
            } else {
                i10 = 0;
            }
            int i12 = i11 < length2 ? Integer.parseInt(strArrSplit2[i11]) : 0;
            if (i10 < i12) {
                return false;
            }
            if (i10 > i12) {
                return true;
            }
            i11++;
        }
        return true;
    }

    public static String h(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        try {
            return b(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException e10) {
            Log.e("BksUtil", "NoSuchAlgorithmException" + e10.getMessage());
            return "";
        }
    }

    public static boolean i(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a(context));
        return new File(p246p8.a.h(File.separator, "hmsrootcas.bks", sb2)).exists();
    }

    public static synchronized FileInputStream j(Context context) {
        e.c("BksUtil", "get bks from tss begin");
        if (context != null && b.f8551a == null) {
            b.f8551a = context.getApplicationContext();
        }
        Context context2 = b.f8551a;
        if (context2 == null) {
            e.b("BksUtil", "context is null");
            return null;
        }
        if (!g(f.a("com.huawei.hwid")) && !g(f.a(PackageConstants.SERVICES_PACKAGE_ALL_SCENE))) {
            e.b("BksUtil", "hms version code is too low : " + f.a("com.huawei.hwid"));
            return null;
        }
        byte[] bArrD = d(context2, "com.huawei.hwid");
        String[] strArr = f8550b;
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                if (PackageConstants.SERVICES_SIGNATURE_V3.equalsIgnoreCase(h(d(context2, PackageConstants.SERVICES_PACKAGE_ALL_SCENE)))) {
                    break;
                }
                e.b("BksUtil", "hms sign error");
                return null;
            }
            if (strArr[i10].equalsIgnoreCase(h(bArrD))) {
                break;
            }
            i10++;
        }
        f(context2);
        return k(context2);
    }

    public static FileInputStream k(Context context) {
        if (!i(context)) {
            return null;
        }
        e.c("BksUtil", "getFilesBksIS ");
        try {
            return new FileInputStream(a(context) + File.separator + "hmsrootcas.bks");
        } catch (FileNotFoundException unused) {
            e.b("BksUtil", "FileNotFoundExceptio: ");
            return null;
        }
    }
}
