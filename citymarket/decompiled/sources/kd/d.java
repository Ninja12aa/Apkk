package kd;

import cd.h;
import cd.j;
import cd.l;
import cd.n;
import dd.i;
import java.io.IOException;
import ld.t;
import ld.z;
import nc.w0;

/* loaded from: classes3.dex */
public abstract class d {
    public static tc.b a(wc.a aVar) {
        if (aVar instanceof gd.b) {
            gd.b bVar = (gd.b) aVar;
            return new tc.b(e.b(bVar.b()), bVar.a());
        }
        if (aVar instanceof jd.c) {
            jd.c cVar = (jd.c) aVar;
            return new tc.b(new tc.a(cd.e.f5978r, new h(e.d(cVar.a()))), cVar.b());
        }
        if (aVar instanceof fd.b) {
            return new tc.b(new tc.a(cd.e.f5982v), ((fd.b) aVar).a());
        }
        if (aVar instanceof i) {
            return new tc.b(new tc.a(sc.a.F0), new w0(dd.a.f().i(1).c((i) aVar).b()));
        }
        if (aVar instanceof dd.d) {
            dd.d dVar = (dd.d) aVar;
            return new tc.b(new tc.a(sc.a.F0), new w0(dd.a.f().i(dVar.b()).c(dVar).b()));
        }
        if (aVar instanceof z) {
            z zVar = (z) aVar;
            byte[] c10 = zVar.c();
            byte[] d10 = zVar.d();
            byte[] encoded = zVar.getEncoded();
            return encoded.length > c10.length + d10.length ? new tc.b(new tc.a(pc.a.f32836a), new w0(encoded)) : new tc.b(new tc.a(cd.e.f5983w, new cd.i(zVar.b().b(), e.f(zVar.a()))), new n(c10, d10));
        }
        if (!(aVar instanceof t)) {
            throw new IOException("key parameters not recognized");
        }
        t tVar = (t) aVar;
        byte[] c11 = tVar.c();
        byte[] d11 = tVar.d();
        byte[] encoded2 = tVar.getEncoded();
        return encoded2.length > c11.length + d11.length ? new tc.b(new tc.a(pc.a.f32837b), new w0(encoded2)) : new tc.b(new tc.a(cd.e.F, new j(tVar.b().a(), tVar.b().b(), e.f(tVar.a()))), new l(tVar.c(), tVar.d()));
    }
}
