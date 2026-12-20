package y3;

import android.app.Application;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.s;

/* loaded from: classes.dex */
public final class a2 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f36242d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static a2 f36243e;

    /* renamed from: a, reason: collision with root package name */
    private final u3.d f36244a;

    /* renamed from: b, reason: collision with root package name */
    private final List f36245b;

    /* renamed from: c, reason: collision with root package name */
    private final a3.m f36246c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final synchronized a2 a(u3.d dVar) {
            a2 a2Var;
            try {
                aa.k.f(dVar, "application");
                if (a2.f36243e == null) {
                    a2.f36243e = new a2(dVar, null);
                }
                a2Var = a2.f36243e;
                aa.k.c(a2Var);
            } catch (Throwable th) {
                throw th;
            }
            return a2Var;
        }
    }

    public static final class b implements a3.m {
        b() {
        }
    }

    private a2(u3.d dVar) {
        this.f36244a = dVar;
        this.f36245b = new ArrayList();
        b bVar = new b();
        this.f36246c = bVar;
        dVar.getLifecycle().p(bVar);
    }

    private final void c(u3.d dVar, e3.z zVar) {
        Application l10 = dVar.l();
        u3.g0.f34457b = new h(l10);
        u3.g0.f34460e = new i0();
        u3.g0.f34461f = new z1(l10, zVar);
        u3.g0.f34462g = new w0();
        u3.g0.f34469n = new p1(l10, zVar);
        u3.g0.f34470o = new u1(l10);
        u3.g0.f34471p = new w1(dVar);
        u3.g0.f34475t = new r2();
    }

    private final void d(u3.d dVar, e3.z zVar) {
        u3.n nVar = u3.g0.f34463h;
        if (nVar != null) {
            nVar.destroy();
        }
        u3.g0.f34463h = new h1(dVar, zVar);
    }

    private final void g(u3.d dVar, e3.z zVar) {
        Application l10 = dVar.l();
        aa.k.e(l10, "application.getAndroidApplication()");
        u3.g0.f34456a = dVar;
        u3.g0.f34458c = new y(l10);
        u3.g0.f34459d = new z();
        u3.g0.f34465j = new j1();
        u3.g0.f34468m = new l1(l10);
        u3.g0.f34472q = new y1(l10);
        u3.g0.f34473r = new o2(l10);
        u3.g0.f34476u = new b0();
        u3.g0.f34479x = new j2.a();
        u3.g0.f34474s = new w3.a(l10, zVar);
        u3.g0.f34478w = new s1(l10);
        if (Build.VERSION.SDK_INT >= 25) {
            u3.g0.f34477v = new m2(l10);
        }
    }

    public final void e(u3.p pVar) {
        u3.g0.f34464i = pVar;
    }

    public final void f(u3.s sVar, s.a aVar) {
        u3.g0.f34466k = sVar;
        u3.g0.f34467l = aVar;
        Iterator it = this.f36245b.iterator();
        while (it.hasNext()) {
            ((u3.e0) it.next()).a();
        }
        this.f36245b.clear();
    }

    public final void h() {
        u3.d dVar = this.f36244a;
        e3.z zVar = dVar.get();
        aa.k.e(zVar, "application.get()");
        c(dVar, zVar);
        u3.d dVar2 = this.f36244a;
        e3.z m10 = dVar2.m();
        aa.k.e(m10, "application.main");
        g(dVar2, m10);
        u3.d dVar3 = this.f36244a;
        e3.z zVar2 = dVar3.get();
        aa.k.e(zVar2, "application.get()");
        d(dVar3, zVar2);
    }

    public final void i(u3.e0 e0Var) {
        if (e0Var == null) {
            return;
        }
        if (u3.g0.f34466k != null) {
            e0Var.a();
        } else {
            this.f36245b.add(e0Var);
        }
    }

    public /* synthetic */ a2(u3.d dVar, aa.g gVar) {
        this(dVar);
    }
}
