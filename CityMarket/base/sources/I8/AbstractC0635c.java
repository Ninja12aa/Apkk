package I8;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerProperties;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;

/* JADX INFO: renamed from: I8.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0635c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a0 f3030a;

    public static int a(int i10, byte[] bArr) {
        return (bArr[i10 + 3] & 255) | (bArr[i10] << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public static synchronized a0 b() {
        try {
            if (f3030a == null) {
                f3030a = N.f2984b.f2985a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3030a;
    }

    public static String c(int i10) {
        if (i10 == 0) {
            return "oper";
        }
        if (i10 == 1) {
            return "maint";
        }
        if (i10 != 2) {
            return i10 != 3 ? "alltype" : "diffprivacy";
        }
        return "preins";
    }

    public static String d(String str) throws Throwable {
        InputStreamReader inputStreamReader;
        File file = new File(str);
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream(file), "UTF-8");
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                        } catch (FileNotFoundException unused) {
                            bufferedReader = bufferedReader2;
                            HMSLog.e("StreamUtil", "file not exist.");
                            IOUtils.closeQuietly((Reader) inputStreamReader);
                            IOUtils.closeQuietly((Reader) bufferedReader);
                        } catch (IOException unused2) {
                            bufferedReader = bufferedReader2;
                            HMSLog.e("StreamUtil", "read value IOException.");
                            IOUtils.closeQuietly((Reader) inputStreamReader);
                            IOUtils.closeQuietly((Reader) bufferedReader);
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            IOUtils.closeQuietly((Reader) inputStreamReader);
                            IOUtils.closeQuietly((Reader) bufferedReader);
                            throw th;
                        }
                    }
                    IOUtils.closeQuietly((Reader) inputStreamReader);
                    IOUtils.closeQuietly((Reader) bufferedReader2);
                } catch (FileNotFoundException unused3) {
                } catch (IOException unused4) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused5) {
            inputStreamReader = null;
        } catch (IOException unused6) {
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamReader = null;
        }
        return sb2.toString();
    }

    public static String e(String str, String str2) {
        return "_default_config_tag".equals(str) ? str : Dc.a.l(str, "-", str2);
    }

    public static String f(String str, String str2, String str3) {
        if ("_default_config_tag".equals(str)) {
            return B.l.k("_default_config_tag#", str3);
        }
        return str + "-" + str2 + "#" + str3;
    }

    public static String g(byte[] bArr) {
        return bArr == null ? "" : new String(bArr, K8.i.f4243a);
    }

    public static void h(int i10, int i11, byte[] bArr) {
        bArr[i11] = (byte) (i10 >>> 24);
        bArr[i11 + 1] = (byte) (i10 >>> 16);
        bArr[i11 + 2] = (byte) (i10 >>> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    public static void i(File file) throws IOException {
        if (file.exists()) {
            return;
        }
        if (file.getParentFile() == null) {
            HMSLog.e("StreamUtil", "parent file is null.");
            throw new IOException("parent file is null");
        }
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            HMSLog.e("StreamUtil", "make parent dirs failed.");
            throw new IOException("make parent dirs failed");
        }
        if (file.createNewFile()) {
            return;
        }
        HMSLog.e("StreamUtil", "create file failed.");
        throw new IOException("create file failed");
    }

    public static void j(byte[] bArr, int i10, long j10) {
        h((int) (j10 >>> 32), i10, bArr);
        h((int) (j10 & KeyboardMap.kValueMask), i10 + 4, bArr);
    }

    public static void k(int[] iArr, byte[] bArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            h(i11, i10, bArr);
            i10 += 4;
        }
    }

    public static void l(int i10, int i11, byte[] bArr) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static int m(int i10, byte[] bArr) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    public static C0655x n(String str, String str2) {
        P pA;
        Q.a().getClass();
        C c10 = (C) Q.f3000b.get(str);
        if (c10 == null || (pA = c10.a(str2)) == null) {
            return null;
        }
        return pA.f2992d;
    }

    public static long o(int i10, byte[] bArr) {
        return ((((long) m(i10 + 4, bArr)) & KeyboardMap.kValueMask) << 32) | (((long) m(i10, bArr)) & KeyboardMap.kValueMask);
    }

    public static String p(Context context, String str, String str2) {
        Bundle bundle;
        Object obj;
        if (!TextUtils.isEmpty(r(str, str2) != null ? null : "")) {
            if (r(str, str2) != null) {
                return null;
            }
            return "";
        }
        C0649q c0649q = Q.a().f3002a;
        if (TextUtils.isEmpty(c0649q.f3071f)) {
            String str3 = "Unknown";
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && (obj = bundle.get("CHANNEL")) != null) {
                    String string = obj.toString();
                    if (string.length() <= 256) {
                        str3 = string;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                W.f("hmsSdk", "getChannel(): The packageName is not correct!");
            }
            c0649q.f3071f = C0644l.a(256, AppsFlyerProperties.CHANNEL, str3) ? str3 : "";
        }
        return c0649q.f3071f;
    }

    public static String q() {
        C0649q c0649q = Q.a().f3002a;
        return TextUtils.isEmpty(c0649q.f3068c) ? c0649q.f3067b : c0649q.f3068c;
    }

    public static P r(String str, String str2) {
        Q.a().getClass();
        C c10 = (C) Q.f3000b.get(str);
        if (c10 == null) {
            return null;
        }
        if (!"alltype".equals(str2)) {
            return c10.a(str2);
        }
        P pA = c10.a("oper");
        return pA == null ? c10.a("maint") : pA;
    }

    public static Context s() {
        return Q.a().f3002a.f3072g;
    }
}
