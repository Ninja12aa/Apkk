package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1822q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1805p1 f18263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18266d = 0;

    private C1822q1(AbstractC1805p1 abstractC1805p1) {
        this.f18263a = abstractC1805p1;
        abstractC1805p1.f18222c = this;
    }

    public static final void v(int i10) throws C1603d2 {
        if ((i10 & 3) != 0) {
            throw new C1603d2("Failed to parse the message.");
        }
    }

    public static final void w(int i10) throws C1603d2 {
        if ((i10 & 7) != 0) {
            throw new C1603d2("Failed to parse the message.");
        }
    }

    public static C1822q1 x(AbstractC1805p1 abstractC1805p1) {
        C1822q1 c1822q1 = abstractC1805p1.f18222c;
        return c1822q1 != null ? c1822q1 : new C1822q1(abstractC1805p1);
    }

    public final void A(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof C1957y1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            C1957y1 c1957y1 = (C1957y1) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iZ = abstractC1805p1.z();
                w(iZ);
                int iD = abstractC1805p1.d() + iZ;
                while (abstractC1805p1.d() < iD) {
                    c1957y1.c(abstractC1805p1.n());
                }
                u(iD);
                return;
            }
            do {
                c1957y1.c(abstractC1805p1.n());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iZ2 = abstractC1805p1.z();
                w(iZ2);
                int iD2 = abstractC1805p1.d() + iZ2;
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Double.valueOf(abstractC1805p1.n()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Double.valueOf(abstractC1805p1.n()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void B(Y1 y10) throws C1603d2 {
        int iK;
        boolean z10 = y10 instanceof G1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            G1 g10 = (G1) y10;
            int i10 = this.f18264b & 7;
            if (i10 == 2) {
                int iZ = abstractC1805p1.z();
                v(iZ);
                int iD = abstractC1805p1.d() + iZ;
                while (abstractC1805p1.d() < iD) {
                    g10.c(abstractC1805p1.o());
                }
                u(iD);
                return;
            }
            if (i10 != 5) {
                throw new C1586c2("Protocol message tag had invalid wire type.");
            }
            do {
                g10.c(abstractC1805p1.o());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 == 2) {
                int iZ2 = abstractC1805p1.z();
                v(iZ2);
                int iD2 = abstractC1805p1.d() + iZ2;
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Float.valueOf(abstractC1805p1.o()));
                }
                u(iD2);
                return;
            }
            if (i11 != 5) {
                throw new C1586c2("Protocol message tag had invalid wire type.");
            }
            do {
                y10.add(Float.valueOf(abstractC1805p1.o()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
        }
        this.f18266d = iK;
    }

    public final void C(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof C1671h2;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            C1671h2 c1671h2 = (C1671h2) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD) {
                    c1671h2.e(abstractC1805p1.p());
                }
                u(iD);
                return;
            }
            do {
                c1671h2.e(abstractC1805p1.p());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD2 = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Long.valueOf(abstractC1805p1.p()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Long.valueOf(abstractC1805p1.p()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void a(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof C1671h2;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            C1671h2 c1671h2 = (C1671h2) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD) {
                    c1671h2.e(abstractC1805p1.q());
                }
                u(iD);
                return;
            }
            do {
                c1671h2.e(abstractC1805p1.q());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD2 = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Long.valueOf(abstractC1805p1.q()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Long.valueOf(abstractC1805p1.q()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void b(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof P1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            P1 p10 = (P1) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD) {
                    p10.e(abstractC1805p1.r());
                }
                u(iD);
                return;
            }
            do {
                p10.e(abstractC1805p1.r());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD2 = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Integer.valueOf(abstractC1805p1.r()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Integer.valueOf(abstractC1805p1.r()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void c(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof C1671h2;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            C1671h2 c1671h2 = (C1671h2) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iZ = abstractC1805p1.z();
                w(iZ);
                int iD = abstractC1805p1.d() + iZ;
                while (abstractC1805p1.d() < iD) {
                    c1671h2.e(abstractC1805p1.s());
                }
                u(iD);
                return;
            }
            do {
                c1671h2.e(abstractC1805p1.s());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iZ2 = abstractC1805p1.z();
                w(iZ2);
                int iD2 = abstractC1805p1.d() + iZ2;
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Long.valueOf(abstractC1805p1.s()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Long.valueOf(abstractC1805p1.s()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void d(Y1 y10) throws C1603d2 {
        int iK;
        boolean z10 = y10 instanceof P1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            P1 p10 = (P1) y10;
            int i10 = this.f18264b & 7;
            if (i10 == 2) {
                int iZ = abstractC1805p1.z();
                v(iZ);
                int iD = abstractC1805p1.d() + iZ;
                while (abstractC1805p1.d() < iD) {
                    p10.e(abstractC1805p1.t());
                }
                u(iD);
                return;
            }
            if (i10 != 5) {
                throw new C1586c2("Protocol message tag had invalid wire type.");
            }
            do {
                p10.e(abstractC1805p1.t());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 == 2) {
                int iZ2 = abstractC1805p1.z();
                v(iZ2);
                int iD2 = abstractC1805p1.d() + iZ2;
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Integer.valueOf(abstractC1805p1.t()));
                }
                u(iD2);
                return;
            }
            if (i11 != 5) {
                throw new C1586c2("Protocol message tag had invalid wire type.");
            }
            do {
                y10.add(Integer.valueOf(abstractC1805p1.t()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
        }
        this.f18266d = iK;
    }

    public final void e(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof C1636f1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            C1636f1 c1636f1 = (C1636f1) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD) {
                    c1636f1.c(abstractC1805p1.u());
                }
                u(iD);
                return;
            }
            do {
                c1636f1.c(abstractC1805p1.u());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD2 = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Boolean.valueOf(abstractC1805p1.u()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Boolean.valueOf(abstractC1805p1.u()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void f(Y1 y10, boolean z10) throws C1586c2 {
        String strV;
        int iK;
        int iK2;
        if ((this.f18264b & 7) != 2) {
            throw new C1586c2("Protocol message tag had invalid wire type.");
        }
        boolean z11 = y10 instanceof InterfaceC1620e2;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z11 && !z10) {
            InterfaceC1620e2 interfaceC1620e2 = (InterfaceC1620e2) y10;
            do {
                z();
                interfaceC1620e2.zzb();
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            do {
                if (z10) {
                    q(2);
                    strV = abstractC1805p1.w();
                } else {
                    q(2);
                    strV = abstractC1805p1.v();
                }
                y10.add(strV);
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void g(Y1 y10, C2 c10, A1 a10) throws C1603d2 {
        int iK;
        int i10 = this.f18264b;
        if ((i10 & 7) != 2) {
            throw new C1586c2("Protocol message tag had invalid wire type.");
        }
        do {
            O1 o1Zza = c10.zza();
            r(o1Zza, c10, a10);
            c10.a(o1Zza);
            y10.add(o1Zza);
            AbstractC1805p1 abstractC1805p1 = this.f18263a;
            if (abstractC1805p1.c() || this.f18266d != 0) {
                return;
            } else {
                iK = abstractC1805p1.k();
            }
        } while (iK == i10);
        this.f18266d = iK;
    }

    @Deprecated
    public final void h(Y1 y10, C2 c10, A1 a10) throws C1586c2 {
        int iK;
        int i10 = this.f18264b;
        if ((i10 & 7) != 3) {
            throw new C1586c2("Protocol message tag had invalid wire type.");
        }
        do {
            O1 o1Zza = c10.zza();
            s(o1Zza, c10, a10);
            c10.a(o1Zza);
            y10.add(o1Zza);
            AbstractC1805p1 abstractC1805p1 = this.f18263a;
            if (abstractC1805p1.c() || this.f18266d != 0) {
                return;
            } else {
                iK = abstractC1805p1.k();
            }
        } while (iK == i10);
        this.f18266d = iK;
    }

    public final void i(Y1 y10) throws C1586c2 {
        int iK;
        if ((this.f18264b & 7) != 2) {
            throw new C1586c2("Protocol message tag had invalid wire type.");
        }
        do {
            y10.add(z());
            AbstractC1805p1 abstractC1805p1 = this.f18263a;
            if (abstractC1805p1.c()) {
                return;
            } else {
                iK = abstractC1805p1.k();
            }
        } while (iK == this.f18264b);
        this.f18266d = iK;
    }

    public final void j(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof P1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            P1 p10 = (P1) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD) {
                    p10.e(abstractC1805p1.z());
                }
                u(iD);
                return;
            }
            do {
                p10.e(abstractC1805p1.z());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD2 = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Integer.valueOf(abstractC1805p1.z()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Integer.valueOf(abstractC1805p1.z()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void k(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof P1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            P1 p10 = (P1) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD) {
                    p10.e(abstractC1805p1.A());
                }
                u(iD);
                return;
            }
            do {
                p10.e(abstractC1805p1.A());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD2 = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Integer.valueOf(abstractC1805p1.A()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Integer.valueOf(abstractC1805p1.A()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void l(Y1 y10) throws C1603d2 {
        int iK;
        boolean z10 = y10 instanceof P1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            P1 p10 = (P1) y10;
            int i10 = this.f18264b & 7;
            if (i10 == 2) {
                int iZ = abstractC1805p1.z();
                v(iZ);
                int iD = abstractC1805p1.d() + iZ;
                while (abstractC1805p1.d() < iD) {
                    p10.e(abstractC1805p1.B());
                }
                u(iD);
                return;
            }
            if (i10 != 5) {
                throw new C1586c2("Protocol message tag had invalid wire type.");
            }
            do {
                p10.e(abstractC1805p1.B());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 == 2) {
                int iZ2 = abstractC1805p1.z();
                v(iZ2);
                int iD2 = abstractC1805p1.d() + iZ2;
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Integer.valueOf(abstractC1805p1.B()));
                }
                u(iD2);
                return;
            }
            if (i11 != 5) {
                throw new C1586c2("Protocol message tag had invalid wire type.");
            }
            do {
                y10.add(Integer.valueOf(abstractC1805p1.B()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
        }
        this.f18266d = iK;
    }

    public final void m(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof C1671h2;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            C1671h2 c1671h2 = (C1671h2) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iZ = abstractC1805p1.z();
                w(iZ);
                int iD = abstractC1805p1.d() + iZ;
                while (abstractC1805p1.d() < iD) {
                    c1671h2.e(abstractC1805p1.C());
                }
                u(iD);
                return;
            }
            do {
                c1671h2.e(abstractC1805p1.C());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iZ2 = abstractC1805p1.z();
                w(iZ2);
                int iD2 = abstractC1805p1.d() + iZ2;
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Long.valueOf(abstractC1805p1.C()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Long.valueOf(abstractC1805p1.C()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void n(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof P1;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            P1 p10 = (P1) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD) {
                    p10.e(abstractC1805p1.D());
                }
                u(iD);
                return;
            }
            do {
                p10.e(abstractC1805p1.D());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD2 = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Integer.valueOf(abstractC1805p1.D()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Integer.valueOf(abstractC1805p1.D()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void o(Y1 y10) throws C1603d2 {
        int iK;
        int iK2;
        boolean z10 = y10 instanceof C1671h2;
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        if (z10) {
            C1671h2 c1671h2 = (C1671h2) y10;
            int i10 = this.f18264b & 7;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD) {
                    c1671h2.e(abstractC1805p1.E());
                }
                u(iD);
                return;
            }
            do {
                c1671h2.e(abstractC1805p1.E());
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK2 = abstractC1805p1.k();
                }
            } while (iK2 == this.f18264b);
        } else {
            int i11 = this.f18264b & 7;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new C1586c2("Protocol message tag had invalid wire type.");
                }
                int iD2 = abstractC1805p1.d() + abstractC1805p1.z();
                while (abstractC1805p1.d() < iD2) {
                    y10.add(Long.valueOf(abstractC1805p1.E()));
                }
                u(iD2);
                return;
            }
            do {
                y10.add(Long.valueOf(abstractC1805p1.E()));
                if (abstractC1805p1.c()) {
                    return;
                } else {
                    iK = abstractC1805p1.k();
                }
            } while (iK == this.f18264b);
            iK2 = iK;
        }
        this.f18266d = iK2;
    }

    public final void p(C1721k2 c1721k2, C1688i2 c1688i2, A1 a10) throws C1586c2 {
        int i10;
        int i11;
        q(2);
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        int iH = abstractC1805p1.H(abstractC1805p1.z());
        c1688i2.getClass();
        Object objT = "";
        Object obj = c1688i2.f18058c;
        Object objT2 = obj;
        while (true) {
            try {
                int iY = y();
                if (iY == Integer.MAX_VALUE || abstractC1805p1.c()) {
                    break;
                }
                boolean zM = false;
                if (iY == 1) {
                    objT = t(c1688i2.f18056a, null, null);
                } else if (iY != 2) {
                    try {
                        if (!((abstractC1805p1.c() || (i11 = this.f18264b) == this.f18265c) ? false : abstractC1805p1.m(i11))) {
                            throw new C1603d2("Unable to parse map entry.");
                        }
                    } catch (C1586c2 e10) {
                        if (!abstractC1805p1.c() && (i10 = this.f18264b) != this.f18265c) {
                            zM = abstractC1805p1.m(i10);
                        }
                        if (!zM) {
                            throw new C1603d2("Unable to parse map entry.", e10);
                        }
                    }
                } else {
                    objT2 = t(c1688i2.f18057b, obj.getClass(), a10);
                }
            } catch (Throwable th) {
                abstractC1805p1.a(iH);
                throw th;
            }
        }
        c1721k2.put(objT, objT2);
        if (abstractC1805p1.b() != 0) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        abstractC1805p1.a(iH);
    }

    public final void q(int i10) throws C1586c2 {
        if ((this.f18264b & 7) != i10) {
            throw new C1586c2("Protocol message tag had invalid wire type.");
        }
    }

    public final void r(Object obj, C2 c10, A1 a10) throws C1603d2 {
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        int iF = abstractC1805p1.F();
        abstractC1805p1.i();
        int iH = abstractC1805p1.H(iF);
        abstractC1805p1.f18220a++;
        c10.i(obj, this, a10);
        abstractC1805p1.l(0);
        abstractC1805p1.f18220a--;
        if (abstractC1805p1.b() != 0) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        abstractC1805p1.a(iH);
    }

    public final void s(Object obj, C2 c10, A1 a10) {
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        abstractC1805p1.i();
        int i10 = this.f18265c;
        this.f18265c = ((this.f18264b >>> 3) << 3) | 4;
        abstractC1805p1.f18221b++;
        try {
            c10.i(obj, this, a10);
            if (this.f18264b != this.f18265c) {
                throw new C1603d2("Failed to parse the message.");
            }
            abstractC1805p1.f18221b--;
            this.f18265c = i10;
        } catch (Throwable th) {
            abstractC1805p1.f18221b--;
            this.f18265c = i10;
            throw th;
        }
    }

    public final Object t(zzaig zzaigVar, Class cls, A1 a10) throws C1603d2 {
        zzaig zzaigVar2 = zzaig.zza;
        int iOrdinal = zzaigVar.ordinal();
        AbstractC1805p1 abstractC1805p1 = this.f18263a;
        switch (iOrdinal) {
            case 0:
                q(1);
                return Double.valueOf(abstractC1805p1.n());
            case 1:
                q(5);
                return Float.valueOf(abstractC1805p1.o());
            case 2:
                q(0);
                return Long.valueOf(abstractC1805p1.q());
            case 3:
                q(0);
                return Long.valueOf(abstractC1805p1.p());
            case 4:
                q(0);
                return Integer.valueOf(abstractC1805p1.r());
            case 5:
                q(1);
                return Long.valueOf(abstractC1805p1.s());
            case 6:
                q(5);
                return Integer.valueOf(abstractC1805p1.t());
            case 7:
                q(0);
                return Boolean.valueOf(abstractC1805p1.u());
            case 8:
                q(2);
                return abstractC1805p1.w();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                q(2);
                C2 c2B = C1975z2.f18520b.b(cls);
                O1 o1Zza = c2B.zza();
                r(o1Zza, c2B, a10);
                c2B.a(o1Zza);
                return o1Zza;
            case 11:
                return z();
            case 12:
                q(0);
                return Integer.valueOf(abstractC1805p1.z());
            case 13:
                q(0);
                return Integer.valueOf(abstractC1805p1.A());
            case 14:
                q(5);
                return Integer.valueOf(abstractC1805p1.B());
            case 15:
                q(1);
                return Long.valueOf(abstractC1805p1.C());
            case 16:
                q(0);
                return Integer.valueOf(abstractC1805p1.D());
            case 17:
                q(0);
                return Long.valueOf(abstractC1805p1.E());
        }
    }

    public final void u(int i10) throws C1603d2 {
        if (this.f18263a.d() != i10) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final int y() {
        int iK = this.f18266d;
        if (iK != 0) {
            this.f18264b = iK;
            this.f18266d = 0;
        } else {
            iK = this.f18263a.k();
            this.f18264b = iK;
        }
        if (iK == 0 || iK == this.f18265c) {
            return Integer.MAX_VALUE;
        }
        return iK >>> 3;
    }

    public final AbstractC1754m1 z() throws C1586c2 {
        q(2);
        return this.f18263a.x();
    }
}
