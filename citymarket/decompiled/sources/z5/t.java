package z5;

import android.app.Activity;
import com.genexus.android.location.MapsAPI;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import j4.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g0;
import x2.n0;

/* loaded from: classes.dex */
public abstract class t implements i4.p {

    /* renamed from: g, reason: collision with root package name */
    public static final a f36870g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final i4.j f36871a;

    /* renamed from: b, reason: collision with root package name */
    private final Activity f36872b;

    /* renamed from: c, reason: collision with root package name */
    private final String f36873c;

    /* renamed from: d, reason: collision with root package name */
    private p3.j f36874d;

    /* renamed from: e, reason: collision with root package name */
    private j4.b f36875e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f36876f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public t(i4.j jVar, Activity activity, Integer num) {
        String str;
        aa.k.f(activity, "activity");
        this.f36871a = jVar;
        this.f36872b = activity;
        if (num != null) {
            str = activity.getResources().getString(num.intValue());
        } else {
            str = null;
        }
        this.f36873c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(t tVar, j4.b bVar, boolean z10) {
        i4.j jVar;
        aa.k.f(tVar, "this$0");
        aa.k.f(bVar, "$newLayer");
        i4.j jVar2 = tVar.f36871a;
        if (jVar2 != null) {
            jVar2.H(bVar);
        }
        if (!z10 || (jVar = tVar.f36871a) == null) {
            return;
        }
        jVar.I(bVar);
    }

    protected final void c(List list, p3.j jVar, final boolean z10) {
        aa.k.f(list, "path");
        final j4.b bVar = new j4.b("LAYER_DIRECTIONS");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            j4.e eVar = new j4.e();
            eVar.b().addAll(list2);
            n5.t.h(eVar, jVar);
            bVar.f29528d.add(eVar);
        }
        g0.f34458c.h(new Runnable() { // from class: z5.s
            @Override // java.lang.Runnable
            public final void run() {
                t.d(t.this, bVar, z10);
            }
        });
        this.f36875e = bVar;
    }

    public void e(i4.u uVar, String str, p3.j jVar, boolean z10) {
        int i10;
        i4.m mVar;
        aa.k.f(uVar, "mapData");
        aa.k.f(str, "travelMode");
        aa.k.f(jVar, "mapRouteClass");
        this.f36874d = jVar;
        this.f36876f = z10;
        ArrayList<i4.m> arrayList = new ArrayList();
        Iterator<E> it = uVar.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            i4.v vVar = (i4.v) it.next();
            if (vVar != null && vVar.b() == a.EnumC0238a.Point && (mVar = (i4.m) vVar.d().get(0)) != null) {
                aa.k.e(mVar, "it.locationList[0]");
                arrayList.add(mVar);
            }
        }
        if (arrayList.size() < 2) {
            g0.f34465j.g("Cannot show Route Layer with less than two points");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size() - 2;
        String str2 = "";
        String str3 = str2;
        for (i4.m mVar2 : arrayList) {
            int i11 = i10 + 1;
            if (i10 == 0) {
                str2 = x3.c.e(mVar2.b(), mVar2.a());
                aa.k.e(str2, "buildGeopoint(wp.latitude, wp.longitude)");
            } else if (i10 <= size) {
                String e10 = x3.c.e(mVar2.b(), mVar2.a());
                aa.k.e(e10, "buildGeopoint(wp.latitude, wp.longitude)");
                arrayList2.add(i10 - 1, e10);
            } else {
                str3 = x3.c.e(mVar2.b(), mVar2.a());
                aa.k.e(str3, "buildGeopoint(wp.latitude, wp.longitude)");
            }
            i10 = i11;
        }
        a(str2, str3, arrayList2, str, false, true);
    }

    protected final void f(r3.f fVar, r3.f fVar2) {
        List j10;
        aa.k.f(fVar, "routes");
        aa.k.f(fVar2, "errors");
        if (this.f36872b instanceof com.genexus.android.core.activities.z) {
            n0 n0Var = new n0(MapsAPI.OBJECT_NAME, "DirectionsCalculated");
            j10 = o9.o.j(fVar, fVar2);
            n0Var.d(j10, (com.genexus.android.core.activities.z) this.f36872b, null);
        }
    }

    public final p3.j g() {
        return this.f36874d;
    }

    public final boolean h() {
        return this.f36876f;
    }

    protected final r3.b i(String str, int i10) {
        aa.k.f(str, "message");
        if (i10 == 1 && str.length() > 0) {
            g0.f34465j.c(str);
        }
        r3.b j10 = r3.d.j("GeneXus.Common.Messages");
        aa.k.e(j10, "newSdt(SDT_MESSAGES)");
        j10.b("Type", Integer.valueOf(i10));
        j10.b("Description", str);
        return j10;
    }

    public void j() {
        i4.j jVar = this.f36871a;
        if (jVar != null) {
            jVar.l(this.f36875e);
        }
    }

    protected final r3.b k(String str, String str2, String str3, String str4, String str5) {
        aa.k.f(str, "summary");
        aa.k.f(str2, "distanceInMeters");
        aa.k.f(str3, "durationInSeconds");
        aa.k.f(str4, "travelMode");
        aa.k.f(str5, "geoline");
        r3.b j10 = r3.d.j("GeneXus.Common.Route");
        aa.k.e(j10, "newSdt(Constants.SDT_ROUTE)");
        j10.b(AppMeasurementSdk.ConditionalUserProperty.NAME, str);
        j10.b("distance", str2);
        j10.b("expectedTravelTime", str3);
        j10.b("transportType", str4);
        j10.b("geoline", str5);
        return j10;
    }
}
