package u;

import t.d;
import t.e;

/* loaded from: classes.dex */
public abstract class m implements d {

    /* renamed from: a, reason: collision with root package name */
    public int f34338a;

    /* renamed from: b, reason: collision with root package name */
    t.e f34339b;

    /* renamed from: c, reason: collision with root package name */
    k f34340c;

    /* renamed from: d, reason: collision with root package name */
    protected e.b f34341d;

    /* renamed from: e, reason: collision with root package name */
    g f34342e = new g(this);

    /* renamed from: f, reason: collision with root package name */
    public int f34343f = 0;

    /* renamed from: g, reason: collision with root package name */
    boolean f34344g = false;

    /* renamed from: h, reason: collision with root package name */
    public f f34345h = new f(this);

    /* renamed from: i, reason: collision with root package name */
    public f f34346i = new f(this);

    /* renamed from: j, reason: collision with root package name */
    protected b f34347j = b.NONE;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34348a;

        static {
            int[] iArr = new int[d.b.values().length];
            f34348a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34348a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34348a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34348a[d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f34348a[d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public m(t.e eVar) {
        this.f34339b = eVar;
    }

    private void l(int i10, int i11) {
        g gVar;
        int g10;
        int i12 = this.f34338a;
        if (i12 != 0) {
            if (i12 == 1) {
                int g11 = g(this.f34342e.f34324m, i10);
                gVar = this.f34342e;
                g10 = Math.min(g11, i11);
                gVar.d(g10);
            }
            if (i12 != 2) {
                if (i12 != 3) {
                    return;
                }
                t.e eVar = this.f34339b;
                m mVar = eVar.f34149e;
                e.b bVar = mVar.f34341d;
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVar == bVar2 && mVar.f34338a == 3) {
                    l lVar = eVar.f34151f;
                    if (lVar.f34341d == bVar2 && lVar.f34338a == 3) {
                        return;
                    }
                }
                if (i10 == 0) {
                    mVar = eVar.f34151f;
                }
                if (mVar.f34342e.f34312j) {
                    float r10 = eVar.r();
                    this.f34342e.d(i10 == 1 ? (int) ((mVar.f34342e.f34309g / r10) + 0.5f) : (int) ((r10 * mVar.f34342e.f34309g) + 0.5f));
                    return;
                }
                return;
            }
            t.e E = this.f34339b.E();
            if (E == null) {
                return;
            }
            if (!(i10 == 0 ? E.f34149e : E.f34151f).f34342e.f34312j) {
                return;
            }
            t.e eVar2 = this.f34339b;
            i11 = (int) ((r9.f34309g * (i10 == 0 ? eVar2.f34173q : eVar2.f34179t)) + 0.5f);
        }
        gVar = this.f34342e;
        g10 = g(i11, i10);
        gVar.d(g10);
    }

    @Override // u.d
    public abstract void a(d dVar);

    protected final void b(f fVar, f fVar2, int i10) {
        fVar.f34314l.add(fVar2);
        fVar.f34308f = i10;
        fVar2.f34313k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f34314l.add(fVar2);
        fVar.f34314l.add(this.f34342e);
        fVar.f34310h = i10;
        fVar.f34311i = gVar;
        fVar2.f34313k.add(fVar);
        gVar.f34313k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        int max;
        if (i11 == 0) {
            t.e eVar = this.f34339b;
            int i12 = eVar.f34171p;
            max = Math.max(eVar.f34169o, i10);
            if (i12 > 0) {
                max = Math.min(i12, i10);
            }
            if (max == i10) {
                return i10;
            }
        } else {
            t.e eVar2 = this.f34339b;
            int i13 = eVar2.f34177s;
            max = Math.max(eVar2.f34175r, i10);
            if (i13 > 0) {
                max = Math.min(i13, i10);
            }
            if (max == i10) {
                return i10;
            }
        }
        return max;
    }

    protected final f h(t.d dVar) {
        m mVar;
        m mVar2;
        t.d dVar2 = dVar.f34125d;
        if (dVar2 == null) {
            return null;
        }
        t.e eVar = dVar2.f34123b;
        int i10 = a.f34348a[dVar2.f34124c.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                mVar2 = eVar.f34149e;
            } else if (i10 == 3) {
                mVar = eVar.f34151f;
            } else {
                if (i10 == 4) {
                    return eVar.f34151f.f34335k;
                }
                if (i10 != 5) {
                    return null;
                }
                mVar2 = eVar.f34151f;
            }
            return mVar2.f34346i;
        }
        mVar = eVar.f34149e;
        return mVar.f34345h;
    }

    protected final f i(t.d dVar, int i10) {
        t.d dVar2 = dVar.f34125d;
        if (dVar2 == null) {
            return null;
        }
        t.e eVar = dVar2.f34123b;
        m mVar = i10 == 0 ? eVar.f34149e : eVar.f34151f;
        int i11 = a.f34348a[dVar2.f34124c.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return mVar.f34346i;
        }
        return mVar.f34345h;
    }

    public long j() {
        if (this.f34342e.f34312j) {
            return r0.f34309g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f34344g;
    }

    abstract boolean m();

    protected void n(d dVar, t.d dVar2, t.d dVar3, int i10) {
        f fVar;
        f h10 = h(dVar2);
        f h11 = h(dVar3);
        if (h10.f34312j && h11.f34312j) {
            int b10 = h10.f34309g + dVar2.b();
            int b11 = h11.f34309g - dVar3.b();
            int i11 = b11 - b10;
            if (!this.f34342e.f34312j && this.f34341d == e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f34342e;
            if (gVar.f34312j) {
                if (gVar.f34309g == i11) {
                    this.f34345h.d(b10);
                    fVar = this.f34346i;
                } else {
                    t.e eVar = this.f34339b;
                    float u10 = i10 == 0 ? eVar.u() : eVar.I();
                    if (h10 == h11) {
                        b10 = h10.f34309g;
                        b11 = h11.f34309g;
                        u10 = 0.5f;
                    }
                    this.f34345h.d((int) (b10 + 0.5f + (((b11 - b10) - this.f34342e.f34309g) * u10)));
                    fVar = this.f34346i;
                    b11 = this.f34345h.f34309g + this.f34342e.f34309g;
                }
                fVar.d(b11);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
