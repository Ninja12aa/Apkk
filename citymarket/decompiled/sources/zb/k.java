package zb;

import hc.t;
import hc.u;
import kc.m;
import ob.n;

/* loaded from: classes3.dex */
public class k extends e {

    /* renamed from: d, reason: collision with root package name */
    protected ic.h f37022d;

    /* renamed from: f, reason: collision with root package name */
    i f37024f;

    /* renamed from: g, reason: collision with root package name */
    m f37025g;

    /* renamed from: h, reason: collision with root package name */
    private f f37026h;

    /* renamed from: l, reason: collision with root package name */
    n f37030l;

    /* renamed from: e, reason: collision with root package name */
    protected ic.b f37023e = null;

    /* renamed from: i, reason: collision with root package name */
    private int f37027i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f37028j = -1;

    /* renamed from: k, reason: collision with root package name */
    private int f37029k = -1;

    /* renamed from: m, reason: collision with root package name */
    private boolean f37031m = false;

    /* renamed from: n, reason: collision with root package name */
    private a f37032n = new a();

    /* renamed from: o, reason: collision with root package name */
    private a f37033o = new a();

    /* renamed from: p, reason: collision with root package name */
    private ic.d f37034p = new t();

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private int f37035a;

        /* renamed from: b, reason: collision with root package name */
        private boolean[] f37036b;

        private void b(int i10) {
            boolean[] zArr = this.f37036b;
            if (zArr == null) {
                this.f37036b = new boolean[32];
            } else if (zArr.length <= i10) {
                boolean[] zArr2 = new boolean[zArr.length * 2];
                System.arraycopy(zArr, 0, zArr2, 0, zArr.length);
                this.f37036b = zArr2;
            }
        }

        public void a() {
            this.f37035a = 0;
        }

        public boolean c() {
            boolean[] zArr = this.f37036b;
            int i10 = this.f37035a - 1;
            this.f37035a = i10;
            return zArr[i10];
        }

        public void d(boolean z10) {
            b(this.f37035a + 1);
            boolean[] zArr = this.f37036b;
            int i10 = this.f37035a;
            this.f37035a = i10 + 1;
            zArr[i10] = z10;
        }

        public int e() {
            return this.f37035a;
        }
    }

    public k(m mVar) {
        this.f37025g = mVar;
        mVar.i(this);
        mVar.c(this);
        mVar.d(this);
    }

    private boolean h(ic.c cVar, ic.d dVar) {
        int length = dVar.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            String d10 = dVar.d(i10);
            if (d10 != null && d10 != wb.g.f35560f && d10 != ic.b.f29467b && (d10 != ic.b.f29466a || dVar.c(i10) != wb.g.D0 || cVar.f29469b != wb.g.N)) {
                return true;
            }
        }
        return false;
    }

    public void F(kc.i iVar) {
        this.f37025g.j(iVar);
    }

    @Override // ic.g
    public void I(ic.c cVar, ic.d dVar, ic.a aVar) {
        int i10 = this.f37029k + 1;
        this.f37029k = i10;
        int i11 = this.f37027i;
        if (i11 == -1) {
            String str = cVar.f29471d;
            String str2 = wb.g.f35560f;
            if (str == str2 && cVar.f29469b == wb.g.f35564h) {
                if (this.f37031m) {
                    if (this.f37033o.e() > 0) {
                        this.f37033o.c();
                    }
                    this.f37033o.d(true);
                }
                this.f37027i = this.f37029k;
                this.f37024f.a0(cVar, dVar, this.f37023e);
                this.f37026h = this.f37024f.z0(cVar, dVar, this.f37022d.f(), this.f37022d.b(), this.f37022d.g());
                return;
            }
            if (str == str2 && this.f37031m) {
                this.f37033o.d(false);
                this.f37032n.d(h(cVar, dVar));
            }
        } else if (i10 != i11 + 1) {
            this.f37024f.v0(cVar, dVar);
            return;
        } else {
            this.f37028j = i10;
            this.f37024f.v0(cVar, dVar);
        }
        this.f37024f.z0(cVar, dVar, this.f37022d.f(), this.f37022d.b(), this.f37022d.g());
    }

    public void M(String str, boolean z10) {
        this.f37025g.f(str, z10);
    }

    public void N(String str, Object obj) {
        this.f37025g.b(str, obj);
    }

    @Override // ic.g
    public void Q(ic.j jVar, ic.a aVar) {
        if (this.f37028j != -1) {
            this.f37024f.i(jVar);
            return;
        }
        for (int i10 = jVar.f29473b; i10 < jVar.f29473b + jVar.f29474c; i10++) {
            if (!u.l(jVar.f29472a[i10])) {
                this.f37030l.h(this.f37022d, "http://www.w3.org/TR/xml-schema-1", "s4s-elt-character", new Object[]{new String(jVar.f29472a, i10, (jVar.f29474c + jVar.f29473b) - i10)}, (short) 1);
                return;
            }
        }
    }

    @Override // ic.g
    public void W(ic.h hVar, String str, ic.b bVar, ic.a aVar) {
        this.f37030l = (n) this.f37025g.a("http://apache.org/xml/properties/internal/error-reporter");
        this.f37031m = this.f37025g.e("http://apache.org/xml/features/generate-synthetic-annotations");
        this.f37032n.a();
        this.f37033o.a();
        i iVar = new i();
        this.f37024f = iVar;
        this.f37026h = null;
        this.f37027i = -1;
        this.f37028j = -1;
        this.f37029k = -1;
        this.f37022d = hVar;
        this.f37023e = bVar;
        iVar.h(hVar.e());
    }

    @Override // ic.g
    public void Y(ic.c cVar, ic.d dVar, ic.a aVar) {
        String str;
        if (this.f37031m && this.f37027i == -1) {
            String str2 = cVar.f29471d;
            String str3 = wb.g.f35560f;
            if (str2 == str3) {
                String str4 = cVar.f29469b;
                String str5 = wb.g.f35564h;
                if (str4 != str5 && h(cVar, dVar)) {
                    this.f37024f.z0(cVar, dVar, this.f37022d.f(), this.f37022d.b(), this.f37022d.g());
                    dVar.f();
                    String h10 = this.f37023e.h(str3);
                    if (h10.length() != 0) {
                        str5 = h10 + ':' + str5;
                    }
                    this.f37024f.j0(str5, dVar, this.f37023e);
                    if (h10.length() == 0) {
                        str = wb.g.f35582q;
                    } else {
                        str = h10 + ':' + wb.g.f35582q;
                    }
                    this.f37024f.y0(str, dVar);
                    this.f37024f.o("SYNTHETIC_ANNOTATION");
                    this.f37024f.C(str, false);
                    this.f37024f.C(str5, true);
                    this.f37024f.A();
                    return;
                }
            }
        }
        if (this.f37027i != -1) {
            this.f37024f.v0(cVar, dVar);
        } else if (cVar.f29471d == wb.g.f35560f && cVar.f29469b == wb.g.f35564h) {
            this.f37024f.a0(cVar, dVar, this.f37023e);
        }
        f q10 = this.f37024f.q(cVar, dVar, this.f37022d.f(), this.f37022d.b(), this.f37022d.g());
        if (this.f37027i != -1) {
            this.f37024f.v(cVar);
        } else if (cVar.f29471d == wb.g.f35560f && cVar.f29469b == wb.g.f35564h) {
            this.f37024f.s(cVar, q10);
        }
    }

    @Override // ic.g, ic.f
    public void a(String str, ic.j jVar, ic.a aVar) {
        if (this.f37027i > -1) {
            this.f37024f.O(str, jVar);
        }
    }

    @Override // ic.g
    public void a0(ic.a aVar) {
    }

    public he.g b() {
        return this.f37024f;
    }

    @Override // ic.g
    public void c(ic.a aVar) {
        if (this.f37027i != -1) {
            this.f37024f.u();
        }
    }

    @Override // ic.g
    public void d(ic.a aVar) {
        if (this.f37027i != -1) {
            this.f37024f.u0();
        }
    }

    public Object f(String str) {
        return this.f37025g.a(str);
    }

    @Override // ic.g, ic.f
    public void g(ic.j jVar, ic.a aVar) {
        if (this.f37027i > -1) {
            this.f37024f.p(jVar);
        }
    }

    @Override // ic.g
    public void l(ic.j jVar, ic.a aVar) {
        if (this.f37027i != -1) {
            this.f37024f.i(jVar);
        }
    }

    public void n(kc.k kVar) {
        this.f37025g.h(kVar);
    }

    public void r() {
        ((l) this.f37025g).x();
    }

    @Override // ic.g
    public void y(ic.c cVar, ic.a aVar) {
        String str;
        String str2;
        int i10 = this.f37027i;
        if (i10 > -1) {
            int i11 = this.f37028j;
            int i12 = this.f37029k;
            if (i11 == i12) {
                this.f37028j = -1;
                this.f37024f.v(cVar);
            } else if (i10 != i12) {
                this.f37024f.v(cVar);
                this.f37029k--;
            } else {
                this.f37027i = -1;
                this.f37024f.s(cVar, this.f37026h);
            }
        } else {
            String str3 = cVar.f29471d;
            String str4 = wb.g.f35560f;
            if (str3 == str4 && this.f37031m) {
                boolean c10 = this.f37032n.c();
                boolean c11 = this.f37033o.c();
                if (c10 && !c11) {
                    String h10 = this.f37023e.h(str4);
                    if (h10.length() == 0) {
                        str = wb.g.f35564h;
                    } else {
                        str = h10 + ':' + wb.g.f35564h;
                    }
                    this.f37024f.j0(str, this.f37034p, this.f37023e);
                    if (h10.length() == 0) {
                        str2 = wb.g.f35582q;
                    } else {
                        str2 = h10 + ':' + wb.g.f35582q;
                    }
                    this.f37024f.y0(str2, this.f37034p);
                    this.f37024f.o("SYNTHETIC_ANNOTATION");
                    this.f37024f.C(str2, false);
                    this.f37024f.C(str, true);
                }
            }
        }
        this.f37024f.A();
        this.f37029k--;
    }
}
