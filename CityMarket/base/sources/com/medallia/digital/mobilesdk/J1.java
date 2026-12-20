package com.medallia.digital.mobilesdk;

import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class J1 implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f23884d = "com.medallia.digital";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f23885e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static J1 f23886f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f23889c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MDLogLevel f23888b = MDLogLevel.OFF;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SimpleDateFormat f23887a = new SimpleDateFormat("dd-MM HH:mm:ss.SSS", Locale.US);

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23890a;

        static {
            int[] iArr = new int[MDLogLevel.values().length];
            f23890a = iArr;
            try {
                iArr[MDLogLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23890a[MDLogLevel.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23890a[MDLogLevel.WARN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23890a[MDLogLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23890a[MDLogLevel.FATAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface b {
        void a(String str);
    }

    private J1() {
    }

    public static J1 a() {
        if (f23886f == null) {
            f23886f = new J1();
        }
        return f23886f;
    }

    private String a(MDLogLevel mDLogLevel, String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[3];
        return String.format(Locale.US, "%s [%s][%s][%s:%d]%s> %s", this.f23887a.format(new Date()), mDLogLevel.toString(), Thread.currentThread(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()), stackTraceElement.getMethodName(), str);
    }

    public static void a(String str) {
        a().b(MDLogLevel.DEBUG, B.l.k("Clear and Disconnect - ", str));
    }

    private void b(MDLogLevel mDLogLevel, String str) {
        if (this.f23888b.equals(MDLogLevel.OFF) || this.f23888b.getLevel() < mDLogLevel.getLevel()) {
            return;
        }
        String strA = a(mDLogLevel, str);
        c(mDLogLevel, strA);
        b bVar = this.f23889c;
        if (bVar != null) {
            bVar.a(strA);
        }
    }

    public static void b(String str) {
        a().b(MDLogLevel.DEBUG, str);
    }

    private void c(MDLogLevel mDLogLevel, String str) {
        int i10 = a.f23890a[mDLogLevel.ordinal()];
        if (i10 == 1) {
            Log.d(f23884d, str);
            return;
        }
        if (i10 == 2) {
            Log.i(f23884d, str);
            return;
        }
        if (i10 == 3) {
            Log.w(f23884d, str);
        } else if (i10 == 4) {
            Log.e(f23884d, str);
        } else {
            if (i10 != 5) {
                return;
            }
            Log.wtf(f23884d, str);
        }
    }

    public static void c(String str) {
        a().b(MDLogLevel.ERROR, str);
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

    public void a(b bVar) {
        this.f23889c = bVar;
    }

    public void a(MDLogLevel mDLogLevel) {
        this.f23888b = mDLogLevel;
    }

    public MDLogLevel b() {
        return this.f23888b;
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        a("J1");
        f23886f = null;
    }
}
