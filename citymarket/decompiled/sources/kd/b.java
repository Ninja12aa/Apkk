package kd;

import cd.h;
import cd.i;
import cd.j;
import cd.k;
import cd.m;
import java.io.IOException;
import ld.a0;
import ld.s;
import ld.y;
import nc.v;
import nc.w0;

/* loaded from: classes3.dex */
public abstract class b {
    public static sc.b a(wc.a aVar, v vVar) {
        if (aVar instanceof gd.a) {
            gd.a aVar2 = (gd.a) aVar;
            return new sc.b(e.b(aVar2.b()), new w0(aVar2.a()), vVar);
        }
        if (aVar instanceof jd.b) {
            jd.b bVar = (jd.b) aVar;
            return new sc.b(new tc.a(cd.e.f5978r, new h(e.d(bVar.a()))), new w0(bVar.b()));
        }
        if (aVar instanceof fd.a) {
            tc.a aVar3 = new tc.a(cd.e.f5982v);
            short[] a10 = ((fd.a) aVar).a();
            byte[] bArr = new byte[a10.length * 2];
            for (int i10 = 0; i10 != a10.length; i10++) {
                xd.e.l(a10[i10], bArr, i10 * 2);
            }
            return new sc.b(aVar3, new w0(bArr));
        }
        if (aVar instanceof dd.h) {
            dd.h hVar = (dd.h) aVar;
            byte[] b10 = dd.a.f().i(1).c(hVar).b();
            return new sc.b(new tc.a(sc.a.F0), new w0(b10), vVar, dd.a.f().i(1).c(hVar.i()).b());
        }
        if (aVar instanceof dd.c) {
            dd.c cVar = (dd.c) aVar;
            byte[] b11 = dd.a.f().i(cVar.b()).c(cVar).b();
            return new sc.b(new tc.a(sc.a.F0), new w0(b11), vVar, dd.a.f().i(cVar.b()).c(cVar.c()).b());
        }
        if (aVar instanceof y) {
            y yVar = (y) aVar;
            return new sc.b(new tc.a(cd.e.f5983w, new i(yVar.b().b(), e.f(yVar.a()))), b(yVar), vVar);
        }
        if (!(aVar instanceof s)) {
            throw new IOException("key parameters not recognized");
        }
        s sVar = (s) aVar;
        return new sc.b(new tc.a(cd.e.F, new j(sVar.b().a(), sVar.b().b(), e.f(sVar.a()))), c(sVar), vVar);
    }

    private static m b(y yVar) {
        byte[] encoded = yVar.getEncoded();
        int h10 = yVar.b().h();
        int b10 = yVar.b().b();
        int a10 = (int) a0.a(encoded, 0, 4);
        if (!a0.l(b10, a10)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] g10 = a0.g(encoded, 4, h10);
        int i10 = 4 + h10;
        byte[] g11 = a0.g(encoded, i10, h10);
        int i11 = i10 + h10;
        byte[] g12 = a0.g(encoded, i11, h10);
        int i12 = i11 + h10;
        byte[] g13 = a0.g(encoded, i12, h10);
        int i13 = i12 + h10;
        byte[] g14 = a0.g(encoded, i13, encoded.length - i13);
        try {
            ld.a aVar = (ld.a) a0.f(g14, ld.a.class);
            return aVar.c() != (1 << b10) - 1 ? new m(a10, g10, g11, g12, g13, g14, aVar.c()) : new m(a10, g10, g11, g12, g13, g14);
        } catch (ClassNotFoundException e10) {
            throw new IOException("cannot parse BDS: " + e10.getMessage());
        }
    }

    private static k c(s sVar) {
        byte[] encoded = sVar.getEncoded();
        int f10 = sVar.b().f();
        int a10 = sVar.b().a();
        int i10 = (a10 + 7) / 8;
        long a11 = (int) a0.a(encoded, 0, i10);
        if (!a0.l(a10, a11)) {
            throw new IllegalArgumentException("index out of bounds");
        }
        byte[] g10 = a0.g(encoded, i10, f10);
        int i11 = i10 + f10;
        byte[] g11 = a0.g(encoded, i11, f10);
        int i12 = i11 + f10;
        byte[] g12 = a0.g(encoded, i12, f10);
        int i13 = i12 + f10;
        byte[] g13 = a0.g(encoded, i13, f10);
        int i14 = i13 + f10;
        byte[] g14 = a0.g(encoded, i14, encoded.length - i14);
        try {
            ld.b bVar = (ld.b) a0.f(g14, ld.b.class);
            return bVar.b() != (1 << a10) - 1 ? new k(a11, g10, g11, g12, g13, g14, bVar.b()) : new k(a11, g10, g11, g12, g13, g14);
        } catch (ClassNotFoundException e10) {
            throw new IOException("cannot parse BDSStateMap: " + e10.getMessage());
        }
    }
}
