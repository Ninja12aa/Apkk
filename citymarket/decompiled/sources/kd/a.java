package kd;

import cd.h;
import cd.i;
import cd.j;
import cd.k;
import cd.m;
import java.io.IOException;
import ld.a0;
import ld.r;
import ld.s;
import ld.x;
import ld.y;
import nc.n;
import nc.o;

/* loaded from: classes3.dex */
public abstract class a {
    private static short[] a(byte[] bArr) {
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 != length; i10++) {
            sArr[i10] = xd.e.g(bArr, i10 * 2);
        }
        return sArr;
    }

    public static wc.a b(sc.b bVar) {
        n u10 = bVar.w().u();
        if (u10.R(oc.a.W)) {
            return new gd.a(e.c(bVar.w()), o.C(bVar.z()).E());
        }
        if (u10.x(oc.a.f32413s)) {
            return new jd.b(o.C(bVar.z()).E(), e.e(h.u(bVar.w().w())));
        }
        if (u10.x(oc.a.f32398f0)) {
            return new fd.a(a(o.C(bVar.z()).E()));
        }
        if (u10.x(sc.a.F0)) {
            byte[] E = o.C(bVar.z()).E();
            nc.b x10 = bVar.x();
            if (xd.e.a(E, 0) != 1) {
                return dd.c.a(xd.a.g(E, 4, E.length));
            }
            if (x10 == null) {
                return dd.h.e(xd.a.g(E, 4, E.length));
            }
            byte[] H = x10.H();
            return dd.h.f(xd.a.g(E, 4, E.length), xd.a.g(H, 4, H.length));
        }
        if (u10.x(oc.a.f32417w)) {
            i v10 = i.v(bVar.w().w());
            n u11 = v10.w().u();
            m v11 = m.v(bVar.z());
            try {
                y.b o10 = new y.b(new x(v10.u(), e.a(u11))).l(v11.h()).q(v11.A()).p(v11.z()).n(v11.x()).o(v11.y());
                if (v11.B() != 0) {
                    o10.m(v11.w());
                }
                if (v11.u() != null) {
                    o10.k(((ld.a) a0.f(v11.u(), ld.a.class)).h(u11));
                }
                return o10.j();
            } catch (ClassNotFoundException e10) {
                throw new IOException("ClassNotFoundException processing BDS state: " + e10.getMessage());
            }
        }
        if (!u10.x(cd.e.F)) {
            throw new RuntimeException("algorithm identifier in private key not recognised");
        }
        j v12 = j.v(bVar.w().w());
        n u12 = v12.x().u();
        try {
            k w10 = k.w(bVar.z());
            s.b p10 = new s.b(new r(v12.u(), v12.w(), e.a(u12))).m(w10.v()).r(w10.B()).q(w10.A()).o(w10.y()).p(w10.z());
            if (w10.C() != 0) {
                p10.n(w10.x());
            }
            if (w10.u() != null) {
                p10.l(((ld.b) a0.f(w10.u(), ld.b.class)).f(u12));
            }
            return p10.k();
        } catch (ClassNotFoundException e11) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e11.getMessage());
        }
    }
}
