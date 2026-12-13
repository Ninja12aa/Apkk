package Y0;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import v0.C1364g;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1513h;
import y0.C1522q;
import y0.C1525t;

/* loaded from: classes.dex */
public final class o implements E {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC1451L f7744a;

    /* renamed from: b, reason: collision with root package name */
    public C1372o f7745b;

    /* renamed from: c, reason: collision with root package name */
    public long f7746c;

    /* renamed from: d, reason: collision with root package name */
    public long f7747d;

    /* renamed from: e, reason: collision with root package name */
    public Executor f7748e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f7749f;

    public o(s sVar, Context context) {
        this.f7749f = sVar;
        AbstractC1527v.H(context);
        C1448I c1448i = AbstractC1451L.f17499b;
        this.f7744a = i0.f17552e;
        this.f7747d = -9223372036854775807L;
        this.f7748e = s.f7751p;
    }

    @Override // Y0.E
    public final void a() {
        s sVar = this.f7749f;
        int i9 = C1522q.f17720c.f17721a;
        sVar.f7761j = null;
    }

    @Override // Y0.E
    public final boolean b() {
        return false;
    }

    @Override // Y0.E
    public final void c(long j9, long j10) {
        this.f7749f.f7756e.c(j9 + this.f7746c, j10);
    }

    @Override // Y0.E
    public final Surface d() {
        AbstractC1506a.i(false);
        throw null;
    }

    @Override // Y0.E
    public final void e(boolean z8) {
        s sVar = this.f7749f;
        this.f7747d = -9223372036854775807L;
        if (sVar.l == 1) {
            sVar.f7762k++;
            sVar.f7756e.e(z8);
            while (sVar.f7759h.f() > 1) {
                sVar.f7759h.c();
            }
            if (sVar.f7759h.f() == 1) {
                ((r) sVar.f7759h.c()).getClass();
                throw null;
            }
            sVar.m = -9223372036854775807L;
            sVar.f7763n = false;
            C1525t c1525t = sVar.f7760i;
            AbstractC1506a.j(c1525t);
            c1525t.c(new A6.m(sVar, 25));
        }
    }

    @Override // Y0.E
    public final void f(List list) {
        if (this.f7744a.equals(list)) {
            return;
        }
        this.f7744a = AbstractC1451L.D(list);
        C1372o c1372o = this.f7745b;
        if (c1372o == null) {
            return;
        }
        C1371n a2 = c1372o.a();
        C1364g c1364g = c1372o.f16947D;
        if (c1364g == null || !c1364g.d()) {
            c1364g = C1364g.f16884h;
        }
        a2.f16908C = c1364g;
        a2.a();
        throw null;
    }

    @Override // Y0.E
    public final void g() {
        s sVar = this.f7749f;
        if (sVar.f7755d) {
            sVar.f7756e.g();
        }
    }

    @Override // Y0.E
    public final void h(g gVar) {
        this.f7748e = B4.a.f437a;
    }

    @Override // Y0.E
    public final boolean i(long j9, h hVar) {
        AbstractC1506a.i(false);
        int i9 = this.f7749f.f7764o;
        if (i9 == -1 || i9 != 0) {
            return false;
        }
        throw null;
    }

    @Override // Y0.E
    public final boolean j(C1372o c1372o) {
        boolean z8 = false;
        boolean z9 = true;
        AbstractC1506a.i(!false);
        s sVar = this.f7749f;
        AbstractC1506a.i(sVar.l == 0);
        C1364g c1364g = c1372o.f16947D;
        if (c1364g == null || !c1364g.d()) {
            c1364g = C1364g.f16884h;
        }
        int i9 = c1364g.f16887c;
        if (i9 == 7) {
            try {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 34 && i10 >= 33 && AbstractC1506a.t("EGL_EXT_gl_colorspace_bt2020_pq")) {
                    Looper myLooper = Looper.myLooper();
                    AbstractC1506a.j(myLooper);
                    sVar.f7760i = sVar.f7757f.a(myLooper, null);
                    sVar.f7753b.a();
                    throw null;
                }
            } catch (C1513h e9) {
                throw new D(e9, c1372o);
            }
        }
        if (i9 == 6) {
            if (Build.VERSION.SDK_INT >= 33 && AbstractC1506a.t("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z8 = true;
            }
            z9 = z8;
        } else if (i9 == 7) {
            z9 = AbstractC1506a.t("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z9 && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            AbstractC1506a.A("PlaybackVidGraphWrapper", "Color transfer " + i9 + " is not supported. Falling back to OpenGl tone mapping.");
            C1364g c1364g2 = C1364g.f16884h;
        }
        Looper myLooper2 = Looper.myLooper();
        AbstractC1506a.j(myLooper2);
        sVar.f7760i = sVar.f7757f.a(myLooper2, null);
        sVar.f7753b.a();
        throw null;
    }

    @Override // Y0.E
    public final void k(Surface surface, C1522q c1522q) {
        s sVar = this.f7749f;
        Pair pair = sVar.f7761j;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((C1522q) sVar.f7761j.second).equals(c1522q)) {
            return;
        }
        sVar.f7761j = Pair.create(surface, c1522q);
        int i9 = c1522q.f17721a;
    }

    @Override // Y0.E
    public final void l(boolean z8) {
        s sVar = this.f7749f;
        if (sVar.f7755d) {
            sVar.f7756e.l(z8);
        }
    }

    @Override // Y0.E
    public final boolean m(boolean z8) {
        return this.f7749f.f7756e.f7654a.b(false);
    }

    @Override // Y0.E
    public final void n(t tVar) {
        this.f7749f.f7756e.f7662i = tVar;
    }

    @Override // Y0.E
    public final void o() {
        s sVar = this.f7749f;
        if (sVar.f7755d) {
            sVar.f7756e.o();
        }
    }

    @Override // Y0.E
    public final void q(C1372o c1372o, long j9, int i9, List list) {
        AbstractC1506a.i(false);
        this.f7744a = AbstractC1451L.D(list);
        this.f7745b = c1372o;
        this.f7749f.f7763n = false;
        C1371n a2 = c1372o.a();
        C1364g c1364g = c1372o.f16947D;
        if (c1364g == null || !c1364g.d()) {
            c1364g = C1364g.f16884h;
        }
        a2.f16908C = c1364g;
        a2.a();
        throw null;
    }

    @Override // Y0.E
    public final void r(long j9) {
        this.f7746c = j9;
    }

    @Override // Y0.E
    public final void release() {
        s sVar = this.f7749f;
        if (sVar.l == 2) {
            return;
        }
        C1525t c1525t = sVar.f7760i;
        if (c1525t != null) {
            c1525t.f17726a.removeCallbacksAndMessages(null);
        }
        sVar.f7761j = null;
        sVar.l = 2;
    }

    @Override // Y0.E
    public final void s() {
        long j9 = this.f7747d;
        s sVar = this.f7749f;
        if (sVar.m >= j9) {
            sVar.f7756e.s();
            sVar.f7763n = true;
        }
    }

    @Override // Y0.E
    public final boolean t() {
        return false;
    }

    @Override // Y0.E
    public final void u() {
        s sVar = this.f7749f;
        if (sVar.f7759h.f() == 0) {
            sVar.f7756e.u();
            return;
        }
        l4.m mVar = new l4.m();
        if (sVar.f7759h.f() <= 0) {
            sVar.f7759h = mVar;
        } else {
            ((r) sVar.f7759h.c()).getClass();
            throw null;
        }
    }

    @Override // Y0.E
    public final void v(int i9) {
        this.f7749f.f7756e.v(i9);
    }

    @Override // Y0.E
    public final void w(float f9) {
        this.f7749f.f7756e.w(f9);
    }

    @Override // Y0.E
    public final void p() {
    }
}
