package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0687j;
import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0883k {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0687j f7038a;

    /* renamed from: b, reason: collision with root package name */
    public int f7039b;

    /* renamed from: c, reason: collision with root package name */
    public int f7040c;

    /* renamed from: d, reason: collision with root package name */
    public int f7041d = 0;

    public C0883k(AbstractC0687j abstractC0687j) {
        F.a("input", abstractC0687j);
        this.f7038a = abstractC0687j;
        abstractC0687j.f5929b = this;
    }

    public static void w(int i6) {
        if ((i6 & 3) == 0) {
        } else {
            throw G.f();
        }
    }

    public static void x(int i6) {
        if ((i6 & 7) == 0) {
        } else {
            throw G.f();
        }
    }

    public final int a() {
        int i6 = this.f7041d;
        if (i6 != 0) {
            this.f7039b = i6;
            this.f7041d = 0;
        } else {
            this.f7039b = this.f7038a.C();
        }
        int i7 = this.f7039b;
        if (i7 != 0 && i7 != this.f7040c) {
            return i7 >>> 3;
        }
        return Integer.MAX_VALUE;
    }

    public final void b(Object obj, h0 h0Var, C0888p c0888p) {
        int i6 = this.f7040c;
        this.f7040c = ((this.f7039b >>> 3) << 3) | 4;
        try {
            h0Var.f(obj, this, c0888p);
            if (this.f7039b == this.f7040c) {
            } else {
                throw G.f();
            }
        } finally {
            this.f7040c = i6;
        }
    }

    public final void c(Object obj, h0 h0Var, C0888p c0888p) {
        AbstractC0687j abstractC0687j = this.f7038a;
        int D4 = abstractC0687j.D();
        if (abstractC0687j.f5928a < 100) {
            int l4 = abstractC0687j.l(D4);
            abstractC0687j.f5928a++;
            h0Var.f(obj, this, c0888p);
            abstractC0687j.b(0);
            abstractC0687j.f5928a--;
            abstractC0687j.j(l4);
            return;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    public final void d(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof AbstractC0876d;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            AbstractC0876d abstractC0876d = (AbstractC0876d) list;
            int i6 = this.f7039b & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    int f2 = abstractC0687j.f() + abstractC0687j.D();
                    do {
                        abstractC0876d.e(abstractC0687j.m());
                    } while (abstractC0687j.f() < f2);
                    u(f2);
                    return;
                }
                throw G.c();
            }
            do {
                abstractC0876d.e(abstractC0687j.m());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 0) {
            if (i7 == 2) {
                int f6 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    list.add(Boolean.valueOf(abstractC0687j.m()));
                } while (abstractC0687j.f() < f6);
                u(f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Boolean.valueOf(abstractC0687j.m()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final AbstractC0880h e() {
        v(2);
        return this.f7038a.o();
    }

    public final void f(List list) {
        int C6;
        if ((this.f7039b & 7) != 2) {
            throw G.c();
        }
        do {
            list.add(e());
            AbstractC0687j abstractC0687j = this.f7038a;
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void g(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof AbstractC0886n;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            AbstractC0886n abstractC0886n = (AbstractC0886n) list;
            int i6 = this.f7039b & 7;
            if (i6 != 1) {
                if (i6 == 2) {
                    int D4 = abstractC0687j.D();
                    x(D4);
                    int f2 = abstractC0687j.f() + D4;
                    do {
                        abstractC0886n.e(abstractC0687j.p());
                    } while (abstractC0687j.f() < f2);
                    return;
                }
                throw G.c();
            }
            do {
                abstractC0886n.e(abstractC0687j.p());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 1) {
            if (i7 == 2) {
                int D5 = abstractC0687j.D();
                x(D5);
                int f6 = abstractC0687j.f() + D5;
                do {
                    list.add(Double.valueOf(abstractC0687j.p()));
                } while (abstractC0687j.f() < f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Double.valueOf(abstractC0687j.p()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void h(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof B;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            B b6 = (B) list;
            int i6 = this.f7039b & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    int f2 = abstractC0687j.f() + abstractC0687j.D();
                    do {
                        b6.e(abstractC0687j.q());
                    } while (abstractC0687j.f() < f2);
                    u(f2);
                    return;
                }
                throw G.c();
            }
            do {
                b6.e(abstractC0687j.q());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 0) {
            if (i7 == 2) {
                int f6 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    list.add(Integer.valueOf(abstractC0687j.q()));
                } while (abstractC0687j.f() < f6);
                u(f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Integer.valueOf(abstractC0687j.q()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void i(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof B;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            B b6 = (B) list;
            int i6 = this.f7039b & 7;
            if (i6 != 2) {
                if (i6 != 5) {
                    throw G.c();
                }
                do {
                    b6.e(abstractC0687j.r());
                    if (!abstractC0687j.g()) {
                        C7 = abstractC0687j.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7039b);
                this.f7041d = C7;
                return;
            }
            int D4 = abstractC0687j.D();
            w(D4);
            int f2 = abstractC0687j.f() + D4;
            do {
                b6.e(abstractC0687j.r());
            } while (abstractC0687j.f() < f2);
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 2) {
            if (i7 != 5) {
                throw G.c();
            }
            do {
                list.add(Integer.valueOf(abstractC0687j.r()));
                if (!abstractC0687j.g()) {
                    C6 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C6 == this.f7039b);
            this.f7041d = C6;
            return;
        }
        int D5 = abstractC0687j.D();
        w(D5);
        int f6 = abstractC0687j.f() + D5;
        do {
            list.add(Integer.valueOf(abstractC0687j.r()));
        } while (abstractC0687j.f() < f6);
    }

    public final void j(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof N;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            N n6 = (N) list;
            int i6 = this.f7039b & 7;
            if (i6 != 1) {
                if (i6 == 2) {
                    int D4 = abstractC0687j.D();
                    x(D4);
                    int f2 = abstractC0687j.f() + D4;
                    do {
                        n6.e(abstractC0687j.s());
                    } while (abstractC0687j.f() < f2);
                    return;
                }
                throw G.c();
            }
            do {
                n6.e(abstractC0687j.s());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 1) {
            if (i7 == 2) {
                int D5 = abstractC0687j.D();
                x(D5);
                int f6 = abstractC0687j.f() + D5;
                do {
                    list.add(Long.valueOf(abstractC0687j.s()));
                } while (abstractC0687j.f() < f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Long.valueOf(abstractC0687j.s()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void k(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof AbstractC0893v;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            AbstractC0893v abstractC0893v = (AbstractC0893v) list;
            int i6 = this.f7039b & 7;
            if (i6 != 2) {
                if (i6 != 5) {
                    throw G.c();
                }
                do {
                    abstractC0893v.e(abstractC0687j.t());
                    if (!abstractC0687j.g()) {
                        C7 = abstractC0687j.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7039b);
                this.f7041d = C7;
                return;
            }
            int D4 = abstractC0687j.D();
            w(D4);
            int f2 = abstractC0687j.f() + D4;
            do {
                abstractC0893v.e(abstractC0687j.t());
            } while (abstractC0687j.f() < f2);
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 2) {
            if (i7 != 5) {
                throw G.c();
            }
            do {
                list.add(Float.valueOf(abstractC0687j.t()));
                if (!abstractC0687j.g()) {
                    C6 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C6 == this.f7039b);
            this.f7041d = C6;
            return;
        }
        int D5 = abstractC0687j.D();
        w(D5);
        int f6 = abstractC0687j.f() + D5;
        do {
            list.add(Float.valueOf(abstractC0687j.t()));
        } while (abstractC0687j.f() < f6);
    }

    public final void l(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof B;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            B b6 = (B) list;
            int i6 = this.f7039b & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    int f2 = abstractC0687j.f() + abstractC0687j.D();
                    do {
                        b6.e(abstractC0687j.u());
                    } while (abstractC0687j.f() < f2);
                    u(f2);
                    return;
                }
                throw G.c();
            }
            do {
                b6.e(abstractC0687j.u());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 0) {
            if (i7 == 2) {
                int f6 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    list.add(Integer.valueOf(abstractC0687j.u()));
                } while (abstractC0687j.f() < f6);
                u(f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Integer.valueOf(abstractC0687j.u()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void m(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof N;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            N n6 = (N) list;
            int i6 = this.f7039b & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    int f2 = abstractC0687j.f() + abstractC0687j.D();
                    do {
                        n6.e(abstractC0687j.v());
                    } while (abstractC0687j.f() < f2);
                    u(f2);
                    return;
                }
                throw G.c();
            }
            do {
                n6.e(abstractC0687j.v());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 0) {
            if (i7 == 2) {
                int f6 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    list.add(Long.valueOf(abstractC0687j.v()));
                } while (abstractC0687j.f() < f6);
                u(f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Long.valueOf(abstractC0687j.v()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void n(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof B;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            B b6 = (B) list;
            int i6 = this.f7039b & 7;
            if (i6 != 2) {
                if (i6 != 5) {
                    throw G.c();
                }
                do {
                    b6.e(abstractC0687j.w());
                    if (!abstractC0687j.g()) {
                        C7 = abstractC0687j.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7039b);
                this.f7041d = C7;
                return;
            }
            int D4 = abstractC0687j.D();
            w(D4);
            int f2 = abstractC0687j.f() + D4;
            do {
                b6.e(abstractC0687j.w());
            } while (abstractC0687j.f() < f2);
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 2) {
            if (i7 != 5) {
                throw G.c();
            }
            do {
                list.add(Integer.valueOf(abstractC0687j.w()));
                if (!abstractC0687j.g()) {
                    C6 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C6 == this.f7039b);
            this.f7041d = C6;
            return;
        }
        int D5 = abstractC0687j.D();
        w(D5);
        int f6 = abstractC0687j.f() + D5;
        do {
            list.add(Integer.valueOf(abstractC0687j.w()));
        } while (abstractC0687j.f() < f6);
    }

    public final void o(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof N;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            N n6 = (N) list;
            int i6 = this.f7039b & 7;
            if (i6 != 1) {
                if (i6 == 2) {
                    int D4 = abstractC0687j.D();
                    x(D4);
                    int f2 = abstractC0687j.f() + D4;
                    do {
                        n6.e(abstractC0687j.x());
                    } while (abstractC0687j.f() < f2);
                    return;
                }
                throw G.c();
            }
            do {
                n6.e(abstractC0687j.x());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 1) {
            if (i7 == 2) {
                int D5 = abstractC0687j.D();
                x(D5);
                int f6 = abstractC0687j.f() + D5;
                do {
                    list.add(Long.valueOf(abstractC0687j.x()));
                } while (abstractC0687j.f() < f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Long.valueOf(abstractC0687j.x()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void p(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof B;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            B b6 = (B) list;
            int i6 = this.f7039b & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    int f2 = abstractC0687j.f() + abstractC0687j.D();
                    do {
                        b6.e(abstractC0687j.y());
                    } while (abstractC0687j.f() < f2);
                    u(f2);
                    return;
                }
                throw G.c();
            }
            do {
                b6.e(abstractC0687j.y());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 0) {
            if (i7 == 2) {
                int f6 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    list.add(Integer.valueOf(abstractC0687j.y()));
                } while (abstractC0687j.f() < f6);
                u(f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Integer.valueOf(abstractC0687j.y()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void q(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof N;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            N n6 = (N) list;
            int i6 = this.f7039b & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    int f2 = abstractC0687j.f() + abstractC0687j.D();
                    do {
                        n6.e(abstractC0687j.z());
                    } while (abstractC0687j.f() < f2);
                    u(f2);
                    return;
                }
                throw G.c();
            }
            do {
                n6.e(abstractC0687j.z());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 0) {
            if (i7 == 2) {
                int f6 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    list.add(Long.valueOf(abstractC0687j.z()));
                } while (abstractC0687j.f() < f6);
                u(f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Long.valueOf(abstractC0687j.z()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void r(List list, boolean z3) {
        String A6;
        int C6;
        int C7;
        if ((this.f7039b & 7) == 2) {
            boolean z4 = list instanceof J;
            AbstractC0687j abstractC0687j = this.f7038a;
            if (z4 && !z3) {
                J j = (J) list;
                do {
                    j.q(e());
                    if (!abstractC0687j.g()) {
                        C7 = abstractC0687j.C();
                    } else {
                        return;
                    }
                } while (C7 == this.f7039b);
                this.f7041d = C7;
                return;
            }
            do {
                if (z3) {
                    v(2);
                    A6 = abstractC0687j.B();
                } else {
                    v(2);
                    A6 = abstractC0687j.A();
                }
                list.add(A6);
                if (abstractC0687j.g()) {
                    return;
                } else {
                    C6 = abstractC0687j.C();
                }
            } while (C6 == this.f7039b);
            this.f7041d = C6;
            return;
        }
        throw G.c();
    }

    public final void s(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof B;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            B b6 = (B) list;
            int i6 = this.f7039b & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    int f2 = abstractC0687j.f() + abstractC0687j.D();
                    do {
                        b6.e(abstractC0687j.D());
                    } while (abstractC0687j.f() < f2);
                    u(f2);
                    return;
                }
                throw G.c();
            }
            do {
                b6.e(abstractC0687j.D());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 0) {
            if (i7 == 2) {
                int f6 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    list.add(Integer.valueOf(abstractC0687j.D()));
                } while (abstractC0687j.f() < f6);
                u(f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Integer.valueOf(abstractC0687j.D()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void t(List list) {
        int C6;
        int C7;
        boolean z3 = list instanceof N;
        AbstractC0687j abstractC0687j = this.f7038a;
        if (z3) {
            N n6 = (N) list;
            int i6 = this.f7039b & 7;
            if (i6 != 0) {
                if (i6 == 2) {
                    int f2 = abstractC0687j.f() + abstractC0687j.D();
                    do {
                        n6.e(abstractC0687j.E());
                    } while (abstractC0687j.f() < f2);
                    u(f2);
                    return;
                }
                throw G.c();
            }
            do {
                n6.e(abstractC0687j.E());
                if (!abstractC0687j.g()) {
                    C7 = abstractC0687j.C();
                } else {
                    return;
                }
            } while (C7 == this.f7039b);
            this.f7041d = C7;
            return;
        }
        int i7 = this.f7039b & 7;
        if (i7 != 0) {
            if (i7 == 2) {
                int f6 = abstractC0687j.f() + abstractC0687j.D();
                do {
                    list.add(Long.valueOf(abstractC0687j.E()));
                } while (abstractC0687j.f() < f6);
                u(f6);
                return;
            }
            throw G.c();
        }
        do {
            list.add(Long.valueOf(abstractC0687j.E()));
            if (abstractC0687j.g()) {
                return;
            } else {
                C6 = abstractC0687j.C();
            }
        } while (C6 == this.f7039b);
        this.f7041d = C6;
    }

    public final void u(int i6) {
        if (this.f7038a.f() == i6) {
        } else {
            throw G.g();
        }
    }

    public final void v(int i6) {
        if ((this.f7039b & 7) == i6) {
        } else {
            throw G.c();
        }
    }
}
