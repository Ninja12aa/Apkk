package m6;

import h2.s0;
import h2.t0;
import h2.u0;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;

/* loaded from: classes.dex */
public abstract class x extends k6.g {

    /* renamed from: d, reason: collision with root package name */
    protected t f31166d;

    /* renamed from: e, reason: collision with root package name */
    protected s0 f31167e;

    /* renamed from: f, reason: collision with root package name */
    protected int f31168f;

    /* renamed from: g, reason: collision with root package name */
    protected t0 f31169g;

    /* renamed from: k, reason: collision with root package name */
    private String f31173k;

    /* renamed from: l, reason: collision with root package name */
    private Date f31174l;

    /* renamed from: a, reason: collision with root package name */
    protected Hashtable f31163a = new Hashtable();

    /* renamed from: b, reason: collision with root package name */
    private Hashtable f31164b = new Hashtable();

    /* renamed from: c, reason: collision with root package name */
    protected Hashtable f31165c = new Hashtable();

    /* renamed from: h, reason: collision with root package name */
    protected boolean f31170h = true;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f31171i = true;

    /* renamed from: j, reason: collision with root package name */
    protected boolean f31172j = true;

    /* renamed from: m, reason: collision with root package name */
    private boolean f31175m = false;

    /* renamed from: n, reason: collision with root package name */
    private Date f31176n = null;

    /* renamed from: o, reason: collision with root package name */
    int f31177o = -1;

    public x(t tVar) {
        this.f31166d = tVar;
        if (tVar == null) {
            throw new IllegalArgumentException("Null namespace");
        }
        Enumeration g10 = tVar.g();
        while (g10.hasMoreElements()) {
            n6.a aVar = (n6.a) g10.nextElement();
            a aVar2 = new a();
            aVar2.f31099b = aVar.f31625c;
            aVar2.f31100c = aVar.f31626d;
            this.f31165c.put(aVar.f30173a, aVar2);
        }
    }

    @Override // k6.g
    public void a(char c10, String str, String str2, int i10, String str3) {
        s0 localUtil = s0.getLocalUtil(c10, str, str2, i10, str3);
        this.f31167e = localUtil;
        this.f31169g = localUtil.getMessages();
    }

    protected void b(u0 u0Var, c cVar) {
        n6.a aVar = cVar.f31107a;
        cVar.g();
        String str = aVar.f31625c;
        String str2 = aVar.f31626d;
        a aVar2 = new a();
        aVar2.f31099b = str;
        aVar2.f31100c = str2;
        aVar2.f31098a = new n6.d(u0Var, aVar2.f31099b, aVar2.f31100c, aVar);
        this.f31165c.put(aVar.f30173a, aVar2);
    }

    public abstract void c();

    public int d() {
        return this.f31168f;
    }

    public s0 e() {
        String e10 = b2.a.f5233a.e();
        if (this.f31167e != null && e10 != null) {
            String y10 = h2.b.q().y("language|" + e10, "code", null);
            if (y10 != null && !this.f31167e.J.equals(y10)) {
                System.out.println("change LocalUtil language: " + e10 + "");
                u0 m10 = u0.m();
                if (m10 != null) {
                    ((s6.e) m10.j()).t(e10);
                    a(m10.j().e("decimal_point").charAt(0), m10.j().e("date_fmt"), m10.j().e("time_fmt"), m10.h().m(), m10.j().e("code"));
                }
            }
        }
        return this.f31167e;
    }

    public abstract t f();

    public void g(boolean z10) {
        this.f31170h = z10;
    }

    public void h(int i10) {
        this.f31168f = i10;
    }

    public void i(String str) {
        this.f31173k = str;
        this.f31174l = new Date();
    }
}
