package z5;

import android.app.Activity;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import g3.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n5.p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u3.g0;

/* loaded from: classes.dex */
public abstract class a extends t {

    /* renamed from: h, reason: collision with root package name */
    private final String f36738h;

    /* renamed from: z5.a$a, reason: collision with other inner class name */
    public final class C0330a extends p.a {

        /* renamed from: b, reason: collision with root package name */
        private final String f36739b;

        /* renamed from: c, reason: collision with root package name */
        private final String f36740c;

        /* renamed from: d, reason: collision with root package name */
        private final List f36741d;

        /* renamed from: e, reason: collision with root package name */
        private final String f36742e;

        /* renamed from: f, reason: collision with root package name */
        private final boolean f36743f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ a f36744g;

        public C0330a(a aVar, String str, String str2, List list, String str3, boolean z10) {
            aa.k.f(str, "origin");
            aa.k.f(str2, FirebaseAnalytics.Param.DESTINATION);
            aa.k.f(str3, "travelMode");
            this.f36744g = aVar;
            this.f36739b = str;
            this.f36740c = str2;
            this.f36741d = list;
            this.f36742e = str3;
            this.f36743f = z10;
        }

        @Override // n5.p.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public r3.k d() {
            return this.f36744g.m(this.f36739b, this.f36740c, this.f36741d, this.f36742e, this.f36743f);
        }

        @Override // n5.p.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void h(r3.k kVar) {
            if (kVar == null) {
                g0.f34465j.c("doDirectionsApiRequest result is null");
            } else {
                this.f36744g.o(kVar);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i4.j jVar, Activity activity, Integer num, String str) {
        super(jVar, activity, num);
        aa.k.f(activity, "activity");
        aa.k.f(str, "providerName");
        this.f36738h = str;
    }

    private final r3.b l(String str, String str2, List list, String str3, boolean z10) {
        r3.k m10 = m(str, str2, list, str3, z10);
        if (m10 != null) {
            return n(m10, str3);
        }
        r3.b e10 = r3.d.e();
        aa.k.e(e10, "newEntity()");
        return e10;
    }

    private final r3.b n(r3.k kVar, String str) {
        r3.f fVar = new r3.f();
        q.a aVar = q.a.SDT;
        fVar.H(aVar);
        r3.f fVar2 = new r3.f();
        fVar2.H(aVar);
        String k10 = kVar.k("Routes");
        aa.k.e(k10, "requestResult.optStringP…ts.SDT_DIRECTIONS_ROUTES)");
        try {
            JSONArray jSONArray = new JSONArray(k10);
            if (jSONArray.length() <= 0) {
                g0.f34465j.g("Directions Services call returned no routes for these points and transportation type");
                fVar2.add(i("Directions Services call returned no routes for these points and transportation type", 1));
            } else {
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                String string = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                String string2 = jSONObject.getString("distance");
                String string3 = jSONObject.getString("expectedTravelTime");
                String string4 = jSONObject.getString("geoline");
                aa.k.e(string, "summary");
                aa.k.e(string2, "distanceInMeters");
                aa.k.e(string3, "durationInSeconds");
                aa.k.e(string4, "geoLineString");
                fVar.add(k(string, string2, string3, str, string4));
                g0.f34465j.b("Route1 SDT: " + fVar);
            }
            String k11 = kVar.k("errorMessages");
            aa.k.e(k11, "requestResult.optStringP…IRECTIONS_ERROR_MESSAGES)");
            JSONArray jSONArray2 = new JSONArray(k11);
            if (jSONArray2.length() > 0) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                int i10 = jSONObject2.getInt("Type");
                String string5 = jSONObject2.getString("Description");
                aa.k.e(string5, "description");
                fVar2.add(i(string5, i10));
            }
        } catch (JSONException e10) {
            g0.f34465j.c(e10.getMessage());
        }
        f(fVar, fVar2);
        r3.b j10 = r3.d.j("GeneXus.Common.Directions");
        aa.k.e(j10, "newSdt(Constants.SDT_DIRECTIONS)");
        j10.K("Routes", fVar);
        j10.K("Messages", fVar2);
        return j10;
    }

    @Override // i4.p
    public r3.b a(String str, String str2, List list, String str3, boolean z10, boolean z11) {
        aa.k.f(str, "origin");
        aa.k.f(str2, FirebaseAnalytics.Param.DESTINATION);
        aa.k.f(str3, "travelMode");
        if (!z11) {
            return l(str, str2, list, str3, z10);
        }
        n5.p.f(new C0330a(this, str, str2, list, str3, z10));
        r3.b e10 = r3.d.e();
        aa.k.e(e10, "{\n            TaskRunner…ory.newEntity()\n        }");
        return e10;
    }

    public final r3.k m(String str, String str2, List list, String str3, boolean z10) {
        aa.k.f(str, "origin");
        aa.k.f(str2, FirebaseAnalytics.Param.DESTINATION);
        aa.k.f(str3, "travelMode");
        s3.b s10 = g0.f34456a.s(f3.b.Online);
        c3.c a10 = s10.a("General.Services.DirectionsServiceRequest");
        if (!a10.a()) {
            a10 = s10.a("DirectionsServiceRequest");
        }
        r3.k kVar = new r3.k();
        r3.b j10 = r3.d.j("GeneXus.Common.DirectionsRequestParameters");
        aa.k.e(j10, "newSdt(Constants.SDT_DIR…TIONS_REQUEST_PARAMETERS)");
        t3.a b10 = g0.f34472q.b();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b10.F0((String) it.next());
            }
        }
        kVar.b("DirectionsServiceProvider", this.f36738h);
        j10.b("sourceLocation", str);
        j10.b("destinationLocation", str2);
        j10.b("transportType", str3);
        j10.b("requestAlternateRoutes", Boolean.valueOf(z10));
        j10.b("waypoints", b10.toString());
        j10.b("optimizeWaypoints", Boolean.FALSE);
        kVar.b("DirectionsRequestParameters", j10);
        c3.g b11 = a10.b(kVar);
        if (!b11.f()) {
            g0.f34465j.c("Directions Service call failed, make sure you set the right user and access token - " + b11.b());
            return null;
        }
        String k10 = kVar.k("Routes");
        aa.k.e(k10, "parameter.optStringPrope…ts.SDT_DIRECTIONS_ROUTES)");
        g0.f34465j.b("Routes: " + k10);
        String k11 = kVar.k("errorMessages");
        aa.k.e(k11, "parameter.optStringPrope…IRECTIONS_ERROR_MESSAGES)");
        g0.f34465j.b("Error: " + k11);
        return kVar;
    }

    public final void o(r3.k kVar) {
        aa.k.f(kVar, "requestResult");
        String k10 = kVar.k("Routes");
        aa.k.e(k10, "requestResult.optStringP…ts.SDT_DIRECTIONS_ROUTES)");
        try {
            JSONArray jSONArray = new JSONArray(k10);
            if (jSONArray.length() <= 0) {
                g0.f34465j.g("Directions Services call returned no routes for these points and transportation type");
                return;
            }
            List<List> x10 = x3.c.x(jSONArray.getJSONObject(0).getString("geoline"));
            if (x10 != null && x10.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (List<i4.d> list : x10) {
                    ArrayList arrayList2 = new ArrayList();
                    for (i4.d dVar : list) {
                        i4.m f10 = g0.f34466k.f(dVar.b(), dVar.a());
                        if (f10 != null) {
                            arrayList2.add(f10);
                        }
                    }
                    arrayList.add(arrayList2);
                }
                c(arrayList, g(), h());
                return;
            }
            g0.f34465j.g("Directions Services call returned no routes for these points and transportation type");
        } catch (JSONException e10) {
            g0.f34465j.g(e10.getMessage());
        }
    }
}
