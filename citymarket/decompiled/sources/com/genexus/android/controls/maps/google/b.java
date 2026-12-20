package com.genexus.android.controls.maps.google;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import n5.t;
import u3.g0;
import x3.v;
import y3.w;

/* loaded from: classes.dex */
abstract class b {
    static void a(p3.j jVar, PolygonOptions polygonOptions) {
        int C1 = jVar.C1();
        if (C1 > 0) {
            polygonOptions.strokeWidth(C1);
        }
        polygonOptions.strokeColor(t.s(jVar.Y1(), -16777216));
        polygonOptions.fillColor(t.s(jVar.i1(), 0));
    }

    static void b(p3.j jVar, PolylineOptions polylineOptions) {
        int C1 = jVar.C1();
        if (C1 > 0) {
            polylineOptions.width(C1);
        }
        polylineOptions.color(t.s(jVar.Y1(), -16777216));
    }

    public static boolean c(Activity activity) {
        return i2.h.a(activity) && e(activity);
    }

    public static String d(String str, int i10, int i11, String str2, int i12, String str3) {
        StringBuilder sb2 = new StringBuilder("https://maps.google.com/maps/api/staticmap?");
        sb2.append("markers=");
        sb2.append(g0.f34461f.x(str));
        sb2.append("&zoom=");
        sb2.append(i12);
        sb2.append("&sensor=");
        sb2.append("false");
        sb2.append("&maptype=");
        sb2.append(str2);
        sb2.append("&key=");
        sb2.append(h4.b.l());
        if (v.d(str3)) {
            sb2.append("&language=");
            sb2.append(str3);
        }
        if (((int) g0.f34456a.i().getResources().getDisplayMetrics().density) >= 2) {
            i10 /= 2;
            i11 /= 2;
            sb2.append("&scale=");
            sb2.append(2);
        }
        sb2.append("&size=");
        sb2.append(i10);
        sb2.append("x");
        sb2.append(i11);
        return sb2.toString();
    }

    private static boolean e(Context context) {
        try {
            new w(context).a("com.google.android.apps.maps", 0L);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    static int f(i4.e eVar) {
        if (eVar.equals(i4.e.Hybrid)) {
            return 4;
        }
        if (eVar.equals(i4.e.Satellite)) {
            return 2;
        }
        return eVar.equals(i4.e.Terrain) ? 3 : 1;
    }
}
