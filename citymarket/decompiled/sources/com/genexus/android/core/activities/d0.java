package com.genexus.android.core.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o.c;
import x2.h1;
import y3.f1;
import y3.n2;

/* loaded from: classes.dex */
public abstract class d0 {
    public static Intent a(Context context, Uri uri, String str, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setDataAndType(uri, str);
        o2.a.e(context, intent);
        intent.putExtra("android.intent.extra.SUBJECT", str2);
        intent.putExtra("android.intent.extra.TEXT", str3);
        intent.putExtra("android.intent.extra.STREAM", uri);
        return intent;
    }

    public static Intent b(Context context, String str, String str2, String str3, boolean z10) {
        Intent intent = new Intent();
        intent.setClass(context, StartupActivity.class);
        intent.putExtra("NotificationAction", str);
        intent.putExtra("NotificationParams", str2);
        intent.putExtra("NotificationObject", str3);
        if (u3.g0.f34473r.i(str)) {
            intent.setAction(String.valueOf(Math.random()));
            intent.setFlags(32768);
        }
        if (z10) {
            intent.setFlags(268435456);
        }
        return intent;
    }

    public static Intent c(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) WebBrowserRedirectActivity.class);
        intent.addFlags(67108864);
        return intent;
    }

    public static Intent d(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) WebBrowserRedirectActivity.class);
        intent.putExtra("WEBBROWSER_API_URL", str);
        return intent;
    }

    public static Intent e(h1 h1Var, e3.h0 h0Var, List list, short s10) {
        Intent intent = new Intent();
        v(intent, h1Var.getApplicationContext(), h1Var.h(), h0Var, list, s10, null);
        intent.putExtra("DashBoardMetadata", h0Var.Y());
        return intent;
    }

    public static Intent f(h1 h1Var, e3.b0 b0Var, String str, String str2, String str3, String str4, String str5) {
        Intent intent = new Intent();
        intent.setClass(h1Var, DetailFiltersActivity.class);
        f1.m(intent, "DataSource", e3.b0.class, b0Var);
        intent.putExtra("AttName", str);
        intent.putExtra("RangeBegin", str2);
        intent.putExtra("RangeEnd", str3);
        intent.putExtra("FilterDefault", str4);
        intent.putExtra("FilterRangeFk", str5);
        intent.putExtra("Connectivity", h1Var.h());
        return intent;
    }

    public static Intent g(h1 h1Var, d4.k kVar) {
        Intent intent = new Intent();
        intent.setClass(h1Var, FiltersActivity.class);
        u(intent);
        f1.m(intent, "DataSource", e3.b0.class, kVar.getDefinition());
        f1.m(intent, "GxUri", s3.a.class, kVar.l().e());
        intent.putExtra("DataSourceId", kVar.getId());
        intent.putExtra("FiltersFK", kVar.l().b());
        intent.putExtra("Connectivity", h1Var.h());
        return intent;
    }

    public static Intent h(h1 h1Var, e3.h0 h0Var, List list, short s10, Map map) {
        Intent intent = new Intent();
        v(intent, h1Var, h1Var.h(), h0Var, list, s10, map);
        return intent;
    }

    public static Intent i(Context context, String str) {
        Intent intent = new Intent();
        intent.setClass(context, WebViewActivity.class);
        intent.putExtra(HttpHeaders.LINK, str);
        intent.putExtra("ShareSession", true);
        return intent;
    }

    public static Intent j(Activity activity, String str, i4.e eVar, boolean z10, int i10) {
        Class<?> e10 = u3.g0.f34466k.e();
        if (e10 == null) {
            return null;
        }
        Intent intent = new Intent();
        intent.setClass(activity, e10);
        String k10 = u3.g0.f34466k.k();
        w(intent, str, eVar, z10, i10, k10 != null && k10.equalsIgnoreCase("MAPS_GOOGLE_V2"));
        return intent;
    }

    public static Intent k(e3.h0 h0Var, Activity activity, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra("IsStartupActivity", true);
        if (h0Var instanceof e3.g) {
            intent.setClass(activity.getApplicationContext(), GenexusActivity.class);
            intent.putExtra("DashBoardMetadata", h0Var.getName());
        } else {
            if (!(h0Var instanceof e3.c0)) {
                throw new IllegalArgumentException(String.format("%s is not a valid main view definition.", h0Var.Y()));
            }
            v(intent, activity.getApplicationContext(), h0Var.h0(), h0Var, Collections.emptyList(), (short) 0, null);
        }
        if (z10 && !u3.g0.f34456a.n()) {
            e3.f0 s10 = u3.g0.f34456a.getDefinition().s(u3.g0.f34456a.get().e());
            intent.setFlags(((s10 instanceof e3.x0) || s(s10)) ? 268468224 : 335544320);
        }
        return intent;
    }

    public static Intent l(Context context, String str, boolean z10, boolean z11, f3.h hVar, int i10, float f10) {
        Intent intent = new Intent();
        intent.setClass(context, VideoViewActivity.class);
        u(intent);
        if (!str.contains("://") && !n2.k(str)) {
            str = u3.g0.f34456a.get().f27247h.i(str);
        }
        intent.putExtra(HttpHeaders.LINK, str);
        intent.putExtra("ShowButtons", z10);
        intent.putExtra("AutoPlay", z11);
        intent.putExtra("PlaybackRate", f10);
        if (hVar != null) {
            intent.putExtra("Orientation", hVar.toString());
        }
        if (i10 != 0) {
            intent.putExtra("CurrentPosition", i10);
        }
        return intent;
    }

    public static Intent m(Context context) {
        Intent intent = new Intent();
        intent.setClass(context, StartupActivity.class);
        return intent;
    }

    public static Intent n(Context context, String str) {
        Intent m10 = m(context);
        m10.putExtra("ServerURL", str);
        return m10;
    }

    public static Intent o(Context context) {
        Intent m10 = m(context);
        m10.putExtra("ReloadMetadata", true);
        m10.setFlags(268468224);
        return m10;
    }

    public static Intent p(Context context, String str) {
        Intent l10 = l(context, str, true, true, null, 0, 100.0f);
        l10.putExtra("IsAudio", true);
        l10.putExtra("ShowButtons", true);
        return l10;
    }

    public static Intent q(Context context, String str) {
        return l(context, str, true, true, null, 0, 100.0f);
    }

    public static Intent r(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
        intent.putExtra(HttpHeaders.LINK, str);
        u(intent);
        return intent;
    }

    private static boolean s(e3.f0 f0Var) {
        if (f0Var instanceof e3.g) {
            return ((e3.g) f0Var).k().equalsIgnoreCase("Tabs") || x3.n.f() == 3;
        }
        return false;
    }

    public static Intent t(Context context, Uri uri) {
        c.a aVar = new c.a();
        aVar.b(true);
        Integer r10 = n5.t.r(context, i2.q.f29050g);
        if (r10 != null) {
            aVar.c(r10.intValue());
        }
        Intent intent = aVar.a().f32061a;
        intent.setData(uri);
        return intent;
    }

    public static void u(Intent intent) {
        intent.setFlags(524288);
    }

    static void v(Intent intent, Context context, f3.b bVar, e3.h0 h0Var, List list, short s10, Map map) {
        intent.setClass(context, GenexusActivity.class);
        intent.putExtra("com.artech.activities.ActivityLauncher.ObjectName", h0Var.Y());
        intent.putExtra("DataView", h0Var.getName());
        intent.putExtra("Mode", s10);
        intent.putExtra("Connectivity", bVar);
        e5.b.i(intent, e5.b.a(h0Var, s10));
        f1.j(intent, "Parameters", list);
        f1.l(intent, "BCFieldParameters", map);
    }

    public static void w(Intent intent, String str, i4.e eVar, boolean z10, int i10, boolean z11) {
        intent.putExtra("showMyLocation", z10);
        intent.putExtra("autocompleteEnabled", z11);
        intent.putExtra("mapType", eVar.b());
        if (x3.v.d(str)) {
            intent.putExtra(FirebaseAnalytics.Param.LOCATION, str);
        }
        if (i10 != 0) {
            intent.putExtra("mapZoom", i10);
        }
    }
}
