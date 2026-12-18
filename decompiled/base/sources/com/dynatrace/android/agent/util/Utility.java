package com.dynatrace.android.agent.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.dynatrace.android.agent.Global;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class Utility {
    private static final String LOGTAG = Global.LOG_PREFIX + "Utility";
    private static AtomicInteger eventSeqNumber = new AtomicInteger(1);
    private static AtomicLong nextTagId = new AtomicLong(0);

    public static long getNextTagId() {
        return nextTagId.incrementAndGet();
    }

    public static int getEventSeqNum() {
        return eventSeqNumber.getAndIncrement();
    }

    public static void resetEventSeqNum() {
        eventSeqNumber.set(1);
    }

    public static int getAppTargetSdk(Context context) {
        ApplicationInfo applicationInfo;
        PackageManager.ApplicationInfoFlags of;
        if (context == null) {
            return 0;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                PackageManager packageManager = context.getPackageManager();
                String packageName = context.getPackageName();
                of = PackageManager.ApplicationInfoFlags.of(0L);
                applicationInfo = packageManager.getApplicationInfo(packageName, of);
            } else {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            }
        } catch (Exception unused) {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            return applicationInfo.targetSdkVersion;
        }
        return 0;
    }

    public static String getCPUInfo() {
        InputStream inputStream;
        InputStream inputStream2;
        Process start;
        String[] split;
        String str = "";
        Process process = null;
        r1 = null;
        InputStream inputStream3 = null;
        Process process2 = null;
        try {
            try {
                start = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            } catch (IOException unused) {
            }
        } catch (IOException unused2) {
            inputStream2 = null;
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            inputStream3 = start.getInputStream();
            byte[] bArr = new byte[1024];
            String str2 = "";
            while (inputStream3.read(bArr) != -1) {
                str2 = str2 + new String(bArr).trim();
            }
            split = str2.split("\n");
        } catch (IOException unused3) {
            inputStream2 = inputStream3;
            process2 = start;
            if (process2 != null) {
                process2.destroy();
            }
            if (inputStream2 != null) {
                inputStream2.close();
            }
            return str;
        } catch (Throwable th2) {
            th = th2;
            inputStream = inputStream3;
            process = start;
            if (process != null) {
                process.destroy();
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
        if (split != null && split.length >= 1) {
            int length = split.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String parseCpuInfo = parseCpuInfo(split[i]);
                if (parseCpuInfo != null) {
                    str = parseCpuInfo;
                    break;
                }
                i++;
            }
            start.destroy();
            inputStream3.close();
            return str;
        }
        start.destroy();
        try {
            inputStream3.close();
        } catch (IOException unused5) {
        }
        return "";
    }

    private static String parseCpuInfo(String str) {
        String[] split;
        String str2;
        String str3;
        if (str != null && (split = str.split(":")) != null && split.length > 1 && (str2 = split[0]) != null) {
            if (str2.startsWith("Processor")) {
                String str4 = split[1];
                if (str4 == null) {
                    return null;
                }
                return str4.replaceAll(" Processor ", " ").trim();
            }
            if (!split[0].startsWith("vendor_id") || (str3 = split[1]) == null) {
                return null;
            }
            return str3.trim();
        }
        return null;
    }

    public static boolean isValidEventName(String str, int i) {
        int length;
        return str != null && (length = str.trim().length()) >= 1 && length <= i;
    }

    public static String truncateString(String str, int i) {
        if (str == null) {
            return null;
        }
        return str.length() > i ? str.substring(0, i) : str;
    }

    public static String truncateWebRequest(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf("?");
        if (indexOf < 0 || 250 < indexOf) {
            indexOf = 250;
        }
        return str.length() > indexOf ? str.substring(0, indexOf) : str;
    }

    public static int parseInt(String str, String str2, int i, int i2, int i3, boolean z) {
        if (str2 != null && !str2.isEmpty()) {
            try {
                int parseInt = Integer.parseInt(str2);
                if (parseInt < i) {
                    if (Global.DEBUG) {
                        zlogD(LOGTAG, String.format("%s value of %s is not within the range of %s and %s", str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
                    }
                    if (!z) {
                        return i;
                    }
                } else {
                    if (parseInt <= i2) {
                        return parseInt;
                    }
                    if (Global.DEBUG) {
                        zlogD(LOGTAG, String.format("%s value of %s is not within the range of %s and %s", str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
                    }
                    if (!z) {
                        return i2;
                    }
                }
            } catch (NumberFormatException e) {
                if (Global.DEBUG) {
                    zlogE(LOGTAG, str, e);
                }
            }
        }
        return i3;
    }

    public static int parseInt(String str, String str2, int i, int i2, int i3) {
        return parseInt(str, str2, i, i2, i3, false);
    }

    public static int parseInt(Map<String, String> map, String str, int i, int i2, int i3, boolean z) {
        return parseInt(str, map.get(str), i, i2, i3, z);
    }

    public static int parseInt(Map<String, String> map, String str, int i, int i2, int i3) {
        return parseInt(str, map.get(str), i, i2, i3);
    }

    public static Long parseLong(String str, String str2, long j, long j2) {
        if (str2 == null) {
            return null;
        }
        try {
            Long valueOf = Long.valueOf(str2.trim());
            if (valueOf.longValue() >= j && valueOf.longValue() <= j2) {
                return valueOf;
            }
            if (Global.DEBUG) {
                zlogD(LOGTAG, String.format("%s value of %s is not within the range of %s and %s", str, str2, Long.valueOf(j), Long.valueOf(j2)));
            }
            return null;
        } catch (NumberFormatException e) {
            if (Global.DEBUG) {
                zlogE(LOGTAG, str, e);
            }
            return null;
        }
    }

    public static Float parseFloat(String str, String str2, float f, float f2) {
        Float f3;
        if (str2 == null) {
            return null;
        }
        try {
            f3 = Float.valueOf(str2.trim());
            f3.floatValue();
        } catch (NumberFormatException e) {
            if (Global.DEBUG) {
                zlogE(LOGTAG, str, e);
            }
            f3 = null;
        }
        if (f3 == null || (f3.floatValue() >= f && f3.floatValue() <= f2)) {
            return f3;
        }
        if (!Global.DEBUG) {
            return null;
        }
        zlogD(LOGTAG, String.format("%s value of %s is not within the range of %s and %s", str, str2, Float.valueOf(f), Float.valueOf(f2)));
        return null;
    }

    public static byte[] readStream(InputStream inputStream) {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static boolean isIsolatedProcess() {
        return Process.isIsolated();
    }

    public static String urlEncode(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            if (Global.DEBUG) {
                zlogE(LOGTAG, e.toString());
            }
            return str.replaceAll("&", "%26").replaceAll("=", "%3D");
        }
    }

    public static Map<String, String> parseKeyValueString(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("&")) {
            String[] split = str2.split("=");
            if (split.length != 2) {
                return null;
            }
            hashMap.put(split[0], split[1]);
        }
        return hashMap;
    }

    public static void zlogD(String str, String str2) {
        String str3 = getThreadId() + str2;
        int length = (str3.length() - 1) / 4000;
        int i = 0;
        while (i < length) {
            int i2 = i * 4000;
            i++;
            Log.d(str, str3.substring(i2, i * 4000));
        }
        Log.d(str, str3.substring(i * 4000));
    }

    public static void devLog(String str, String str2) {
        if (Global.DEBUG) {
            zlogD(str, str2);
        }
    }

    public static void devLog(String str, String str2, Throwable th) {
        if (Global.DEBUG) {
            zlogD(str, str2, th);
        }
    }

    public static void zlogD(String str, String str2, Throwable th) {
        Log.d(str, getThreadId() + str2, th);
    }

    public static void zlogE(String str, String str2) {
        Log.e(str, getThreadId() + str2);
    }

    public static void zlogE(String str, String str2, Throwable th) {
        Log.e(str, getThreadId() + str2, th);
    }

    public static void zlogW(String str, String str2) {
        Log.w(str, getThreadId() + str2);
    }

    public static void zlogI(String str, String str2) {
        Log.i(str, getThreadId() + str2);
    }

    private static String getThreadId() {
        return String.format("#%d.", Long.valueOf(getCurrentThreadId()));
    }

    public static long getThreadId(Thread thread) {
        long threadId;
        if (Build.VERSION.SDK_INT >= 36) {
            threadId = thread.threadId();
            return threadId;
        }
        return thread.getId();
    }

    public static long getCurrentThreadId() {
        long threadId;
        if (Build.VERSION.SDK_INT >= 36) {
            threadId = Thread.currentThread().threadId();
            return threadId;
        }
        return Thread.currentThread().getId();
    }
}
