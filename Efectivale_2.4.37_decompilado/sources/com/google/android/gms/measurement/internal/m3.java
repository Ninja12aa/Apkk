package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class m3 extends q5 {

    /* renamed from: c, reason: collision with root package name */
    private char f8427c;

    /* renamed from: d, reason: collision with root package name */
    private long f8428d;

    /* renamed from: e, reason: collision with root package name */
    private String f8429e;

    /* renamed from: f, reason: collision with root package name */
    private final k3 f8430f;

    /* renamed from: g, reason: collision with root package name */
    private final k3 f8431g;

    /* renamed from: h, reason: collision with root package name */
    private final k3 f8432h;

    /* renamed from: i, reason: collision with root package name */
    private final k3 f8433i;

    /* renamed from: j, reason: collision with root package name */
    private final k3 f8434j;

    /* renamed from: k, reason: collision with root package name */
    private final k3 f8435k;

    /* renamed from: l, reason: collision with root package name */
    private final k3 f8436l;

    /* renamed from: m, reason: collision with root package name */
    private final k3 f8437m;

    /* renamed from: n, reason: collision with root package name */
    private final k3 f8438n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m3(v4 v4Var) {
        super(v4Var);
        this.f8427c = (char) 0;
        this.f8428d = -1L;
        this.f8430f = new k3(this, 6, false, false);
        this.f8431g = new k3(this, 6, true, false);
        this.f8432h = new k3(this, 6, false, true);
        this.f8433i = new k3(this, 5, false, false);
        this.f8434j = new k3(this, 5, true, false);
        this.f8435k = new k3(this, 5, false, true);
        this.f8436l = new k3(this, 4, false, false);
        this.f8437m = new k3(this, 3, false, false);
        this.f8438n = new k3(this, 2, false, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String A(boolean z6, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String B = B(z6, obj);
        String B2 = B(z6, obj2);
        String B3 = B(z6, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(B)) {
            sb.append(str2);
            sb.append(B);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(B2)) {
            sb.append(str2);
            sb.append(B2);
        } else {
            str3 = str2;
        }
        if (!TextUtils.isEmpty(B3)) {
            sb.append(str3);
            sb.append(B3);
        }
        return sb.toString();
    }

    static String B(boolean z6, Object obj) {
        String str;
        String th;
        String className;
        String str2 = "";
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i6 = 0;
        if (obj instanceof Long) {
            if (!z6) {
                return obj.toString();
            }
            Long l6 = (Long) obj;
            if (Math.abs(l6.longValue()) < 100) {
                return obj.toString();
            }
            if (obj.toString().charAt(0) == '-') {
                str2 = "-";
            }
            String valueOf = String.valueOf(Math.abs(l6.longValue()));
            return str2 + Math.round(Math.pow(10.0d, valueOf.length() - 1)) + "..." + str2 + Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            if (z6) {
                th = th2.getClass().getName();
            } else {
                th = th2.toString();
            }
            StringBuilder sb = new StringBuilder(th);
            String G = G(v4.class.getCanonicalName());
            StackTraceElement[] stackTrace = th2.getStackTrace();
            int length = stackTrace.length;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i6];
                if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && G(className).equals(G)) {
                    sb.append(": ");
                    sb.append(stackTraceElement);
                    break;
                }
                i6++;
            }
            return sb.toString();
        }
        if (obj instanceof l3) {
            str = ((l3) obj).f8405a;
            return str;
        }
        if (z6) {
            return "-";
        }
        return obj.toString();
    }

    private static String G(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf == -1) {
            return str;
        }
        return str.substring(0, lastIndexOf);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object z(String str) {
        if (str == null) {
            return null;
        }
        return new l3(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String C() {
        String str;
        synchronized (this) {
            try {
                if (this.f8429e == null) {
                    if (this.f8546a.Q() != null) {
                        this.f8429e = this.f8546a.Q();
                    } else {
                        this.f8429e = this.f8546a.z().w();
                    }
                }
                t1.e.m(this.f8429e);
                str = this.f8429e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void F(int i6, boolean z6, boolean z7, String str, Object obj, Object obj2, Object obj3) {
        if (!z6 && Log.isLoggable(C(), i6)) {
            Log.println(i6, C(), A(false, str, obj, obj2, obj3));
        }
        if (!z7 && i6 >= 5) {
            t1.e.m(str);
            s4 G = this.f8546a.G();
            if (G == null) {
                Log.println(6, C(), "Scheduler not set. Not logging error/warn");
            } else {
                if (!G.n()) {
                    Log.println(6, C(), "Scheduler not initialized. Not logging error/warn");
                    return;
                }
                if (i6 >= 9) {
                    i6 = 8;
                }
                G.z(new j3(this, i6, str, obj, obj2, obj3));
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.q5
    protected final boolean j() {
        return false;
    }

    public final k3 q() {
        return this.f8437m;
    }

    public final k3 r() {
        return this.f8430f;
    }

    public final k3 s() {
        return this.f8432h;
    }

    public final k3 t() {
        return this.f8431g;
    }

    public final k3 u() {
        return this.f8436l;
    }

    public final k3 v() {
        return this.f8438n;
    }

    public final k3 w() {
        return this.f8433i;
    }

    public final k3 x() {
        return this.f8435k;
    }

    public final k3 y() {
        return this.f8434j;
    }
}
