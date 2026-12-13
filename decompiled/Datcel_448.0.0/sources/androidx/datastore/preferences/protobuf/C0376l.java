package androidx.datastore.preferences.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.crypto.tink.shaded.protobuf.AbstractC0589e;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.AbstractC0598n;
import com.google.crypto.tink.shaded.protobuf.AbstractC0603t;
import com.google.crypto.tink.shaded.protobuf.AbstractC0608y;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import java.nio.charset.Charset;
import java.util.List;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;

/* renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0376l {

    /* renamed from: b, reason: collision with root package name */
    public int f8983b;

    /* renamed from: c, reason: collision with root package name */
    public int f8984c;

    /* renamed from: e, reason: collision with root package name */
    public final Object f8986e;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8982a = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f8985d = 0;

    public C0376l(E4.e eVar) {
        Charset charset = AbstractC0389z.f9030a;
        this.f8986e = eVar;
        eVar.f2060b = this;
    }

    public static void R(int i9) {
        if ((i9 & 3) != 0) {
            throw com.google.crypto.tink.shaded.protobuf.D.f();
        }
    }

    public static void S(int i9) {
        if ((i9 & 7) != 0) {
            throw com.google.crypto.tink.shaded.protobuf.D.f();
        }
    }

    public void A(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 2) {
            int D8 = eVar.D();
            if ((D8 & 3) != 0) {
                throw new B("Failed to parse the message.");
            }
            int f9 = eVar.f() + D8;
            do {
                ((V) interfaceC0388y).add(Integer.valueOf(eVar.w()));
            } while (eVar.f() < f9);
            return;
        }
        if (i9 != 5) {
            throw B.b();
        }
        do {
            ((V) interfaceC0388y).add(Integer.valueOf(eVar.w()));
            if (eVar.g()) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == this.f8983b);
        this.f8985d = C8;
    }

    public void B(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0608y;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 2) {
                int D8 = eVar.D();
                R(D8);
                int f9 = eVar.f() + D8;
                do {
                    list.add(Integer.valueOf(eVar.w()));
                } while (eVar.f() < f9);
                return;
            }
            if (i9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            do {
                list.add(Integer.valueOf(eVar.w()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        AbstractC0608y abstractC0608y = (AbstractC0608y) list;
        int i10 = this.f8983b & 7;
        if (i10 == 2) {
            int D9 = eVar.D();
            R(D9);
            int f10 = eVar.f() + D9;
            do {
                abstractC0608y.k(eVar.w());
            } while (eVar.f() < f10);
            return;
        }
        if (i10 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        do {
            abstractC0608y.k(eVar.w());
            if (eVar.g()) {
                return;
            } else {
                C9 = eVar.C();
            }
        } while (C9 == this.f8983b);
        this.f8985d = C9;
    }

    public void C(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 1) {
            do {
                ((V) interfaceC0388y).add(Long.valueOf(eVar.x()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int D8 = eVar.D();
        if ((D8 & 7) != 0) {
            throw new B("Failed to parse the message.");
        }
        int f9 = eVar.f() + D8;
        do {
            ((V) interfaceC0388y).add(Long.valueOf(eVar.x()));
        } while (eVar.f() < f9);
    }

    public void D(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof com.google.crypto.tink.shaded.protobuf.K;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 1) {
                do {
                    list.add(Long.valueOf(eVar.x()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int D8 = eVar.D();
            S(D8);
            int f9 = eVar.f() + D8;
            do {
                list.add(Long.valueOf(eVar.x()));
            } while (eVar.f() < f9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.K k2 = (com.google.crypto.tink.shaded.protobuf.K) list;
        int i10 = this.f8983b & 7;
        if (i10 == 1) {
            do {
                k2.k(eVar.x());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int D9 = eVar.D();
        S(D9);
        int f10 = eVar.f() + D9;
        do {
            k2.k(eVar.x());
        } while (eVar.f() < f10);
    }

    public void E(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 0) {
            do {
                ((V) interfaceC0388y).add(Integer.valueOf(eVar.y()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int f9 = eVar.f() + eVar.D();
        do {
            ((V) interfaceC0388y).add(Integer.valueOf(eVar.y()));
        } while (eVar.f() < f9);
        O(f9);
    }

    public void F(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0608y;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(eVar.y()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int f9 = eVar.f() + eVar.D();
            do {
                list.add(Integer.valueOf(eVar.y()));
            } while (eVar.f() < f9);
            O(f9);
            return;
        }
        AbstractC0608y abstractC0608y = (AbstractC0608y) list;
        int i10 = this.f8983b & 7;
        if (i10 == 0) {
            do {
                abstractC0608y.k(eVar.y());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int f10 = eVar.f() + eVar.D();
        do {
            abstractC0608y.k(eVar.y());
        } while (eVar.f() < f10);
        O(f10);
    }

    public void G(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 0) {
            do {
                ((V) interfaceC0388y).add(Long.valueOf(eVar.z()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int f9 = eVar.f() + eVar.D();
        do {
            ((V) interfaceC0388y).add(Long.valueOf(eVar.z()));
        } while (eVar.f() < f9);
        O(f9);
    }

    public void H(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof com.google.crypto.tink.shaded.protobuf.K;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(eVar.z()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int f9 = eVar.f() + eVar.D();
            do {
                list.add(Long.valueOf(eVar.z()));
            } while (eVar.f() < f9);
            O(f9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.K k2 = (com.google.crypto.tink.shaded.protobuf.K) list;
        int i10 = this.f8983b & 7;
        if (i10 == 0) {
            do {
                k2.k(eVar.z());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int f10 = eVar.f() + eVar.D();
        do {
            k2.k(eVar.z());
        } while (eVar.f() < f10);
        O(f10);
    }

    public void I(InterfaceC0388y interfaceC0388y, boolean z8) {
        String A8;
        int C8;
        if ((this.f8983b & 7) != 2) {
            throw B.b();
        }
        do {
            E4.e eVar = (E4.e) this.f8986e;
            if (z8) {
                P(2);
                A8 = eVar.B();
            } else {
                P(2);
                A8 = eVar.A();
            }
            ((V) interfaceC0388y).add(A8);
            if (eVar.g()) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == this.f8983b);
        this.f8985d = C8;
    }

    public void J(List list, boolean z8) {
        String A8;
        int C8;
        int C9;
        if ((this.f8983b & 7) != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        boolean z9 = list instanceof com.google.crypto.tink.shaded.protobuf.G;
        E4.e eVar = (E4.e) this.f8986e;
        if (z9 && !z8) {
            com.google.crypto.tink.shaded.protobuf.G g2 = (com.google.crypto.tink.shaded.protobuf.G) list;
            do {
                g2.p(i());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        do {
            if (z8) {
                P(2);
                A8 = eVar.B();
            } else {
                P(2);
                A8 = eVar.A();
            }
            list.add(A8);
            if (eVar.g()) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == this.f8983b);
        this.f8985d = C8;
    }

    public void K(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 0) {
            do {
                ((V) interfaceC0388y).add(Integer.valueOf(eVar.D()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int f9 = eVar.f() + eVar.D();
        do {
            ((V) interfaceC0388y).add(Integer.valueOf(eVar.D()));
        } while (eVar.f() < f9);
        O(f9);
    }

    public void L(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0608y;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(eVar.D()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int f9 = eVar.f() + eVar.D();
            do {
                list.add(Integer.valueOf(eVar.D()));
            } while (eVar.f() < f9);
            O(f9);
            return;
        }
        AbstractC0608y abstractC0608y = (AbstractC0608y) list;
        int i10 = this.f8983b & 7;
        if (i10 == 0) {
            do {
                abstractC0608y.k(eVar.D());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int f10 = eVar.f() + eVar.D();
        do {
            abstractC0608y.k(eVar.D());
        } while (eVar.f() < f10);
        O(f10);
    }

    public void M(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 0) {
            do {
                ((V) interfaceC0388y).add(Long.valueOf(eVar.E()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int f9 = eVar.f() + eVar.D();
        do {
            ((V) interfaceC0388y).add(Long.valueOf(eVar.E()));
        } while (eVar.f() < f9);
        O(f9);
    }

    public void N(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof com.google.crypto.tink.shaded.protobuf.K;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(eVar.E()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int f9 = eVar.f() + eVar.D();
            do {
                list.add(Long.valueOf(eVar.E()));
            } while (eVar.f() < f9);
            O(f9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.K k2 = (com.google.crypto.tink.shaded.protobuf.K) list;
        int i10 = this.f8983b & 7;
        if (i10 == 0) {
            do {
                k2.k(eVar.E());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int f10 = eVar.f() + eVar.D();
        do {
            k2.k(eVar.E());
        } while (eVar.f() < f10);
        O(f10);
    }

    public final void O(int i9) {
        switch (this.f8982a) {
            case 0:
                if (((E4.e) this.f8986e).f() != i9) {
                    throw B.e();
                }
                return;
            default:
                if (((E4.e) this.f8986e).f() != i9) {
                    throw com.google.crypto.tink.shaded.protobuf.D.g();
                }
                return;
        }
    }

    public final void P(int i9) {
        switch (this.f8982a) {
            case 0:
                if ((this.f8983b & 7) != i9) {
                    throw B.b();
                }
                return;
            default:
                if ((this.f8983b & 7) != i9) {
                    throw com.google.crypto.tink.shaded.protobuf.D.c();
                }
                return;
        }
    }

    public boolean Q() {
        int i9;
        E4.e eVar = (E4.e) this.f8986e;
        if (eVar.g() || (i9 = this.f8983b) == this.f8984c) {
            return false;
        }
        return eVar.F(i9);
    }

    public final int a() {
        switch (this.f8982a) {
            case 0:
                int i9 = this.f8985d;
                if (i9 != 0) {
                    this.f8983b = i9;
                    this.f8985d = 0;
                } else {
                    this.f8983b = ((E4.e) this.f8986e).C();
                }
                int i10 = this.f8983b;
                return (i10 == 0 || i10 == this.f8984c) ? com.google.android.gms.common.api.f.API_PRIORITY_OTHER : i10 >>> 3;
            default:
                int i11 = this.f8985d;
                if (i11 != 0) {
                    this.f8983b = i11;
                    this.f8985d = 0;
                } else {
                    this.f8983b = ((E4.e) this.f8986e).C();
                }
                int i12 = this.f8983b;
                return (i12 == 0 || i12 == this.f8984c) ? com.google.android.gms.common.api.f.API_PRIORITY_OTHER : i12 >>> 3;
        }
    }

    public void b(Object obj, X x8, C0380p c0380p) {
        int i9 = this.f8984c;
        this.f8984c = ((this.f8983b >>> 3) << 3) | 4;
        try {
            x8.g(obj, this, c0380p);
            if (this.f8983b == this.f8984c) {
            } else {
                throw new B("Failed to parse the message.");
            }
        } finally {
            this.f8984c = i9;
        }
    }

    public void c(Object obj, com.google.crypto.tink.shaded.protobuf.d0 d0Var, C0600p c0600p) {
        int i9 = this.f8984c;
        this.f8984c = ((this.f8983b >>> 3) << 3) | 4;
        try {
            d0Var.i(obj, this, c0600p);
            if (this.f8983b == this.f8984c) {
            } else {
                throw com.google.crypto.tink.shaded.protobuf.D.f();
            }
        } finally {
            this.f8984c = i9;
        }
    }

    public void d(Object obj, X x8, C0380p c0380p) {
        E4.e eVar = (E4.e) this.f8986e;
        int D8 = eVar.D();
        if (eVar.f2059a >= 100) {
            throw new B("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int l = eVar.l(D8);
        eVar.f2059a++;
        x8.g(obj, this, c0380p);
        eVar.b(0);
        eVar.f2059a--;
        eVar.j(l);
    }

    public void e(Object obj, com.google.crypto.tink.shaded.protobuf.d0 d0Var, C0600p c0600p) {
        E4.e eVar = (E4.e) this.f8986e;
        int D8 = eVar.D();
        if (eVar.f2059a >= 100) {
            throw new com.google.crypto.tink.shaded.protobuf.D("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int l = eVar.l(D8);
        eVar.f2059a++;
        d0Var.i(obj, this, c0600p);
        eVar.b(0);
        eVar.f2059a--;
        eVar.j(l);
    }

    public void f(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 0) {
            do {
                ((V) interfaceC0388y).add(Boolean.valueOf(eVar.m()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int f9 = eVar.f() + eVar.D();
        do {
            ((V) interfaceC0388y).add(Boolean.valueOf(eVar.m()));
        } while (eVar.f() < f9);
        O(f9);
    }

    public void g(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0589e;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 0) {
                do {
                    list.add(Boolean.valueOf(eVar.m()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int f9 = eVar.f() + eVar.D();
            do {
                list.add(Boolean.valueOf(eVar.m()));
            } while (eVar.f() < f9);
            O(f9);
            return;
        }
        AbstractC0589e abstractC0589e = (AbstractC0589e) list;
        int i10 = this.f8983b & 7;
        if (i10 == 0) {
            do {
                abstractC0589e.k(eVar.m());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int f10 = eVar.f() + eVar.D();
        do {
            abstractC0589e.k(eVar.m());
        } while (eVar.f() < f10);
        O(f10);
    }

    public AbstractC0373i h() {
        P(2);
        return ((E4.e) this.f8986e).n();
    }

    public AbstractC0593i i() {
        P(2);
        return ((E4.e) this.f8986e).o();
    }

    public void j(InterfaceC0388y interfaceC0388y) {
        int C8;
        if ((this.f8983b & 7) != 2) {
            throw B.b();
        }
        do {
            ((V) interfaceC0388y).add(h());
            E4.e eVar = (E4.e) this.f8986e;
            if (eVar.g()) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == this.f8983b);
        this.f8985d = C8;
    }

    public void k(List list) {
        int C8;
        if ((this.f8983b & 7) != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        do {
            list.add(i());
            E4.e eVar = (E4.e) this.f8986e;
            if (eVar.g()) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == this.f8983b);
        this.f8985d = C8;
    }

    public void l(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 1) {
            do {
                ((V) interfaceC0388y).add(Double.valueOf(eVar.p()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int D8 = eVar.D();
        if ((D8 & 7) != 0) {
            throw new B("Failed to parse the message.");
        }
        int f9 = eVar.f() + D8;
        do {
            ((V) interfaceC0388y).add(Double.valueOf(eVar.p()));
        } while (eVar.f() < f9);
    }

    public void m(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0598n;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 1) {
                do {
                    list.add(Double.valueOf(eVar.p()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int D8 = eVar.D();
            S(D8);
            int f9 = eVar.f() + D8;
            do {
                list.add(Double.valueOf(eVar.p()));
            } while (eVar.f() < f9);
            return;
        }
        AbstractC0598n abstractC0598n = (AbstractC0598n) list;
        int i10 = this.f8983b & 7;
        if (i10 == 1) {
            do {
                abstractC0598n.k(eVar.p());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int D9 = eVar.D();
        S(D9);
        int f10 = eVar.f() + D9;
        do {
            abstractC0598n.k(eVar.p());
        } while (eVar.f() < f10);
    }

    public void n(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 0) {
            do {
                ((V) interfaceC0388y).add(Integer.valueOf(eVar.q()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int f9 = eVar.f() + eVar.D();
        do {
            ((V) interfaceC0388y).add(Integer.valueOf(eVar.q()));
        } while (eVar.f() < f9);
        O(f9);
    }

    public void o(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0608y;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(eVar.q()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int f9 = eVar.f() + eVar.D();
            do {
                list.add(Integer.valueOf(eVar.q()));
            } while (eVar.f() < f9);
            O(f9);
            return;
        }
        AbstractC0608y abstractC0608y = (AbstractC0608y) list;
        int i10 = this.f8983b & 7;
        if (i10 == 0) {
            do {
                abstractC0608y.k(eVar.q());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int f10 = eVar.f() + eVar.D();
        do {
            abstractC0608y.k(eVar.q());
        } while (eVar.f() < f10);
        O(f10);
    }

    public Object p(s0 s0Var, Class cls, C0380p c0380p) {
        int ordinal = s0Var.ordinal();
        E4.e eVar = (E4.e) this.f8986e;
        switch (ordinal) {
            case 0:
                P(1);
                return Double.valueOf(eVar.p());
            case 1:
                P(5);
                return Float.valueOf(eVar.t());
            case 2:
                P(0);
                return Long.valueOf(eVar.v());
            case 3:
                P(0);
                return Long.valueOf(eVar.E());
            case 4:
                P(0);
                return Integer.valueOf(eVar.u());
            case 5:
                P(1);
                return Long.valueOf(eVar.s());
            case 6:
                P(5);
                return Integer.valueOf(eVar.r());
            case 7:
                P(0);
                return Boolean.valueOf(eVar.m());
            case 8:
                P(2);
                return eVar.B();
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                P(2);
                X a2 = U.f8909c.a(cls);
                AbstractC0387x newInstance = a2.newInstance();
                d(newInstance, a2, c0380p);
                a2.b(newInstance);
                return newInstance;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return h();
            case 12:
                P(0);
                return Integer.valueOf(eVar.D());
            case 13:
                P(0);
                return Integer.valueOf(eVar.q());
            case 14:
                P(5);
                return Integer.valueOf(eVar.w());
            case 15:
                P(1);
                return Long.valueOf(eVar.x());
            case 16:
                P(0);
                return Integer.valueOf(eVar.y());
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                P(0);
                return Long.valueOf(eVar.z());
        }
    }

    public void q(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 2) {
            int D8 = eVar.D();
            if ((D8 & 3) != 0) {
                throw new B("Failed to parse the message.");
            }
            int f9 = eVar.f() + D8;
            do {
                ((V) interfaceC0388y).add(Integer.valueOf(eVar.r()));
            } while (eVar.f() < f9);
            return;
        }
        if (i9 != 5) {
            throw B.b();
        }
        do {
            ((V) interfaceC0388y).add(Integer.valueOf(eVar.r()));
            if (eVar.g()) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == this.f8983b);
        this.f8985d = C8;
    }

    public void r(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0608y;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 2) {
                int D8 = eVar.D();
                R(D8);
                int f9 = eVar.f() + D8;
                do {
                    list.add(Integer.valueOf(eVar.r()));
                } while (eVar.f() < f9);
                return;
            }
            if (i9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            do {
                list.add(Integer.valueOf(eVar.r()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        AbstractC0608y abstractC0608y = (AbstractC0608y) list;
        int i10 = this.f8983b & 7;
        if (i10 == 2) {
            int D9 = eVar.D();
            R(D9);
            int f10 = eVar.f() + D9;
            do {
                abstractC0608y.k(eVar.r());
            } while (eVar.f() < f10);
            return;
        }
        if (i10 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        do {
            abstractC0608y.k(eVar.r());
            if (eVar.g()) {
                return;
            } else {
                C9 = eVar.C();
            }
        } while (C9 == this.f8983b);
        this.f8985d = C9;
    }

    public void s(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 1) {
            do {
                ((V) interfaceC0388y).add(Long.valueOf(eVar.s()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int D8 = eVar.D();
        if ((D8 & 7) != 0) {
            throw new B("Failed to parse the message.");
        }
        int f9 = eVar.f() + D8;
        do {
            ((V) interfaceC0388y).add(Long.valueOf(eVar.s()));
        } while (eVar.f() < f9);
    }

    public void t(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof com.google.crypto.tink.shaded.protobuf.K;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 1) {
                do {
                    list.add(Long.valueOf(eVar.s()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int D8 = eVar.D();
            S(D8);
            int f9 = eVar.f() + D8;
            do {
                list.add(Long.valueOf(eVar.s()));
            } while (eVar.f() < f9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.K k2 = (com.google.crypto.tink.shaded.protobuf.K) list;
        int i10 = this.f8983b & 7;
        if (i10 == 1) {
            do {
                k2.k(eVar.s());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int D9 = eVar.D();
        S(D9);
        int f10 = eVar.f() + D9;
        do {
            k2.k(eVar.s());
        } while (eVar.f() < f10);
    }

    public void u(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 2) {
            int D8 = eVar.D();
            if ((D8 & 3) != 0) {
                throw new B("Failed to parse the message.");
            }
            int f9 = eVar.f() + D8;
            do {
                ((V) interfaceC0388y).add(Float.valueOf(eVar.t()));
            } while (eVar.f() < f9);
            return;
        }
        if (i9 != 5) {
            throw B.b();
        }
        do {
            ((V) interfaceC0388y).add(Float.valueOf(eVar.t()));
            if (eVar.g()) {
                return;
            } else {
                C8 = eVar.C();
            }
        } while (C8 == this.f8983b);
        this.f8985d = C8;
    }

    public void v(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0603t;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 2) {
                int D8 = eVar.D();
                R(D8);
                int f9 = eVar.f() + D8;
                do {
                    list.add(Float.valueOf(eVar.t()));
                } while (eVar.f() < f9);
                return;
            }
            if (i9 != 5) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            do {
                list.add(Float.valueOf(eVar.t()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        AbstractC0603t abstractC0603t = (AbstractC0603t) list;
        int i10 = this.f8983b & 7;
        if (i10 == 2) {
            int D9 = eVar.D();
            R(D9);
            int f10 = eVar.f() + D9;
            do {
                abstractC0603t.k(eVar.t());
            } while (eVar.f() < f10);
            return;
        }
        if (i10 != 5) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        do {
            abstractC0603t.k(eVar.t());
            if (eVar.g()) {
                return;
            } else {
                C9 = eVar.C();
            }
        } while (C9 == this.f8983b);
        this.f8985d = C9;
    }

    public void w(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 0) {
            do {
                ((V) interfaceC0388y).add(Integer.valueOf(eVar.u()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int f9 = eVar.f() + eVar.D();
        do {
            ((V) interfaceC0388y).add(Integer.valueOf(eVar.u()));
        } while (eVar.f() < f9);
        O(f9);
    }

    public void x(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof AbstractC0608y;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 0) {
                do {
                    list.add(Integer.valueOf(eVar.u()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int f9 = eVar.f() + eVar.D();
            do {
                list.add(Integer.valueOf(eVar.u()));
            } while (eVar.f() < f9);
            O(f9);
            return;
        }
        AbstractC0608y abstractC0608y = (AbstractC0608y) list;
        int i10 = this.f8983b & 7;
        if (i10 == 0) {
            do {
                abstractC0608y.k(eVar.u());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int f10 = eVar.f() + eVar.D();
        do {
            abstractC0608y.k(eVar.u());
        } while (eVar.f() < f10);
        O(f10);
    }

    public void y(InterfaceC0388y interfaceC0388y) {
        int C8;
        int i9 = this.f8983b & 7;
        E4.e eVar = (E4.e) this.f8986e;
        if (i9 == 0) {
            do {
                ((V) interfaceC0388y).add(Long.valueOf(eVar.v()));
                if (eVar.g()) {
                    return;
                } else {
                    C8 = eVar.C();
                }
            } while (C8 == this.f8983b);
            this.f8985d = C8;
            return;
        }
        if (i9 != 2) {
            throw B.b();
        }
        int f9 = eVar.f() + eVar.D();
        do {
            ((V) interfaceC0388y).add(Long.valueOf(eVar.v()));
        } while (eVar.f() < f9);
        O(f9);
    }

    public void z(List list) {
        int C8;
        int C9;
        boolean z8 = list instanceof com.google.crypto.tink.shaded.protobuf.K;
        E4.e eVar = (E4.e) this.f8986e;
        if (!z8) {
            int i9 = this.f8983b & 7;
            if (i9 == 0) {
                do {
                    list.add(Long.valueOf(eVar.v()));
                    if (eVar.g()) {
                        return;
                    } else {
                        C8 = eVar.C();
                    }
                } while (C8 == this.f8983b);
                this.f8985d = C8;
                return;
            }
            if (i9 != 2) {
                throw com.google.crypto.tink.shaded.protobuf.D.c();
            }
            int f9 = eVar.f() + eVar.D();
            do {
                list.add(Long.valueOf(eVar.v()));
            } while (eVar.f() < f9);
            O(f9);
            return;
        }
        com.google.crypto.tink.shaded.protobuf.K k2 = (com.google.crypto.tink.shaded.protobuf.K) list;
        int i10 = this.f8983b & 7;
        if (i10 == 0) {
            do {
                k2.k(eVar.v());
                if (eVar.g()) {
                    return;
                } else {
                    C9 = eVar.C();
                }
            } while (C9 == this.f8983b);
            this.f8985d = C9;
            return;
        }
        if (i10 != 2) {
            throw com.google.crypto.tink.shaded.protobuf.D.c();
        }
        int f10 = eVar.f() + eVar.D();
        do {
            k2.k(eVar.v());
        } while (eVar.f() < f10);
        O(f10);
    }

    public C0376l(E4.e eVar, byte b9) {
        com.google.crypto.tink.shaded.protobuf.B.a(eVar, "input");
        this.f8986e = eVar;
        eVar.f2060b = this;
    }
}
