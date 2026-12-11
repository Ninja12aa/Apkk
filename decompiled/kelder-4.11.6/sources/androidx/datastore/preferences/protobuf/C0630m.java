package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.measurement.AbstractC0863j0;
import com.google.android.gms.internal.measurement.C0783b0;
import com.google.android.gms.internal.measurement.C0873k0;
import com.google.android.gms.internal.measurement.C0965u0;
import com.google.android.gms.internal.measurement.C0974v0;
import com.google.android.gms.internal.measurement.C1001y0;
import com.google.android.gms.internal.measurement.EnumC0784b1;
import com.google.android.gms.internal.measurement.InterfaceC0956t0;
import com.google.android.gms.internal.measurement.K0;
import com.google.android.gms.internal.measurement.N0;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC1236k;
import com.google.protobuf.AbstractC1244o;
import com.google.protobuf.C1225e0;
import com.google.protobuf.C1226f;
import com.google.protobuf.C1253t;
import com.google.protobuf.C1259w;
import com.google.protobuf.C1262x0;
import com.google.protobuf.InterfaceC1217a0;
import com.google.protobuf.Z0;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.List;

/* renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0630m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5765a;

    /* renamed from: b, reason: collision with root package name */
    public int f5766b;

    /* renamed from: c, reason: collision with root package name */
    public int f5767c;

    /* renamed from: d, reason: collision with root package name */
    public int f5768d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f5769e;

    public C0630m(com.google.android.gms.internal.measurement.X x6) {
        this.f5765a = 2;
        this.f5768d = 0;
        this.f5769e = x6;
        x6.f7182U = this;
    }

    public static void U(int i5) {
        if ((i5 & 3) != 0) {
            throw com.google.protobuf.X.f();
        }
    }

    public static void V(int i5) {
        if ((i5 & 7) != 0) {
            throw com.google.protobuf.X.f();
        }
    }

    public static final void r0(int i5) {
        if ((i5 & 3) != 0) {
            throw new C0974v0("Failed to parse the message.");
        }
    }

    public static final void s0(int i5) {
        if ((i5 & 7) != 0) {
            throw new C0974v0("Failed to parse the message.");
        }
    }

    public void A(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof com.google.protobuf.J;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1244o.q()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int d4 = abstractC1244o.d() + abstractC1244o.A();
            do {
                list.add(Integer.valueOf(abstractC1244o.q()));
            } while (abstractC1244o.d() < d4);
            R(d4);
            return;
        }
        com.google.protobuf.J j = (com.google.protobuf.J) list;
        int i6 = this.f5766b & 7;
        if (i6 == 0) {
            do {
                j.b(abstractC1244o.q());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int d6 = abstractC1244o.d() + abstractC1244o.A();
        do {
            j.b(abstractC1244o.q());
        } while (abstractC1244o.d() < d6);
        R(d6);
    }

    public void B(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 0) {
            do {
                ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.n()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int b2 = abstractC0629l.b() + abstractC0629l.v();
        do {
            ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.n()));
        } while (abstractC0629l.b() < b2);
        R(b2);
    }

    public void C(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof C1225e0;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1244o.r()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int d4 = abstractC1244o.d() + abstractC1244o.A();
            do {
                list.add(Long.valueOf(abstractC1244o.r()));
            } while (abstractC1244o.d() < d4);
            R(d4);
            return;
        }
        C1225e0 c1225e0 = (C1225e0) list;
        int i6 = this.f5766b & 7;
        if (i6 == 0) {
            do {
                c1225e0.b(abstractC1244o.r());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int d6 = abstractC1244o.d() + abstractC1244o.A();
        do {
            c1225e0.b(abstractC1244o.r());
        } while (abstractC1244o.d() < d6);
        R(d6);
    }

    public void D(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 2) {
            int v3 = abstractC0629l.v();
            if ((v3 & 3) != 0) {
                throw new C("Failed to parse the message.");
            }
            int b2 = abstractC0629l.b() + v3;
            do {
                ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.o()));
            } while (abstractC0629l.b() < b2);
            return;
        }
        if (i5 != 5) {
            throw C.b();
        }
        do {
            ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.o()));
            if (abstractC0629l.c()) {
                return;
            } else {
                u3 = abstractC0629l.u();
            }
        } while (u3 == this.f5766b);
        this.f5768d = u3;
    }

    public void E(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof com.google.protobuf.J;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 2) {
                int A6 = abstractC1244o.A();
                U(A6);
                int d4 = abstractC1244o.d() + A6;
                do {
                    list.add(Integer.valueOf(abstractC1244o.t()));
                } while (abstractC1244o.d() < d4);
                return;
            }
            if (i5 != 5) {
                throw com.google.protobuf.X.c();
            }
            do {
                list.add(Integer.valueOf(abstractC1244o.t()));
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z2 = abstractC1244o.z();
                }
            } while (z2 == this.f5766b);
            this.f5768d = z2;
            return;
        }
        com.google.protobuf.J j = (com.google.protobuf.J) list;
        int i6 = this.f5766b & 7;
        if (i6 == 2) {
            int A7 = abstractC1244o.A();
            U(A7);
            int d6 = abstractC1244o.d() + A7;
            do {
                j.b(abstractC1244o.t());
            } while (abstractC1244o.d() < d6);
            return;
        }
        if (i6 != 5) {
            throw com.google.protobuf.X.c();
        }
        do {
            j.b(abstractC1244o.t());
            if (abstractC1244o.e()) {
                return;
            } else {
                z6 = abstractC1244o.z();
            }
        } while (z6 == this.f5766b);
        this.f5768d = z6;
    }

    public void F(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 1) {
            do {
                ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.p()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int v3 = abstractC0629l.v();
        if ((v3 & 7) != 0) {
            throw new C("Failed to parse the message.");
        }
        int b2 = abstractC0629l.b() + v3;
        do {
            ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.p()));
        } while (abstractC0629l.b() < b2);
    }

    public void G(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof C1225e0;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 1) {
                do {
                    list.add(Long.valueOf(abstractC1244o.u()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int A6 = abstractC1244o.A();
            V(A6);
            int d4 = abstractC1244o.d() + A6;
            do {
                list.add(Long.valueOf(abstractC1244o.u()));
            } while (abstractC1244o.d() < d4);
            return;
        }
        C1225e0 c1225e0 = (C1225e0) list;
        int i6 = this.f5766b & 7;
        if (i6 == 1) {
            do {
                c1225e0.b(abstractC1244o.u());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int A7 = abstractC1244o.A();
        V(A7);
        int d6 = abstractC1244o.d() + A7;
        do {
            c1225e0.b(abstractC1244o.u());
        } while (abstractC1244o.d() < d6);
    }

    public void H(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 0) {
            do {
                ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.q()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int b2 = abstractC0629l.b() + abstractC0629l.v();
        do {
            ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.q()));
        } while (abstractC0629l.b() < b2);
        R(b2);
    }

    public void I(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof com.google.protobuf.J;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1244o.v()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int d4 = abstractC1244o.d() + abstractC1244o.A();
            do {
                list.add(Integer.valueOf(abstractC1244o.v()));
            } while (abstractC1244o.d() < d4);
            R(d4);
            return;
        }
        com.google.protobuf.J j = (com.google.protobuf.J) list;
        int i6 = this.f5766b & 7;
        if (i6 == 0) {
            do {
                j.b(abstractC1244o.v());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int d6 = abstractC1244o.d() + abstractC1244o.A();
        do {
            j.b(abstractC1244o.v());
        } while (abstractC1244o.d() < d6);
        R(d6);
    }

    public void J(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 0) {
            do {
                ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.r()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int b2 = abstractC0629l.b() + abstractC0629l.v();
        do {
            ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.r()));
        } while (abstractC0629l.b() < b2);
        R(b2);
    }

    public void K(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof C1225e0;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1244o.w()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int d4 = abstractC1244o.d() + abstractC1244o.A();
            do {
                list.add(Long.valueOf(abstractC1244o.w()));
            } while (abstractC1244o.d() < d4);
            R(d4);
            return;
        }
        C1225e0 c1225e0 = (C1225e0) list;
        int i6 = this.f5766b & 7;
        if (i6 == 0) {
            do {
                c1225e0.b(abstractC1244o.w());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int d6 = abstractC1244o.d() + abstractC1244o.A();
        do {
            c1225e0.b(abstractC1244o.w());
        } while (abstractC1244o.d() < d6);
        R(d6);
    }

    public void L(InterfaceC0642z interfaceC0642z, boolean z2) {
        String s6;
        int u3;
        if ((this.f5766b & 7) != 2) {
            throw C.b();
        }
        do {
            AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
            if (z2) {
                S(2);
                s6 = abstractC0629l.t();
            } else {
                S(2);
                s6 = abstractC0629l.s();
            }
            ((W) interfaceC0642z).add(s6);
            if (abstractC0629l.c()) {
                return;
            } else {
                u3 = abstractC0629l.u();
            }
        } while (u3 == this.f5766b);
        this.f5768d = u3;
    }

    public void M(List list, boolean z2) {
        String x6;
        int z6;
        int z7;
        if ((this.f5766b & 7) != 2) {
            throw com.google.protobuf.X.c();
        }
        boolean z8 = list instanceof InterfaceC1217a0;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (z8 && !z2) {
            InterfaceC1217a0 interfaceC1217a0 = (InterfaceC1217a0) list;
            do {
                interfaceC1217a0.e(k());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z7 = abstractC1244o.z();
                }
            } while (z7 == this.f5766b);
            this.f5768d = z7;
            return;
        }
        do {
            if (z2) {
                S(2);
                x6 = abstractC1244o.y();
            } else {
                S(2);
                x6 = abstractC1244o.x();
            }
            list.add(x6);
            if (abstractC1244o.e()) {
                return;
            } else {
                z6 = abstractC1244o.z();
            }
        } while (z6 == this.f5766b);
        this.f5768d = z6;
    }

    public void N(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 0) {
            do {
                ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.v()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int b2 = abstractC0629l.b() + abstractC0629l.v();
        do {
            ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.v()));
        } while (abstractC0629l.b() < b2);
        R(b2);
    }

    public void O(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof com.google.protobuf.J;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1244o.A()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int d4 = abstractC1244o.d() + abstractC1244o.A();
            do {
                list.add(Integer.valueOf(abstractC1244o.A()));
            } while (abstractC1244o.d() < d4);
            R(d4);
            return;
        }
        com.google.protobuf.J j = (com.google.protobuf.J) list;
        int i6 = this.f5766b & 7;
        if (i6 == 0) {
            do {
                j.b(abstractC1244o.A());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int d6 = abstractC1244o.d() + abstractC1244o.A();
        do {
            j.b(abstractC1244o.A());
        } while (abstractC1244o.d() < d6);
        R(d6);
    }

    public void P(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 0) {
            do {
                ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.w()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int b2 = abstractC0629l.b() + abstractC0629l.v();
        do {
            ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.w()));
        } while (abstractC0629l.b() < b2);
        R(b2);
    }

    public void Q(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof C1225e0;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 0) {
                do {
                    list.add(Long.valueOf(abstractC1244o.B()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int d4 = abstractC1244o.d() + abstractC1244o.A();
            do {
                list.add(Long.valueOf(abstractC1244o.B()));
            } while (abstractC1244o.d() < d4);
            R(d4);
            return;
        }
        C1225e0 c1225e0 = (C1225e0) list;
        int i6 = this.f5766b & 7;
        if (i6 == 0) {
            do {
                c1225e0.b(abstractC1244o.B());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int d6 = abstractC1244o.d() + abstractC1244o.A();
        do {
            c1225e0.b(abstractC1244o.B());
        } while (abstractC1244o.d() < d6);
        R(d6);
    }

    public void R(int i5) {
        switch (this.f5765a) {
            case 0:
                if (((AbstractC0629l) this.f5769e).b() != i5) {
                    throw C.e();
                }
                return;
            default:
                if (((AbstractC1244o) this.f5769e).d() != i5) {
                    throw com.google.protobuf.X.g();
                }
                return;
        }
    }

    public void S(int i5) {
        switch (this.f5765a) {
            case 0:
                if ((this.f5766b & 7) != i5) {
                    throw C.b();
                }
                return;
            default:
                if ((this.f5766b & 7) != i5) {
                    throw com.google.protobuf.X.c();
                }
                return;
        }
    }

    public boolean T() {
        int i5;
        int i6;
        switch (this.f5765a) {
            case 0:
                AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
                if (abstractC0629l.c() || (i5 = this.f5766b) == this.f5767c) {
                    return false;
                }
                return abstractC0629l.x(i5);
            default:
                AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
                if (abstractC1244o.e() || (i6 = this.f5766b) == this.f5767c) {
                    return false;
                }
                return abstractC1244o.C(i6);
        }
    }

    public void W(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C1001y0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C1001y0 c1001y0 = (C1001y0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int f6 = x6.f() + x6.B();
                do {
                    c1001y0.f(x6.s());
                } while (x6.f() < f6);
                q0(f6);
                return;
            }
            do {
                c1001y0.f(x6.s());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int f7 = x6.f() + x6.B();
                do {
                    interfaceC0956t0.add(Long.valueOf(x6.s()));
                } while (x6.f() < f7);
                q0(f7);
                return;
            }
            do {
                interfaceC0956t0.add(Long.valueOf(x6.s()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public void X(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C0873k0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C0873k0 c0873k0 = (C0873k0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int f6 = x6.f() + x6.B();
                do {
                    c0873k0.f(x6.t());
                } while (x6.f() < f6);
                q0(f6);
                return;
            }
            do {
                c0873k0.f(x6.t());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int f7 = x6.f() + x6.B();
                do {
                    interfaceC0956t0.add(Integer.valueOf(x6.t()));
                } while (x6.f() < f7);
                q0(f7);
                return;
            }
            do {
                interfaceC0956t0.add(Integer.valueOf(x6.t()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public void Y(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C1001y0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C1001y0 c1001y0 = (C1001y0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int B6 = x6.B();
                s0(B6);
                int f6 = x6.f() + B6;
                do {
                    c1001y0.f(x6.u());
                } while (x6.f() < f6);
                return;
            }
            do {
                c1001y0.f(x6.u());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int B7 = x6.B();
                s0(B7);
                int f7 = x6.f() + B7;
                do {
                    interfaceC0956t0.add(Long.valueOf(x6.u()));
                } while (x6.f() < f7);
                return;
            }
            do {
                interfaceC0956t0.add(Long.valueOf(x6.u()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public void Z(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C0873k0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C0873k0 c0873k0 = (C0873k0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 == 2) {
                int B6 = x6.B();
                r0(B6);
                int f6 = x6.f() + B6;
                do {
                    c0873k0.f(x6.v());
                } while (x6.f() < f6);
                return;
            }
            if (i6 != 5) {
                throw new C0965u0();
            }
            do {
                c0873k0.f(x6.v());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 == 2) {
                int B7 = x6.B();
                r0(B7);
                int f7 = x6.f() + B7;
                do {
                    interfaceC0956t0.add(Integer.valueOf(x6.v()));
                } while (x6.f() < f7);
                return;
            }
            if (i7 != 5) {
                throw new C0965u0();
            }
            do {
                interfaceC0956t0.add(Integer.valueOf(x6.v()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public c4.a a() {
        return ((c4.a[]) this.f5769e)[this.f5766b];
    }

    public void a0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5 = this.f5766b & 7;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (i5 == 0) {
            do {
                interfaceC0956t0.add(Boolean.valueOf(x6.w()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            this.f5768d = m6;
            return;
        }
        if (i5 != 2) {
            throw new C0965u0();
        }
        int f6 = x6.f() + x6.B();
        do {
            interfaceC0956t0.add(Boolean.valueOf(x6.w()));
        } while (x6.f() < f6);
        q0(f6);
    }

    public int b() {
        switch (this.f5765a) {
            case 0:
                int i5 = this.f5768d;
                if (i5 != 0) {
                    this.f5766b = i5;
                    this.f5768d = 0;
                } else {
                    this.f5766b = ((AbstractC0629l) this.f5769e).u();
                }
                int i6 = this.f5766b;
                if (i6 == 0 || i6 == this.f5767c) {
                    return Integer.MAX_VALUE;
                }
                return i6 >>> 3;
            default:
                int i7 = this.f5768d;
                if (i7 != 0) {
                    this.f5766b = i7;
                    this.f5768d = 0;
                } else {
                    this.f5766b = ((AbstractC1244o) this.f5769e).z();
                }
                int i8 = this.f5766b;
                if (i8 == 0 || i8 == this.f5767c) {
                    return Integer.MAX_VALUE;
                }
                return i8 >>> 3;
        }
    }

    public void b0(InterfaceC0956t0 interfaceC0956t0, boolean z2) {
        String x6;
        int m6;
        if ((this.f5766b & 7) != 2) {
            throw new C0965u0();
        }
        do {
            com.google.android.gms.internal.measurement.X x7 = (com.google.android.gms.internal.measurement.X) this.f5769e;
            if (z2) {
                m0(2);
                x6 = x7.y();
            } else {
                m0(2);
                x6 = x7.x();
            }
            interfaceC0956t0.add(x6);
            if (x7.e()) {
                return;
            } else {
                m6 = x7.m();
            }
        } while (m6 == this.f5766b);
        this.f5768d = m6;
    }

    public byte[][] c(int i5, int i6) {
        int i7 = this.f5767c;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i7 * i6, this.f5768d * i5);
        int i8 = i7 * i6;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = (i8 - i9) - 1;
            byte[] bArr2 = (byte[]) ((c4.a[]) this.f5769e)[i9 / i6].f6551U;
            int length = bArr2.length * i5;
            byte[] bArr3 = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                bArr3[i11] = bArr2[i11 / i5];
            }
            bArr[i10] = bArr3;
        }
        return bArr;
    }

    public void c0(InterfaceC0956t0 interfaceC0956t0, N0 n02, C0783b0 c0783b0) {
        int m6;
        int i5 = this.f5766b;
        if ((i5 & 7) != 2) {
            throw new C0965u0();
        }
        do {
            AbstractC0863j0 zza = n02.zza();
            n0(zza, n02, c0783b0);
            n02.g(zza);
            interfaceC0956t0.add(zza);
            com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
            if (x6.e() || this.f5768d != 0) {
                return;
            } else {
                m6 = x6.m();
            }
        } while (m6 == i5);
        this.f5768d = m6;
    }

    public void d(Object obj, Y y6, C0634q c0634q) {
        int i5 = this.f5767c;
        this.f5767c = ((this.f5766b >>> 3) << 3) | 4;
        try {
            y6.h(obj, this, c0634q);
            if (this.f5766b == this.f5767c) {
            } else {
                throw new C("Failed to parse the message.");
            }
        } finally {
            this.f5767c = i5;
        }
    }

    public void d0(InterfaceC0956t0 interfaceC0956t0, N0 n02, C0783b0 c0783b0) {
        int m6;
        int i5 = this.f5766b;
        if ((i5 & 7) != 3) {
            throw new C0965u0();
        }
        do {
            AbstractC0863j0 zza = n02.zza();
            o0(zza, n02, c0783b0);
            n02.g(zza);
            interfaceC0956t0.add(zza);
            com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
            if (x6.e() || this.f5768d != 0) {
                return;
            } else {
                m6 = x6.m();
            }
        } while (m6 == i5);
        this.f5768d = m6;
    }

    public void e(Object obj, A0 a02, C1259w c1259w) {
        int i5 = this.f5767c;
        this.f5767c = ((this.f5766b >>> 3) << 3) | 4;
        try {
            a02.j(obj, this, c1259w);
            if (this.f5766b == this.f5767c) {
            } else {
                throw com.google.protobuf.X.f();
            }
        } finally {
            this.f5767c = i5;
        }
    }

    public void e0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        if ((this.f5766b & 7) != 2) {
            throw new C0965u0();
        }
        do {
            interfaceC0956t0.add(u0());
            com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
            if (x6.e()) {
                return;
            } else {
                m6 = x6.m();
            }
        } while (m6 == this.f5766b);
        this.f5768d = m6;
    }

    public void f(Object obj, Y y6, C0634q c0634q) {
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        int v3 = abstractC0629l.v();
        if (abstractC0629l.f5756a >= 100) {
            throw new C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int e6 = abstractC0629l.e(v3);
        abstractC0629l.f5756a++;
        y6.h(obj, this, c0634q);
        abstractC0629l.a(0);
        abstractC0629l.f5756a--;
        abstractC0629l.d(e6);
    }

    public void f0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C0873k0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C0873k0 c0873k0 = (C0873k0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int f6 = x6.f() + x6.B();
                do {
                    c0873k0.f(x6.B());
                } while (x6.f() < f6);
                q0(f6);
                return;
            }
            do {
                c0873k0.f(x6.B());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int f7 = x6.f() + x6.B();
                do {
                    interfaceC0956t0.add(Integer.valueOf(x6.B()));
                } while (x6.f() < f7);
                q0(f7);
                return;
            }
            do {
                interfaceC0956t0.add(Integer.valueOf(x6.B()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public void g(Object obj, A0 a02, C1259w c1259w) {
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        int A6 = abstractC1244o.A();
        if (abstractC1244o.f8385a >= 100) {
            throw new com.google.protobuf.X("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i5 = abstractC1244o.i(A6);
        abstractC1244o.f8385a++;
        a02.j(obj, this, c1259w);
        abstractC1244o.a(0);
        abstractC1244o.f8385a--;
        abstractC1244o.h(i5);
    }

    public void g0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C0873k0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C0873k0 c0873k0 = (C0873k0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int f6 = x6.f() + x6.B();
                do {
                    c0873k0.f(x6.C());
                } while (x6.f() < f6);
                q0(f6);
                return;
            }
            do {
                c0873k0.f(x6.C());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int f7 = x6.f() + x6.B();
                do {
                    interfaceC0956t0.add(Integer.valueOf(x6.C()));
                } while (x6.f() < f7);
                q0(f7);
                return;
            }
            do {
                interfaceC0956t0.add(Integer.valueOf(x6.C()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public void h(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 0) {
            do {
                ((W) interfaceC0642z).add(Boolean.valueOf(abstractC0629l.f()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int b2 = abstractC0629l.b() + abstractC0629l.v();
        do {
            ((W) interfaceC0642z).add(Boolean.valueOf(abstractC0629l.f()));
        } while (abstractC0629l.b() < b2);
        R(b2);
    }

    public void h0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C0873k0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C0873k0 c0873k0 = (C0873k0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 == 2) {
                int B6 = x6.B();
                r0(B6);
                int f6 = x6.f() + B6;
                do {
                    c0873k0.f(x6.D());
                } while (x6.f() < f6);
                return;
            }
            if (i6 != 5) {
                throw new C0965u0();
            }
            do {
                c0873k0.f(x6.D());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 == 2) {
                int B7 = x6.B();
                r0(B7);
                int f7 = x6.f() + B7;
                do {
                    interfaceC0956t0.add(Integer.valueOf(x6.D()));
                } while (x6.f() < f7);
                return;
            }
            if (i7 != 5) {
                throw new C0965u0();
            }
            do {
                interfaceC0956t0.add(Integer.valueOf(x6.D()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public void i(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof C1226f;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 0) {
                do {
                    list.add(Boolean.valueOf(abstractC1244o.j()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int d4 = abstractC1244o.d() + abstractC1244o.A();
            do {
                list.add(Boolean.valueOf(abstractC1244o.j()));
            } while (abstractC1244o.d() < d4);
            R(d4);
            return;
        }
        C1226f c1226f = (C1226f) list;
        int i6 = this.f5766b & 7;
        if (i6 == 0) {
            do {
                c1226f.b(abstractC1244o.j());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int d6 = abstractC1244o.d() + abstractC1244o.A();
        do {
            c1226f.b(abstractC1244o.j());
        } while (abstractC1244o.d() < d6);
        R(d6);
    }

    public void i0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C1001y0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C1001y0 c1001y0 = (C1001y0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int B6 = x6.B();
                s0(B6);
                int f6 = x6.f() + B6;
                do {
                    c1001y0.f(x6.E());
                } while (x6.f() < f6);
                return;
            }
            do {
                c1001y0.f(x6.E());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 1) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int B7 = x6.B();
                s0(B7);
                int f7 = x6.f() + B7;
                do {
                    interfaceC0956t0.add(Long.valueOf(x6.E()));
                } while (x6.f() < f7);
                return;
            }
            do {
                interfaceC0956t0.add(Long.valueOf(x6.E()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public AbstractC0626i j() {
        S(2);
        return ((AbstractC0629l) this.f5769e).g();
    }

    public void j0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C0873k0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C0873k0 c0873k0 = (C0873k0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int f6 = x6.f() + x6.B();
                do {
                    c0873k0.f(x6.F());
                } while (x6.f() < f6);
                q0(f6);
                return;
            }
            do {
                c0873k0.f(x6.F());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int f7 = x6.f() + x6.B();
                do {
                    interfaceC0956t0.add(Integer.valueOf(x6.F()));
                } while (x6.f() < f7);
                q0(f7);
                return;
            }
            do {
                interfaceC0956t0.add(Integer.valueOf(x6.F()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public AbstractC1236k k() {
        S(2);
        return ((AbstractC1244o) this.f5769e).k();
    }

    public void k0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C1001y0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C1001y0 c1001y0 = (C1001y0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int f6 = x6.f() + x6.B();
                do {
                    c1001y0.f(x6.G());
                } while (x6.f() < f6);
                q0(f6);
                return;
            }
            do {
                c1001y0.f(x6.G());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int f7 = x6.f() + x6.B();
                do {
                    interfaceC0956t0.add(Long.valueOf(x6.G()));
                } while (x6.f() < f7);
                q0(f7);
                return;
            }
            do {
                interfaceC0956t0.add(Long.valueOf(x6.G()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public void l(InterfaceC0642z interfaceC0642z) {
        int u3;
        if ((this.f5766b & 7) != 2) {
            throw C.b();
        }
        do {
            ((W) interfaceC0642z).add(j());
            AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
            if (abstractC0629l.c()) {
                return;
            } else {
                u3 = abstractC0629l.u();
            }
        } while (u3 == this.f5766b);
        this.f5768d = u3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x007e, code lost:
    
        r12.put(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0081, code lost:
    
        r1.c(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0084, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0042 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l0(com.google.android.gms.internal.measurement.A0 r12, B.B0 r13, com.google.android.gms.internal.measurement.C0783b0 r14) {
        /*
            r11 = this;
            r0 = 2
            r11.m0(r0)
            java.lang.Object r1 = r11.f5769e
            com.google.android.gms.internal.measurement.X r1 = (com.google.android.gms.internal.measurement.X) r1
            int r2 = r1.B()
            int r2 = r1.b(r2)
            java.lang.Object r3 = r13.f65V
            java.lang.String r4 = ""
            r5 = r3
        L15:
            int r6 = r11.t0()     // Catch: java.lang.Throwable -> L49
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r7) goto L7e
            boolean r7 = r1.e()     // Catch: java.lang.Throwable -> L49
            if (r7 == 0) goto L25
            goto L7e
        L25:
            r7 = 0
            r8 = 1
            java.lang.String r9 = "Unable to parse map entry."
            if (r6 == r8) goto L5a
            if (r6 == r0) goto L4d
            boolean r6 = r1.e()     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            if (r6 != 0) goto L3f
            int r6 = r11.f5766b     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            int r8 = r11.f5767c     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            if (r6 != r8) goto L3a
            goto L3f
        L3a:
            boolean r6 = r1.o(r6)     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            goto L40
        L3f:
            r6 = r7
        L40:
            if (r6 == 0) goto L43
            goto L15
        L43:
            com.google.android.gms.internal.measurement.v0 r6 = new com.google.android.gms.internal.measurement.v0     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            r6.<init>(r9)     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            throw r6     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
        L49:
            r12 = move-exception
            goto L85
        L4b:
            r6 = move-exception
            goto L64
        L4d:
            java.lang.Object r6 = r13.f64U     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            com.google.android.gms.internal.measurement.b1 r6 = (com.google.android.gms.internal.measurement.EnumC0784b1) r6     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            java.lang.Class r8 = r3.getClass()     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            java.lang.Object r5 = r11.p0(r6, r8, r14)     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            goto L15
        L5a:
            java.lang.Object r6 = r13.f63T     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            com.google.android.gms.internal.measurement.b1 r6 = (com.google.android.gms.internal.measurement.EnumC0784b1) r6     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            r8 = 0
            java.lang.Object r4 = r11.p0(r6, r8, r8)     // Catch: java.lang.Throwable -> L49 com.google.android.gms.internal.measurement.C0965u0 -> L4b
            goto L15
        L64:
            boolean r8 = r1.e()     // Catch: java.lang.Throwable -> L49
            if (r8 != 0) goto L75
            int r8 = r11.f5766b     // Catch: java.lang.Throwable -> L49
            int r10 = r11.f5767c     // Catch: java.lang.Throwable -> L49
            if (r8 != r10) goto L71
            goto L75
        L71:
            boolean r7 = r1.o(r8)     // Catch: java.lang.Throwable -> L49
        L75:
            if (r7 == 0) goto L78
            goto L15
        L78:
            com.google.android.gms.internal.measurement.v0 r12 = new com.google.android.gms.internal.measurement.v0     // Catch: java.lang.Throwable -> L49
            r12.<init>(r9, r6)     // Catch: java.lang.Throwable -> L49
            throw r12     // Catch: java.lang.Throwable -> L49
        L7e:
            r12.put(r4, r5)     // Catch: java.lang.Throwable -> L49
            r1.c(r2)
            return
        L85:
            r1.c(r2)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0630m.l0(com.google.android.gms.internal.measurement.A0, B.B0, com.google.android.gms.internal.measurement.b0):void");
    }

    public void m(List list) {
        int z2;
        if ((this.f5766b & 7) != 2) {
            throw com.google.protobuf.X.c();
        }
        do {
            list.add(k());
            AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
            if (abstractC1244o.e()) {
                return;
            } else {
                z2 = abstractC1244o.z();
            }
        } while (z2 == this.f5766b);
        this.f5768d = z2;
    }

    public void m0(int i5) {
        if ((this.f5766b & 7) != i5) {
            throw new C0965u0();
        }
    }

    public void n(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 1) {
            do {
                ((W) interfaceC0642z).add(Double.valueOf(abstractC0629l.h()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int v3 = abstractC0629l.v();
        if ((v3 & 7) != 0) {
            throw new C("Failed to parse the message.");
        }
        int b2 = abstractC0629l.b() + v3;
        do {
            ((W) interfaceC0642z).add(Double.valueOf(abstractC0629l.h()));
        } while (abstractC0629l.b() < b2);
    }

    public void n0(Object obj, N0 n02, C0783b0 c0783b0) {
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        int B6 = x6.B();
        if (x6.f7180S + x6.f7181T >= 100) {
            throw new C0974v0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int b2 = x6.b(B6);
        x6.f7180S++;
        n02.e(obj, this, c0783b0);
        x6.n(0);
        x6.f7180S--;
        x6.c(b2);
    }

    public void o(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof C1253t;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 1) {
                do {
                    list.add(Double.valueOf(abstractC1244o.l()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int A6 = abstractC1244o.A();
            V(A6);
            int d4 = abstractC1244o.d() + A6;
            do {
                list.add(Double.valueOf(abstractC1244o.l()));
            } while (abstractC1244o.d() < d4);
            return;
        }
        C1253t c1253t = (C1253t) list;
        int i6 = this.f5766b & 7;
        if (i6 == 1) {
            do {
                c1253t.b(abstractC1244o.l());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int A7 = abstractC1244o.A();
        V(A7);
        int d6 = abstractC1244o.d() + A7;
        do {
            c1253t.b(abstractC1244o.l());
        } while (abstractC1244o.d() < d6);
    }

    public void o0(Object obj, N0 n02, C0783b0 c0783b0) {
        int i5 = this.f5767c;
        this.f5767c = ((this.f5766b >>> 3) << 3) | 4;
        try {
            n02.e(obj, this, c0783b0);
            if (this.f5766b == this.f5767c) {
            } else {
                throw new C0974v0("Failed to parse the message.");
            }
        } finally {
            this.f5767c = i5;
        }
    }

    public void p(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 0) {
            do {
                ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.i()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int b2 = abstractC0629l.b() + abstractC0629l.v();
        do {
            ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.i()));
        } while (abstractC0629l.b() < b2);
        R(b2);
    }

    public Object p0(EnumC0784b1 enumC0784b1, Class cls, C0783b0 c0783b0) {
        EnumC0784b1 enumC0784b12 = EnumC0784b1.f7250U;
        int ordinal = enumC0784b1.ordinal();
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        switch (ordinal) {
            case 0:
                m0(1);
                return Double.valueOf(x6.p());
            case 1:
                m0(5);
                return Float.valueOf(x6.q());
            case 2:
                m0(0);
                return Long.valueOf(x6.s());
            case 3:
                m0(0);
                return Long.valueOf(x6.r());
            case 4:
                m0(0);
                return Integer.valueOf(x6.t());
            case 5:
                m0(1);
                return Long.valueOf(x6.u());
            case 6:
                m0(5);
                return Integer.valueOf(x6.v());
            case 7:
                m0(0);
                return Boolean.valueOf(x6.w());
            case 8:
                m0(2);
                return x6.y();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                m0(2);
                N0 a3 = K0.f7001c.a(cls);
                AbstractC0863j0 zza = a3.zza();
                n0(zza, a3, c0783b0);
                a3.g(zza);
                return zza;
            case 11:
                return u0();
            case 12:
                m0(0);
                return Integer.valueOf(x6.B());
            case 13:
                m0(0);
                return Integer.valueOf(x6.C());
            case 14:
                m0(5);
                return Integer.valueOf(x6.D());
            case 15:
                m0(1);
                return Long.valueOf(x6.E());
            case 16:
                m0(0);
                return Integer.valueOf(x6.F());
            case 17:
                m0(0);
                return Long.valueOf(x6.G());
        }
    }

    public void q(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof com.google.protobuf.J;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 0) {
                do {
                    list.add(Integer.valueOf(abstractC1244o.m()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int d4 = abstractC1244o.d() + abstractC1244o.A();
            do {
                list.add(Integer.valueOf(abstractC1244o.m()));
            } while (abstractC1244o.d() < d4);
            R(d4);
            return;
        }
        com.google.protobuf.J j = (com.google.protobuf.J) list;
        int i6 = this.f5766b & 7;
        if (i6 == 0) {
            do {
                j.b(abstractC1244o.m());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int d6 = abstractC1244o.d() + abstractC1244o.A();
        do {
            j.b(abstractC1244o.m());
        } while (abstractC1244o.d() < d6);
        R(d6);
    }

    public void q0(int i5) {
        if (((com.google.android.gms.internal.measurement.X) this.f5769e).f() != i5) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public Object r(t0 t0Var, Class cls, C0634q c0634q) {
        int ordinal = t0Var.ordinal();
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        switch (ordinal) {
            case 0:
                S(1);
                return Double.valueOf(abstractC0629l.h());
            case 1:
                S(5);
                return Float.valueOf(abstractC0629l.l());
            case 2:
                S(0);
                return Long.valueOf(abstractC0629l.n());
            case 3:
                S(0);
                return Long.valueOf(abstractC0629l.w());
            case 4:
                S(0);
                return Integer.valueOf(abstractC0629l.m());
            case 5:
                S(1);
                return Long.valueOf(abstractC0629l.k());
            case 6:
                S(5);
                return Integer.valueOf(abstractC0629l.j());
            case 7:
                S(0);
                return Boolean.valueOf(abstractC0629l.f());
            case 8:
                S(2);
                return abstractC0629l.t();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                S(2);
                Y a3 = V.f5691c.a(cls);
                AbstractC0641y d4 = a3.d();
                f(d4, a3, c0634q);
                a3.b(d4);
                return d4;
            case 11:
                return j();
            case 12:
                S(0);
                return Integer.valueOf(abstractC0629l.v());
            case 13:
                S(0);
                return Integer.valueOf(abstractC0629l.i());
            case 14:
                S(5);
                return Integer.valueOf(abstractC0629l.o());
            case 15:
                S(1);
                return Long.valueOf(abstractC0629l.p());
            case 16:
                S(0);
                return Integer.valueOf(abstractC0629l.q());
            case 17:
                S(0);
                return Long.valueOf(abstractC0629l.r());
        }
    }

    public Object s(Z0 z02, Class cls, C1259w c1259w) {
        int ordinal = z02.ordinal();
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        switch (ordinal) {
            case 0:
                S(1);
                return Double.valueOf(abstractC1244o.l());
            case 1:
                S(5);
                return Float.valueOf(abstractC1244o.p());
            case 2:
                S(0);
                return Long.valueOf(abstractC1244o.r());
            case 3:
                S(0);
                return Long.valueOf(abstractC1244o.B());
            case 4:
                S(0);
                return Integer.valueOf(abstractC1244o.q());
            case 5:
                S(1);
                return Long.valueOf(abstractC1244o.o());
            case 6:
                S(5);
                return Integer.valueOf(abstractC1244o.n());
            case 7:
                S(0);
                return Boolean.valueOf(abstractC1244o.j());
            case 8:
                S(2);
                return abstractC1244o.y();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                S(2);
                A0 a3 = C1262x0.f8423c.a(cls);
                Object d4 = a3.d();
                g(d4, a3, c1259w);
                a3.b(d4);
                return d4;
            case 11:
                return k();
            case 12:
                S(0);
                return Integer.valueOf(abstractC1244o.A());
            case 13:
                S(0);
                return Integer.valueOf(abstractC1244o.m());
            case 14:
                S(5);
                return Integer.valueOf(abstractC1244o.t());
            case 15:
                S(1);
                return Long.valueOf(abstractC1244o.u());
            case 16:
                S(0);
                return Integer.valueOf(abstractC1244o.v());
            case 17:
                S(0);
                return Long.valueOf(abstractC1244o.w());
        }
    }

    public void t(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 2) {
            int v3 = abstractC0629l.v();
            if ((v3 & 3) != 0) {
                throw new C("Failed to parse the message.");
            }
            int b2 = abstractC0629l.b() + v3;
            do {
                ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.j()));
            } while (abstractC0629l.b() < b2);
            return;
        }
        if (i5 != 5) {
            throw C.b();
        }
        do {
            ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.j()));
            if (abstractC0629l.c()) {
                return;
            } else {
                u3 = abstractC0629l.u();
            }
        } while (u3 == this.f5766b);
        this.f5768d = u3;
    }

    public int t0() {
        int i5 = this.f5768d;
        if (i5 != 0) {
            this.f5766b = i5;
            this.f5768d = 0;
        } else {
            i5 = ((com.google.android.gms.internal.measurement.X) this.f5769e).m();
            this.f5766b = i5;
        }
        if (i5 == 0 || i5 == this.f5767c) {
            return Integer.MAX_VALUE;
        }
        return i5 >>> 3;
    }

    public void u(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof com.google.protobuf.J;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 2) {
                int A6 = abstractC1244o.A();
                U(A6);
                int d4 = abstractC1244o.d() + A6;
                do {
                    list.add(Integer.valueOf(abstractC1244o.n()));
                } while (abstractC1244o.d() < d4);
                return;
            }
            if (i5 != 5) {
                throw com.google.protobuf.X.c();
            }
            do {
                list.add(Integer.valueOf(abstractC1244o.n()));
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z2 = abstractC1244o.z();
                }
            } while (z2 == this.f5766b);
            this.f5768d = z2;
            return;
        }
        com.google.protobuf.J j = (com.google.protobuf.J) list;
        int i6 = this.f5766b & 7;
        if (i6 == 2) {
            int A7 = abstractC1244o.A();
            U(A7);
            int d6 = abstractC1244o.d() + A7;
            do {
                j.b(abstractC1244o.n());
            } while (abstractC1244o.d() < d6);
            return;
        }
        if (i6 != 5) {
            throw com.google.protobuf.X.c();
        }
        do {
            j.b(abstractC1244o.n());
            if (abstractC1244o.e()) {
                return;
            } else {
                z6 = abstractC1244o.z();
            }
        } while (z6 == this.f5766b);
        this.f5768d = z6;
    }

    public com.google.android.gms.internal.measurement.U u0() {
        m0(2);
        return ((com.google.android.gms.internal.measurement.X) this.f5769e).z();
    }

    public void v(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 1) {
            do {
                ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.k()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int v3 = abstractC0629l.v();
        if ((v3 & 7) != 0) {
            throw new C("Failed to parse the message.");
        }
        int b2 = abstractC0629l.b() + v3;
        do {
            ((W) interfaceC0642z).add(Long.valueOf(abstractC0629l.k()));
        } while (abstractC0629l.b() < b2);
    }

    public void v0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5 = this.f5766b & 7;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (i5 == 1) {
            do {
                interfaceC0956t0.add(Double.valueOf(x6.p()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            this.f5768d = m6;
            return;
        }
        if (i5 != 2) {
            throw new C0965u0();
        }
        int B6 = x6.B();
        s0(B6);
        int f6 = x6.f() + B6;
        do {
            interfaceC0956t0.add(Double.valueOf(x6.p()));
        } while (x6.f() < f6);
    }

    public void w(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof C1225e0;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 1) {
                do {
                    list.add(Long.valueOf(abstractC1244o.o()));
                    if (abstractC1244o.e()) {
                        return;
                    } else {
                        z2 = abstractC1244o.z();
                    }
                } while (z2 == this.f5766b);
                this.f5768d = z2;
                return;
            }
            if (i5 != 2) {
                throw com.google.protobuf.X.c();
            }
            int A6 = abstractC1244o.A();
            V(A6);
            int d4 = abstractC1244o.d() + A6;
            do {
                list.add(Long.valueOf(abstractC1244o.o()));
            } while (abstractC1244o.d() < d4);
            return;
        }
        C1225e0 c1225e0 = (C1225e0) list;
        int i6 = this.f5766b & 7;
        if (i6 == 1) {
            do {
                c1225e0.b(abstractC1244o.o());
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z6 = abstractC1244o.z();
                }
            } while (z6 == this.f5766b);
            this.f5768d = z6;
            return;
        }
        if (i6 != 2) {
            throw com.google.protobuf.X.c();
        }
        int A7 = abstractC1244o.A();
        V(A7);
        int d6 = abstractC1244o.d() + A7;
        do {
            c1225e0.b(abstractC1244o.o());
        } while (abstractC1244o.d() < d6);
    }

    public void w0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5 = this.f5766b & 7;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (i5 == 2) {
            int B6 = x6.B();
            r0(B6);
            int f6 = x6.f() + B6;
            do {
                interfaceC0956t0.add(Float.valueOf(x6.q()));
            } while (x6.f() < f6);
            return;
        }
        if (i5 != 5) {
            throw new C0965u0();
        }
        do {
            interfaceC0956t0.add(Float.valueOf(x6.q()));
            if (x6.e()) {
                return;
            } else {
                m6 = x6.m();
            }
        } while (m6 == this.f5766b);
        this.f5768d = m6;
    }

    public void x(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 2) {
            int v3 = abstractC0629l.v();
            if ((v3 & 3) != 0) {
                throw new C("Failed to parse the message.");
            }
            int b2 = abstractC0629l.b() + v3;
            do {
                ((W) interfaceC0642z).add(Float.valueOf(abstractC0629l.l()));
            } while (abstractC0629l.b() < b2);
            return;
        }
        if (i5 != 5) {
            throw C.b();
        }
        do {
            ((W) interfaceC0642z).add(Float.valueOf(abstractC0629l.l()));
            if (abstractC0629l.c()) {
                return;
            } else {
                u3 = abstractC0629l.u();
            }
        } while (u3 == this.f5766b);
        this.f5768d = u3;
    }

    public void x0(InterfaceC0956t0 interfaceC0956t0) {
        int m6;
        int i5;
        boolean z2 = interfaceC0956t0 instanceof C1001y0;
        com.google.android.gms.internal.measurement.X x6 = (com.google.android.gms.internal.measurement.X) this.f5769e;
        if (z2) {
            C1001y0 c1001y0 = (C1001y0) interfaceC0956t0;
            int i6 = this.f5766b & 7;
            if (i6 != 0) {
                if (i6 != 2) {
                    throw new C0965u0();
                }
                int f6 = x6.f() + x6.B();
                do {
                    c1001y0.f(x6.r());
                } while (x6.f() < f6);
                q0(f6);
                return;
            }
            do {
                c1001y0.f(x6.r());
                if (x6.e()) {
                    return;
                } else {
                    i5 = x6.m();
                }
            } while (i5 == this.f5766b);
        } else {
            int i7 = this.f5766b & 7;
            if (i7 != 0) {
                if (i7 != 2) {
                    throw new C0965u0();
                }
                int f7 = x6.f() + x6.B();
                do {
                    interfaceC0956t0.add(Long.valueOf(x6.r()));
                } while (x6.f() < f7);
                q0(f7);
                return;
            }
            do {
                interfaceC0956t0.add(Long.valueOf(x6.r()));
                if (x6.e()) {
                    return;
                } else {
                    m6 = x6.m();
                }
            } while (m6 == this.f5766b);
            i5 = m6;
        }
        this.f5768d = i5;
    }

    public void y(List list) {
        int z2;
        int z6;
        boolean z7 = list instanceof com.google.protobuf.B;
        AbstractC1244o abstractC1244o = (AbstractC1244o) this.f5769e;
        if (!z7) {
            int i5 = this.f5766b & 7;
            if (i5 == 2) {
                int A6 = abstractC1244o.A();
                U(A6);
                int d4 = abstractC1244o.d() + A6;
                do {
                    list.add(Float.valueOf(abstractC1244o.p()));
                } while (abstractC1244o.d() < d4);
                return;
            }
            if (i5 != 5) {
                throw com.google.protobuf.X.c();
            }
            do {
                list.add(Float.valueOf(abstractC1244o.p()));
                if (abstractC1244o.e()) {
                    return;
                } else {
                    z2 = abstractC1244o.z();
                }
            } while (z2 == this.f5766b);
            this.f5768d = z2;
            return;
        }
        com.google.protobuf.B b2 = (com.google.protobuf.B) list;
        int i6 = this.f5766b & 7;
        if (i6 == 2) {
            int A7 = abstractC1244o.A();
            U(A7);
            int d6 = abstractC1244o.d() + A7;
            do {
                b2.b(abstractC1244o.p());
            } while (abstractC1244o.d() < d6);
            return;
        }
        if (i6 != 5) {
            throw com.google.protobuf.X.c();
        }
        do {
            b2.b(abstractC1244o.p());
            if (abstractC1244o.e()) {
                return;
            } else {
                z6 = abstractC1244o.z();
            }
        } while (z6 == this.f5766b);
        this.f5768d = z6;
    }

    public void z(InterfaceC0642z interfaceC0642z) {
        int u3;
        int i5 = this.f5766b & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) this.f5769e;
        if (i5 == 0) {
            do {
                ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.m()));
                if (abstractC0629l.c()) {
                    return;
                } else {
                    u3 = abstractC0629l.u();
                }
            } while (u3 == this.f5766b);
            this.f5768d = u3;
            return;
        }
        if (i5 != 2) {
            throw C.b();
        }
        int b2 = abstractC0629l.b() + abstractC0629l.v();
        do {
            ((W) interfaceC0642z).add(Integer.valueOf(abstractC0629l.m()));
        } while (abstractC0629l.b() < b2);
        R(b2);
    }

    public C0630m(int i5, int i6) {
        this.f5765a = 1;
        this.f5769e = new c4.a[i5];
        for (int i7 = 0; i7 < i5; i7++) {
            ((c4.a[]) this.f5769e)[i7] = new c4.a(((i6 + 4) * 17) + 1, 0);
        }
        this.f5768d = i6 * 17;
        this.f5767c = i5;
        this.f5766b = -1;
    }

    public C0630m(AbstractC0629l abstractC0629l) {
        this.f5765a = 0;
        this.f5768d = 0;
        Charset charset = A.f5644a;
        this.f5769e = abstractC0629l;
        abstractC0629l.f5757b = this;
    }

    public C0630m(AbstractC1244o abstractC1244o) {
        this.f5765a = 3;
        this.f5768d = 0;
        com.google.protobuf.V.a(abstractC1244o, "input");
        this.f5769e = abstractC1244o;
        abstractC1244o.f8386b = this;
    }
}
