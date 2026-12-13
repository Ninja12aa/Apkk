package B3;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.common.internal.D;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f424a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f425b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f426c;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f427d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f428e;

    /* renamed from: f, reason: collision with root package name */
    public static String f429f;

    /* renamed from: g, reason: collision with root package name */
    public static int f430g;

    /* renamed from: h, reason: collision with root package name */
    public static Boolean f431h;

    public static String a(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (int i9 = 0; i9 < length; i9++) {
            char[] cArr = f424a;
            sb.append(cArr[(bArr[i9] & 240) >>> 4]);
            sb.append(cArr[bArr[i9] & 15]);
        }
        return sb.toString();
    }

    public static String b() {
        BufferedReader bufferedReader;
        String processName;
        if (f429f == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
                f429f = processName;
            } else {
                int i9 = f430g;
                if (i9 == 0) {
                    i9 = Process.myPid();
                    f430g = i9;
                }
                String str = null;
                str = null;
                str = null;
                BufferedReader bufferedReader2 = null;
                str = null;
                try {
                    if (i9 > 0) {
                        try {
                            StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 14);
                            sb.append("/proc/");
                            sb.append(i9);
                            sb.append("/cmdline");
                            String sb2 = sb.toString();
                            StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                bufferedReader = new BufferedReader(new FileReader(sb2));
                            } finally {
                                StrictMode.setThreadPolicy(allowThreadDiskReads);
                            }
                        } catch (IOException unused) {
                            bufferedReader = null;
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            String readLine = bufferedReader.readLine();
                            D.g(readLine);
                            str = readLine.trim();
                            bufferedReader.close();
                        } catch (IOException unused2) {
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            f429f = str;
                            return f429f;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedReader;
                            if (bufferedReader2 != null) {
                                try {
                                    bufferedReader2.close();
                                } catch (IOException unused3) {
                                }
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused4) {
                }
                f429f = str;
            }
        }
        return f429f;
    }

    public static byte[] c(Context context, String str) {
        MessageDigest messageDigest;
        PackageInfo f9 = D3.d.a(context).f(64, str);
        Signature[] signatureArr = f9.signatures;
        if (signatureArr != null && signatureArr.length == 1) {
            int i9 = 0;
            while (true) {
                if (i9 >= 2) {
                    messageDigest = null;
                    break;
                }
                try {
                    messageDigest = MessageDigest.getInstance("SHA1");
                } catch (NoSuchAlgorithmException unused) {
                }
                if (messageDigest != null) {
                    break;
                }
                i9++;
            }
            if (messageDigest != null) {
                return messageDigest.digest(f9.signatures[0].toByteArray());
            }
        }
        return null;
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean e(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f425b == null) {
            f425b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f425b.booleanValue();
        if (f426c == null) {
            f426c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f426c.booleanValue()) {
            return !d() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }

    public static void f(StringBuilder sb, HashMap hashMap) {
        sb.append("{");
        boolean z8 = true;
        for (String str : hashMap.keySet()) {
            if (!z8) {
                sb.append(",");
            }
            String str2 = (String) hashMap.get(str);
            sb.append("\"");
            sb.append(str);
            sb.append("\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append("\"");
                sb.append(str2);
                sb.append("\"");
            }
            z8 = false;
        }
        sb.append("}");
    }
}
