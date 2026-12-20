package ac;

import java.util.Stack;
import java.util.Vector;

/* loaded from: classes3.dex */
class u {

    /* renamed from: a, reason: collision with root package name */
    protected wb.f f806a;

    /* renamed from: b, reason: collision with root package name */
    protected wb.f f807b;

    /* renamed from: d, reason: collision with root package name */
    protected boolean f809d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f810e;

    /* renamed from: f, reason: collision with root package name */
    protected short f811f;

    /* renamed from: g, reason: collision with root package name */
    protected short f812g;

    /* renamed from: h, reason: collision with root package name */
    String f813h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f814i;

    /* renamed from: j, reason: collision with root package name */
    protected he.j f815j;

    /* renamed from: m, reason: collision with root package name */
    hc.q f818m;

    /* renamed from: n, reason: collision with root package name */
    protected f f819n;

    /* renamed from: o, reason: collision with root package name */
    protected Object[] f820o;

    /* renamed from: c, reason: collision with root package name */
    protected Stack f808c = new Stack();

    /* renamed from: k, reason: collision with root package name */
    Vector f816k = new Vector();

    /* renamed from: l, reason: collision with root package name */
    protected ub.d f817l = new ub.d();

    /* renamed from: p, reason: collision with root package name */
    protected e f821p = null;

    /* renamed from: q, reason: collision with root package name */
    private Vector f822q = null;

    u(he.j jVar, f fVar, hc.q qVar) {
        this.f818m = null;
        this.f815j = jVar;
        wb.f fVar2 = new wb.f(jVar, qVar);
        this.f806a = fVar2;
        fVar2.reset();
        this.f814i = false;
        this.f818m = qVar;
        this.f819n = fVar;
        if (jVar != null) {
            Object[] a10 = fVar.a(jVar, true, this);
            this.f820o = a10;
            if (a10 == null) {
                throw new wb.i(null, null);
            }
            this.f809d = ((bc.d) a10[f.f680j]).a() == 1;
            this.f810e = ((bc.d) this.f820o[f.f690o]).a() == 1;
            this.f811f = ((bc.d) this.f820o[f.f686m]).b();
            this.f812g = ((bc.d) this.f820o[f.f694q]).b();
            String str = (String) this.f820o[f.M];
            this.f813h = str;
            if (str != null) {
                this.f813h = qVar.a(str);
            }
            this.f807b = new wb.f(this.f806a);
            this.f817l.m(this.f806a);
            this.f817l.o(qVar);
        }
    }

    public void a(String str) {
        Vector vector = this.f816k;
        if (str == null) {
            str = "";
        }
        vector.addElement(str);
    }

    void b(e eVar) {
        eVar.f668e = this.f821p;
        this.f821p = eVar;
    }

    void c(wb.f fVar) {
        this.f808c.push(this.f806a);
        if (fVar == null) {
            fVar = this.f807b;
        }
        wb.f fVar2 = new wb.f(fVar);
        this.f806a = fVar2;
        this.f817l.m(fVar2);
    }

    e d() {
        return this.f821p;
    }

    Object[] e() {
        return this.f820o;
    }

    public boolean f(String str) {
        Vector vector = this.f816k;
        if (str == null) {
            str = "";
        }
        return vector.contains(str);
    }

    final boolean g(String str) {
        Vector vector = this.f822q;
        if (vector == null) {
            this.f822q = new Vector();
        } else if (vector.contains(str)) {
            return false;
        }
        this.f822q.addElement(str);
        return true;
    }

    void h() {
        wb.f fVar = (wb.f) this.f808c.pop();
        this.f806a = fVar;
        this.f817l.m(fVar);
    }

    void i() {
        this.f819n.g(this.f820o, null);
        this.f820o = null;
    }

    public String toString() {
        String str;
        String x02;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f813h == null) {
            str = "no targetNamspace";
        } else {
            stringBuffer.append("targetNamespace is ");
            str = this.f813h;
        }
        stringBuffer.append(str);
        he.j jVar = this.f815j;
        he.g r02 = jVar != null ? jVar.r0() : null;
        if ((r02 instanceof zb.i) && (x02 = r02.x0()) != null && x02.length() > 0) {
            stringBuffer.append(" :: schemaLocation is ");
            stringBuffer.append(x02);
        }
        return stringBuffer.toString();
    }
}
