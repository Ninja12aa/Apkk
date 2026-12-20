package h4;

import android.content.Context;
import e3.h;
import i2.w;
import j4.a;
import k3.m;
import k3.n;
import l3.i;
import p3.j;
import u3.c0;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class b extends com.genexus.android.core.controls.grids.a {
    private String A;
    private int B;
    private String C;
    private String D;
    private boolean E;
    private String F;
    private String G;
    private C0222b H;

    /* renamed from: d, reason: collision with root package name */
    private String f28641d;

    /* renamed from: e, reason: collision with root package name */
    private String f28642e;

    /* renamed from: f, reason: collision with root package name */
    private String f28643f;

    /* renamed from: g, reason: collision with root package name */
    private String f28644g;

    /* renamed from: h, reason: collision with root package name */
    private String f28645h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f28646i;

    /* renamed from: j, reason: collision with root package name */
    private String f28647j;

    /* renamed from: k, reason: collision with root package name */
    private String f28648k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f28649l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f28650m;

    /* renamed from: n, reason: collision with root package name */
    private int f28651n;

    /* renamed from: o, reason: collision with root package name */
    private String f28652o;

    /* renamed from: p, reason: collision with root package name */
    private int f28653p;

    /* renamed from: q, reason: collision with root package name */
    private String f28654q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f28655r;

    /* renamed from: s, reason: collision with root package name */
    private String f28656s;

    /* renamed from: t, reason: collision with root package name */
    private String f28657t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f28658u;

    /* renamed from: v, reason: collision with root package name */
    private String f28659v;

    /* renamed from: w, reason: collision with root package name */
    private String f28660w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f28661x;

    /* renamed from: y, reason: collision with root package name */
    private String f28662y;

    /* renamed from: z, reason: collision with root package name */
    private int f28663z;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28664a;

        static {
            int[] iArr = new int[a.EnumC0238a.values().length];
            f28664a = iArr;
            try {
                iArr[a.EnumC0238a.Point.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28664a[a.EnumC0238a.Polyline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28664a[a.EnumC0238a.Polygon.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: h4.b$b, reason: collision with other inner class name */
    public static class C0222b {

        /* renamed from: a, reason: collision with root package name */
        public f3.f f28665a = f3.f.FIT;

        /* renamed from: b, reason: collision with root package name */
        public int f28666b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f28667c = 0;
    }

    public b(Context context, n nVar) {
        super(context, nVar);
    }

    private String O(n nVar, m mVar) {
        String k10 = mVar.k("@SDMapsLocationAtt");
        return g0.f34473r.i(k10) ? a(k10, mVar.k("@SDMapsLocationField")) : o(nVar);
    }

    private String P(n nVar, m mVar) {
        String k10 = mVar.k("@SDMapsGeoLayerIdAtt");
        return g0.f34473r.i(k10) ? a(k10, mVar.k("@SDMapsGeoLayerIdField")) : "";
    }

    public static String l() {
        return g0.f34473r.q(w.f29201u0);
    }

    private String o(n nVar) {
        for (h hVar : nVar.O1()) {
            if (hVar.Q0() != null && hVar.Q0().c().equalsIgnoreCase("GeneXus.Geolocation")) {
                return hVar.getName();
            }
        }
        return null;
    }

    public C0222b A() {
        if (this.H == null) {
            C0222b c0222b = new C0222b();
            j y10 = y();
            if (y10 != null) {
                c0222b.f28666b = g0.f34458c.f(g0.f34473r.t(y10.k("PinWidth"), 0));
                c0222b.f28667c = g0.f34458c.f(g0.f34473r.t(y10.k("PinHeight"), 0));
                c0222b.f28665a = f3.f.b(y10.k("PinScaleType"));
            }
            this.H = c0222b;
        }
        return this.H;
    }

    public int B() {
        if (v.d(this.f28644g)) {
            return g0.f34471p.f(this.f28644g, "drawable");
        }
        return 0;
    }

    public j C() {
        c0 c0Var;
        String str;
        if (v.d(this.F)) {
            c0Var = g0.f34475t;
            str = this.F;
        } else {
            c0Var = g0.f34475t;
            str = "MapPolygon";
        }
        return c0Var.i(str);
    }

    public j D() {
        c0 c0Var;
        String str;
        if (v.d(this.f28660w)) {
            c0Var = g0.f34475t;
            str = this.f28660w;
        } else {
            c0Var = g0.f34475t;
            str = "MapRoute";
        }
        return c0Var.i(str);
    }

    public String E() {
        return this.f28659v;
    }

    public j F() {
        return g0.f34475t.i(this.f28657t);
    }

    public String G() {
        return this.f28656s;
    }

    public boolean H() {
        return this.f28661x;
    }

    public boolean I() {
        return this.f28658u;
    }

    public boolean J() {
        return this.f28646i;
    }

    public boolean K() {
        return this.f28655r;
    }

    public boolean L() {
        return this.f28650m;
    }

    public String M() {
        return this.f28654q;
    }

    public boolean N() {
        return t() == 1 || u() == 1;
    }

    @Override // com.genexus.android.core.controls.grids.a
    protected void f(n nVar, m mVar) {
        this.f28641d = O(nVar, mVar);
        this.f28642e = P(nVar, mVar);
        this.f28643f = d("@SDMapsPinImageAtt", "@SDMapsPinImageField");
        this.f28648k = mVar.k("@SDMapsMapType");
        this.f28649l = mVar.R("@SDMapsCanChooseType");
        this.f28644g = i.g(mVar.k("@SDMapsPinImage"));
        this.f28645h = mVar.k("@SDMapsPinImageClass");
        this.f28646i = mVar.R("@SDMapsShowMyLocation");
        this.f28647j = i.g(mVar.k("@SDMapsPinImageMyLocation"));
        this.F = mVar.k("@SDMapsPolygonClass");
        this.f28651n = g0.f34473r.v(mVar.k("@SDMapsCenter"), 0, "Default", "MyLocation", "Custom");
        this.f28652o = d("@SDMapsCenterAtt", "@SDMapsCenterField");
        this.f28653p = g0.f34473r.v(mVar.k("@SDMapsInitialZoomBehavior"), 0, "ShowAll", "NearestPoint", "Radius");
        this.f28654q = d("@SDMapsZoomRadiusAtt", "@SDMapsZoomRadiusField");
        this.f28650m = mVar.R("@SDMapsShowTraffic");
        this.f28655r = mVar.R("@SDMapsSelectionLayer");
        this.f28656s = i.g(mVar.k("@SDMapsSelectionTargetImage"));
        this.f28657t = mVar.k("@SDMapsSelectionTargetImageClass");
        this.f28658u = mVar.R("@SDMapsDirectionsLayer");
        this.f28659v = mVar.k("@SDMapsTransportType");
        this.f28660w = mVar.k("@SDMapsDefaultRouteClass");
        this.f28661x = mVar.R("@SDMapsAnimationsLayer");
        this.f28662y = d("@SDMapsAnimationKeyAtt", "@SDMapsAnimationKeyField");
        this.f28663z = mVar.H0("@SDMapsAnimationDuration", 0);
        this.A = d("@SDMapsAnimationDurationAtt", "@SDMapsAnimationDurationField");
        this.B = g0.f34473r.v(mVar.k("@SDMapsAnimationEndBehavior"), 0, "Repeat", "DoNotRepeat", "Disappear");
        this.C = d("@SDMapsAnimationEndBehaviorAtt", "@SDMapsAnimationEndBehaviorField");
        this.D = mVar.k("@SDMapsEditableGeographies");
        this.E = mVar.y0("@SDMapsMarkerClustering", false);
        this.G = d("@SDMapsLocationLabelAtt", "@SDMapsLocationLabelField");
    }

    public int g() {
        return this.f28663z;
    }

    public String h() {
        return this.A;
    }

    public int i() {
        return this.B;
    }

    public String j() {
        return this.C;
    }

    public String k() {
        return this.f28662y;
    }

    public boolean m() {
        return this.f28649l;
    }

    public String n() {
        return this.f28652o;
    }

    public String p() {
        return this.D;
    }

    public String q() {
        return this.f28641d;
    }

    public j r(a.EnumC0238a enumC0238a) {
        int i10 = a.f28664a[enumC0238a.ordinal()];
        if (i10 == 1) {
            return y();
        }
        if (i10 == 2) {
            return D();
        }
        if (i10 != 3) {
            return null;
        }
        return C();
    }

    public String s() {
        return this.f28642e;
    }

    public int t() {
        return this.f28651n;
    }

    public int u() {
        return this.f28653p;
    }

    public String v() {
        return this.f28648k;
    }

    public boolean w() {
        return this.E;
    }

    public int x() {
        return g0.f34471p.f(this.f28647j, "drawable");
    }

    public j y() {
        c0 c0Var;
        String str;
        if (v.d(this.f28645h)) {
            c0Var = g0.f34475t;
            str = this.f28645h;
        } else {
            c0Var = g0.f34475t;
            str = "MapPingImage";
        }
        return c0Var.i(str);
    }

    public String z() {
        return this.f28643f;
    }
}
