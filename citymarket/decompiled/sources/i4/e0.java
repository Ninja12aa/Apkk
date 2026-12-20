package i4;

import android.location.Location;
import android.os.Bundle;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import u3.g0;

/* loaded from: classes.dex */
public final class e0 extends Location {

    /* renamed from: a, reason: collision with root package name */
    public static final a f29265a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final e0 a(JSONObject jSONObject, Integer num, Long l10) {
            aa.k.f(jSONObject, "jsonObject");
            d v10 = x3.c.v(jSONObject.optString(HttpHeaders.LOCATION));
            if (v10 == null) {
                return null;
            }
            double c10 = v10.c();
            double d10 = v10.d();
            try {
                e0 e0Var = new e0();
                e0Var.setProvider(jSONObject.getString("Description"));
                e0Var.setLatitude(c10);
                e0Var.setLongitude(d10);
                String string = jSONObject.getString("Precision");
                aa.k.e(string, "jsonObject.getString(SDT_LOCATION_INFO_PRECISION)");
                e0Var.setAccuracy(Float.parseFloat(string));
                e0Var.setTime(l10 != null ? l10.longValue() : g0.f34473r.b(jSONObject.getString("Time")).getTime());
                String string2 = jSONObject.getString("Heading");
                aa.k.e(string2, "jsonObject.getString(SDT_LOCATION_INFO_HEADING)");
                e0Var.setBearing(Float.parseFloat(string2));
                String string3 = jSONObject.getString("Speed");
                aa.k.e(string3, "jsonObject.getString(SDT_LOCATION_INFO_SPEED)");
                e0Var.setSpeed(Float.parseFloat(string3));
                boolean z10 = jSONObject.getBoolean("RestrictedAccuracy");
                Bundle bundle = new Bundle();
                if (num != null) {
                    bundle.putInt("LocationId", num.intValue());
                }
                bundle.putString("LocationJson", jSONObject.toString());
                bundle.putBoolean("LocationReducedAccuracy", z10);
                e0Var.setExtras(bundle);
                return e0Var;
            } catch (JSONException e10) {
                g0.f34465j.a("Failed to build proximity alert from json", e10);
                return null;
            }
        }

        public final e0 b(Location location) {
            aa.k.f(location, FirebaseAnalytics.Param.LOCATION);
            e0 e0Var = new e0();
            e0Var.setProvider(location.getProvider());
            e0Var.setLatitude(location.getLatitude());
            e0Var.setLongitude(location.getLongitude());
            e0Var.setAccuracy(location.getAccuracy());
            e0Var.setTime(location.getTime());
            e0Var.setBearing(location.getBearing());
            e0Var.setSpeed(location.getSpeed());
            e0Var.setExtras(location.getExtras());
            return e0Var;
        }
    }

    public e0() {
        super("Tracking");
    }

    private final r3.b a(h4.d dVar) {
        if (dVar == null) {
            dVar = h4.d.MAPS;
        }
        try {
            r3.b j10 = r3.d.j(b(dVar));
            aa.k.e(j10, "{\n            EntityFact…QN(tryApiType))\n        }");
            return j10;
        } catch (IllegalArgumentException unused) {
            h4.d dVar2 = h4.d.MAPS;
            if (dVar == dVar2) {
                dVar2 = h4.d.GEOLOCATION;
            }
            r3.b j11 = r3.d.j(b(dVar2));
            aa.k.e(j11, "{\n            tryApiType…QN(tryApiType))\n        }");
            return j11;
        }
    }

    private final String b(h4.d dVar) {
        return dVar == h4.d.MAPS ? "GeneXus.Common.LocationInfo" : "GeneXus.Common.GeolocationInfo";
    }

    public final r3.b c(h4.d dVar) {
        String e10 = dVar == h4.d.MAPS ? x3.c.e(getLatitude(), getLongitude()) : x3.c.d(getLatitude(), getLongitude());
        aa.k.e(e10, "if (apiType === Location…tion(latitude, longitude)");
        r3.b a10 = a(dVar);
        a10.b("Description", getProvider());
        a10.b(HttpHeaders.LOCATION, e10);
        a10.b("Precision", Float.valueOf(getAccuracy()));
        a10.b("Time", g0.f34473r.F(new Date(getTime())));
        a10.b("Heading", hasBearing() ? Float.valueOf(getBearing()) : -1);
        a10.b("Speed", (!hasSpeed() || getSpeed() < 1.0f) ? -1 : Float.valueOf(getSpeed()));
        a10.b("RestrictedAccuracy", Boolean.valueOf(hasAccuracy() && i2.m.a() != 2));
        return a10;
    }

    public final JSONObject d() {
        return e(null);
    }

    public final JSONObject e(h4.d dVar) {
        r3.b c10 = c(dVar);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Description", c10.k("Description"));
            jSONObject.put(HttpHeaders.LOCATION, c10.k(HttpHeaders.LOCATION));
            jSONObject.put("Precision", c10.k("Precision"));
            jSONObject.put("Time", c10.k("Time"));
            jSONObject.put("Heading", c10.k("Heading"));
            jSONObject.put("Speed", c10.k("Speed"));
            jSONObject.put("RestrictedAccuracy", c10.R("RestrictedAccuracy"));
            return jSONObject;
        } catch (JSONException e10) {
            g0.f34465j.a("Failed to build proximity alerts collection", e10);
            return null;
        }
    }
}
