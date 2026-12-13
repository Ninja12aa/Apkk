package v0;

import u7.AbstractC1330t;
import x4.AbstractC1456Q;
import x4.AbstractC1461W;
import x4.AbstractC1484t;
import x4.i0;
import y0.AbstractC1527v;

/* renamed from: v0.U, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1357U {

    /* renamed from: a, reason: collision with root package name */
    public final int f16832a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16833b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16834c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16835d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16836e;

    /* renamed from: f, reason: collision with root package name */
    public final int f16837f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f16838g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f16839h;

    /* renamed from: i, reason: collision with root package name */
    public final i0 f16840i;

    /* renamed from: j, reason: collision with root package name */
    public final i0 f16841j;

    /* renamed from: k, reason: collision with root package name */
    public final i0 f16842k;
    public final int l;
    public final int m;

    /* renamed from: n, reason: collision with root package name */
    public final i0 f16843n;

    /* renamed from: o, reason: collision with root package name */
    public final C1355S f16844o;

    /* renamed from: p, reason: collision with root package name */
    public final i0 f16845p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f16846q;

    /* renamed from: r, reason: collision with root package name */
    public final AbstractC1456Q f16847r;

    /* renamed from: s, reason: collision with root package name */
    public final AbstractC1461W f16848s;

    static {
        new C1357U(new C1356T());
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
        AbstractC1527v.F(3);
        AbstractC1527v.F(4);
        AbstractC1330t.g(5, 6, 7, 8, 9);
        AbstractC1330t.g(10, 11, 12, 13, 14);
        AbstractC1330t.g(15, 16, 17, 18, 19);
        AbstractC1330t.g(20, 21, 22, 23, 24);
        AbstractC1330t.g(25, 26, 27, 28, 29);
        AbstractC1330t.g(30, 31, 32, 33, 34);
    }

    public C1357U(C1356T c1356t) {
        this.f16832a = c1356t.f16815a;
        this.f16833b = c1356t.f16816b;
        this.f16834c = c1356t.f16817c;
        this.f16835d = c1356t.f16818d;
        this.f16836e = c1356t.f16819e;
        this.f16837f = c1356t.f16820f;
        this.f16838g = c1356t.f16821g;
        this.f16839h = c1356t.f16822h;
        this.f16840i = c1356t.f16823i;
        this.f16841j = c1356t.f16824j;
        this.f16842k = c1356t.f16825k;
        this.l = c1356t.l;
        this.m = c1356t.m;
        this.f16843n = c1356t.f16826n;
        this.f16844o = c1356t.f16827o;
        this.f16845p = c1356t.f16828p;
        this.f16846q = c1356t.f16829q;
        this.f16847r = AbstractC1456Q.a(c1356t.f16830r);
        this.f16848s = AbstractC1461W.D(c1356t.f16831s);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1357U c1357u = (C1357U) obj;
        if (this.f16832a != c1357u.f16832a || this.f16833b != c1357u.f16833b || this.f16834c != c1357u.f16834c || this.f16835d != c1357u.f16835d || this.f16839h != c1357u.f16839h || this.f16836e != c1357u.f16836e || this.f16837f != c1357u.f16837f || this.f16838g != c1357u.f16838g || !this.f16840i.equals(c1357u.f16840i) || !this.f16841j.equals(c1357u.f16841j) || !this.f16842k.equals(c1357u.f16842k) || this.l != c1357u.l || this.m != c1357u.m || !this.f16843n.equals(c1357u.f16843n) || !this.f16844o.equals(c1357u.f16844o) || !this.f16845p.equals(c1357u.f16845p) || this.f16846q != c1357u.f16846q) {
            return false;
        }
        AbstractC1456Q abstractC1456Q = this.f16847r;
        abstractC1456Q.getClass();
        return AbstractC1484t.f(c1357u.f16847r, abstractC1456Q) && this.f16848s.equals(c1357u.f16848s);
    }

    public int hashCode() {
        return this.f16848s.hashCode() + ((this.f16847r.hashCode() + ((((this.f16845p.hashCode() + ((this.f16844o.hashCode() + ((this.f16843n.hashCode() + ((((((this.f16842k.hashCode() + ((this.f16841j.hashCode() + ((this.f16840i.hashCode() + ((((((((((((((((this.f16832a + 31) * 31) + this.f16833b) * 31) + this.f16834c) * 31) + this.f16835d) * 28629151) + (this.f16839h ? 1 : 0)) * 31) + this.f16836e) * 31) + this.f16837f) * 31) + (this.f16838g ? 1 : 0)) * 31)) * 31)) * 961)) * 961) + this.l) * 31) + this.m) * 31)) * 31)) * 31)) * 961) + (this.f16846q ? 1 : 0)) * 887503681)) * 31);
    }
}
