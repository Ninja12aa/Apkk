package e3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import k3.e0;
import x2.h1;

/* loaded from: classes.dex */
public class g implements f0, h0, e0, s4.j {

    /* renamed from: f, reason: collision with root package name */
    private String f27114f;

    /* renamed from: g, reason: collision with root package name */
    private String f27115g;

    /* renamed from: h, reason: collision with root package name */
    private String f27116h;

    /* renamed from: i, reason: collision with root package name */
    private String f27117i;

    /* renamed from: j, reason: collision with root package name */
    private String f27118j;

    /* renamed from: k, reason: collision with root package name */
    private String f27119k;

    /* renamed from: l, reason: collision with root package name */
    private String f27120l;

    /* renamed from: m, reason: collision with root package name */
    private String f27121m;

    /* renamed from: n, reason: collision with root package name */
    private String f27122n;

    /* renamed from: p, reason: collision with root package name */
    private boolean f27124p;

    /* renamed from: q, reason: collision with root package name */
    private String f27125q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f27126r;

    /* renamed from: s, reason: collision with root package name */
    private String f27127s;

    /* renamed from: t, reason: collision with root package name */
    private e0.a f27128t;

    /* renamed from: o, reason: collision with root package name */
    private final i0 f27123o = new i0();

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f27109a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f27110b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f27111c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final List f27112d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f27113e = new HashMap();

    public List A() {
        return this.f27109a;
    }

    public HashMap B() {
        return this.f27113e;
    }

    @Override // s4.j
    public short D() {
        return (short) 0;
    }

    @Override // e3.h0
    public List E() {
        return this.f27112d;
    }

    public List F() {
        return this.f27111c;
    }

    public e0.a G() {
        if (this.f27128t == null) {
            String str = this.f27121m;
            this.f27128t = (!(x3.v.d(str) && str.equalsIgnoreCase("Show More Button")) && x3.v.d(str) && str.equalsIgnoreCase("Scroll")) ? e0.a.Scrollable : e0.a.Fixed;
        }
        return this.f27128t;
    }

    public int H() {
        return f3.a.b(this.f27122n, 8388611);
    }

    public p3.j I() {
        p3.j i10 = u3.g0.f34475t.i(this.f27120l);
        if (i10 != null) {
            return u3.g0.f34475t.i(i10.e2());
        }
        return null;
    }

    public p3.j K() {
        p3.j i10 = u3.g0.f34475t.i(this.f27120l);
        if (i10 != null) {
            return u3.g0.f34475t.i(i10.l2());
        }
        return null;
    }

    @Override // s4.j
    public void L(boolean z10) {
    }

    @Override // s4.j
    public boolean N() {
        return false;
    }

    @Override // s4.j
    public k3.v O() {
        return null;
    }

    public void P(String str) {
        this.f27125q = str;
    }

    public void Q(String str) {
        this.f27127s = str;
    }

    public void R(String str) {
        this.f27114f = str;
    }

    public void S(String str) {
        this.f27116h = str;
    }

    public void T(String str) {
        this.f27118j = str;
    }

    @Override // e3.h0
    public u0 U(String str) {
        String replace = str.replace("&", "");
        for (u0 u0Var : E()) {
            if (u0Var.getName().equalsIgnoreCase(replace)) {
                return u0Var;
            }
        }
        return null;
    }

    public void V(String str) {
        this.f27115g = str;
    }

    public void W(boolean z10) {
        this.f27124p = z10;
    }

    public void X(boolean z10) {
        this.f27126r = z10;
    }

    @Override // e3.h0
    public String Y() {
        return this.f27117i;
    }

    public void Z(String str) {
        this.f27121m = str;
    }

    @Override // s4.j
    public void a(a aVar, d5.b bVar) {
    }

    @Override // e3.e0
    public boolean b() {
        return false;
    }

    public void b0(String str) {
        this.f27122n = str;
    }

    @Override // e3.h0
    public List c() {
        return Collections.emptyList();
    }

    public void c0(String str) {
        this.f27120l = str;
    }

    @Override // e3.e0
    public p3.j d() {
        return u3.g0.f34475t.i(this.f27127s);
    }

    @Override // e3.e0
    public boolean e() {
        return this.f27126r;
    }

    public void e0(String str) {
        this.f27119k = str;
    }

    @Override // e3.h0
    public a f(String str) {
        f fVar;
        a a10 = y.a(this.f27110b, str);
        if (a10 == null && (fVar = (f) B().get(str)) != null) {
            a10 = fVar.O0();
        }
        return a10 == null ? y.a(this.f27111c, str) : a10;
    }

    @Override // e3.h0
    public String getCaption() {
        return u3.g0.f34463h.d(this.f27116h);
    }

    @Override // s4.j
    public h0 getDefinition() {
        return this;
    }

    @Override // e3.f0, e3.d0
    public String getName() {
        return this.f27117i;
    }

    @Override // e3.e0
    public p3.j h() {
        return null;
    }

    @Override // e3.d0
    public f3.b h0() {
        return this.f27123o.h0();
    }

    public String i() {
        return this.f27114f;
    }

    @Override // s4.j
    public boolean isActive() {
        return false;
    }

    public String k() {
        return this.f27118j;
    }

    public List l() {
        return this.f27110b;
    }

    @Override // e3.h0
    public i0 l0() {
        return this.f27123o;
    }

    @Override // s4.j
    public r3.b m() {
        return null;
    }

    @Override // s4.j
    public d4.m n() {
        return null;
    }

    @Override // s4.j
    public void o(d4.n nVar) {
    }

    @Override // s4.j
    public h1 p() {
        return null;
    }

    @Override // s4.j
    public void q() {
    }

    @Override // e3.h0
    public boolean r() {
        return u3.g0.f34456a.get().b0() && !l0().Y0();
    }

    @Override // e3.h0
    public a s() {
        return f("ClientStart");
    }

    @Override // e3.f0
    public void setName(String str) {
        this.f27117i = str;
    }

    public String x() {
        return this.f27115g;
    }

    public f y(int i10) {
        return (f) this.f27109a.get(i10);
    }
}
