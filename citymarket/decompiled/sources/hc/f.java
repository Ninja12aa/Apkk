package hc;

import java.io.InputStream;
import java.io.Reader;

/* loaded from: classes3.dex */
public class f implements ob.b {

    /* renamed from: a, reason: collision with root package name */
    protected ke.c f28760a;

    public f(ke.c cVar) {
        e(cVar);
    }

    private kc.k b(je.h hVar, String str) {
        String d10 = hVar.d();
        String e10 = hVar.e();
        InputStream a10 = hVar.a();
        Reader b10 = hVar.b();
        String c10 = hVar.c();
        kc.k kVar = new kc.k(d10, e10, str);
        kVar.g(a10);
        kVar.h(b10);
        kVar.i(c10);
        return kVar;
    }

    @Override // kc.i
    public kc.k a(ic.i iVar) {
        if (this.f28760a == null) {
            return null;
        }
        String a10 = iVar.a();
        String c10 = iVar.c();
        String d10 = iVar.d();
        String i10 = iVar instanceof jc.b ? "[dtd]" : iVar instanceof ob.j ? ((ob.j) iVar).i() : null;
        if (a10 == null && c10 == null) {
            return null;
        }
        try {
            je.h s10 = this.f28760a.s(i10, a10, d10, c10);
            if (s10 != null) {
                return b(s10, d10);
            }
            return null;
        } catch (je.j e10) {
            e = e10;
            Exception a11 = e.a();
            if (a11 != null) {
                e = a11;
            }
            throw new ic.k(e);
        }
    }

    @Override // ob.b
    public kc.k c(jc.b bVar) {
        if (this.f28760a == null) {
            return null;
        }
        String v10 = bVar.v();
        String d10 = bVar.d();
        try {
            je.h B = this.f28760a.B(v10, d10);
            if (B != null) {
                return b(B, d10);
            }
            return null;
        } catch (je.j e10) {
            e = e10;
            Exception a10 = e.a();
            if (a10 != null) {
                e = a10;
            }
            throw new ic.k(e);
        }
    }

    public ke.c d() {
        return this.f28760a;
    }

    public void e(ke.c cVar) {
        this.f28760a = cVar;
    }
}
