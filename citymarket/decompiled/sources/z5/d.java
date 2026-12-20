package z5;

import android.location.Location;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.google.firebase.analytics.FirebaseAnalytics;
import i4.a0;
import i4.w;
import j4.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import u3.g0;

/* loaded from: classes.dex */
public abstract class d implements i4.f {

    /* renamed from: m, reason: collision with root package name */
    public static final a f36752m = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final h4.b f36753a;

    /* renamed from: b, reason: collision with root package name */
    private final i4.w f36754b;

    /* renamed from: c, reason: collision with root package name */
    private final w.a f36755c;

    /* renamed from: d, reason: collision with root package name */
    private final p3.j f36756d;

    /* renamed from: e, reason: collision with root package name */
    private final p3.j f36757e;

    /* renamed from: f, reason: collision with root package name */
    private final n9.h f36758f;

    /* renamed from: g, reason: collision with root package name */
    private final HashMap f36759g;

    /* renamed from: h, reason: collision with root package name */
    private final x3.l f36760h;

    /* renamed from: i, reason: collision with root package name */
    private final List f36761i;

    /* renamed from: j, reason: collision with root package name */
    private Object f36762j;

    /* renamed from: k, reason: collision with root package name */
    private final List f36763k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f36764l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    protected static final class b extends IllegalArgumentException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public b(String str) {
            super(r4);
            aa.x xVar = aa.x.f550a;
            String format = String.format("FeatureType '%s' not recognized", Arrays.copyOf(new Object[]{str}, 1));
            aa.k.e(format, "format(format, *args)");
        }
    }

    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36765a;

        static {
            int[] iArr = new int[a.EnumC0238a.values().length];
            iArr[a.EnumC0238a.Point.ordinal()] = 1;
            iArr[a.EnumC0238a.Polyline.ordinal()] = 2;
            iArr[a.EnumC0238a.Polygon.ordinal()] = 3;
            f36765a = iArr;
        }
    }

    /* renamed from: z5.d$d, reason: collision with other inner class name */
    public static final class RunnableC0331d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f36766a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Interpolator f36767b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f36768c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Location f36769d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ double f36770e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ d f36771f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Object f36772g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Handler f36773h;

        RunnableC0331d(long j10, Interpolator interpolator, long j11, Location location, double d10, d dVar, Object obj, Handler handler) {
            this.f36766a = j10;
            this.f36767b = interpolator;
            this.f36768c = j11;
            this.f36769d = location;
            this.f36770e = d10;
            this.f36771f = dVar;
            this.f36772g = obj;
            this.f36773h = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            float interpolation = this.f36767b.getInterpolation((SystemClock.uptimeMillis() - this.f36766a) / this.f36768c);
            double d10 = interpolation;
            double d11 = 1 - interpolation;
            this.f36771f.b0(this.f36772g, (this.f36769d.getLatitude() * d10) + (this.f36769d.getLatitude() * d11), (this.f36769d.getLongitude() * d10) + (this.f36769d.getLongitude() * d11), Float.valueOf((float) ((interpolation * this.f36769d.getBearing()) + (d11 * this.f36770e))), null, null, null);
            if (d10 < 1.0d) {
                this.f36773h.postDelayed(this, 16L);
            }
        }
    }

    static final class e extends aa.l implements z9.a {
        e() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k b() {
            return d.this.D();
        }
    }

    public d(View view, h4.b bVar) {
        n9.h a10;
        List j10;
        aa.k.f(view, "mapView");
        aa.k.f(bVar, "definition");
        this.f36753a = bVar;
        this.f36754b = new i4.w(view.getContext(), bVar);
        this.f36755c = bVar.B() == 0 ? null : new w.a(bVar.B());
        this.f36756d = bVar.r(a.EnumC0238a.Polygon);
        this.f36757e = bVar.r(a.EnumC0238a.Polyline);
        a10 = n9.j.a(new e());
        this.f36758f = a10;
        this.f36759g = new HashMap();
        this.f36760h = new x3.l();
        this.f36761i = new ArrayList();
        j10 = o9.o.j("LAYER_EMPTY", "LAYER_DIRECTIONS", "LAYER_SERVER", "LAYER_ANIMATION");
        this.f36763k = j10;
        this.f36764l = K() && bVar.w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object A(String str, String str2, i4.m mVar, boolean z10, w.a aVar) {
        boolean a10 = aa.k.a(str2, "LAYER_SERVER");
        if (!(this instanceof o) || !this.f36764l || !a10) {
            return z(str, mVar, z10, aVar);
        }
        ((o) this).m(str, mVar, z10, aVar);
        return null;
    }

    private final void C(Object obj, Location location) {
        Handler handler = new Handler();
        handler.post(new RunnableC0331d(SystemClock.uptimeMillis(), new LinearInterpolator(), 500L, location, d(obj), this, obj, handler));
    }

    private final k E() {
        return (k) this.f36758f.getValue();
    }

    private final n9.m J(String str) {
        Iterator it = this.f36760h.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            aa.k.e(entry, "mapLayers.entries");
            j4.b bVar = (j4.b) entry.getValue();
            for (j4.a aVar : bVar.f29528d) {
                if (ha.q.n(aVar.f29516b, str, true)) {
                    return new n9.m(bVar, aVar);
                }
            }
        }
        return null;
    }

    private final void L(i4.m mVar) {
        for (Map.Entry entry : this.f36759g.entrySet()) {
            j4.a aVar = (j4.a) entry.getKey();
            List list = (List) entry.getValue();
            if (aVar.f29515a == a.EnumC0238a.Polyline && !aVar.f29518d) {
                list.add(z("", mVar, true, this.f36755c));
                aVar.b().add(mVar);
                Object obj = aVar.f29519e;
                if (obj != null) {
                    S(obj);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(l(it.next()));
                }
                aVar.f29519e = x("", arrayList, null, null, null, false);
                return;
            }
        }
        j4.e eVar = new j4.e();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(z("", mVar, true, this.f36755c));
        eVar.b().add(mVar);
        this.f36759g.put(eVar, arrayList2);
    }

    private final j4.a M(i4.m mVar, String str) {
        j4.c cVar = new j4.c();
        cVar.e(mVar);
        cVar.f29518d = true;
        Object z10 = z(str, mVar, true, this.f36755c);
        cVar.f29519e = z10;
        ArrayList arrayList = new ArrayList();
        arrayList.add(z10);
        this.f36759g.put(cVar, arrayList);
        return cVar;
    }

    private final void N(i4.m mVar) {
        for (Map.Entry entry : this.f36759g.entrySet()) {
            j4.a aVar = (j4.a) entry.getKey();
            List list = (List) entry.getValue();
            if (aVar.f29515a == a.EnumC0238a.Polygon && !aVar.f29518d) {
                list.add(z("", mVar, true, this.f36755c));
                aVar.b().add(mVar);
                Object obj = aVar.f29519e;
                if (obj != null) {
                    U(obj);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(l(it.next()));
                }
                aVar.f29519e = B("", arrayList, null, null, null, null, null, false);
                return;
            }
        }
        j4.d dVar = new j4.d();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(z("", mVar, true, this.f36755c));
        dVar.b().add(mVar);
        this.f36759g.put(dVar, arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean P(String str, j4.a aVar) {
        j4.b bVar;
        r3.b a10;
        r3.b a11;
        if (str == null || str.length() == 0 || (bVar = (j4.b) this.f36760h.get(str)) == null) {
            return false;
        }
        i4.v a12 = aVar.a();
        String obj = (a12 == null || (a11 = a12.a()) == null) ? null : a11.toString();
        Iterator it = bVar.f29528d.iterator();
        while (it.hasNext()) {
            i4.v a13 = ((j4.a) it.next()).a();
            String obj2 = (a13 == null || (a10 = a13.a()) == null) ? null : a10.toString();
            if (obj2 != null && aa.k.a(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R(String str, boolean z10, boolean z11, j4.a aVar) {
        String str2 = (str == null || str.length() == 0) ? "LAYER_EMPTY" : str;
        if (z11 && str != null && str.length() != 0 && !this.f36761i.contains(str)) {
            this.f36761i.add(str);
        }
        j4.b bVar = (j4.b) this.f36760h.get(str2);
        if (bVar != null) {
            bVar.f29528d.add(aVar);
            return;
        }
        j4.b bVar2 = new j4.b(str2);
        bVar2.f29527c = z10;
        bVar2.f29528d.add(aVar);
        this.f36760h.put(str2, bVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(d dVar, a0 a0Var) {
        aa.k.f(dVar, "this$0");
        aa.k.f(a0Var, "$clickListener");
        dVar.Q(a0Var);
    }

    private final void Z(j4.a aVar, boolean z10) {
        if (aVar.f29519e == null) {
            g0.f34465j.d("MapFeature object is null");
            return;
        }
        a.EnumC0238a enumC0238a = aVar.f29515a;
        int i10 = enumC0238a == null ? -1 : c.f36765a[enumC0238a.ordinal()];
        if (i10 == 1) {
            aa.k.d(aVar, "null cannot be cast to non-null type com.genexus.android.core.controls.maps.common.model.Point");
            X((j4.c) aVar, z10);
        } else if (i10 == 2) {
            aa.k.d(aVar, "null cannot be cast to non-null type com.genexus.android.core.controls.maps.common.model.Polyline");
            W((j4.e) aVar, z10);
        } else {
            if (i10 != 3) {
                return;
            }
            aa.k.d(aVar, "null cannot be cast to non-null type com.genexus.android.core.controls.maps.common.model.Polygon");
            Y((j4.d) aVar, z10);
        }
    }

    public abstract Object B(String str, List list, List list2, Integer num, Integer num2, Float f10, int[] iArr, boolean z10);

    public abstract k D();

    public final p3.j F() {
        return this.f36757e;
    }

    public final p3.j G() {
        return this.f36756d;
    }

    public final h4.b H() {
        return this.f36753a;
    }

    protected final j4.a I(String str) {
        Iterator it = this.f36760h.entrySet().iterator();
        while (it.hasNext()) {
            for (j4.a aVar : ((j4.b) ((Map.Entry) it.next()).getValue()).f29528d) {
                if (aVar.f29516b.equals(str)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    public boolean K() {
        return false;
    }

    protected final boolean O(Object obj) {
        String v10 = v(obj);
        if (x3.v.d(v10)) {
            aa.k.c(v10);
            if (v10.length() >= 36) {
                return true;
            }
        }
        return false;
    }

    public abstract void Q(a0 a0Var);

    public abstract void S(Object obj);

    public abstract void T(Object obj);

    public abstract void U(Object obj);

    public abstract void W(j4.e eVar, boolean z10);

    public abstract void X(j4.c cVar, boolean z10);

    public abstract void Y(j4.d dVar, boolean z10);

    @Override // i4.f
    public j4.a a(String str, j4.a aVar) {
        aa.k.f(aVar, "feature");
        return c(str, false, aVar, true, false);
    }

    public abstract void a0(Object obj, List list);

    @Override // i4.f
    public j4.a b() {
        for (Map.Entry entry : this.f36759g.entrySet()) {
            j4.a aVar = (j4.a) entry.getKey();
            List list = (List) entry.getValue();
            if (!aVar.f29518d) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    T(it.next());
                }
                list.clear();
                aVar.f29518d = true;
                R("LAYER_EMPTY", false, false, aVar);
                return aVar;
            }
        }
        return null;
    }

    public abstract void b0(Object obj, double d10, double d11, Float f10, Boolean bool, w.a aVar, n9.m mVar);

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0006, B:6:0x0012, B:9:0x001f, B:13:0x0028, B:16:0x002f, B:21:0x003d, B:23:0x0043, B:25:0x0055, B:26:0x005b, B:31:0x006c, B:39:0x0082, B:41:0x0088, B:42:0x008c, B:43:0x008f, B:44:0x0090, B:46:0x015d, B:49:0x00b5, B:50:0x00da, B:52:0x00ea, B:54:0x00f0, B:56:0x0103, B:58:0x010d, B:60:0x0114, B:63:0x012c, B:70:0x0142, B:71:0x0159, B:72:0x0072), top: B:3:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[Catch: all -> 0x0017, TRY_ENTER, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0006, B:6:0x0012, B:9:0x001f, B:13:0x0028, B:16:0x002f, B:21:0x003d, B:23:0x0043, B:25:0x0055, B:26:0x005b, B:31:0x006c, B:39:0x0082, B:41:0x0088, B:42:0x008c, B:43:0x008f, B:44:0x0090, B:46:0x015d, B:49:0x00b5, B:50:0x00da, B:52:0x00ea, B:54:0x00f0, B:56:0x0103, B:58:0x010d, B:60:0x0114, B:63:0x012c, B:70:0x0142, B:71:0x0159, B:72:0x0072), top: B:3:0x0006 }] */
    @Override // i4.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized j4.a c(String str, boolean z10, j4.a aVar, boolean z11, boolean z12) {
        boolean z13;
        k E;
        Object obj;
        String str2 = str;
        synchronized (this) {
            try {
                aa.k.f(aVar, "feature");
                i4.v a10 = aVar.a();
                Object obj2 = null;
                obj2 = null;
                obj2 = null;
                String c10 = a10 != null ? a10.c() : null;
                if (str2 != null && str.length() != 0 && c10 != null && c10.length() != 0 && aa.k.a(str2, "LAYER_SERVER")) {
                    z13 = true;
                    if (z13) {
                        str2 = c10;
                    }
                    if (!P(str2, aVar)) {
                        u3.q qVar = g0.f34465j;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Skipping ");
                        i4.v a11 = aVar.a();
                        sb2.append(a11 != null ? a11.a() : null);
                        sb2.append(" because it is already registered");
                        qVar.d(sb2.toString());
                        return null;
                    }
                    a.EnumC0238a enumC0238a = aVar.f29515a;
                    int i10 = enumC0238a == null ? -1 : c.f36765a[enumC0238a.ordinal()];
                    if (i10 == 1) {
                        j4.c cVar = (j4.c) aVar;
                        i4.m mVar = (i4.m) cVar.b().get(0);
                        if (z12 && (E = E()) != null) {
                            i4.v a12 = cVar.a();
                            aa.k.d(a12, "null cannot be cast to non-null type com.genexus.android.core.controls.maps.common.MapItemBase<com.genexus.android.core.controls.maps.common.IMapLocation>");
                            String d10 = E.d(a12);
                            if (x3.v.d(d10)) {
                                str2 = "LAYER_ANIMATION";
                                cVar.f29516b = d10;
                                j4.a I = I(d10);
                                Object obj3 = I != null ? I.f29519e : null;
                                if (obj3 == null) {
                                    aa.k.c(d10);
                                    aa.k.e(mVar, "position");
                                    obj = A(d10, "LAYER_ANIMATION", mVar, false, cVar.f29531i);
                                } else {
                                    obj = obj3;
                                }
                                if (obj3 != null && obj != null) {
                                    i4.v a13 = cVar.a();
                                    aa.k.d(a13, "null cannot be cast to non-null type com.genexus.android.core.controls.maps.common.MapItemBase<com.genexus.android.core.controls.maps.common.IMapLocation>");
                                    aa.k.e(mVar, "position");
                                    E.a(a13, mVar, obj);
                                    return null;
                                }
                                obj2 = obj;
                            }
                        }
                        if (obj2 == null) {
                            String str3 = cVar.f29516b;
                            aa.k.e(str3, "point.id");
                            aa.k.e(mVar, "position");
                            obj2 = A(str3, str2, mVar, cVar.f29532j, cVar.f29531i);
                        }
                        cVar.f29519e = obj2;
                    } else if (i10 == 2) {
                        j4.e eVar = (j4.e) aVar;
                        String str4 = eVar.f29516b;
                        aa.k.e(str4, "polyline.id");
                        List b10 = eVar.b();
                        aa.k.e(b10, "polyline.points");
                        eVar.f29519e = x(str4, b10, eVar.f29550i, eVar.f29549h, eVar.f29551j, false);
                    } else {
                        if (i10 != 3) {
                            a.EnumC0238a enumC0238a2 = aVar.f29515a;
                            throw new b(enumC0238a2 != null ? enumC0238a2.toString() : null);
                        }
                        j4.d dVar = (j4.d) aVar;
                        String str5 = dVar.f29516b;
                        aa.k.e(str5, "polygon.id");
                        List b11 = dVar.b();
                        aa.k.e(b11, "polygon.points");
                        dVar.f29519e = B(str5, b11, null, dVar.f29539i, dVar.f29541k, dVar.f29540j, dVar.f29542l, false);
                    }
                    aVar.f29518d = z11;
                    R(str2, z10, z13, aVar);
                    return aVar;
                }
                z13 = false;
                if (z13) {
                }
                if (!P(str2, aVar)) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void c0(Object obj, i4.m mVar);

    public abstract void d0(Object obj, List list);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i4.f
    public void e(String str, j4.a aVar, boolean z10) {
        j4.b bVar;
        aa.k.f(aVar, "feature");
        if (aVar.f29519e == null) {
            g0.f34465j.c("Feature mapObject is null");
            return;
        }
        a.EnumC0238a enumC0238a = aVar.f29515a;
        int i10 = enumC0238a == null ? -1 : c.f36765a[enumC0238a.ordinal()];
        if (i10 == 1) {
            T(aVar.f29519e);
        } else if (i10 == 2) {
            S(aVar.f29519e);
        } else {
            if (i10 != 3) {
                a.EnumC0238a enumC0238a2 = aVar.f29515a;
                throw new b(enumC0238a2 != null ? enumC0238a2.toString() : null);
            }
            U(aVar.f29519e);
        }
        if (!z10 || (bVar = (j4.b) this.f36760h.get(str)) == null) {
            return;
        }
        for (j4.a aVar2 : bVar.f29528d) {
            String v10 = v(aVar.f29519e);
            if (!x3.v.d(v10)) {
                v10 = aVar.f29516b;
            }
            if (aVar2.f29516b.equals(v10)) {
                bVar.f29528d.remove(aVar2);
                return;
            }
        }
    }

    @Override // i4.f
    public void f(String str) {
        aa.k.f(str, "geographyId");
        n9.m J = J(str);
        if (J != null) {
            e(((j4.b) J.c()).f29525a, (j4.a) J.d(), true);
        }
    }

    @Override // i4.f
    public boolean g(Object obj) {
        boolean o10;
        String h10 = h(obj);
        Iterator it = this.f36759g.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                o10 = ha.q.o(h(it2.next()), h10, false, 2, null);
                if (o10) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // i4.f
    public x3.l k() {
        x3.l lVar = new x3.l();
        Iterator it = this.f36760h.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!this.f36763k.contains(entry.getKey())) {
                lVar.put(entry.getKey(), entry.getValue());
            }
        }
        return lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i4.f
    public void n(j4.b bVar, boolean z10) {
        aa.k.f(bVar, "layer");
        j4.b bVar2 = (j4.b) this.f36760h.get(bVar.f29525a);
        if (bVar2 == null || bVar2.f29526b != z10) {
            for (j4.a aVar : bVar.f29528d) {
                aa.k.e(aVar, "feature");
                Z(aVar, z10);
            }
            j4.b bVar3 = (j4.b) this.f36760h.get(bVar.f29525a);
            if (bVar3 == null) {
                return;
            }
            bVar3.f29526b = z10;
        }
    }

    @Override // i4.f
    public void o(Location location, Integer num) {
        boolean z10;
        w.a aVar;
        n9.m mVar;
        aa.k.f(location, FirebaseAnalytics.Param.LOCATION);
        if (num != null) {
            int intValue = num.intValue();
            if (this.f36762j == null) {
                w.a aVar2 = new w.a(intValue);
                g0.f34465j.b("Creating new Location Marker " + intValue);
                n9.m mVar2 = new n9.m(Float.valueOf(0.5f), Float.valueOf(0.5f));
                this.f36762j = y("MY_LOCATION", location.getLatitude(), location.getLongitude());
                z10 = true;
                mVar = mVar2;
                aVar = aVar2;
            } else {
                z10 = false;
                aVar = null;
                mVar = null;
            }
            Object obj = this.f36762j;
            if (obj != null) {
                b0(obj, location.getLatitude(), location.getLongitude(), null, Boolean.valueOf(z10), aVar, mVar);
                C(obj, location);
            }
        }
    }

    @Override // i4.f
    public void p(final a0 a0Var) {
        aa.k.f(a0Var, "clickListener");
        g0.f34458c.c(new Runnable() { // from class: z5.c
            @Override // java.lang.Runnable
            public final void run() {
                d.V(d.this, a0Var);
            }
        }, 300L);
    }

    @Override // i4.f
    public void q(boolean z10) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = this.f36760h.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            j4.b bVar = (j4.b) entry.getValue();
            if (bVar != null) {
                if (!bVar.f29527c || z10) {
                    Object key = entry.getKey();
                    aa.k.e(key, "entry.key");
                    linkedHashSet.add(key);
                    for (j4.a aVar : bVar.f29528d) {
                        String str = ((j4.b) entry.getValue()).f29525a;
                        aa.k.e(aVar, "feature");
                        e(str, aVar, false);
                    }
                } else {
                    g0.f34465j.b("Not removing layer '" + ((String) entry.getKey()) + "' because it should persist");
                }
            }
        }
        if (z10) {
            this.f36760h.clear();
        } else {
            this.f36760h.keySet().removeAll(linkedHashSet);
        }
        for (Map.Entry entry2 : this.f36759g.entrySet()) {
            Iterator it2 = ((List) entry2.getValue()).iterator();
            while (it2.hasNext()) {
                T(it2.next());
            }
            e("", (j4.a) entry2.getKey(), false);
        }
        this.f36759g.clear();
    }

    @Override // i4.f
    public w.a r(r3.b bVar) {
        aa.k.f(bVar, "data");
        w.a b10 = this.f36754b.b(bVar);
        aa.k.e(b10, "pinHelper.getPinImage(data)");
        return b10;
    }

    @Override // i4.f
    public j4.a s(Object obj) {
        boolean o10;
        String h10 = h(obj);
        i4.m l10 = l(obj);
        Iterator it = this.f36759g.entrySet().iterator();
        while (true) {
            Object obj2 = null;
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            j4.a aVar = (j4.a) entry.getKey();
            List list = (List) entry.getValue();
            if (aVar.f29515a == a.EnumC0238a.Point || !aVar.f29518d) {
                for (Object obj3 : list) {
                    o10 = ha.q.o(h(obj3), h10, false, 2, obj2);
                    if (o10) {
                        ArrayList arrayList = new ArrayList();
                        String str = h10;
                        b0(obj3, l10.b(), l10.a(), null, null, this.f36755c, null);
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(l(it2.next()));
                        }
                        aVar.b().clear();
                        aVar.b().addAll(arrayList);
                        a.EnumC0238a enumC0238a = aVar.f29515a;
                        int i10 = enumC0238a == null ? -1 : c.f36765a[enumC0238a.ordinal()];
                        if (i10 == -1) {
                            return null;
                        }
                        if (i10 == 1) {
                            c0(aVar.f29519e, l10);
                            return aVar;
                        }
                        if (i10 == 2) {
                            a0(aVar.f29519e, arrayList);
                        } else if (i10 == 3) {
                            new ArrayList().add(arrayList);
                            d0(aVar.f29519e, arrayList);
                        }
                        h10 = str;
                        obj2 = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // i4.f
    public j4.b t() {
        j4.b bVar = new j4.b();
        Iterator it = this.f36761i.iterator();
        while (it.hasNext()) {
            j4.b bVar2 = (j4.b) this.f36760h.get((String) it.next());
            if (bVar2 != null) {
                List list = bVar.f29528d;
                List list2 = bVar2.f29528d;
                aa.k.e(list2, "it.features");
                list.addAll(list2);
            }
        }
        return bVar;
    }

    @Override // i4.f
    public j4.a u(a.EnumC0238a enumC0238a, i4.m mVar, String str) {
        aa.k.f(mVar, "position");
        aa.k.f(str, "id");
        int i10 = enumC0238a == null ? -1 : c.f36765a[enumC0238a.ordinal()];
        if (i10 == 1) {
            return M(mVar, str);
        }
        if (i10 == 2) {
            L(mVar);
            return null;
        }
        if (i10 != 3) {
            return null;
        }
        N(mVar);
        return null;
    }

    public abstract Object x(String str, List list, Float f10, Integer num, int[] iArr, boolean z10);

    public abstract Object y(String str, double d10, double d11);

    public abstract Object z(String str, i4.m mVar, boolean z10, w.a aVar);
}
