package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class V {

    /* renamed from: i, reason: collision with root package name */
    public static volatile V f9014i;
    public static final AutoClosableReentrantLock j = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Context f9015a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryAndroidOptions f9016b;

    /* renamed from: c, reason: collision with root package name */
    public final Q f9017c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f9018d;

    /* renamed from: e, reason: collision with root package name */
    public final G1.p f9019e;

    /* renamed from: f, reason: collision with root package name */
    public final R4.s f9020f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.protocol.l f9021g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f9022h;

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, io.sentry.protocol.l] */
    /* JADX WARN: Type inference failed for: r1v17, types: [R4.s, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public V(Context context, SentryAndroidOptions sentryAndroidOptions) {
        String str;
        G1.p pVar;
        ApplicationInfo applicationInfo;
        PackageInfo f2;
        R4.s sVar;
        ActivityManager.MemoryInfo d6;
        Bundle bundle;
        PackageInfo f6;
        PackageManager packageManager;
        boolean z3;
        this.f9015a = context;
        this.f9016b = sentryAndroidOptions;
        this.f9017c = new Q(sentryAndroidOptions.getLogger());
        io.sentry.android.core.internal.util.f.f9266c.a();
        ?? obj = new Object();
        obj.f10139H = "Android";
        obj.f10140L = Build.VERSION.RELEASE;
        obj.f10142Q = Build.DISPLAY;
        ILogger logger = sentryAndroidOptions.getLogger();
        String property = System.getProperty("os.version");
        File file = new File("/proc/version");
        if (file.canRead()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String readLine = bufferedReader.readLine();
                    bufferedReader.close();
                    property = readLine;
                } finally {
                }
            } catch (IOException e5) {
                logger.E(SentryLevel.ERROR, "Exception while attempting to read kernel information", e5);
            }
        }
        if (property != null) {
            obj.f10143X = property;
        }
        if (sentryAndroidOptions.isEnableRootCheck()) {
            obj.f10144Y = Boolean.valueOf(new io.sentry.android.core.internal.util.j(this.f9015a, sentryAndroidOptions.getLogger(), this.f9017c).a());
        }
        this.f9021g = obj;
        this.f9018d = this.f9017c.b();
        ILogger logger2 = sentryAndroidOptions.getLogger();
        boolean z4 = false;
        try {
            f6 = P.f(context, this.f9017c);
            packageManager = context.getPackageManager();
        } catch (IllegalArgumentException unused) {
            str = null;
        }
        if (f6 != null && packageManager != null) {
            str = f6.packageName;
            try {
                String installerPackageName = packageManager.getInstallerPackageName(str);
                if (installerPackageName == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pVar = new G1.p(installerPackageName, z3);
            } catch (IllegalArgumentException unused2) {
                logger2.r(SentryLevel.DEBUG, "%s package isn't installed.", str);
                pVar = null;
                this.f9019e = pVar;
                Q q6 = this.f9017c;
                q6.getClass();
                if (Build.VERSION.SDK_INT >= 33) {
                }
                f2 = P.f(context, q6);
                if (f2 != null) {
                }
                this.f9020f = sVar;
                d6 = P.d(context, sentryAndroidOptions.getLogger());
                if (d6 != null) {
                }
            }
            this.f9019e = pVar;
            Q q62 = this.f9017c;
            q62.getClass();
            if (Build.VERSION.SDK_INT >= 33) {
                applicationInfo = (ApplicationInfo) P.f8964d.a(context);
            } else {
                applicationInfo = (ApplicationInfo) P.f8965e.a(context);
            }
            f2 = P.f(context, q62);
            if (f2 != null) {
                String[] strArr = f2.splitNames;
                if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                    z4 = bundle.getBoolean("com.android.vending.splits.required");
                }
                ?? obj2 = new Object();
                obj2.f3989a = z4;
                obj2.f3990b = strArr;
                sVar = obj2;
            } else {
                sVar = null;
            }
            this.f9020f = sVar;
            d6 = P.d(context, sentryAndroidOptions.getLogger());
            if (d6 != null) {
                this.f9022h = Long.valueOf(d6.totalMem);
                return;
            } else {
                this.f9022h = null;
                return;
            }
        }
        pVar = null;
        this.f9019e = pVar;
        Q q622 = this.f9017c;
        q622.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
        }
        f2 = P.f(context, q622);
        if (f2 != null) {
        }
        this.f9020f = sVar;
        d6 = P.d(context, sentryAndroidOptions.getLogger());
        if (d6 != null) {
        }
    }

    public static Float b(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, "Error getting device battery level.", th);
            return null;
        }
    }

    public static V c(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (f9014i == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = j;
            autoClosableReentrantLock.a();
            try {
                if (f9014i == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    f9014i = new V(context, sentryAndroidOptions);
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return f9014i;
    }

    public static Boolean d(Intent intent, SentryOptions sentryOptions) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z3 = true;
            if (intExtra != 1 && intExtra != 2) {
                z3 = false;
            }
            return Boolean.valueOf(z3);
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, "Error getting device charging state.", th);
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:1|(1:3)|4|(3:5|6|7)|(1:(22:10|(3:142|143|144)|12|(1:14)|15|16|17|(1:19)|20|21|22|(2:24|(2:26|(10:28|29|(3:129|130|131)|31|(1:33)|34|(1:36)|37|(11:41|(6:43|44|45|(2:47|48)|50|48)|53|(1:(1:56)(1:125))(1:126)|57|(1:60)|61|(7:63|64|65|66|67|68|69)|(7:77|78|79|(4:(1:82)(1:119)|83|(3:85|(1:(1:113)(2:116|95))(2:87|88)|89)|117)(1:120)|118|112|(6:99|100|101|102|103|104))|122|(1:124))|127)))|135|29|(0)|31|(0)|34|(0)|37|(12:39|41|(0)|53|(0)(0)|57|(1:60)|61|(0)|(0)|122|(0))|127)(1:148))(1:151)|149|(0)|12|(0)|15|16|17|(0)|20|21|22|(0)|135|29|(0)|31|(0)|34|(0)|37|(0)|127|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x00db, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x00dc, code lost:
    
        r2.getLogger().C(io.sentry.SentryLevel.ERROR, r8, "Error getting the device's boot time.", new java.lang.Object[0]);
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x00a1, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x00a2, code lost:
    
        r8.E(io.sentry.SentryLevel.ERROR, "Error getting DisplayMetrics.", r9);
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x027a, code lost:
    
        r14 = new android.os.StatFs(r4.getPath());
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0239  */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.sentry.protocol.f, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final io.sentry.protocol.f a(boolean z3, boolean z4) {
        io.sentry.protocol.e eVar;
        Boolean bool;
        DisplayMetrics displayMetrics;
        TimeZone timeZone;
        String str;
        ArrayList a6;
        boolean isCollectExternalStorageContext;
        Intent i6;
        int i7;
        Boolean bool2;
        ActivityManager.MemoryInfo d6;
        File dataDirectory;
        Long l4;
        File file;
        String str2;
        Long l6;
        Long l7;
        Float f2;
        int intExtra;
        int i8;
        String str3;
        Context context = this.f9015a;
        ?? obj = new Object();
        obj.f10081L = Build.MANUFACTURER;
        obj.f10082M = Build.BRAND;
        SentryAndroidOptions sentryAndroidOptions = this.f9016b;
        obj.f10083Q = P.c(sentryAndroidOptions.getLogger());
        obj.f10084X = Build.MODEL;
        obj.f10085Y = Build.ID;
        obj.f10086Z = Build.SUPPORTED_ABIS;
        Q q6 = this.f9017c;
        q6.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            StringBuilder sb = new StringBuilder();
            str3 = Build.SOC_MANUFACTURER;
            sb.append(str3);
            sb.append(" ");
            sb.append(Build.SOC_MODEL);
            obj.f10078A0 = sb.toString();
        }
        Long l8 = null;
        try {
            i8 = context.getResources().getConfiguration().orientation;
            try {
            } catch (Throwable th) {
                th = th;
                eVar = null;
                sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting device orientation.", th);
                obj.f10090d0 = eVar;
                bool = this.f9018d;
                if (bool != null) {
                }
                ILogger logger = sentryAndroidOptions.getLogger();
                displayMetrics = context.getResources().getDisplayMetrics();
                if (displayMetrics != null) {
                }
                Date date = new Date(System.currentTimeMillis() - SystemClock.elapsedRealtime());
                obj.f10103r0 = date;
                if (Build.VERSION.SDK_INT >= 33) {
                }
                timeZone = TimeZone.getDefault();
                obj.f10104s0 = timeZone;
                if (obj.t0 == null) {
                }
                Locale locale = Locale.getDefault();
                if (obj.f10105u0 == null) {
                }
                a6 = io.sentry.android.core.internal.util.f.f9266c.a();
                if (!a6.isEmpty()) {
                }
                obj.f10092f0 = this.f9022h;
                if (z3) {
                }
                return obj;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                eVar = null;
                if (eVar == null) {
                    try {
                        sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", new Object[0]);
                        eVar = null;
                    } catch (Throwable th3) {
                        th = th3;
                        sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting device orientation.", th);
                        obj.f10090d0 = eVar;
                        bool = this.f9018d;
                        if (bool != null) {
                        }
                        ILogger logger2 = sentryAndroidOptions.getLogger();
                        displayMetrics = context.getResources().getDisplayMetrics();
                        if (displayMetrics != null) {
                        }
                        Date date2 = new Date(System.currentTimeMillis() - SystemClock.elapsedRealtime());
                        obj.f10103r0 = date2;
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                        timeZone = TimeZone.getDefault();
                        obj.f10104s0 = timeZone;
                        if (obj.t0 == null) {
                        }
                        Locale locale2 = Locale.getDefault();
                        if (obj.f10105u0 == null) {
                        }
                        a6 = io.sentry.android.core.internal.util.f.f9266c.a();
                        if (!a6.isEmpty()) {
                        }
                        obj.f10092f0 = this.f9022h;
                        if (z3) {
                        }
                        return obj;
                    }
                }
                obj.f10090d0 = eVar;
                bool = this.f9018d;
                if (bool != null) {
                    obj.f10091e0 = bool;
                }
                ILogger logger22 = sentryAndroidOptions.getLogger();
                displayMetrics = context.getResources().getDisplayMetrics();
                if (displayMetrics != null) {
                    obj.f10099n0 = Integer.valueOf(displayMetrics.widthPixels);
                    obj.f10100o0 = Integer.valueOf(displayMetrics.heightPixels);
                    obj.f10101p0 = Float.valueOf(displayMetrics.density);
                    obj.f10102q0 = Integer.valueOf(displayMetrics.densityDpi);
                }
                Date date22 = new Date(System.currentTimeMillis() - SystemClock.elapsedRealtime());
                obj.f10103r0 = date22;
                if (Build.VERSION.SDK_INT >= 33) {
                    LocaleList locales = context.getResources().getConfiguration().getLocales();
                    if (!locales.isEmpty()) {
                        Locale locale3 = locales.get(0);
                        if (locale3.getUnicodeLocaleType("tz") != null) {
                            timeZone = Calendar.getInstance(locale3).getTimeZone();
                            obj.f10104s0 = timeZone;
                            if (obj.t0 == null) {
                                try {
                                    str = AbstractC1105b0.a(context);
                                } catch (Throwable th4) {
                                    sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting installationId.", th4);
                                    str = null;
                                }
                                obj.t0 = str;
                            }
                            Locale locale22 = Locale.getDefault();
                            if (obj.f10105u0 == null) {
                                obj.f10105u0 = locale22.toString();
                            }
                            a6 = io.sentry.android.core.internal.util.f.f9266c.a();
                            if (!a6.isEmpty()) {
                                obj.f10109y0 = Double.valueOf(((Integer) Collections.max(a6)).doubleValue());
                                obj.f10108x0 = Integer.valueOf(a6.size());
                            }
                            obj.f10092f0 = this.f9022h;
                            if (z3 && sentryAndroidOptions.isCollectAdditionalContext()) {
                                isCollectExternalStorageContext = sentryAndroidOptions.isCollectExternalStorageContext();
                                i6 = P.i(context, q6, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null);
                                if (i6 != null) {
                                    obj.f10087a0 = b(i6, sentryAndroidOptions);
                                    obj.f10088b0 = d(i6, sentryAndroidOptions);
                                    try {
                                        intExtra = i6.getIntExtra("temperature", -1);
                                    } catch (Throwable th5) {
                                        sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting battery temperature.", th5);
                                    }
                                    if (intExtra != -1) {
                                        f2 = Float.valueOf(intExtra / 10.0f);
                                        obj.f10107w0 = f2;
                                    }
                                    f2 = null;
                                    obj.f10107w0 = f2;
                                }
                                i7 = U.f9007a[sentryAndroidOptions.getConnectionStatusProvider().i().ordinal()];
                                if (i7 == 1) {
                                    if (i7 != 2) {
                                        bool2 = null;
                                    } else {
                                        bool2 = Boolean.TRUE;
                                    }
                                } else {
                                    bool2 = Boolean.FALSE;
                                }
                                obj.f10089c0 = bool2;
                                d6 = P.d(context, sentryAndroidOptions.getLogger());
                                if (d6 != null && z4) {
                                    obj.f10093g0 = Long.valueOf(d6.availMem);
                                    obj.f10094i0 = Boolean.valueOf(d6.lowMemory);
                                }
                                dataDirectory = Environment.getDataDirectory();
                                if (dataDirectory != null) {
                                    StatFs statFs = new StatFs(dataDirectory.getPath());
                                    try {
                                        l6 = Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
                                    } catch (Throwable th6) {
                                        sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting total internal storage amount.", th6);
                                        l6 = null;
                                    }
                                    obj.f10095j0 = l6;
                                    try {
                                        l7 = Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
                                    } catch (Throwable th7) {
                                        sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting unused internal storage amount.", th7);
                                        l7 = null;
                                    }
                                    obj.f10096k0 = l7;
                                }
                                if (isCollectExternalStorageContext) {
                                    File externalFilesDir = context.getExternalFilesDir(null);
                                    try {
                                        File[] externalFilesDirs = context.getExternalFilesDirs(null);
                                        if (externalFilesDirs != null) {
                                            if (externalFilesDir != null) {
                                                str2 = externalFilesDir.getAbsolutePath();
                                            } else {
                                                str2 = null;
                                            }
                                            int length = externalFilesDirs.length;
                                            for (int i9 = 0; i9 < length; i9++) {
                                                file = externalFilesDirs[i9];
                                                if (file != null) {
                                                    if (str2 == null || str2.isEmpty() || !file.getAbsolutePath().contains(str2)) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "Not possible to read getExternalFilesDirs", new Object[0]);
                                        }
                                        file = null;
                                    } catch (Throwable unused) {
                                        sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "Not possible to read external files directory", new Object[0]);
                                    }
                                    StatFs statFs2 = null;
                                    if (statFs2 != null) {
                                        try {
                                            l4 = Long.valueOf(statFs2.getBlockCountLong() * statFs2.getBlockSizeLong());
                                        } catch (Throwable th8) {
                                            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting total external storage amount.", th8);
                                            l4 = null;
                                        }
                                        obj.f10097l0 = l4;
                                        try {
                                            l8 = Long.valueOf(statFs2.getAvailableBlocksLong() * statFs2.getBlockSizeLong());
                                        } catch (Throwable th9) {
                                            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting unused external storage amount.", th9);
                                        }
                                        obj.f10098m0 = l8;
                                    }
                                }
                                if (obj.f10106v0 == null) {
                                    obj.f10106v0 = sentryAndroidOptions.getConnectionStatusProvider().p();
                                }
                            }
                            return obj;
                        }
                    }
                }
                timeZone = TimeZone.getDefault();
                obj.f10104s0 = timeZone;
                if (obj.t0 == null) {
                }
                Locale locale222 = Locale.getDefault();
                if (obj.f10105u0 == null) {
                }
                a6 = io.sentry.android.core.internal.util.f.f9266c.a();
                if (!a6.isEmpty()) {
                }
                obj.f10092f0 = this.f9022h;
                if (z3) {
                    isCollectExternalStorageContext = sentryAndroidOptions.isCollectExternalStorageContext();
                    i6 = P.i(context, q6, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null);
                    if (i6 != null) {
                    }
                    i7 = U.f9007a[sentryAndroidOptions.getConnectionStatusProvider().i().ordinal()];
                    if (i7 == 1) {
                    }
                    obj.f10089c0 = bool2;
                    d6 = P.d(context, sentryAndroidOptions.getLogger());
                    if (d6 != null) {
                        obj.f10093g0 = Long.valueOf(d6.availMem);
                        obj.f10094i0 = Boolean.valueOf(d6.lowMemory);
                    }
                    dataDirectory = Environment.getDataDirectory();
                    if (dataDirectory != null) {
                    }
                    if (isCollectExternalStorageContext) {
                    }
                    if (obj.f10106v0 == null) {
                    }
                }
                return obj;
            }
            eVar = io.sentry.protocol.e.LANDSCAPE;
        } else {
            eVar = io.sentry.protocol.e.PORTRAIT;
        }
        if (eVar == null) {
        }
        obj.f10090d0 = eVar;
        bool = this.f9018d;
        if (bool != null) {
        }
        ILogger logger222 = sentryAndroidOptions.getLogger();
        displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
        }
        Date date222 = new Date(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        obj.f10103r0 = date222;
        if (Build.VERSION.SDK_INT >= 33) {
        }
        timeZone = TimeZone.getDefault();
        obj.f10104s0 = timeZone;
        if (obj.t0 == null) {
        }
        Locale locale2222 = Locale.getDefault();
        if (obj.f10105u0 == null) {
        }
        a6 = io.sentry.android.core.internal.util.f.f9266c.a();
        if (!a6.isEmpty()) {
        }
        obj.f10092f0 = this.f9022h;
        if (z3) {
        }
        return obj;
    }
}
