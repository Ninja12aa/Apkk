package bb;

import com.google.common.net.HttpHeaders;
import ha.q;
import java.net.ProtocolException;
import va.b0;
import va.c0;
import va.d0;
import va.e0;
import va.w;

/* loaded from: classes3.dex */
public final class b implements w {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f5274a;

    public b(boolean z10) {
        this.f5274a = z10;
    }

    @Override // va.w
    public d0 a(w.a aVar) {
        d0.a aVar2;
        boolean z10;
        d0.a r10;
        e0 p10;
        aa.k.f(aVar, "chain");
        g gVar = (g) aVar;
        ab.c g10 = gVar.g();
        aa.k.c(g10);
        b0 i10 = gVar.i();
        c0 a10 = i10.a();
        long currentTimeMillis = System.currentTimeMillis();
        g10.v(i10);
        if (!f.b(i10.h()) || a10 == null) {
            g10.o();
            aVar2 = null;
            z10 = true;
        } else {
            if (q.n("100-continue", i10.d(HttpHeaders.EXPECT), true)) {
                g10.f();
                aVar2 = g10.q(true);
                g10.s();
                z10 = false;
            } else {
                aVar2 = null;
                z10 = true;
            }
            if (aVar2 != null) {
                g10.o();
                if (!g10.h().v()) {
                    g10.n();
                }
            } else if (a10.d()) {
                g10.f();
                a10.f(kb.q.c(g10.c(i10, true)));
            } else {
                kb.g c10 = kb.q.c(g10.c(i10, false));
                a10.f(c10);
                c10.close();
            }
        }
        if (a10 == null || !a10.d()) {
            g10.e();
        }
        if (aVar2 == null) {
            aVar2 = g10.q(false);
            aa.k.c(aVar2);
            if (z10) {
                g10.s();
                z10 = false;
            }
        }
        d0 c11 = aVar2.r(i10).i(g10.h().r()).s(currentTimeMillis).q(System.currentTimeMillis()).c();
        int e10 = c11.e();
        if (e10 == 100) {
            d0.a q10 = g10.q(false);
            aa.k.c(q10);
            if (z10) {
                g10.s();
            }
            c11 = q10.r(i10).i(g10.h().r()).s(currentTimeMillis).q(System.currentTimeMillis()).c();
            e10 = c11.e();
        }
        g10.r(c11);
        if (this.f5274a && e10 == 101) {
            r10 = c11.r();
            p10 = wa.c.f35462c;
        } else {
            r10 = c11.r();
            p10 = g10.p(c11);
        }
        d0 c12 = r10.b(p10).c();
        if (q.n("close", c12.C().d(HttpHeaders.CONNECTION), true) || q.n("close", d0.j(c12, HttpHeaders.CONNECTION, null, 2, null), true)) {
            g10.n();
        }
        if (e10 == 204 || e10 == 205) {
            e0 a11 = c12.a();
            if ((a11 != null ? a11.c() : -1L) > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTP ");
                sb2.append(e10);
                sb2.append(" had non-zero Content-Length: ");
                e0 a12 = c12.a();
                sb2.append(a12 != null ? Long.valueOf(a12.c()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return c12;
    }
}
