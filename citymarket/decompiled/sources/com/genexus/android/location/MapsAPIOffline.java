package com.genexus.android.location;

import aa.k;
import com.genexus.xml.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import h2.p;
import h2.s;
import h4.d;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;
import q5.a0;

/* loaded from: classes.dex */
public final class MapsAPIOffline {
    public static final MapsAPIOffline INSTANCE = new MapsAPIOffline();

    /* renamed from: a, reason: collision with root package name */
    private static final a0 f7749a = new a0(d.MAPS);

    private MapsAPIOffline() {
    }

    private final c a(String str, String str2, List list, String str3, Boolean bool) {
        return f7749a.n(str, str2, list, str3, bool);
    }

    public static final int authorizationStatus() {
        return f7749a.l();
    }

    public static final boolean authorized() {
        return f7749a.m();
    }

    public static final c calculateDirections(c cVar) {
        k.f(cVar, "directionsRequestParameters");
        JSONObject jSONObject = new JSONObject(cVar.toJSonString());
        String string = jSONObject.getString("sourceLocation");
        String string2 = jSONObject.getString("destinationLocation");
        String string3 = jSONObject.getString("transportType");
        boolean z10 = jSONObject.getBoolean("requestAlternateRoutes");
        JSONArray jSONArray = jSONObject.getJSONArray("waypoints");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string4 = jSONArray.getString(0);
            k.e(string4, "waypointsJsonArray.getString(0)");
            arrayList.add(string4);
        }
        MapsAPIOffline mapsAPIOffline = INSTANCE;
        k.e(string, "origin");
        k.e(string2, FirebaseAnalytics.Param.DESTINATION);
        return mapsAPIOffline.a(string, string2, arrayList, string3, Boolean.valueOf(z10));
    }

    public static /* synthetic */ c calculateDirections$default(s sVar, s sVar2, String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "";
        }
        if ((i10 & 8) != 0) {
            bool = Boolean.FALSE;
        }
        return calculateDirections(sVar, sVar2, str, bool);
    }

    public static final void clearLocationHistory() {
        f7749a.o();
    }

    public static final void clearProximityAlerts() {
        f7749a.p();
    }

    public static final void endTracking() {
        f7749a.q();
    }

    public static final Vector<s> geocodeAddress(String str) {
        Vector<s> t10 = f7749a.t(str);
        k.d(t10, "null cannot be cast to non-null type java.util.Vector<com.genexus.GXGeospatial>");
        return t10;
    }

    public static final c getCurrentProximityAlert() {
        return f7749a.v();
    }

    public static final int getDistance(s sVar, s sVar2) {
        k.f(sVar, "startGeopoint");
        k.f(sVar2, "endGeopoint");
        a0 a0Var = f7749a;
        String j10 = sVar.j();
        k.e(j10, "startGeopoint.toWKT()");
        String j11 = sVar2.j();
        k.e(j11, "endGeopoint.toWKT()");
        return a0Var.w(j10, j11);
    }

    public static final double getLatitude(s sVar) {
        k.f(sVar, "geopoint");
        a0 a0Var = f7749a;
        String j10 = sVar.j();
        k.e(j10, "geopoint.toWKT()");
        return a0Var.x(j10);
    }

    public static final c getLocation(Integer num, Integer num2, Boolean bool) {
        return getLocation$default(num, num2, bool, null, 8, null);
    }

    public static /* synthetic */ c getLocation$default(Integer num, Integer num2, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            bool2 = Boolean.FALSE;
        }
        return getLocation(num, num2, bool, bool2);
    }

    public static final p getLocationHistory(Date date) {
        return f7749a.B(date);
    }

    public static final double getLongitude(s sVar) {
        k.f(sVar, "geopoint");
        a0 a0Var = f7749a;
        String j10 = sVar.j();
        k.e(j10, "geopoint.toWKT()");
        return a0Var.C(j10);
    }

    public static final p getProximityAlerts() {
        return f7749a.E();
    }

    public static final Vector<String> reverseGeocode(s sVar) {
        k.f(sVar, "locationGeopoint");
        return f7749a.I(i4.d.f29253c.a(sVar).e());
    }

    public static final boolean serviceEnabled() {
        return f7749a.K();
    }

    public static final boolean setProximityAlerts(p pVar) {
        k.f(pVar, "proximityAlerts");
        return f7749a.L(pVar);
    }

    public static final void startTracking(c cVar) {
        k.f(cVar, "trackingParameters");
        JSONObject jSONObject = new JSONObject(cVar.toJSonString());
        int i10 = jSONObject.getInt("ChangesInterval");
        int i11 = jSONObject.getInt("Distance");
        startTracking(Integer.valueOf(i10), Integer.valueOf(i11), jSONObject.getString("Action"), Integer.valueOf(jSONObject.getInt("ActionTimeInterval")), Integer.valueOf(jSONObject.getInt("Accuracy")), Boolean.valueOf(jSONObject.getBoolean("UseForegroundService")));
    }

    public static /* synthetic */ void startTracking$default(Integer num, Integer num2, String str, Integer num3, Integer num4, Boolean bool, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            num4 = 0;
        }
        Integer num5 = num4;
        if ((i10 & 32) != 0) {
            bool = Boolean.FALSE;
        }
        startTracking(num, num2, str, num3, num5, bool);
    }

    public static final c calculateDirections(s sVar, s sVar2) {
        k.f(sVar, "startGeopoint");
        k.f(sVar2, "endGeopoint");
        return calculateDirections$default(sVar, sVar2, null, null, 12, null);
    }

    public static final c getLocation(Integer num, Integer num2, Boolean bool, Boolean bool2) {
        return f7749a.y(num, num2, bool, bool2);
    }

    public static final void startTracking(Integer num, Integer num2, String str, Integer num3) {
        startTracking$default(num, num2, str, num3, null, null, 48, null);
    }

    public static final c calculateDirections(s sVar, s sVar2, String str) {
        k.f(sVar, "startGeopoint");
        k.f(sVar2, "endGeopoint");
        return calculateDirections$default(sVar, sVar2, str, null, 8, null);
    }

    public static final void startTracking(Integer num, Integer num2, String str, Integer num3, Integer num4) {
        startTracking$default(num, num2, str, num3, num4, null, 32, null);
    }

    public static final c calculateDirections(s sVar, s sVar2, String str, Boolean bool) {
        k.f(sVar, "startGeopoint");
        k.f(sVar2, "endGeopoint");
        MapsAPIOffline mapsAPIOffline = INSTANCE;
        String j10 = sVar.j();
        k.e(j10, "startGeopoint.toWKT()");
        String j11 = sVar2.j();
        k.e(j11, "endGeopoint.toWKT()");
        return mapsAPIOffline.a(j10, j11, null, str, bool);
    }

    public static final void startTracking(Integer num, Integer num2, String str, Integer num3, Integer num4, Boolean bool) {
        f7749a.O(num, num2, str, num3, num4, bool);
    }
}
