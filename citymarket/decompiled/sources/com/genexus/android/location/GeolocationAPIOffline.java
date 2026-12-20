package com.genexus.android.location;

import aa.k;
import android.location.Location;
import h2.p;
import h4.d;
import java.util.Vector;
import q5.a0;
import x3.c;

/* loaded from: classes.dex */
public final class GeolocationAPIOffline {
    public static final GeolocationAPIOffline INSTANCE = new GeolocationAPIOffline();

    /* renamed from: a, reason: collision with root package name */
    private static final a0 f7744a = new a0(d.GEOLOCATION);

    private GeolocationAPIOffline() {
    }

    public static final int authorizationStatus() {
        return f7744a.l();
    }

    public static final boolean authorized() {
        return f7744a.m();
    }

    public static final void clearproximityalerts() {
        f7744a.p();
    }

    public static final Vector<String> getAddress(String str) {
        Location o10 = c.o(str);
        k.e(o10, "getLocationFromString(locationString)");
        return f7744a.I(o10);
    }

    public static final int getDistance(String str, String str2) {
        a0 a0Var = f7744a;
        k.c(str);
        k.c(str2);
        return a0Var.w(str, str2);
    }

    public static final double getLatitude(String str) {
        a0 a0Var = f7744a;
        k.c(str);
        return a0Var.x(str);
    }

    public static final Vector<?> getLocation(String str) {
        return f7744a.t(str);
    }

    public static final double getLongitude(String str) {
        a0 a0Var = f7744a;
        k.c(str);
        return a0Var.C(str);
    }

    public static final Object getcurrentproximityalert() {
        return f7744a.v();
    }

    public static final Object getmylocation(Integer num, Integer num2, Boolean bool) {
        return getmylocation$default(num, num2, bool, null, 8, null);
    }

    public static /* synthetic */ Object getmylocation$default(Integer num, Integer num2, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            bool2 = Boolean.FALSE;
        }
        return getmylocation(num, num2, bool, bool2);
    }

    public static final p getproximityalerts() {
        return f7744a.E();
    }

    public static final boolean serviceEnabled() {
        return f7744a.K();
    }

    public static final boolean setproximityalerts(p pVar) {
        a0 a0Var = f7744a;
        k.c(pVar);
        return a0Var.L(pVar);
    }

    public static final Object getmylocation(Integer num, Integer num2, Boolean bool, Boolean bool2) {
        return f7744a.y(num, num2, bool, bool2);
    }
}
