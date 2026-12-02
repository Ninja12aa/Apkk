package io.sentry.android.core.internal.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.Q;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: g, reason: collision with root package name */
    public static final Charset f9279g = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    public final Context f9280a;

    /* renamed from: b, reason: collision with root package name */
    public final Q f9281b;

    /* renamed from: c, reason: collision with root package name */
    public final ILogger f9282c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f9283d;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f9284e;

    /* renamed from: f, reason: collision with root package name */
    public final Runtime f9285f;

    public j(Context context, ILogger iLogger, Q q6) {
        Runtime runtime = Runtime.getRuntime();
        this.f9280a = context;
        io.sentry.util.a.s("The BuildInfoProvider is required.", q6);
        this.f9281b = q6;
        io.sentry.util.a.s("The Logger is required.", iLogger);
        this.f9282c = iLogger;
        this.f9283d = new String[]{"/sbin/su", "/data/local/xbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/bin/su", "/system/app/Superuser.apk", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu"};
        this.f9284e = new String[]{"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su"};
        io.sentry.util.a.s("The Runtime is required.", runtime);
        this.f9285f = runtime;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x008e, code lost:
    
        if (0 == 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0091, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x007f, code lost:
    
        r2.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x007d, code lost:
    
        if (0 == 0) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        boolean z3;
        boolean z4;
        Process exec;
        BufferedReader bufferedReader;
        this.f9281b.getClass();
        String str = Build.TAGS;
        if (str != null && str.contains("test-keys")) {
            return true;
        }
        String[] strArr = this.f9283d;
        int length = strArr.length;
        int i6 = 0;
        while (true) {
            ILogger iLogger = this.f9282c;
            if (i6 < length) {
                String str2 = strArr[i6];
                try {
                } catch (RuntimeException e5) {
                    iLogger.C(SentryLevel.ERROR, e5, "Error when trying to check if root file %s exists.", str2);
                }
                if (new File(str2).exists()) {
                    return true;
                }
                i6++;
            } else {
                Process process = null;
                try {
                    try {
                        try {
                            exec = this.f9285f.exec(new String[]{"/system/xbin/which", "su"});
                            bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream(), f9279g));
                        } catch (IOException unused) {
                            iLogger.r(SentryLevel.DEBUG, "SU isn't found on this Device.", new Object[0]);
                        }
                    } catch (Throwable th) {
                        iLogger.E(SentryLevel.DEBUG, "Error when trying to check if SU exists.", th);
                    }
                    try {
                        if (bufferedReader.readLine() != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        bufferedReader.close();
                        exec.destroy();
                        if (z3) {
                            return true;
                        }
                        io.sentry.util.a.s("The ILogger object is required.", iLogger);
                        PackageManager packageManager = this.f9280a.getPackageManager();
                        if (packageManager != null) {
                            for (String str3 : this.f9284e) {
                                try {
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        packageManager.getPackageInfo(str3, PackageManager.PackageInfoFlags.of(0L));
                                    } else {
                                        packageManager.getPackageInfo(str3, 0);
                                    }
                                    z4 = true;
                                    if (!z4) {
                                        return true;
                                    }
                                    return false;
                                } catch (PackageManager.NameNotFoundException unused2) {
                                }
                            }
                        }
                        z4 = false;
                        if (!z4) {
                        }
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    if (0 != 0) {
                        process.destroy();
                    }
                    throw th4;
                }
            }
        }
    }
}
