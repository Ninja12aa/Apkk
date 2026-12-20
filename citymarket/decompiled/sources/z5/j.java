package z5;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.genexus.android.core.controls.GxImageViewStatic;
import com.genexus.android.core.controls.y0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.api.client.http.HttpStatusCodes;
import com.google.firebase.analytics.FirebaseAnalytics;
import d3.a;
import i2.d0;
import i4.a0;
import j4.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import n5.p;
import u3.g0;
import z5.u;

/* loaded from: classes.dex */
public abstract class j extends FrameLayout implements i4.h, d3.a, i4.j, i4.i, z {

    /* renamed from: c0, reason: collision with root package name */
    public static final a f36791c0 = new a(null);
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    public i4.f J;
    private i4.g K;
    private u L;
    private i4.z M;
    private t N;
    private i4.x O;
    private i4.u P;
    private Object Q;
    private Object R;
    private final Runnable S;
    private final Runnable T;
    private final h U;
    private final i V;
    private final C0333j W;

    /* renamed from: a, reason: collision with root package name */
    private final i4.o f36792a;

    /* renamed from: a0, reason: collision with root package name */
    private final l f36793a0;

    /* renamed from: b, reason: collision with root package name */
    private final h4.b f36794b;

    /* renamed from: b0, reason: collision with root package name */
    private final g f36795b0;

    /* renamed from: c, reason: collision with root package name */
    private final d5.c f36796c;

    /* renamed from: d, reason: collision with root package name */
    private final n9.h f36797d;

    /* renamed from: e, reason: collision with root package name */
    private final k3.n f36798e;

    /* renamed from: f, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.e f36799f;

    /* renamed from: g, reason: collision with root package name */
    private final com.genexus.android.core.controls.grids.c f36800g;

    /* renamed from: h, reason: collision with root package name */
    private final r f36801h;

    /* renamed from: i, reason: collision with root package name */
    private final ArrayList f36802i;

    /* renamed from: j, reason: collision with root package name */
    private d4.o f36803j;

    /* renamed from: k, reason: collision with root package name */
    private i4.m f36804k;

    /* renamed from: l, reason: collision with root package name */
    private z5.b f36805l;

    /* renamed from: m, reason: collision with root package name */
    private int f36806m;

    /* renamed from: n, reason: collision with root package name */
    private GxImageViewStatic f36807n;

    /* renamed from: o, reason: collision with root package name */
    private final int f36808o;

    /* renamed from: p, reason: collision with root package name */
    private final String f36809p;

    /* renamed from: q, reason: collision with root package name */
    private final p3.j f36810q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f36811r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f36812s;

    /* renamed from: t, reason: collision with root package name */
    private i4.e f36813t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f36814u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f36815v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f36816w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f36817x;

    /* renamed from: y, reason: collision with root package name */
    private final boolean f36818y;

    /* renamed from: z, reason: collision with root package name */
    private final int f36819z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    private static final class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final r3.b f36820a;

        /* renamed from: b, reason: collision with root package name */
        private final com.genexus.android.core.controls.grids.e f36821b;

        public b(r3.b bVar, com.genexus.android.core.controls.grids.e eVar) {
            aa.k.f(bVar, "itemData");
            aa.k.f(eVar, "helper");
            this.f36820a = bVar;
            this.f36821b = eVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            aa.k.f(view, "v");
            this.f36821b.J(this.f36820a);
        }
    }

    private final class c implements d {

        /* renamed from: a, reason: collision with root package name */
        private final View f36822a;

        public c(View view) {
            this.f36822a = view;
        }

        @Override // z5.j.d
        public void onCancel() {
        }

        @Override // z5.j.d
        public void onFinish() {
            j.this.D = true;
            if (this.f36822a != null) {
                j.this.f36801h.a(this.f36822a);
            }
        }
    }

    public interface d {
        void onCancel();

        void onFinish();
    }

    private final class e extends p.a {

        /* renamed from: b, reason: collision with root package name */
        private final String f36824b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f36825c;

        public e(j jVar, String str) {
            aa.k.f(str, "pin");
            this.f36825c = jVar;
            this.f36824b = str;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Drawable d() {
            u3.m mVar = g0.f34462g;
            Context context = this.f36825c.getContext();
            aa.k.e(context, "context");
            return mVar.g(context, this.f36824b, false, true);
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(Drawable drawable) {
            int intValue;
            int i10 = 0;
            if (drawable == null) {
                u3.q qVar = g0.f34465j;
                aa.x xVar = aa.x.f550a;
                String format = String.format("Selection Layer not turned on as the specified image '%s' doesn't exist", Arrays.copyOf(new Object[]{this.f36824b}, 1));
                aa.k.e(format, "format(format, *args)");
                qVar.c(format);
                this.f36825c.setSelectionLayer(false);
                return;
            }
            GxImageViewStatic gxImageViewStatic = this.f36825c.f36807n;
            if (gxImageViewStatic == null) {
                gxImageViewStatic = new GxImageViewStatic(this.f36825c.getContext(), null);
                p3.j F = this.f36825c.getDefinition().F();
                if (F != null) {
                    aa.k.e(F, "selectionPinImageClass");
                    Integer L1 = F.L1();
                    if (L1 == null) {
                        intValue = 0;
                    } else {
                        aa.k.e(L1, "it.pinImageWidth ?: 0");
                        intValue = L1.intValue();
                    }
                    Integer J1 = F.J1();
                    if (J1 != null) {
                        aa.k.e(J1, "it.pinImageHeight ?: 0");
                        i10 = J1.intValue();
                    }
                    if (intValue <= 0 || i10 <= 0) {
                        g0.f34465j.d("Selection Target Image class height or width is zero");
                    } else {
                        gxImageViewStatic.setImageScaleType(F.K1());
                        gxImageViewStatic.L(Integer.valueOf(intValue), Integer.valueOf(i10));
                    }
                }
            }
            g0.f34462g.f(gxImageViewStatic, this.f36824b);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            ViewParent parent = this.f36825c.getParent();
            aa.k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).addView(gxImageViewStatic, layoutParams);
        }
    }

    public /* synthetic */ class f {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36826a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f36827b;

        static {
            int[] iArr = new int[a.EnumC0187a.values().length];
            iArr[a.EnumC0187a.ACTIVITY_STARTED.ordinal()] = 1;
            iArr[a.EnumC0187a.ACTIVITY_PAUSED.ordinal()] = 2;
            iArr[a.EnumC0187a.ACTIVITY_STOPPED.ordinal()] = 3;
            iArr[a.EnumC0187a.ACTIVITY_RESUMED.ordinal()] = 4;
            iArr[a.EnumC0187a.ACTIVITY_DESTROYED.ordinal()] = 5;
            f36826a = iArr;
            int[] iArr2 = new int[z5.b.values().length];
            iArr2[z5.b.None.ordinal()] = 1;
            iArr2[z5.b.Points.ordinal()] = 2;
            iArr2[z5.b.Lines.ordinal()] = 3;
            iArr2[z5.b.Polygons.ordinal()] = 4;
            f36827b = iArr2;
        }
    }

    public static final class g {
        g() {
        }

        private final i4.m a(i4.m mVar) {
            u.c b10;
            if (mVar != null) {
                return mVar;
            }
            u uVar = j.this.L;
            if (uVar == null || (b10 = uVar.b(null)) == null) {
                return null;
            }
            return b10.a();
        }

        public void b() {
            Object a10;
            u uVar = j.this.L;
            if (uVar != null && (a10 = uVar.a()) != null) {
                j jVar = j.this;
                u uVar2 = jVar.L;
                if (uVar2 != null) {
                    uVar2.h(a10, 0, null);
                }
                u uVar3 = jVar.L;
                if (uVar3 != null) {
                    uVar3.c(null);
                }
            }
            if (j.this.D) {
                j.this.D = false;
                return;
            }
            j.this.f36801h.c();
            if (j.this.f36806m != -1) {
                j.this.f36806m = -1;
                j.this.i0();
            }
        }

        public void c(i4.m mVar) {
            i4.m a10;
            if (!j.this.getShowSelectionLayer() || (a10 = a(mVar)) == null) {
                return;
            }
            j.this.g0(a10);
        }

        public void d(i4.m mVar) {
            i4.m a10;
            if (!j.this.getShowSelectionLayer() || (a10 = a(mVar)) == null) {
                return;
            }
            j.this.h0(a10);
        }
    }

    public static final class h implements i4.y {
        h() {
        }

        @Override // i4.y
        public void a(j4.b bVar) {
            aa.k.f(bVar, "serverLayer");
            if (j.this.getGeographiesManager() instanceof o) {
                i4.f geographiesManager = j.this.getGeographiesManager();
                aa.k.d(geographiesManager, "null cannot be cast to non-null type com.genexus.android.maps.IMarkerClusterManager");
                ((o) geographiesManager).j();
            }
            i4.z zVar = j.this.M;
            if (zVar != null) {
                zVar.f(j.this.getGeographiesManager());
            }
            j.this.k0(bVar);
        }
    }

    public static final class i implements a0 {
        i() {
        }

        @Override // i4.a0
        public boolean a(j4.a aVar) {
            return j.this.U(aVar);
        }
    }

    /* renamed from: z5.j$j, reason: collision with other inner class name */
    public static final class C0333j {

        /* renamed from: z5.j$j$a */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f36832a;

            static {
                int[] iArr = new int[z5.b.values().length];
                iArr[z5.b.None.ordinal()] = 1;
                iArr[z5.b.Points.ordinal()] = 2;
                iArr[z5.b.Lines.ordinal()] = 3;
                iArr[z5.b.Polygons.ordinal()] = 4;
                f36832a = iArr;
            }
        }

        C0333j() {
        }

        public boolean a(i4.m mVar) {
            a.EnumC0238a enumC0238a;
            if (mVar == null) {
                return false;
            }
            int i10 = a.f36832a[j.this.f36805l.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                enumC0238a = a.EnumC0238a.Point;
            } else if (i10 == 3) {
                enumC0238a = a.EnumC0238a.Polyline;
            } else {
                if (i10 != 4) {
                    throw new n9.l();
                }
                enumC0238a = a.EnumC0238a.Polygon;
            }
            j4.a u10 = j.this.getGeographiesManager().u(enumC0238a, mVar, "");
            if (u10 != null) {
                j.this.l0(u10);
            }
            return true;
        }
    }

    static final class k extends aa.l implements z9.a {
        k() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View b() {
            j jVar = j.this;
            return jVar.T(jVar.f36792a);
        }
    }

    public static final class l {
        l() {
        }

        public void a(Object obj) {
        }

        public void b(Object obj) {
            if (j.this.E) {
                return;
            }
            if (j.this.getGeographiesManager().g(obj)) {
                j.this.E = true;
                j4.a s10 = j.this.getGeographiesManager().s(obj);
                if (s10 != null) {
                    j.this.l0(s10);
                }
                j.this.E = false;
                return;
            }
            String v10 = j.this.getGeographiesManager().v(obj);
            if (v10 != null && v10.length() != 0) {
                j jVar = j.this;
                jVar.o0(v10, jVar.getGeographiesManager().l(obj));
            }
            u uVar = j.this.L;
            if (uVar != null) {
                uVar.e(j.this.getGeographiesManager().l(obj), 0);
            }
        }

        public void c(Object obj) {
            String h10 = j.this.getGeographiesManager().h(obj);
            if (h10 != null) {
                j.this.n0(h10);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(final Context context, i4.o oVar, h4.b bVar, d5.c cVar) {
        super(context);
        n9.h a10;
        aa.k.f(context, "context");
        aa.k.f(oVar, "mapOptions");
        aa.k.f(bVar, "definition");
        aa.k.f(cVar, "coordinator");
        this.f36792a = oVar;
        this.f36794b = bVar;
        this.f36796c = cVar;
        a10 = n9.j.a(new k());
        this.f36797d = a10;
        k3.n e10 = bVar.e();
        aa.k.e(e10, "definition.grid");
        this.f36798e = e10;
        com.genexus.android.core.controls.grids.e eVar = new com.genexus.android.core.controls.grids.e(getMapView(), cVar, e10);
        eVar.W(20);
        this.f36799f = eVar;
        this.f36800g = new com.genexus.android.core.controls.grids.c(context, eVar, e10);
        View mapView = getMapView();
        aa.k.d(mapView, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f36801h = new r((ViewGroup) mapView);
        this.f36802i = new ArrayList();
        String p10 = bVar.p();
        aa.k.e(p10, "definition.editableGeographies");
        this.f36805l = z5.b.valueOf(p10);
        this.f36806m = -1;
        this.f36808o = bVar.u();
        String E = bVar.E();
        aa.k.e(E, "definition.routeTransportType");
        this.f36809p = E;
        p3.j D = bVar.D();
        aa.k.e(D, "definition.routeClass");
        this.f36810q = D;
        this.f36811r = bVar.J();
        this.f36812s = bVar.N();
        this.f36813t = i4.e.f29257c.b(bVar.v());
        this.f36814u = bVar.I();
        this.f36815v = bVar.H();
        this.f36816w = bVar.K();
        this.f36817x = bVar.L();
        this.f36818y = bVar.w();
        this.f36819z = bVar.x();
        this.B = true;
        this.C = true;
        this.S = new Runnable() { // from class: z5.h
            @Override // java.lang.Runnable
            public final void run() {
                j.V(j.this, context);
            }
        };
        this.T = new Runnable() { // from class: z5.i
            @Override // java.lang.Runnable
            public final void run() {
                j.p0(j.this);
            }
        };
        this.U = new h();
        this.V = new i();
        this.W = new C0333j();
        this.f36793a0 = new l();
        this.f36795b0 = new g();
    }

    private final i4.m P(List list) {
        Iterator it = list.iterator();
        double d10 = 0.0d;
        double d11 = 0.0d;
        while (it.hasNext()) {
            i4.m mVar = (i4.m) it.next();
            d10 += mVar.b();
            d11 += mVar.a();
        }
        return g0.f34466k.f(d10 / list.size(), d11 / list.size());
    }

    private final void Q(z5.b bVar) {
        int i10 = f.f36827b[bVar.ordinal()];
        if ((i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) && this.f36805l != z5.b.None) {
            b();
        }
    }

    private final r3.f R(List list) {
        if (list.isEmpty()) {
            return null;
        }
        try {
            r3.f fVar = new r3.f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j4.a aVar = (j4.a) it.next();
                r3.b k10 = r3.d.k("GeneXus.SD.MapGeographies", "MapGeography");
                aa.k.e(k10, "newSdt(\"GeneXus.SD.MapGe…raphies\", \"MapGeography\")");
                k10.b("Id", aVar.f29516b);
                List b10 = aVar.b();
                aa.k.e(b10, "feature.points");
                k10.b("Feature", x3.c.b(W(b10), aVar.f29515a));
                fVar.add(k10);
            }
            return fVar;
        } catch (IllegalArgumentException unused) {
            g0.f34465j.d("SDT definition for 'GeneXus.SD.MapGeographies' is missing.");
            return null;
        }
    }

    private final u.c S(i4.m mVar) {
        u uVar = this.L;
        if (uVar != null) {
            return uVar.b(mVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View T(i4.o oVar) {
        View view;
        i4.r c10 = g0.f34466k.c();
        if (c10 != null) {
            Context context = getContext();
            aa.k.d(context, "null cannot be cast to non-null type android.app.Activity");
            view = c10.f((Activity) context, oVar);
        } else {
            view = null;
        }
        aa.k.d(view, "null cannot be cast to non-null type ProviderMapView of com.genexus.android.maps.GxMapViewBase");
        addView(view);
        f0(view);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean U(j4.a aVar) {
        u3.q qVar;
        String format;
        if (aVar == null) {
            return false;
        }
        i4.v a10 = aVar.a();
        String str = aVar.f29516b;
        if (a10 == null) {
            qVar = g0.f34465j;
            aa.x xVar = aa.x.f550a;
            format = String.format("No mapItem data for %s", Arrays.copyOf(new Object[]{str}, 1));
        } else {
            boolean l10 = this.f36800g.l(a10.a());
            int g10 = this.f36800g.g(a10.a());
            if (g10 != -1) {
                View view = l10 ? null : this.f36800g.getView(g10, null, null);
                List b10 = aVar.b();
                aa.k.e(b10, "mapFeature.points");
                r3.b a11 = a10.a();
                aa.k.e(a11, "mapItem.data");
                q0(b10, a11, view);
                if (g10 != this.f36806m) {
                    this.f36806m = g10;
                    i0();
                    aa.k.e(str, "key");
                    m0(str);
                }
                return true;
            }
            qVar = g0.f34465j;
            aa.x xVar2 = aa.x.f550a;
            format = String.format("MapItem %s index not found in adapter", Arrays.copyOf(new Object[]{str}, 1));
        }
        aa.k.e(format, "format(format, *args)");
        qVar.g(format);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(j jVar, Context context) {
        aa.k.f(jVar, "this$0");
        aa.k.f(context, "$context");
        i4.l g10 = g0.f34466k.g();
        if (g10 != null) {
            i4.f c10 = g10.c(jVar.R, jVar.getMapView(), jVar.f36794b);
            aa.k.d(c10, "null cannot be cast to non-null type com.genexus.android.core.controls.maps.common.IGeographiesManager<Marker of com.genexus.android.maps.GxMapViewBase.initializationRunnable$lambda-4$lambda-2, MarkerDragListener of com.genexus.android.maps.GxMapViewBase.initializationRunnable$lambda-4$lambda-2>");
            jVar.setGeographiesManager(c10);
            jVar.getGeographiesManager().p(jVar.V);
            Object obj = jVar.Q;
            if (obj != null) {
                jVar.getGeographiesManager().i(obj);
            }
            z5.e eVar = (z5.e) g10.d(jVar.getGeographiesManager());
            jVar.K = eVar;
            if (eVar != null) {
                eVar.a(jVar.U);
            }
            jVar.L = (u) g10.e(jVar.R, jVar.getMapView());
            jVar.N = (t) g10.a(jVar, (Activity) context);
            i4.x b10 = g10.b(jVar.f36794b);
            aa.k.d(b10, "null cannot be cast to non-null type com.genexus.android.core.controls.maps.common.MapUtilsBase<K of com.genexus.android.maps.GxMapViewBase.initializationRunnable$lambda-4$lambda-2, V of com.genexus.android.maps.GxMapViewBase.initializationRunnable$lambda-4$lambda-2>");
            jVar.O = b10;
        }
        jVar.X();
        jVar.F = true;
        d4.o oVar = jVar.f36803j;
        if (oVar != null) {
            jVar.c(oVar);
            jVar.f36803j = null;
        }
    }

    private final List W(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i4.m mVar = (i4.m) it.next();
            arrayList.add(new i4.d(mVar.b(), mVar.a()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0(i4.m mVar) {
        ArrayList arrayList = new ArrayList();
        String e10 = x3.c.e(mVar.b(), mVar.a());
        aa.k.e(e10, "buildGeopoint(location.l…tude, location.longitude)");
        arrayList.add(e10);
        j0("ControlValueChanged", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0(i4.m mVar) {
        ArrayList arrayList = new ArrayList();
        String e10 = x3.c.e(mVar.b(), mVar.a());
        aa.k.e(e10, "buildGeopoint(location.l…tude, location.longitude)");
        arrayList.add(e10);
        j0("ControlValueChanging", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0() {
        j0("SelectionChanged", o9.o.h());
    }

    private final void j0(String str, List list) {
        Object parent = getParent();
        aa.k.d(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        e3.a B = this.f36796c.B(view, str);
        if (B != null) {
            if ((!list.isEmpty()) || aa.k.a(str, "SelectionChanged")) {
                List R0 = B.R0();
                if (R0.size() != list.size()) {
                    throw new IllegalArgumentException((str + " requires " + R0.size() + " parameters.").toString());
                }
                Iterator it = list.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    this.f36796c.z(((e3.b) R0.get(i10)).c(), it.next());
                    i10++;
                }
                this.f36796c.y(view, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0(j4.b bVar) {
        ArrayList arrayList = new ArrayList();
        List list = bVar.f29528d;
        aa.k.e(list, "serverLayer.features");
        r3.f R = R(list);
        if (R != null) {
            arrayList.add(R);
        }
        j0("GeographiesLoaded", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(j4.a aVar) {
        ArrayList arrayList = new ArrayList();
        List b10 = aVar.b();
        aa.k.e(b10, "feature.points");
        String b11 = x3.c.b(W(b10), aVar.f29515a);
        aa.k.e(b11, "buildGeography(latLngToG…re.points), feature.type)");
        arrayList.add(b11);
        String str = aVar.f29516b;
        aa.k.e(str, "feature.id");
        arrayList.add(str);
        j0("GeographySaved", arrayList);
    }

    private final void m0(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        j0("GeographySelected", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        j0("MarkerDragStarted", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0(String str, i4.m mVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        String e10 = x3.c.e(mVar.b(), mVar.a());
        aa.k.e(e10, "buildGeopoint(location.l…tude, location.longitude)");
        arrayList.add(e10);
        j0("MarkerDragEnded", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(j jVar) {
        u uVar;
        aa.k.f(jVar, "this$0");
        jVar.f36801h.c();
        i4.u d10 = g0.f34466k.d(jVar.f36794b, jVar.f36800g.getData());
        aa.k.d(d10, "null cannot be cast to non-null type MapViewData of com.genexus.android.maps.GxMapViewBase.runnableUpdateFromData$lambda-6");
        jVar.P = d10;
        g0.f34465j.b("update from data");
        i4.g gVar = jVar.K;
        if (gVar != null) {
            gVar.b(jVar.P, jVar.f36815v);
        }
        if (jVar.B && (uVar = jVar.L) != null) {
            uVar.d(jVar.P, jVar.f36804k);
        }
        if (jVar.f36814u) {
            boolean z10 = jVar.f36808o == 0;
            t tVar = jVar.N;
            if (tVar != null) {
                i4.u uVar2 = jVar.P;
                aa.k.c(uVar2);
                tVar.e(uVar2, jVar.f36809p, jVar.f36810q, z10);
            }
        }
        jVar.A = true;
        Iterator it = jVar.f36802i.iterator();
        while (it.hasNext()) {
            j4.b bVar = (j4.b) it.next();
            aa.k.e(bVar, "layer");
            jVar.H(bVar);
        }
    }

    private final void q0(List list, r3.b bVar, View view) {
        u uVar;
        if (this.f36798e.Q1() != null && view != null) {
            view.setOnClickListener(new b(bVar, this.f36799f));
        }
        i4.m P = list.size() > 1 ? P(list) : (i4.m) list.get(0);
        aa.k.d(P, "null cannot be cast to non-null type K of com.genexus.android.maps.GxMapViewBase");
        u.c S = S(P);
        if (S == null || (uVar = this.L) == null) {
            return;
        }
        uVar.f(S.c(), 0, 500, new c(view));
    }

    private final void s0() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (this.f36811r) {
            arrayList.add(getMyLocationRunnable());
        }
        if (this.f36812s) {
            arrayList.add(this.T);
            arrayList2.add(this.T);
        } else {
            arrayList3.add(this.T);
        }
        arrayList2.add(new Runnable() { // from class: z5.g
            @Override // java.lang.Runnable
            public final void run() {
                j.t0(j.this);
            }
        });
        x3.t.b(arrayList3).run();
        if (this.I || !(!arrayList.isEmpty())) {
            x3.t.b(arrayList2).run();
            return;
        }
        Context context = getContext();
        aa.k.d(context, "null cannot be cast to non-null type android.app.Activity");
        new d0.b((Activity) context).o(g0.f34464i.m()).r(HttpStatusCodes.STATUS_CODE_OK).c().k(x3.t.b(arrayList)).h(x3.t.b(arrayList2)).d().l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(j jVar) {
        aa.k.f(jVar, "this$0");
        jVar.I = true;
    }

    @Override // i4.i
    public void D(int i10) {
        if (i10 >= 0) {
            this.f36801h.c();
            if (this.f36806m != -1) {
                this.f36806m = -1;
                i0();
            }
        }
    }

    @Override // i4.j
    public void H(j4.b bVar) {
        aa.k.f(bVar, "layer");
        if (!this.A) {
            this.f36802i.add(bVar);
            return;
        }
        for (j4.a aVar : bVar.f29528d) {
            i4.f geographiesManager = getGeographiesManager();
            String str = bVar.f29525a;
            boolean z10 = bVar.f29527c;
            aa.k.e(aVar, "feature");
            j4.a c10 = geographiesManager.c(str, z10, aVar, true, false);
            if (c10 != null) {
                aVar.f29519e = c10.f29519e;
            }
        }
    }

    @Override // i4.j
    public void I(j4.b bVar) {
        aa.k.f(bVar, "layer");
        ArrayList arrayList = new ArrayList();
        Iterator it = bVar.f29528d.iterator();
        while (it.hasNext()) {
            for (i4.m mVar : ((j4.a) it.next()).b()) {
                aa.k.d(mVar, "null cannot be cast to non-null type K of com.genexus.android.maps.GxMapViewBase");
                arrayList.add(mVar);
            }
        }
        if (arrayList.size() > 1) {
            i4.x xVar = this.O;
            if (xVar == null) {
                aa.k.s("mapUtils");
                xVar = null;
            }
            i4.n m10 = xVar.m(arrayList);
            u uVar = this.L;
            if (uVar != null) {
                aa.k.e(m10, "bounds");
                uVar.g(m10, g0.f34458c.f(40), 0);
            }
        }
    }

    public void X() {
        setSelectionLayer(this.f36816w);
    }

    public final void Y() {
        this.f36795b0.b();
    }

    public final void Z(i4.m mVar) {
        this.f36795b0.c(mVar);
    }

    @Override // i4.j
    public void a(String str, j4.a aVar) {
        aa.k.f(str, "layerId");
        if (aVar != null) {
            getGeographiesManager().a(str, aVar);
        }
    }

    public final void a0(i4.m mVar) {
        this.f36795b0.d(mVar);
    }

    @Override // i4.i
    public void b() {
        j4.a b10 = getGeographiesManager().b();
        if (b10 != null) {
            l0(b10);
        }
    }

    public final void b0(Object obj) {
        this.f36793a0.a(obj);
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(d4.o oVar) {
        aa.k.f(oVar, "data");
        if (!this.F) {
            this.f36803j = oVar;
            return;
        }
        if (!this.G) {
            this.G = true;
            onResume();
        }
        this.f36800g.t(oVar);
        if (this.C) {
            this.C = false;
        } else {
            this.B = oVar.g();
        }
        s0();
    }

    public final void c0(Object obj) {
        this.f36793a0.b(obj);
    }

    public final void d0(Object obj) {
        this.f36793a0.c(obj);
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        aa.k.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f36799f.V(aVar);
    }

    public final boolean e0(i4.m mVar) {
        return this.W.a(mVar);
    }

    public void f0(View view) {
        aa.k.f(view, "mapView");
    }

    @Override // i4.i
    public void g(i4.m mVar, int i10) {
        aa.k.f(mVar, FirebaseAnalytics.Param.LOCATION);
        this.f36804k = mVar;
        if (i10 > 0) {
            u uVar = this.L;
            if (uVar != null) {
                uVar.f(mVar, i10, 500, null);
                return;
            }
            return;
        }
        u uVar2 = this.L;
        if (uVar2 != null) {
            uVar2.e(mVar, 500);
        }
    }

    public final h4.b getDefinition() {
        return this.f36794b;
    }

    @Override // i4.i
    public String getEditableGeographies() {
        return this.f36805l.toString();
    }

    public final i4.f getGeographiesManager() {
        i4.f fVar = this.J;
        if (fVar != null) {
            return fVar;
        }
        aa.k.s("geographiesManager");
        return null;
    }

    public final Object getMap() {
        return this.R;
    }

    @Override // i4.h
    public i4.e getMapType() {
        return this.f36813t;
    }

    public final View getMapView() {
        return (View) this.f36797d.getValue();
    }

    public final boolean getMarkerClusteringEnabled() {
        return this.f36818y;
    }

    public final int getMyLocationImageResourceId() {
        return this.f36819z;
    }

    public abstract /* synthetic */ Runnable getMyLocationRunnable();

    @Override // i4.i
    public int getSelectedIndex() {
        return this.f36806m;
    }

    @Override // i4.i
    public boolean getSelectionLayer() {
        return this.f36816w;
    }

    public final boolean getShowAnimationLayer() {
        return this.f36815v;
    }

    public final boolean getShowSelectionLayer() {
        return this.f36816w;
    }

    public final boolean getShowTrafficLayer() {
        return this.f36817x;
    }

    @Override // i4.i
    public r3.b getVisibleRegion() {
        r3.b j10 = r3.d.j("GeneXus.SD.MapRegion");
        aa.k.e(j10, "newSdt(\"GeneXus.SD.MapRegion\")");
        u.c S = S(null);
        if (S != null) {
            i4.m a10 = S.b().a();
            i4.m b10 = S.b().b();
            int d10 = S.d();
            j10.b("NorthEast", x3.c.e(a10.b(), a10.a()));
            j10.b("SouthWest", x3.c.e(b10.b(), b10.a()));
            j10.b("MinZoom", Integer.valueOf(d10));
            j10.b("MaxZoom", Integer.valueOf(d10));
        }
        return j10;
    }

    @Override // i4.j
    public void i(j4.b bVar, boolean z10) {
        aa.k.f(bVar, "layer");
        getGeographiesManager().n(bVar, z10);
    }

    @Override // i4.j
    public void l(j4.b bVar) {
        if (bVar != null) {
            for (j4.a aVar : bVar.f29528d) {
                i4.f geographiesManager = getGeographiesManager();
                String str = bVar.f29525a;
                aa.k.e(aVar, "feature");
                geographiesManager.e(str, aVar, true);
            }
        }
    }

    @Override // i4.i
    public void p(int i10) {
        if (i10 >= 0) {
            if (i10 >= this.f36800g.getCount()) {
                g0.f34465j.b("Index of map point not found " + i10 + " Total " + this.f36800g.getCount());
                return;
            }
            r3.b a10 = this.f36800g.a(i10);
            if (a10 == null || this.f36800g.l(a10)) {
                return;
            }
            i4.u uVar = this.P;
            i4.v q10 = uVar != null ? uVar.q(a10) : null;
            if (q10 == null) {
                g0.f34465j.b("Marker not found. " + a10);
                return;
            }
            View view = this.f36800g.getView(i10, null, null);
            List d10 = q10.d();
            aa.k.e(d10, "gxMapViewItem.locationList");
            q0(d10, a10, view);
            if (i10 != this.f36806m) {
                this.f36806m = i10;
                i0();
            }
        }
    }

    public final void r0(Object obj, Object obj2) {
        this.R = obj;
        this.Q = obj2;
        g0.f34458c.m(this.S);
    }

    @Override // d3.a
    public void s(a.EnumC0187a enumC0187a) {
        aa.k.f(enumC0187a, "type");
        if (this.H) {
            return;
        }
        int i10 = f.f36826a[enumC0187a.ordinal()];
        if (i10 == 1) {
            onStart();
            return;
        }
        if (i10 == 2) {
            onPause();
            return;
        }
        if (i10 == 3) {
            onStop();
            return;
        }
        if (i10 == 4) {
            onResume();
            this.G = true;
        } else {
            if (i10 != 5) {
                return;
            }
            onDestroy();
            this.H = true;
        }
    }

    @Override // i4.i
    public void setAnimationLayer(boolean z10) {
        this.f36815v = z10;
    }

    @Override // i4.i
    public void setDirectionsLayer(boolean z10) {
        this.f36814u = z10;
        if (!z10) {
            t tVar = this.N;
            if (tVar != null) {
                tVar.j();
                return;
            }
            return;
        }
        if (this.A) {
            i4.u d10 = g0.f34466k.d(this.f36794b, this.f36800g.getData());
            aa.k.d(d10, "null cannot be cast to non-null type MapViewData of com.genexus.android.maps.GxMapViewBase");
            boolean z11 = this.f36808o == 0;
            t tVar2 = this.N;
            if (tVar2 != null) {
                tVar2.j();
            }
            t tVar3 = this.N;
            if (tVar3 != null) {
                tVar3.e(d10, this.f36809p, this.f36810q, z11);
            }
        }
    }

    @Override // i4.i
    public void setEditableGeographies(String str) {
        z5.b valueOf;
        if (str == null || this.f36805l == (valueOf = z5.b.valueOf(str))) {
            return;
        }
        Q(valueOf);
        this.f36805l = valueOf;
    }

    public final void setGeographiesManager(i4.f fVar) {
        aa.k.f(fVar, "<set-?>");
        this.J = fVar;
    }

    @Override // i4.j
    public void setGeographiesManagerCreatedCallback(i4.z zVar) {
        this.M = zVar;
    }

    public final void setMap(Object obj) {
        this.R = obj;
    }

    public void setMapType(i4.e eVar) {
        aa.k.f(eVar, "type");
        this.f36813t = eVar;
    }

    @Override // i4.i
    public void setSelectionLayer(boolean z10) {
        this.f36816w = z10;
        if (z10) {
            String G = this.f36794b.G();
            aa.k.e(G, "definition.selectionPinImageName");
            n5.p.f(new e(this, G));
        } else {
            GxImageViewStatic gxImageViewStatic = this.f36807n;
            if (gxImageViewStatic != null) {
                ViewParent parent = getParent();
                aa.k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeView(gxImageViewStatic);
            }
        }
    }

    public final void setShowAnimationLayer(boolean z10) {
        this.f36815v = z10;
    }

    public final void setShowSelectionLayer(boolean z10) {
        this.f36816w = z10;
    }

    public final void setShowTrafficLayer(boolean z10) {
        this.f36817x = z10;
    }

    @Override // i4.i
    public void setZoomLevel(int i10) {
        u uVar;
        u.c S = S(null);
        if (S == null || (uVar = this.L) == null) {
            return;
        }
        uVar.f(S.a(), i10, 500, null);
    }

    @Override // i4.j
    public void x() {
        getGeographiesManager().q(true);
        this.f36800g.t(d4.o.c(false));
        this.f36801h.c();
    }
}
