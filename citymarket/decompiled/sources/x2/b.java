package x2;

import android.app.Activity;
import android.content.Intent;
import com.genexus.android.core.activities.ActivityHelper;
import g3.q;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private final h1 f35874a;

    /* renamed from: b, reason: collision with root package name */
    private final e3.a f35875b;

    /* renamed from: c, reason: collision with root package name */
    private final g f35876c;

    /* renamed from: d, reason: collision with root package name */
    protected Activity f35877d;

    /* renamed from: e, reason: collision with root package name */
    private f0 f35878e;

    /* renamed from: f, reason: collision with root package name */
    private f0 f35879f;

    /* renamed from: g, reason: collision with root package name */
    private C0316b f35880g;

    /* renamed from: x2.b$b, reason: collision with other inner class name */
    private class C0316b implements g3.c0 {

        /* renamed from: a, reason: collision with root package name */
        private final r3.b f35881a;

        /* renamed from: b, reason: collision with root package name */
        private Map f35882b;

        /* renamed from: c, reason: collision with root package name */
        private g3.q f35883c;

        /* renamed from: d, reason: collision with root package name */
        private int f35884d;

        /* renamed from: e, reason: collision with root package name */
        private int f35885e;

        /* renamed from: f, reason: collision with root package name */
        private Intent f35886f;

        /* renamed from: g, reason: collision with root package name */
        private String[] f35887g;

        /* renamed from: h, reason: collision with root package name */
        private int[] f35888h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f35889i;

        private C0316b(r3.b bVar) {
            this.f35881a = bVar;
        }

        private r3.b n() {
            r3.b bVar = this.f35881a;
            return bVar != null ? bVar : b.this.t();
        }

        @Override // g3.c0
        public boolean a(g3.q qVar) {
            return this.f35883c == qVar && this.f35889i;
        }

        @Override // g3.c0
        public Intent b() {
            return this.f35886f;
        }

        @Override // g3.c0
        public com.genexus.android.core.controls.b1 c(String str) {
            return b.this.i(str);
        }

        @Override // g3.c0
        public int d() {
            return this.f35884d;
        }

        @Override // g3.c0
        public void e(String str) {
            b.this.K(n(), str);
        }

        @Override // g3.c0
        public boolean f(g3.q qVar) {
            return this.f35883c == qVar && !this.f35889i;
        }

        @Override // g3.c0
        public y3.a0 g() {
            return y3.a0.d(b.this);
        }

        @Override // g3.c0
        public b getAction() {
            return b.this;
        }

        @Override // g3.c0
        public q.b h(g3.q qVar) {
            if (this.f35882b == null) {
                this.f35882b = new IdentityHashMap();
            }
            q.b bVar = (q.b) this.f35882b.get(qVar);
            if (bVar == null) {
                bVar = qVar.J(this);
                if (this.f35883c == null) {
                    this.f35882b.put(qVar, bVar);
                }
            } else if (bVar.o() == q.a.WAIT) {
                bVar = qVar.J(this);
                this.f35882b.put(qVar, bVar);
                this.f35883c = null;
            }
            if (this.f35883c == null && bVar.o() == q.a.WAIT) {
                this.f35883c = qVar;
            }
            return bVar;
        }

        @Override // g3.c0
        public void i(String str, q.b bVar) {
            r3.b n10 = n();
            n10.b(str, g3.v.h(bVar, n10.N(str)));
        }

        @Override // g3.c0
        public int[] j() {
            return this.f35888h;
        }

        @Override // g3.c0
        public String[] k() {
            return this.f35887g;
        }

        @Override // g3.c0
        public int l() {
            return this.f35885e;
        }

        @Override // g3.c0
        public q.b m(String str, q.a aVar) {
            return g3.v.f(n(), str, aVar);
        }

        protected void o(int i10, int i11, Intent intent) {
            this.f35884d = i10;
            this.f35885e = i11;
            this.f35886f = intent;
            this.f35889i = false;
        }

        protected void p(int i10, String[] strArr, int[] iArr) {
            this.f35884d = i10;
            this.f35887g = strArr;
            this.f35888h = iArr;
            this.f35889i = true;
        }
    }

    public enum c {
        MAIN_THREAD,
        BACKGROUND_THREAD
    }

    protected b(h1 h1Var, e3.a aVar, g gVar) {
        if (h1Var == null) {
            throw new IllegalArgumentException("Null UIContext passed to Action constructor.");
        }
        this.f35874a = h1Var;
        this.f35875b = aVar;
        this.f35876c = gVar == null ? g.f35929b : gVar;
    }

    public static boolean B(String str) {
        return str.equalsIgnoreCase("&Err") || str.equalsIgnoreCase("&ErrMsg");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(String str, r3.b bVar) {
        Iterator it = k(getContext(), str).iterator();
        while (it.hasNext()) {
            y2.a.E((com.genexus.android.core.controls.c1) it.next(), bVar);
        }
        int indexOf = str.indexOf(46);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        J(bVar, str);
    }

    private void J(r3.b bVar, String str) {
        r3.l lVar;
        if (x3.v.d(str)) {
            for (d4.j jVar : l(getContext(), str)) {
                Object a10 = bVar.a(jVar.getDataSourceMember());
                r3.f fVar = (r3.f) n5.d.a(r3.f.class, a10);
                if (fVar == null && (lVar = (r3.l) n5.d.a(r3.l.class, a10)) != null) {
                    fVar = y2.a.c(lVar);
                }
                if (fVar != null) {
                    jVar.c(d4.o.b(fVar, 3));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(final r3.b bVar, final String str) {
        if (getContext() == null || b() == null) {
            return;
        }
        u3.g0.f34458c.h(new Runnable() { // from class: x2.a
            @Override // java.lang.Runnable
            public final void run() {
                b.this.C(str, bVar);
            }
        });
    }

    private static com.genexus.android.core.controls.b1 j(h1 h1Var, String str) {
        if (h1Var == null) {
            return null;
        }
        com.genexus.android.core.controls.b1 c10 = h1Var.c(str);
        return c10 != null ? c10 : j(h1Var.j(), str);
    }

    private static List k(h1 h1Var, String str) {
        if (h1Var == null) {
            return new ArrayList();
        }
        List d10 = h1Var.d(str);
        return d10.size() != 0 ? d10 : k(h1Var.j(), str);
    }

    private static List l(h1 h1Var, String str) {
        ArrayList arrayList = new ArrayList();
        while (h1Var != null) {
            for (d4.j jVar : h1Var.b()) {
                if (h1Var.i() == null || !(jVar instanceof com.genexus.android.core.controls.x0) || h1Var.i() == ((com.genexus.android.core.controls.x0) jVar).getHost()) {
                    String dataSourceMember = jVar.getDataSourceMember();
                    if (x3.v.d(dataSourceMember)) {
                        boolean equalsIgnoreCase = dataSourceMember.equalsIgnoreCase(str);
                        if (x3.v.h(str, dataSourceMember) && str.contains(".")) {
                            equalsIgnoreCase = true;
                        }
                        if ((x3.v.h(dataSourceMember, str) && dataSourceMember.contains(".")) || equalsIgnoreCase) {
                            if (!arrayList.contains(jVar)) {
                                arrayList.add(jVar);
                            }
                        }
                    }
                }
            }
            if (arrayList.size() != 0) {
                break;
            }
            h1Var = h1Var.j();
        }
        return arrayList;
    }

    public boolean A() {
        return false;
    }

    protected void D(int i10, int i11, Intent intent) {
        C0316b c0316b = this.f35880g;
        if (c0316b != null) {
            c0316b.o(i10, i11, intent);
        }
    }

    protected void E(e3.b bVar, q.b bVar2) {
        if (!(bVar.a() instanceof g3.b0)) {
            F(bVar.c(), bVar2);
            return;
        }
        g3.b0 b0Var = (g3.b0) bVar.a();
        r3.b t10 = t();
        if (b0Var.w(new C0316b(t10), bVar2)) {
            String B0 = b0Var.B0();
            if (x3.v.d(B0)) {
                K(t10, B0);
                return;
            }
            return;
        }
        u3.g0.f34465j.d("IAssignableExpression.setValue() failed. Expression is: " + b0Var.toString());
    }

    protected void F(String str, q.b bVar) {
        r3.b t10;
        if (!x3.v.d(str) || bVar == null || (t10 = t()) == null) {
            return;
        }
        t10.b(str, g3.v.h(bVar, t10.N(str)));
        K(t10, str);
    }

    void G(f0 f0Var) {
        this.f35878e = f0Var;
    }

    protected void H(int i10, String[] strArr, int[] iArr) {
        C0316b c0316b = this.f35880g;
        if (c0316b != null) {
            c0316b.p(i10, strArr, iArr);
        }
    }

    protected boolean I() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Activity b() {
        Activity e10 = this.f35874a.e();
        return e10 == null ? ActivityHelper.j() : e10;
    }

    public abstract boolean d();

    public i f(int i10, int i11, Intent intent) {
        return i.SUCCESS_CONTINUE;
    }

    public i g(int i10, String[] strArr, int[] iArr) {
        return i.SUCCESS_CONTINUE;
    }

    public h1 getContext() {
        return this.f35874a;
    }

    public boolean h() {
        return false;
    }

    protected com.genexus.android.core.controls.b1 i(String str) {
        com.genexus.android.core.controls.b1 j10 = j(this.f35874a, str);
        if (j10 == null) {
            u3.g0.f34465j.d(String.format("Control '%s' not found in the form.", str));
        }
        return j10;
    }

    protected s3.b m(e3.d0 d0Var) {
        return d0Var.h0() != f3.b.Inherit ? u3.g0.f34456a.s(d0Var.h0()) : o();
    }

    public f0 n() {
        return this.f35879f;
    }

    protected s3.b o() {
        return u3.g0.f34456a.s(getContext().h());
    }

    public e3.a p() {
        return this.f35875b;
    }

    public int q() {
        return x3.v.d(r()) ? 1 : 0;
    }

    public abstract String r();

    public Activity s() {
        Activity activity = this.f35877d;
        if (activity != null && activity != b()) {
            u3.g0.f34465j.c("MyActivity different from context Activity. Action: " + this.f35875b.getName());
        }
        Activity activity2 = this.f35877d;
        return activity2 != null ? activity2 : b();
    }

    public r3.b t() {
        return this.f35876c.b();
    }

    public String toString() {
        return getClass().getSimpleName() + " definition: " + p();
    }

    public q.b u(e3.b bVar) {
        return v(bVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected q.b v(e3.b bVar, r3.b bVar2) {
        if (bVar2 == null) {
            bVar2 = t();
        }
        if (bVar.a() == null) {
            return h.c(bVar2, bVar.c());
        }
        C0316b c0316b = this.f35880g;
        Object[] objArr = 0;
        if (c0316b == null) {
            c0316b = new C0316b(bVar2);
        }
        try {
            q.b h10 = c0316b.h(bVar.a());
            this.f35880g = h10.o() == q.a.WAIT ? c0316b : null;
            return h10;
        } catch (ClassCastException | IllegalArgumentException | IndexOutOfBoundsException | NullPointerException e10) {
            throw new g3.r(bVar.a(), bVar2, e10);
        }
    }

    public List w() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f35875b.c().iterator();
        while (it.hasNext()) {
            arrayList.add(u((e3.b) it.next()));
        }
        return arrayList;
    }

    protected g x() {
        return this.f35876c;
    }

    public f0 y() {
        return this.f35878e;
    }

    public c z() {
        return c.BACKGROUND_THREAD;
    }
}
