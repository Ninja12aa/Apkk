package okio;

import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: h, reason: collision with root package name */
    public static final a f14245h = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f14246a;

    /* renamed from: b, reason: collision with root package name */
    public int f14247b;

    /* renamed from: c, reason: collision with root package name */
    public int f14248c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14249d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f14250e;

    /* renamed from: f, reason: collision with root package name */
    public t0 f14251f;

    /* renamed from: g, reason: collision with root package name */
    public t0 f14252g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
        }
    }

    public t0() {
        this.f14246a = new byte[8192];
        this.f14250e = true;
        this.f14249d = false;
    }

    public final void a() {
        int i6;
        t0 t0Var = this.f14252g;
        if (t0Var != this) {
            s5.h.c(t0Var);
            if (t0Var.f14250e) {
                int i7 = this.f14248c - this.f14247b;
                t0 t0Var2 = this.f14252g;
                s5.h.c(t0Var2);
                int i8 = 8192 - t0Var2.f14248c;
                t0 t0Var3 = this.f14252g;
                s5.h.c(t0Var3);
                if (t0Var3.f14249d) {
                    i6 = 0;
                } else {
                    t0 t0Var4 = this.f14252g;
                    s5.h.c(t0Var4);
                    i6 = t0Var4.f14247b;
                }
                if (i7 > i8 + i6) {
                    return;
                }
                t0 t0Var5 = this.f14252g;
                s5.h.c(t0Var5);
                g(t0Var5, i7);
                b();
                u0.b(this);
                return;
            }
            return;
        }
        throw new IllegalStateException("cannot compact");
    }

    public final t0 b() {
        t0 t0Var = this.f14251f;
        if (t0Var == this) {
            t0Var = null;
        }
        t0 t0Var2 = this.f14252g;
        s5.h.c(t0Var2);
        t0Var2.f14251f = this.f14251f;
        t0 t0Var3 = this.f14251f;
        s5.h.c(t0Var3);
        t0Var3.f14252g = this.f14252g;
        this.f14251f = null;
        this.f14252g = null;
        return t0Var;
    }

    public final t0 c(t0 t0Var) {
        s5.h.f(t0Var, "segment");
        t0Var.f14252g = this;
        t0Var.f14251f = this.f14251f;
        t0 t0Var2 = this.f14251f;
        s5.h.c(t0Var2);
        t0Var2.f14252g = t0Var;
        this.f14251f = t0Var;
        return t0Var;
    }

    public final t0 d() {
        this.f14249d = true;
        return new t0(this.f14246a, this.f14247b, this.f14248c, true, false);
    }

    public final t0 e(int i6) {
        t0 c7;
        if (i6 > 0 && i6 <= this.f14248c - this.f14247b) {
            if (i6 >= 1024) {
                c7 = d();
            } else {
                c7 = u0.c();
                byte[] bArr = this.f14246a;
                byte[] bArr2 = c7.f14246a;
                int i7 = this.f14247b;
                kotlin.collections.g.f(bArr, bArr2, 0, i7, i7 + i6, 2, null);
            }
            c7.f14248c = c7.f14247b + i6;
            this.f14247b += i6;
            t0 t0Var = this.f14252g;
            s5.h.c(t0Var);
            t0Var.c(c7);
            return c7;
        }
        throw new IllegalArgumentException("byteCount out of range");
    }

    public final t0 f() {
        byte[] bArr = this.f14246a;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        s5.h.e(copyOf, "copyOf(...)");
        return new t0(copyOf, this.f14247b, this.f14248c, false, true);
    }

    public final void g(t0 t0Var, int i6) {
        s5.h.f(t0Var, "sink");
        if (t0Var.f14250e) {
            int i7 = t0Var.f14248c;
            if (i7 + i6 > 8192) {
                if (!t0Var.f14249d) {
                    int i8 = t0Var.f14247b;
                    if ((i7 + i6) - i8 <= 8192) {
                        byte[] bArr = t0Var.f14246a;
                        kotlin.collections.g.f(bArr, bArr, 0, i8, i7, 2, null);
                        t0Var.f14248c -= t0Var.f14247b;
                        t0Var.f14247b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = this.f14246a;
            byte[] bArr3 = t0Var.f14246a;
            int i9 = t0Var.f14248c;
            int i10 = this.f14247b;
            kotlin.collections.g.d(bArr2, bArr3, i9, i10, i10 + i6);
            t0Var.f14248c += i6;
            this.f14247b += i6;
            return;
        }
        throw new IllegalStateException("only owner can write");
    }

    public t0(byte[] bArr, int i6, int i7, boolean z6, boolean z7) {
        s5.h.f(bArr, "data");
        this.f14246a = bArr;
        this.f14247b = i6;
        this.f14248c = i7;
        this.f14249d = z6;
        this.f14250e = z7;
    }
}
