package z5;

import i4.w;
import j4.a;
import j4.c;
import j4.d;
import j4.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n5.p;
import u3.g0;

/* loaded from: classes.dex */
public abstract class e implements i4.g {

    /* renamed from: a, reason: collision with root package name */
    private final i4.f f36775a;

    /* renamed from: b, reason: collision with root package name */
    private a f36776b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f36777c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f36778d;

    /* renamed from: e, reason: collision with root package name */
    private i4.y f36779e;

    private static final class a extends p.b {

        /* renamed from: b, reason: collision with root package name */
        private final i4.f f36780b;

        /* renamed from: c, reason: collision with root package name */
        private final i4.y f36781c;

        /* renamed from: d, reason: collision with root package name */
        private final i4.u f36782d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f36783e;

        /* renamed from: f, reason: collision with root package name */
        private final List f36784f;

        /* renamed from: z5.e$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0332a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f36785a;

            static {
                int[] iArr = new int[a.EnumC0238a.values().length];
                iArr[a.EnumC0238a.Point.ordinal()] = 1;
                iArr[a.EnumC0238a.Polyline.ordinal()] = 2;
                iArr[a.EnumC0238a.Polygon.ordinal()] = 3;
                f36785a = iArr;
            }
        }

        public a(i4.f fVar, i4.y yVar, i4.u uVar, boolean z10) {
            aa.k.f(fVar, "taskGeographiesManager");
            aa.k.f(yVar, "taskGeographiesLoadedCallback");
            aa.k.f(uVar, "mapData");
            this.f36780b = fVar;
            this.f36781c = yVar;
            this.f36782d = uVar;
            this.f36783e = z10;
            this.f36784f = new ArrayList();
        }

        @Override // n5.p.a
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public i4.u d() {
            Object a10;
            Iterator<E> it = this.f36782d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    return null;
                }
                i4.v vVar = (i4.v) it.next();
                if (e()) {
                    return null;
                }
                if (vVar != null) {
                    i4.f fVar = this.f36780b;
                    r3.b a11 = vVar.a();
                    aa.k.e(a11, "item.data");
                    w.a r10 = fVar.r(a11);
                    p3.j i10 = g0.f34475t.i(vVar.e());
                    Float valueOf = i10 != null ? Float.valueOf(i10.C1()) : null;
                    Integer t10 = n5.t.t(i10 != null ? i10.Y1() : null);
                    Integer t11 = n5.t.t(i10 != null ? i10.i1() : null);
                    int[] f12 = i10 != null ? i10.f1() : null;
                    a.EnumC0238a b10 = vVar.b();
                    int i11 = b10 == null ? -1 : C0332a.f36785a[b10.ordinal()];
                    if (i11 == 1) {
                        a10 = new c.a().b(vVar).c(r10).a();
                    } else if (i11 == 2) {
                        a10 = new e.a().c(vVar).d(valueOf).e(t10).b(f12).a();
                    } else if (i11 == 3) {
                        a10 = new d.a().c(vVar).e(valueOf).f(t10).d(t11).b(f12).a();
                    }
                    m(a10);
                }
            }
        }

        @Override // n5.p.a
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public void h(i4.u uVar) {
            super.h(uVar);
            this.f36781c.a(this.f36780b.t());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // n5.p.b
        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public void k(j4.a aVar) {
            j4.a c10 = aVar != null ? this.f36780b.c("LAYER_SERVER", false, aVar, true, this.f36783e) : null;
            if (c10 == null || c10.b().size() <= 0) {
                return;
            }
            this.f36784f.add(c10);
        }
    }

    public e(i4.f fVar) {
        aa.k.f(fVar, "geographiesManager");
        this.f36775a = fVar;
        this.f36778d = true;
    }

    @Override // i4.g
    public void a(i4.y yVar) {
        aa.k.f(yVar, "geographiesLoadedCallback");
        this.f36779e = yVar;
    }

    @Override // i4.g
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(i4.u uVar, boolean z10) {
        a aVar = this.f36776b;
        if (aVar != null) {
            aVar.c();
        }
        this.f36777c = z10;
        if (!z10 && !this.f36778d) {
            this.f36775a.q(false);
        }
        if (this.f36778d) {
            this.f36778d = false;
        }
        a aVar2 = null;
        i4.y yVar = null;
        if (uVar != null) {
            i4.f fVar = this.f36775a;
            i4.y yVar2 = this.f36779e;
            if (yVar2 == null) {
                aa.k.s("callback");
            } else {
                yVar = yVar2;
            }
            aVar2 = new a(fVar, yVar, uVar, this.f36777c);
        }
        this.f36776b = aVar2;
        n5.p.f(aVar2);
    }
}
