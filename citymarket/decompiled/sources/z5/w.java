package z5;

import android.app.Activity;
import android.content.Context;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.genexus.android.core.controls.o0;
import com.genexus.android.core.controls.y0;
import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import g3.q;
import j4.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import u3.g0;
import x2.v0;

/* loaded from: classes.dex */
public class w extends RelativeLayout implements y0, v0, d3.d, d3.b, i4.z {

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f36890a;

    /* renamed from: b, reason: collision with root package name */
    private final i4.r f36891b;

    /* renamed from: c, reason: collision with root package name */
    private final h4.b f36892c;

    /* renamed from: d, reason: collision with root package name */
    private y0 f36893d;

    /* renamed from: e, reason: collision with root package name */
    private i4.f f36894e;

    /* renamed from: f, reason: collision with root package name */
    private String f36895f;

    class a extends a6.a {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f36896e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ i4.j f36897f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z10, String str2, String str3, i4.j jVar) {
            super(str, z10, str2);
            this.f36896e = str3;
            this.f36897f = jVar;
        }

        @Override // n5.p.a
        public void i() {
            w.this.f36895f = this.f36896e;
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(j4.b bVar) {
            if (bVar != null) {
                w.this.f36895f = null;
                this.f36897f.H(bVar);
            }
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f36899a;

        static {
            int[] iArr = new int[a.EnumC0238a.values().length];
            f36899a = iArr;
            try {
                iArr[a.EnumC0238a.Point.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36899a[a.EnumC0238a.Polyline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36899a[a.EnumC0238a.Polygon.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public w(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        y0 y0Var;
        i4.r c10 = g0.f34466k.c();
        this.f36891b = c10;
        this.f36890a = cVar;
        k3.n nVar = (k3.n) wVar;
        h4.b bVar = new h4.b(context, nVar);
        this.f36892c = bVar;
        this.f36894e = null;
        this.f36895f = null;
        if (c10 != null) {
            this.f36893d = c10.b((Activity) getContext(), cVar, bVar);
        }
        if (this.f36893d == null) {
            this.f36893d = new o0(context, cVar, nVar);
        }
        View view = (View) this.f36893d;
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        addView(view, new RelativeLayout.LayoutParams(-1, -1));
        if (c10 == null || (y0Var = this.f36893d) == null || !(y0Var instanceof i4.h)) {
            return;
        }
        c10.a((i4.h) y0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean A(String str) {
        j4.b bVar;
        if (str.trim().isEmpty() || (bVar = (j4.b) getMapLayers().get(str)) == null) {
            return true;
        }
        return bVar.f29526b;
    }

    private i4.m E(String str) {
        i4.d w10 = x3.c.w(str);
        if (w10 != null) {
            return g0.f34466k.f(w10.b(), w10.a());
        }
        return null;
    }

    private List G(String str) {
        ArrayList arrayList = new ArrayList();
        List<i4.d> arrayList2 = new ArrayList();
        if (str.startsWith("LINESTRING")) {
            arrayList2 = x3.c.u(str);
        } else if (str.startsWith("POLYGON")) {
            arrayList2 = x3.c.t(str);
        }
        if (arrayList2 != null) {
            for (i4.d dVar : arrayList2) {
                arrayList.add(g0.f34466k.f(dVar.b(), dVar.a()));
            }
        }
        return arrayList;
    }

    private void J(String str) {
        this.f36894e.f(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private q.b K(String str, List list) {
        i4.j jVar = (i4.j) n5.d.a(i4.j.class, this.f36893d);
        p3.j jVar2 = null;
        if (jVar == null) {
            return null;
        }
        if (("LoadKML".equalsIgnoreCase(str) || "LoadKMLLayer".equalsIgnoreCase(str) || "LoadKMLLayerFile".equalsIgnoreCase(str)) && list.size() == 3) {
            return q.b.E(u(jVar, ((q.b) list.get(0)).l(), ((q.b) list.get(1)).l(), ((q.b) list.get(2)).b().booleanValue(), "LoadKMLLayerFile".equalsIgnoreCase(str)));
        }
        if ("GetLayerVisible".equalsIgnoreCase(str) && list.size() == 1) {
            return q.b.t(A(((q.b) list.get(0)).l()));
        }
        if ("SetLayerVisible".equalsIgnoreCase(str) && list.size() == 2) {
            String l10 = ((q.b) list.get(0)).l();
            if (l10.trim().isEmpty()) {
                return null;
            }
            boolean booleanValue = ((q.b) list.get(1)).b().booleanValue();
            j4.b bVar = (j4.b) getMapLayers().get(l10);
            if (bVar != null) {
                jVar.i(bVar, booleanValue);
            }
        } else {
            if ("GetLayers".equalsIgnoreCase(str) && list.size() == 0) {
                r3.l lVar = new r3.l(q.a.STRING);
                Iterator it = getMapLayers().entrySet().iterator();
                while (it.hasNext()) {
                    lVar.add((String) ((Map.Entry) it.next()).getKey());
                }
                return q.b.u(lVar);
            }
            if ("AdjustVisibleAreaToLayer".equalsIgnoreCase(str) && list.size() == 1) {
                j4.b bVar2 = (j4.b) getMapLayers().get(((q.b) list.get(0)).l());
                if (bVar2 != null) {
                    jVar.I(bVar2);
                }
            } else {
                if (("DrawGeography".equalsIgnoreCase(str) || "DrawGeoLine".equalsIgnoreCase(str)) && list.size() > 0) {
                    String l11 = ((q.b) list.get(0)).l();
                    if (list.size() >= 2) {
                        String l12 = ((q.b) list.get(1)).l();
                        if (x3.v.d(l12)) {
                            jVar2 = g0.f34475t.i(l12);
                        }
                    }
                    if (jVar2 == null) {
                        jVar2 = w(l11);
                    }
                    return q.b.G(t(l11, list.size() == 3 ? ((q.b) list.get(2)).l() : "", jVar2, jVar));
                }
                if (PropertiesTypeAPI.METHOD_CLEAR.equalsIgnoreCase(str) && list.size() == 1) {
                    J(((q.b) list.get(0)).l());
                } else if (PropertiesTypeAPI.METHOD_CLEAR.equalsIgnoreCase(str) && list.size() == 0) {
                    jVar.x();
                }
            }
        }
        return null;
    }

    private q.b L(String str, List list) {
        i4.i iVar = (i4.i) n5.d.a(i4.i.class, this.f36893d);
        if (iVar == null) {
            return null;
        }
        if ("SetMapCenter".equalsIgnoreCase(str) && (list.size() == 1 || list.size() == 2)) {
            String l10 = ((q.b) list.get(0)).l();
            int h10 = list.size() == 2 ? ((q.b) list.get(1)).h() : 0;
            i4.d w10 = x3.c.w(l10);
            if (w10 == null) {
                w10 = x3.c.v(l10);
            }
            if (w10 != null) {
                iVar.g(g0.f34466k.f(w10.b(), w10.a()), h10);
            }
        } else if ("SetZoomLevel".equalsIgnoreCase(str) && list.size() == 1) {
            iVar.setZoomLevel(((q.b) list.get(0)).h());
        } else if ("Select".equalsIgnoreCase(str) && list.size() == 1) {
            iVar.p(((q.b) list.get(0)).h() - 1);
        } else if ("Deselect".equalsIgnoreCase(str) && list.size() == 1) {
            iVar.D(((q.b) list.get(0)).h() - 1);
        } else if ("SaveEdition".equalsIgnoreCase(str) && list.size() == 0) {
            iVar.b();
        } else if ("GetVisibleRegion".equalsIgnoreCase(str) && list.size() == 0) {
            return q.b.F(iVar.getVisibleRegion());
        }
        return null;
    }

    private x3.l getMapLayers() {
        i4.f fVar = this.f36894e;
        if (fVar != null) {
            return fVar.k();
        }
        g0.f34465j.d("Geographies manager is not set in MapViewWrapper, returning empty layers collection");
        return new x3.l();
    }

    private j4.c n(String str) {
        j4.c cVar = new j4.c();
        cVar.e(E(str));
        return cVar;
    }

    private j4.d q(String str, p3.j jVar) {
        j4.d dVar = new j4.d();
        dVar.d(G(str));
        n5.t.h(dVar, jVar);
        return dVar;
    }

    private j4.e s(String str, p3.j jVar) {
        j4.e eVar = new j4.e();
        eVar.d(G(str));
        n5.t.h(eVar, jVar);
        return eVar;
    }

    private String t(String str, String str2, p3.j jVar, i4.j jVar2) {
        a.EnumC0238a r10 = x3.c.r(str);
        if (r10 == null) {
            return "";
        }
        int i10 = b.f36899a[r10.ordinal()];
        j4.a q10 = i10 != 1 ? i10 != 2 ? i10 != 3 ? null : q(str, jVar) : s(str, jVar) : n(str);
        if (q10 == null) {
            return "";
        }
        jVar2.a(str2, q10);
        return q10.f29516b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int u(i4.j jVar, String str, String str2, boolean z10, boolean z11) {
        if (((j4.b) getMapLayers().get(str)) != null || str.equals(this.f36895f)) {
            return -1;
        }
        n5.p.f(new a(str2, z11, str, str, jVar));
        return 0;
    }

    private p3.j w(String str) {
        h4.b bVar;
        a.EnumC0238a enumC0238a;
        if (str.startsWith("POINT")) {
            bVar = this.f36892c;
            enumC0238a = a.EnumC0238a.Point;
        } else if (str.startsWith("LINESTRING")) {
            bVar = this.f36892c;
            enumC0238a = a.EnumC0238a.Polyline;
        } else {
            if (!str.startsWith("POLYGON")) {
                return null;
            }
            bVar = this.f36892c;
            enumC0238a = a.EnumC0238a.Polygon;
        }
        return bVar.r(enumC0238a);
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        u3.q qVar;
        StringBuilder sb2;
        String str2;
        i4.i iVar = (i4.i) n5.d.a(i4.i.class, this.f36893d);
        if (iVar == null) {
            qVar = g0.f34465j;
            sb2 = new StringBuilder();
            str2 = "Map control Unsupported runtime properties. set property: ";
        } else {
            if ("DirectionsLayer".equalsIgnoreCase(str)) {
                iVar.setDirectionsLayer(bVar.b().booleanValue());
                return;
            }
            if ("AnimationLayer".equalsIgnoreCase(str)) {
                iVar.setAnimationLayer(bVar.b().booleanValue());
                return;
            }
            if ("EditableGeographies".equalsIgnoreCase(str)) {
                iVar.setEditableGeographies(bVar.l());
                return;
            }
            if ("SelectionLayer".equalsIgnoreCase(str)) {
                iVar.setSelectionLayer(bVar.b().booleanValue());
                return;
            } else if ("MapType".equalsIgnoreCase(str)) {
                iVar.setMapType(i4.e.f29257c.a(bVar.h()));
                return;
            } else {
                qVar = g0.f34465j;
                sb2 = new StringBuilder();
                str2 = "Unsupported set map property: ";
            }
        }
        sb2.append(str2);
        sb2.append(str);
        qVar.d(sb2.toString());
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(d4.o oVar) {
        i4.j jVar = (i4.j) n5.d.a(i4.j.class, this.f36893d);
        if (jVar != null) {
            jVar.setGeographiesManagerCreatedCallback(this);
        }
        this.f36893d.c(oVar);
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
        this.f36893d.e(aVar);
    }

    @Override // i4.z
    public void f(i4.f fVar) {
        this.f36894e = fVar;
    }

    @Override // d3.b
    public String getControlId() {
        return this.f36892c.e().getName();
    }

    public String getControlName() {
        return this.f36892c.e().getName();
    }

    @Override // x2.v0
    public void j(Menu menu) {
        if ((this.f36893d instanceof i4.h) && this.f36892c.m()) {
            v.a((i4.h) this.f36893d, menu);
        }
    }

    @Override // d3.b
    public void k(Map map) {
        Integer num;
        if (!(this.f36893d instanceof i4.h) || (num = (Integer) map.get("MapType")) == null) {
            return;
        }
        ((i4.h) this.f36893d).setMapType(i4.e.f29257c.a(num.intValue()));
    }

    @Override // d3.b
    public void m(Map map) {
        y0 y0Var = this.f36893d;
        if (y0Var instanceof i4.h) {
            map.put("MapType", Integer.valueOf(((i4.h) y0Var).getMapType().b()));
        }
    }

    @Override // d3.d
    public q.b r(String str) {
        i4.i iVar = (i4.i) n5.d.a(i4.i.class, this.f36893d);
        if (iVar == null) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "SelectedIndex":
                return q.b.E(iVar.getSelectedIndex() + 1);
            case "MapType":
                return q.b.E(iVar.getMapType().b());
            case "EditableGeographies":
                return q.b.G(iVar.getEditableGeographies());
            case "SelectionLayer":
                return q.b.t(iVar.getSelectionLayer());
            default:
                g0.f34465j.d("Unsupported get map property: " + str);
                return null;
        }
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        q.b K = K(str, list);
        return K == null ? L(str, list) : K;
    }
}
