package com.onesignal;

import com.onesignal.m3;
import com.onesignal.w3;
import java.util.ArrayList;
import java.util.Date;
import java.util.TimerTask;

/* loaded from: classes3.dex */
class i1 {

    /* renamed from: c, reason: collision with root package name */
    private static Date f25176c = new Date();

    /* renamed from: a, reason: collision with root package name */
    private final c f25177a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f25178b = new ArrayList();

    class a extends TimerTask {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25179a;

        a(String str) {
            this.f25179a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            i1.this.f25178b.remove(this.f25179a);
            i1.this.f25177a.a();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25181a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f25182b;

        static {
            int[] iArr = new int[m3.b.values().length];
            f25182b = iArr;
            try {
                iArr[m3.b.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25182b[m3.b.LESS_THAN_OR_EQUAL_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25182b[m3.b.GREATER_THAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25182b[m3.b.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25182b[m3.b.EQUAL_TO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25182b[m3.b.NOT_EQUAL_TO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[m3.a.values().length];
            f25181a = iArr2;
            try {
                iArr2[m3.a.SESSION_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25181a[m3.a.TIME_SINCE_LAST_IN_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    interface c {
        void a();

        void b(String str);
    }

    i1(c cVar) {
        this.f25177a = cVar;
    }

    private static boolean d(double d10, double d11, m3.b bVar) {
        switch (b.f25182b[bVar.ordinal()]) {
            case 1:
                return d11 < d10;
            case 2:
                return d11 <= d10 || f(d10, d11);
            case 3:
                return d11 >= d10;
            case 4:
                return d11 >= d10 || f(d10, d11);
            case 5:
                return f(d10, d11);
            case 6:
                return !f(d10, d11);
            default:
                w3.g1(w3.w.ERROR, "Attempted to apply an invalid operator on a time-based in-app-message trigger: " + bVar.toString());
                return false;
        }
    }

    static void e() {
        f25176c = new Date();
    }

    private static boolean f(double d10, double d11) {
        return Math.abs(d10 - d11) < 0.3d;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:8:0x0009, B:10:0x000f, B:12:0x0014, B:17:0x005b, B:19:0x0077, B:20:0x007c, B:22:0x007e, B:24:0x0083, B:26:0x0085, B:28:0x008d, B:30:0x008f, B:31:0x009c, B:33:0x0028, B:35:0x0032, B:37:0x0034, B:40:0x0040, B:41:0x0049, B:42:0x004f), top: B:7:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:8:0x0009, B:10:0x000f, B:12:0x0014, B:17:0x005b, B:19:0x0077, B:20:0x007c, B:22:0x007e, B:24:0x0083, B:26:0x0085, B:28:0x008d, B:30:0x008f, B:31:0x009c, B:33:0x0028, B:35:0x0032, B:37:0x0034, B:40:0x0040, B:41:0x0049, B:42:0x004f), top: B:7:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean c(m3 m3Var) {
        long time;
        Date date;
        long time2;
        long doubleValue;
        if (m3Var.f25366e == null) {
            return false;
        }
        synchronized (this.f25178b) {
            try {
                if (!(m3Var.f25366e instanceof Number)) {
                    return false;
                }
                int i10 = b.f25181a[m3Var.f25363b.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        time2 = 0;
                    } else {
                        if (w3.e0().U()) {
                            return false;
                        }
                        date = w3.e0().f25489t;
                        if (date == null) {
                            time2 = 999999;
                        } else {
                            time = new Date().getTime();
                        }
                    }
                    String str = m3Var.f25362a;
                    doubleValue = (long) (((Number) m3Var.f25366e).doubleValue() * 1000.0d);
                    if (!d(doubleValue, time2, m3Var.f25365d)) {
                        this.f25177a.b(str);
                        return true;
                    }
                    long j10 = doubleValue - time2;
                    if (j10 <= 0) {
                        return false;
                    }
                    if (this.f25178b.contains(str)) {
                        return false;
                    }
                    j1.a(new a(str), str, j10);
                    this.f25178b.add(str);
                    return false;
                }
                time = new Date().getTime();
                date = f25176c;
                time2 = time - date.getTime();
                String str2 = m3Var.f25362a;
                doubleValue = (long) (((Number) m3Var.f25366e).doubleValue() * 1000.0d);
                if (!d(doubleValue, time2, m3Var.f25365d)) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
