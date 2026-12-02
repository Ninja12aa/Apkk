package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f10401a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b, reason: collision with root package name */
    private static long f10402b = -1;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    enum a {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;


        /* renamed from: n, reason: collision with root package name */
        private static final Map f10413n;

        static {
            a aVar = X86_32;
            a aVar2 = ARMV6;
            a aVar3 = ARMV7;
            a aVar4 = ARM64;
            HashMap hashMap = new HashMap(4);
            f10413n = hashMap;
            hashMap.put("armeabi-v7a", aVar3);
            hashMap.put("armeabi", aVar2);
            hashMap.put("arm64-v8a", aVar4);
            hashMap.put("x86", aVar);
        }

        static a a() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                n3.e.f().i("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            a aVar = (a) f10413n.get(str.toLowerCase(Locale.US));
            if (aVar == null) {
                return UNKNOWN;
            }
            return aVar;
        }
    }

    public static String A(String str) {
        return t(str, "SHA-1");
    }

    public static String B(InputStream inputStream) {
        Scanner useDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        if (useDelimiter.hasNext()) {
            return useDelimiter.next();
        }
        return "";
    }

    public static long a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static long b(String str) {
        long blockSize = new StatFs(str).getBlockSize();
        return (r0.getBlockCount() * blockSize) - (blockSize * r0.getAvailableBlocks());
    }

    public static boolean c(Context context) {
        if (!d(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
            return true;
        }
        return false;
    }

    public static boolean d(Context context, String str) {
        if (context.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static void e(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e6) {
                n3.e.f().e(str, e6);
            }
        }
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused) {
            }
        }
    }

    static long g(String str, String str2, int i6) {
        return Long.parseLong(str.split(str2)[0].trim()) * i6;
    }

    public static String h(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                sb.append((String) obj);
            }
            String sb2 = sb.toString();
            if (sb2.length() > 0) {
                return A(sb2);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r2 = r3[1];
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String i(File file, String str) {
        BufferedReader bufferedReader;
        ?? exists = file.exists();
        Closeable closeable = null;
        String str2 = null;
        try {
            if (exists != 0) {
                try {
                    bufferedReader = new BufferedReader(new FileReader(file), 1024);
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            String[] split = Pattern.compile("\\s*:\\s*").split(readLine, 2);
                            if (split.length > 1 && split[0].equals(str)) {
                                break;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            n3.e.f().e("Error parsing " + file, e);
                            e(bufferedReader, "Failed to close system file reader.");
                            return null;
                        }
                    }
                    e(bufferedReader, "Failed to close system file reader.");
                    return str2;
                } catch (Exception e7) {
                    e = e7;
                    bufferedReader = null;
                } catch (Throwable th) {
                    th = th;
                    e(closeable, "Failed to close system file reader.");
                    throw th;
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            closeable = exists;
        }
    }

    public static ActivityManager.RunningAppProcessInfo j(String str, Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    return runningAppProcessInfo;
                }
            }
            return null;
        }
        return null;
    }

    public static boolean k(Context context, String str, boolean z6) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int q6 = q(context, str, "bool");
            if (q6 > 0) {
                return resources.getBoolean(q6);
            }
            int q7 = q(context, str, "string");
            if (q7 > 0) {
                return Boolean.parseBoolean(context.getString(q7));
            }
        }
        return z6;
    }

    public static int l() {
        return a.a().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static int m(Context context) {
        boolean x6 = x(context);
        ?? r02 = x6;
        if (y(context)) {
            r02 = (x6 ? 1 : 0) | 2;
        }
        if (w()) {
            return r02 | 4;
        }
        return r02;
    }

    public static String n(Context context) {
        int q6 = q(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (q6 == 0) {
            q6 = q(context, "com.crashlytics.android.build_id", "string");
        }
        if (q6 != 0) {
            return context.getResources().getString(q6);
        }
        return null;
    }

    public static boolean o(Context context) {
        if (x(context) || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) {
            return false;
        }
        return true;
    }

    public static String p(Context context) {
        int i6 = context.getApplicationContext().getApplicationInfo().icon;
        if (i6 > 0) {
            try {
                String resourcePackageName = context.getResources().getResourcePackageName(i6);
                if ("android".equals(resourcePackageName)) {
                    return context.getPackageName();
                }
                return resourcePackageName;
            } catch (Resources.NotFoundException unused) {
                return context.getPackageName();
            }
        }
        return context.getPackageName();
    }

    public static int q(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, p(context));
    }

    public static SharedPreferences r(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    public static synchronized long s() {
        long j6;
        synchronized (g.class) {
            try {
                if (f10402b == -1) {
                    String i6 = i(new File("/proc/meminfo"), "MemTotal");
                    long j7 = 0;
                    if (!TextUtils.isEmpty(i6)) {
                        String upperCase = i6.toUpperCase(Locale.US);
                        try {
                            if (upperCase.endsWith("KB")) {
                                j7 = g(upperCase, "KB", 1024);
                            } else if (upperCase.endsWith("MB")) {
                                j7 = g(upperCase, "MB", 1048576);
                            } else if (upperCase.endsWith("GB")) {
                                j7 = g(upperCase, "GB", 1073741824);
                            } else {
                                n3.e.f().k("Unexpected meminfo format while computing RAM: " + upperCase);
                            }
                        } catch (NumberFormatException e6) {
                            n3.e.f().e("Unexpected meminfo format while computing RAM: " + upperCase, e6);
                        }
                    }
                    f10402b = j7;
                }
                j6 = f10402b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j6;
    }

    private static String t(String str, String str2) {
        return u(str.getBytes(), str2);
    }

    private static String u(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return v(messageDigest.digest());
        } catch (NoSuchAlgorithmException e6) {
            n3.e.f().e("Could not create hashing algorithm: " + str + ", returning empty string.", e6);
            return "";
        }
    }

    public static String v(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i6 = 0; i6 < bArr.length; i6++) {
            byte b7 = bArr[i6];
            int i7 = i6 * 2;
            char[] cArr2 = f10401a;
            cArr[i7] = cArr2[(b7 & 255) >>> 4];
            cArr[i7 + 1] = cArr2[b7 & 15];
        }
        return new String(cArr);
    }

    public static boolean w() {
        if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger()) {
            return false;
        }
        return true;
    }

    public static boolean x(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (!Build.PRODUCT.contains("sdk")) {
            String str = Build.HARDWARE;
            if (!str.contains("goldfish") && !str.contains("ranchu") && string != null) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean y(Context context) {
        boolean x6 = x(context);
        String str = Build.TAGS;
        if ((!x6 && str != null && str.contains("test-keys")) || new File("/system/app/Superuser.apk").exists()) {
            return true;
        }
        File file = new File("/system/xbin/su");
        if (!x6 && file.exists()) {
            return true;
        }
        return false;
    }

    public static String z(Context context) {
        int q6 = q(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (q6 != 0) {
            String string = context.getResources().getString(q6);
            n3.e.f().i("Unity Editor version is: " + string);
            return string;
        }
        return null;
    }
}
