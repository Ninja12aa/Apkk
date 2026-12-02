package androidx.work;

import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static i f4985a = null;

    /* renamed from: b, reason: collision with root package name */
    private static final int f4986b = 20;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends i {

        /* renamed from: c, reason: collision with root package name */
        private int f4987c;

        public a(int i6) {
            super(i6);
            this.f4987c = i6;
        }

        @Override // androidx.work.i
        public void a(String str, String str2, Throwable... thArr) {
            if (this.f4987c <= 3 && thArr != null && thArr.length >= 1) {
                Throwable th = thArr[0];
            }
        }

        @Override // androidx.work.i
        public void b(String str, String str2, Throwable... thArr) {
            if (this.f4987c <= 6) {
                if (thArr != null && thArr.length >= 1) {
                    Log.e(str, str2, thArr[0]);
                } else {
                    Log.e(str, str2);
                }
            }
        }

        @Override // androidx.work.i
        public void d(String str, String str2, Throwable... thArr) {
            if (this.f4987c <= 4) {
                if (thArr != null && thArr.length >= 1) {
                    Log.i(str, str2, thArr[0]);
                } else {
                    Log.i(str, str2);
                }
            }
        }

        @Override // androidx.work.i
        public void g(String str, String str2, Throwable... thArr) {
            if (this.f4987c <= 2 && thArr != null && thArr.length >= 1) {
                Throwable th = thArr[0];
            }
        }

        @Override // androidx.work.i
        public void h(String str, String str2, Throwable... thArr) {
            if (this.f4987c <= 5) {
                if (thArr != null && thArr.length >= 1) {
                    Log.w(str, str2, thArr[0]);
                } else {
                    Log.w(str, str2);
                }
            }
        }
    }

    public i(int i6) {
    }

    public static synchronized i c() {
        i iVar;
        synchronized (i.class) {
            try {
                if (f4985a == null) {
                    f4985a = new a(3);
                }
                iVar = f4985a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public static synchronized void e(i iVar) {
        synchronized (i.class) {
            f4985a = iVar;
        }
    }

    public static String f(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i6 = f4986b;
        if (length >= i6) {
            sb.append(str.substring(0, i6));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void g(String str, String str2, Throwable... thArr);

    public abstract void h(String str, String str2, Throwable... thArr);
}
