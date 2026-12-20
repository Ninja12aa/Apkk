package hc;

import java.io.InputStream;
import java.io.Reader;

/* loaded from: classes3.dex */
public class g implements kc.i {

    /* renamed from: a, reason: collision with root package name */
    protected je.f f28761a;

    public g(je.f fVar) {
        d(fVar);
    }

    @Override // kc.i
    public kc.k a(ic.i iVar) {
        je.f fVar;
        String a10 = iVar.a();
        String e10 = iVar.e();
        if ((a10 != null || e10 != null) && (fVar = this.f28761a) != null) {
            try {
                je.h m10 = fVar.m(a10, e10);
                if (m10 != null) {
                    String d10 = m10.d();
                    String e11 = m10.e();
                    String d11 = iVar.d();
                    InputStream a11 = m10.a();
                    Reader b10 = m10.b();
                    String c10 = m10.c();
                    kc.k kVar = new kc.k(d10, e11, d11);
                    kVar.g(a11);
                    kVar.h(b10);
                    kVar.i(c10);
                    return kVar;
                }
            } catch (je.j e12) {
                e = e12;
                Exception a12 = e.a();
                if (a12 != null) {
                    e = a12;
                }
                throw new ic.k(e);
            }
        }
        return null;
    }

    public je.f b() {
        return this.f28761a;
    }

    public void d(je.f fVar) {
        this.f28761a = fVar;
    }
}
