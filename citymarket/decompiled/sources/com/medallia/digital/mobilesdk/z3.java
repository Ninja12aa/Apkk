package com.medallia.digital.mobilesdk;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes3.dex */
final class z3 implements l8 {

    /* renamed from: d, reason: collision with root package name */
    private static final String f24816d = "com.medallia.digital";

    /* renamed from: e, reason: collision with root package name */
    private static final int f24817e = 3;

    /* renamed from: f, reason: collision with root package name */
    protected static z3 f24818f;

    /* renamed from: c, reason: collision with root package name */
    private b f24821c;

    /* renamed from: b, reason: collision with root package name */
    private MDLogLevel f24820b = MDLogLevel.OFF;

    /* renamed from: a, reason: collision with root package name */
    private final SimpleDateFormat f24819a = new SimpleDateFormat("dd-MM HH:mm:ss.SSS", Locale.US);

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24822a;

        static {
            int[] iArr = new int[MDLogLevel.values().length];
            f24822a = iArr;
            try {
                iArr[MDLogLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24822a[MDLogLevel.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24822a[MDLogLevel.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24822a[MDLogLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24822a[MDLogLevel.FATAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    protected interface b {
        void a(String str);
    }

    private z3() {
    }

    protected static z3 a() {
        if (f24818f == null) {
            f24818f = new z3();
        }
        return f24818f;
    }

    private void c(MDLogLevel mDLogLevel, String str) {
        int i10 = a.f24822a[mDLogLevel.ordinal()];
        if (i10 == 1) {
            Log.d(f24816d, str);
            return;
        }
        if (i10 == 2) {
            Log.i(f24816d, str);
            return;
        }
        if (i10 == 3) {
            Log.w(f24816d, str);
        } else if (i10 == 4) {
            Log.e(f24816d, str);
        } else {
            if (i10 != 5) {
                return;
            }
            Log.wtf(f24816d, str);
        }
    }

    public static void d(String str) {
        a().b(MDLogLevel.FATAL, str);
    }

    public static void e(String str) {
        a().b(MDLogLevel.INFO, str);
    }

    public static void f(String str) {
        a().b(MDLogLevel.WARN, str);
    }

    protected MDLogLevel b() {
        return this.f24820b;
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        a(z3.class.getSimpleName());
        f24818f = null;
    }

    private String a(MDLogLevel mDLogLevel, String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[3];
        return String.format(Locale.US, "%s [%s][%s][%s:%d]%s> %s", this.f24819a.format(new Date()), mDLogLevel.toString(), Thread.currentThread(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()), stackTraceElement.getMethodName(), str);
    }

    private void b(MDLogLevel mDLogLevel, String str) {
        if (this.f24820b.equals(MDLogLevel.OFF) || this.f24820b.getLevel() < mDLogLevel.getLevel()) {
            return;
        }
        String a10 = a(mDLogLevel, str);
        c(mDLogLevel, a10);
        b bVar = this.f24821c;
        if (bVar != null) {
            bVar.a(a10);
        }
    }

    public static void c(String str) {
        a().b(MDLogLevel.ERROR, str);
    }

    public static void b(String str) {
        a().b(MDLogLevel.DEBUG, str);
    }

    protected void a(MDLogLevel mDLogLevel) {
        this.f24820b = mDLogLevel;
    }

    protected void a(b bVar) {
        this.f24821c = bVar;
    }

    public static void a(String str) {
        a().b(MDLogLevel.DEBUG, "Clear and Disconnect - " + str);
    }
}
