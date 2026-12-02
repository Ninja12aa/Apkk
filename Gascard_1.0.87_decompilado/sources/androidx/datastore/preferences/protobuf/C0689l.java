package androidx.datastore.preferences.protobuf;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0689l {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0687j f5937a;

    /* renamed from: b, reason: collision with root package name */
    public int f5938b;

    /* renamed from: c, reason: collision with root package name */
    public int f5939c;

    /* renamed from: d, reason: collision with root package name */
    public int f5940d = 0;

    public C0689l(AbstractC0687j abstractC0687j) {
        Charset charset = D.f5836a;
        this.f5937a = abstractC0687j;
        abstractC0687j.f5929b = this;
    }

    public final int a() {
        int i6 = this.f5940d;
        if (i6 != 0) {
            this.f5938b = i6;
            this.f5940d = 0;
        } else {
            this.f5938b = this.f5937a.C();
        }
        int i7 = this.f5938b;
        if (i7 != 0 && i7 != this.f5939c) {
            return i7 >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public final void b(Object obj, c0 c0Var, C0693p c0693p) {
        int i6 = this.f5939c;
        this.f5939c = ((this.f5938b >>> 3) << 3) | 4;
        try {
            c0Var.h(obj, this, c0693p);
            if (this.f5938b == this.f5939c) {
            } else {
                throw new IOException("Failed to parse the message.");
            }
        } finally {
            this.f5939c = i6;
        }
    }

    public final void c(Object obj, c0 c0Var, C0693p c0693p) {
        AbstractC0687j abstractC0687j = this.f5937a;
        int D4 = abstractC0687j.D();
        if (abstractC0687j.f5928a < 100) {
            int l4 = abstractC0687j.l(D4);
            abstractC0687j.f5928a++;
            c0Var.h(obj, this, c0693p);
            abstractC0687j.b(0);
            abstractC0687j.f5928a--;
            abstractC0687j.j(l4);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void d(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 0) {
            if (i6 == 2) {
                int f2 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    ((a0) c6).add(Boolean.valueOf(abstractC0687j.m()));
                } while (abstractC0687j.f() < f2);
                v(f2);
                return;
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Boolean.valueOf(abstractC0687j.m()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final C0684g e() {
        w(2);
        return this.f5937a.n();
    }

    public final void f(C c6) {
        int C6;
        if ((this.f5938b & 7) != 2) {
            throw E.b();
        }
        do {
            ((a0) c6).add(e());
            AbstractC0687j abstractC0687j = this.f5937a;
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void g(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 1) {
            if (i6 == 2) {
                int D4 = abstractC0687j.D();
                if ((D4 & 7) == 0) {
                    int f2 = abstractC0687j.f() + D4;
                    do {
                        ((a0) c6).add(Double.valueOf(abstractC0687j.p()));
                    } while (abstractC0687j.f() < f2);
                    return;
                }
                throw new IOException("Failed to parse the message.");
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Double.valueOf(abstractC0687j.p()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void h(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 0) {
            if (i6 == 2) {
                int f2 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    ((a0) c6).add(Integer.valueOf(abstractC0687j.q()));
                } while (abstractC0687j.f() < f2);
                v(f2);
                return;
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Integer.valueOf(abstractC0687j.q()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final Object i(x0 x0Var, Class cls, C0693p c0693p) {
        int i6 = AbstractC0688k.f5936a[x0Var.ordinal()];
        AbstractC0687j abstractC0687j = this.f5937a;
        switch (i6) {
            case 1:
                w(0);
                return Boolean.valueOf(abstractC0687j.m());
            case 2:
                return e();
            case 3:
                w(1);
                return Double.valueOf(abstractC0687j.p());
            case 4:
                w(0);
                return Integer.valueOf(abstractC0687j.q());
            case 5:
                w(5);
                return Integer.valueOf(abstractC0687j.r());
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                w(1);
                return Long.valueOf(abstractC0687j.s());
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                w(5);
                return Float.valueOf(abstractC0687j.t());
            case 8:
                w(0);
                return Integer.valueOf(abstractC0687j.u());
            case 9:
                w(0);
                return Long.valueOf(abstractC0687j.v());
            case 10:
                w(2);
                c0 a6 = Z.f5873c.a(cls);
                B d6 = a6.d();
                c(d6, a6, c0693p);
                a6.b(d6);
                return d6;
            case 11:
                w(5);
                return Integer.valueOf(abstractC0687j.w());
            case 12:
                w(1);
                return Long.valueOf(abstractC0687j.x());
            case 13:
                w(0);
                return Integer.valueOf(abstractC0687j.y());
            case 14:
                w(0);
                return Long.valueOf(abstractC0687j.z());
            case 15:
                w(2);
                return abstractC0687j.B();
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                w(0);
                return Integer.valueOf(abstractC0687j.D());
            case 17:
                w(0);
                return Long.valueOf(abstractC0687j.E());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    public final void j(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 2) {
            if (i6 != 5) {
                throw E.b();
            }
            do {
                ((a0) c6).add(Integer.valueOf(abstractC0687j.r()));
                if (!abstractC0687j.g()) {
                    C6 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C6 == this.f5938b);
            this.f5940d = C6;
            return;
        }
        int D4 = abstractC0687j.D();
        if ((D4 & 3) == 0) {
            int f2 = abstractC0687j.f() + D4;
            do {
                ((a0) c6).add(Integer.valueOf(abstractC0687j.r()));
            } while (abstractC0687j.f() < f2);
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public final void k(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 1) {
            if (i6 == 2) {
                int D4 = abstractC0687j.D();
                if ((D4 & 7) == 0) {
                    int f2 = abstractC0687j.f() + D4;
                    do {
                        ((a0) c6).add(Long.valueOf(abstractC0687j.s()));
                    } while (abstractC0687j.f() < f2);
                    return;
                }
                throw new IOException("Failed to parse the message.");
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Long.valueOf(abstractC0687j.s()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void l(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 2) {
            if (i6 != 5) {
                throw E.b();
            }
            do {
                ((a0) c6).add(Float.valueOf(abstractC0687j.t()));
                if (!abstractC0687j.g()) {
                    C6 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C6 == this.f5938b);
            this.f5940d = C6;
            return;
        }
        int D4 = abstractC0687j.D();
        if ((D4 & 3) == 0) {
            int f2 = abstractC0687j.f() + D4;
            do {
                ((a0) c6).add(Float.valueOf(abstractC0687j.t()));
            } while (abstractC0687j.f() < f2);
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public final void m(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 0) {
            if (i6 == 2) {
                int f2 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    ((a0) c6).add(Integer.valueOf(abstractC0687j.u()));
                } while (abstractC0687j.f() < f2);
                v(f2);
                return;
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Integer.valueOf(abstractC0687j.u()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void n(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 0) {
            if (i6 == 2) {
                int f2 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    ((a0) c6).add(Long.valueOf(abstractC0687j.v()));
                } while (abstractC0687j.f() < f2);
                v(f2);
                return;
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Long.valueOf(abstractC0687j.v()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void o(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 2) {
            if (i6 != 5) {
                throw E.b();
            }
            do {
                ((a0) c6).add(Integer.valueOf(abstractC0687j.w()));
                if (!abstractC0687j.g()) {
                    C6 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C6 == this.f5938b);
            this.f5940d = C6;
            return;
        }
        int D4 = abstractC0687j.D();
        if ((D4 & 3) == 0) {
            int f2 = abstractC0687j.f() + D4;
            do {
                ((a0) c6).add(Integer.valueOf(abstractC0687j.w()));
            } while (abstractC0687j.f() < f2);
            return;
        }
        throw new IOException("Failed to parse the message.");
    }

    public final void p(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 1) {
            if (i6 == 2) {
                int D4 = abstractC0687j.D();
                if ((D4 & 7) == 0) {
                    int f2 = abstractC0687j.f() + D4;
                    do {
                        ((a0) c6).add(Long.valueOf(abstractC0687j.x()));
                    } while (abstractC0687j.f() < f2);
                    return;
                }
                throw new IOException("Failed to parse the message.");
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Long.valueOf(abstractC0687j.x()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void q(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 0) {
            if (i6 == 2) {
                int f2 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    ((a0) c6).add(Integer.valueOf(abstractC0687j.y()));
                } while (abstractC0687j.f() < f2);
                v(f2);
                return;
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Integer.valueOf(abstractC0687j.y()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void r(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 0) {
            if (i6 == 2) {
                int f2 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    ((a0) c6).add(Long.valueOf(abstractC0687j.z()));
                } while (abstractC0687j.f() < f2);
                v(f2);
                return;
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Long.valueOf(abstractC0687j.z()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void s(C c6, boolean z3) {
        String A6;
        int C6;
        if ((this.f5938b & 7) != 2) {
            throw E.b();
        }
        do {
            AbstractC0687j abstractC0687j = this.f5937a;
            if (z3) {
                w(2);
                A6 = abstractC0687j.B();
            } else {
                w(2);
                A6 = abstractC0687j.A();
            }
            ((a0) c6).add(A6);
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void t(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 0) {
            if (i6 == 2) {
                int f2 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    ((a0) c6).add(Integer.valueOf(abstractC0687j.D()));
                } while (abstractC0687j.f() < f2);
                v(f2);
                return;
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Integer.valueOf(abstractC0687j.D()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void u(C c6) {
        int C6;
        int i6 = this.f5938b & 7;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (i6 != 0) {
            if (i6 == 2) {
                int f2 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    ((a0) c6).add(Long.valueOf(abstractC0687j.E()));
                } while (abstractC0687j.f() < f2);
                v(f2);
                return;
            }
            throw E.b();
        }
        do {
            ((a0) c6).add(Long.valueOf(abstractC0687j.E()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f5938b);
        this.f5940d = C6;
    }

    public final void v(int i6) {
        if (this.f5937a.f() == i6) {
        } else {
            throw E.e();
        }
    }

    public final void w(int i6) {
        if ((this.f5938b & 7) == i6) {
        } else {
            throw E.b();
        }
    }

    public final boolean x() {
        int i6;
        AbstractC0687j abstractC0687j = this.f5937a;
        if (!abstractC0687j.g() && (i6 = this.f5938b) != this.f5939c) {
            return abstractC0687j.F(i6);
        }
        return false;
    }
}
