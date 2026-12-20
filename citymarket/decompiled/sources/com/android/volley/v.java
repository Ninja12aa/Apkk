package com.android.volley;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static String f6244a = "Volley";

    /* renamed from: b, reason: collision with root package name */
    public static boolean f6245b = Log.isLoggable("Volley", 2);

    /* renamed from: c, reason: collision with root package name */
    private static final String f6246c = v.class.getName();

    static class a {

        /* renamed from: c, reason: collision with root package name */
        public static final boolean f6247c = v.f6245b;

        /* renamed from: a, reason: collision with root package name */
        private final List f6248a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private boolean f6249b = false;

        /* renamed from: com.android.volley.v$a$a, reason: collision with other inner class name */
        private static class C0108a {

            /* renamed from: a, reason: collision with root package name */
            public final String f6250a;

            /* renamed from: b, reason: collision with root package name */
            public final long f6251b;

            /* renamed from: c, reason: collision with root package name */
            public final long f6252c;

            public C0108a(String str, long j10, long j11) {
                this.f6250a = str;
                this.f6251b = j10;
                this.f6252c = j11;
            }
        }

        a() {
        }

        private long c() {
            if (this.f6248a.size() == 0) {
                return 0L;
            }
            return ((C0108a) this.f6248a.get(r2.size() - 1)).f6252c - ((C0108a) this.f6248a.get(0)).f6252c;
        }

        public synchronized void a(String str, long j10) {
            if (this.f6249b) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.f6248a.add(new C0108a(str, j10, SystemClock.elapsedRealtime()));
        }

        public synchronized void b(String str) {
            this.f6249b = true;
            long c10 = c();
            if (c10 <= 0) {
                return;
            }
            long j10 = ((C0108a) this.f6248a.get(0)).f6252c;
            v.b("(%-4d ms) %s", Long.valueOf(c10), str);
            for (C0108a c0108a : this.f6248a) {
                long j11 = c0108a.f6252c;
                v.b("(+%-4d) [%2d] %s", Long.valueOf(j11 - j10), Long.valueOf(c0108a.f6251b), c0108a.f6250a);
                j10 = j11;
            }
        }

        protected void finalize() {
            if (this.f6249b) {
                return;
            }
            b("Request on the loose");
            v.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }
    }

    private static String a(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i10 = 2;
        while (true) {
            if (i10 >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            }
            if (!stackTrace[i10].getClassName().equals(f6246c)) {
                String className = stackTrace[i10].getClassName();
                String substring = className.substring(className.lastIndexOf(46) + 1);
                str2 = substring.substring(substring.lastIndexOf(36) + 1) + "." + stackTrace[i10].getMethodName();
                break;
            }
            i10++;
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    public static void b(String str, Object... objArr) {
        Log.d(f6244a, a(str, objArr));
    }

    public static void c(String str, Object... objArr) {
        Log.e(f6244a, a(str, objArr));
    }

    public static void d(Throwable th, String str, Object... objArr) {
        Log.e(f6244a, a(str, objArr), th);
    }

    public static void e(String str, Object... objArr) {
        if (f6245b) {
            Log.v(f6244a, a(str, objArr));
        }
    }

    public static void f(String str, Object... objArr) {
        Log.wtf(f6244a, a(str, objArr));
    }
}
