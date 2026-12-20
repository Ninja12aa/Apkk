package com.huawei.hms.framework.common;

import B.l;
import Dc.a;
import android.annotation.SuppressLint;
import android.support.v4.media.session.c;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.util.Arrays;
import java.util.IllegalFormatException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ExtLogger f22875a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f22876b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f22877c = 2;

    public static class ThrowableWrapper extends Throwable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Throwable f22879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Throwable f22880c;

        private ThrowableWrapper(Throwable th) {
            this.f22880c = th;
            StackTraceElement[] stackTrace = th.getStackTrace();
            int i10 = ((th instanceof IOException) || (th instanceof JSONException)) ? 8 : 20;
            if (stackTrace.length > i10) {
                setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTrace, i10));
            } else {
                setStackTrace(stackTrace);
            }
            setMessage(StringUtils.anonymizeMessage(th.getMessage()));
        }

        public static void access$100(ThrowableWrapper throwableWrapper, Throwable th) {
            synchronized (throwableWrapper) {
                throwableWrapper.f22879b = th;
            }
        }

        @Override // java.lang.Throwable
        public synchronized Throwable getCause() {
            Throwable th;
            th = this.f22879b;
            if (th == this) {
                th = null;
            }
            return th;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.f22878a;
        }

        public void setMessage(String str) {
            this.f22878a = str;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th = this.f22880c;
            if (th == null) {
                return "";
            }
            String name = th.getClass().getName();
            if (this.f22878a == null) {
                return name;
            }
            String strConcat = name.concat(": ");
            if (this.f22878a.startsWith(strConcat)) {
                return this.f22878a;
            }
            StringBuilder sbN = c.n(strConcat);
            sbN.append(this.f22878a);
            return sbN.toString();
        }
    }

    public static String a(int i10, String str) {
        if (TextUtils.isEmpty(str)) {
            return b(i10);
        }
        String strB = b(i10);
        return TextUtils.isEmpty(strB) ? str : a.l(strB, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, str);
    }

    public static String b(int i10) {
        if (!Log.isLoggable("NK_", 3)) {
            int i11 = i10 + 1;
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace.length <= i11) {
                return "";
            }
            StackTraceElement stackTraceElement = stackTrace[i11];
            return Thread.currentThread().getName() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + stackTraceElement.getClassName().replace("com.huawei.hms.network.", "").replace("com.huawei.hms.framework.", "") + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + stackTraceElement.getLineNumber();
        }
        int i12 = i10 + 1;
        StackTraceElement[] stackTrace2 = Thread.currentThread().getStackTrace();
        if (stackTrace2.length <= i12) {
            return "";
        }
        StackTraceElement stackTraceElement2 = stackTrace2[i12];
        return Thread.currentThread().getName() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + stackTraceElement2.getFileName() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + stackTraceElement2.getClassName() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + stackTraceElement2.getMethodName() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + stackTraceElement2.getLineNumber();
    }

    public static Throwable c(Throwable th) {
        if (isLoggable(3)) {
            return th;
        }
        if (th == null) {
            return null;
        }
        ThrowableWrapper throwableWrapper = new ThrowableWrapper(th);
        Throwable cause = th.getCause();
        ThrowableWrapper throwableWrapper2 = throwableWrapper;
        while (cause != null) {
            ThrowableWrapper throwableWrapper3 = new ThrowableWrapper(cause);
            ThrowableWrapper.access$100(throwableWrapper2, throwableWrapper3);
            cause = cause.getCause();
            throwableWrapper2 = throwableWrapper3;
        }
        return throwableWrapper;
    }

    @SuppressLint({"LogTagMismatch"})
    public static void d(String str, Object obj) {
        println(3, str, obj);
    }

    @SuppressLint({"LogTagMismatch"})
    public static void d(String str, String str2, Object... objArr) {
        println(3, str, str2, objArr);
    }

    public static void e(String str, Object obj) {
        println(6, str, obj);
    }

    public static void e(String str, String str2, Throwable th) {
        if (6 < f22877c) {
            return;
        }
        ExtLogger extLogger = f22875a;
        if (extLogger != null) {
            extLogger.e(l.k("NetworkSdk_", str), a(5, str2), c(th));
        }
        if (f22876b) {
            Log.e(l.k("NK_", str), a(5, str2), c(th));
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        println(6, str, str2, objArr);
    }

    public static void f(int i10, String str, String str2) {
        if (i10 < f22877c) {
            return;
        }
        if (f22875a != null && i10 >= 3) {
            String strK = l.k("NetworkSdk_", str);
            String strA = a(7, str2);
            if (i10 == 2) {
                f22875a.v(strK, strA);
            } else if (i10 == 3) {
                f22875a.d(strK, strA);
            } else if (i10 == 4) {
                f22875a.i(strK, strA);
            } else if (i10 == 5) {
                f22875a.w(strK, strA);
            } else if (i10 == 6) {
                f22875a.e(strK, strA);
            }
        }
        if (f22876b && isLoggable(i10)) {
            Log.println(i10, l.k("NK_", str), a(7, str2));
        }
    }

    @SuppressLint({"LogTagMismatch"})
    public static void i(String str, Object obj) {
        println(4, str, obj);
    }

    @SuppressLint({"LogTagMismatch"})
    public static void i(String str, String str2, Object... objArr) {
        println(4, str, str2, objArr);
    }

    public static boolean isLoggable(int i10) {
        return Log.isLoggable("NK_", i10);
    }

    public static void println(int i10, String str, Object obj) {
        if (i10 < 3) {
            return;
        }
        f(i10, str, obj == null ? "null" : obj.toString());
    }

    public static void println(int i10, String str, String str2, Object... objArr) {
        if (i10 < 3) {
            return;
        }
        if (str2 == null) {
            Log.w("NK_Logger", "format is null, not log");
            return;
        }
        try {
            f(i10, str, StringUtils.format(str2, objArr));
        } catch (IllegalFormatException e10) {
            w("NK_Logger", "log format error".concat(str2), e10);
        }
    }

    public static void setExtLogger(ExtLogger extLogger, boolean z10) {
        f22875a = extLogger;
        f22876b = z10;
        i("NK_Logger", "logger = " + extLogger + z10);
    }

    public static void setLogEnableLevel(int i10) {
        f22877c = i10;
        Log.i("NK_Logger", "setLogEnableLevel: " + i10);
    }

    public static void v(String str, Object obj) {
        println(2, str, obj);
    }

    public static void v(String str, String str2, Object... objArr) {
        println(2, str, str2, objArr);
    }

    public static void w(String str, Object obj) {
        println(5, str, obj);
    }

    public static void w(String str, String str2, Throwable th) {
        if (5 < f22877c) {
            return;
        }
        ExtLogger extLogger = f22875a;
        if (extLogger != null) {
            extLogger.w(l.k("NetworkSdk_", str), a(5, str2), c(th));
        }
        if (f22876b) {
            Log.w(l.k("NK_", str), a(5, str2), c(th));
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        println(5, str, str2, objArr);
    }
}
