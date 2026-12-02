package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzcl;
import com.google.android.gms.internal.measurement.zzia;
import com.google.android.gms.internal.measurement.zznv;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v4 implements zzgt {
    private static volatile v4 H;
    private volatile Boolean A;
    protected Boolean B;
    protected Boolean C;
    private volatile boolean D;
    private int E;
    final long G;

    /* renamed from: a, reason: collision with root package name */
    private final Context f8731a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8732b;

    /* renamed from: c, reason: collision with root package name */
    private final String f8733c;

    /* renamed from: d, reason: collision with root package name */
    private final String f8734d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f8735e;

    /* renamed from: f, reason: collision with root package name */
    private final c f8736f;

    /* renamed from: g, reason: collision with root package name */
    private final f f8737g;

    /* renamed from: h, reason: collision with root package name */
    private final b4 f8738h;

    /* renamed from: i, reason: collision with root package name */
    private final m3 f8739i;

    /* renamed from: j, reason: collision with root package name */
    private final s4 f8740j;

    /* renamed from: k, reason: collision with root package name */
    private final d9 f8741k;

    /* renamed from: l, reason: collision with root package name */
    private final ba f8742l;

    /* renamed from: m, reason: collision with root package name */
    private final h3 f8743m;

    /* renamed from: n, reason: collision with root package name */
    private final Clock f8744n;

    /* renamed from: o, reason: collision with root package name */
    private final n7 f8745o;

    /* renamed from: p, reason: collision with root package name */
    private final z6 f8746p;

    /* renamed from: q, reason: collision with root package name */
    private final z1 f8747q;

    /* renamed from: r, reason: collision with root package name */
    private final c7 f8748r;

    /* renamed from: s, reason: collision with root package name */
    private final String f8749s;

    /* renamed from: t, reason: collision with root package name */
    private g3 f8750t;

    /* renamed from: u, reason: collision with root package name */
    private n8 f8751u;

    /* renamed from: v, reason: collision with root package name */
    private p f8752v;

    /* renamed from: w, reason: collision with root package name */
    private e3 f8753w;

    /* renamed from: y, reason: collision with root package name */
    private Boolean f8755y;

    /* renamed from: z, reason: collision with root package name */
    private long f8756z;

    /* renamed from: x, reason: collision with root package name */
    private boolean f8754x = false;
    private final AtomicInteger F = new AtomicInteger(0);

    v4(x5 x5Var) {
        long a7;
        Bundle bundle;
        t1.e.m(x5Var);
        Context context = x5Var.f8822a;
        c cVar = new c(context);
        this.f8736f = cVar;
        x2.f8820a = cVar;
        this.f8731a = context;
        this.f8732b = x5Var.f8823b;
        this.f8733c = x5Var.f8824c;
        this.f8734d = x5Var.f8825d;
        this.f8735e = x5Var.f8829h;
        this.A = x5Var.f8826e;
        this.f8749s = x5Var.f8831j;
        this.D = true;
        zzcl zzclVar = x5Var.f8828g;
        if (zzclVar != null && (bundle = zzclVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzclVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        zzia.zze(context);
        Clock c7 = a2.g.c();
        this.f8744n = c7;
        Long l6 = x5Var.f8830i;
        if (l6 != null) {
            a7 = l6.longValue();
        } else {
            a7 = c7.a();
        }
        this.G = a7;
        this.f8737g = new f(this);
        b4 b4Var = new b4(this);
        b4Var.l();
        this.f8738h = b4Var;
        m3 m3Var = new m3(this);
        m3Var.l();
        this.f8739i = m3Var;
        ba baVar = new ba(this);
        baVar.l();
        this.f8742l = baVar;
        this.f8743m = new h3(new w5(x5Var, this));
        this.f8747q = new z1(this);
        n7 n7Var = new n7(this);
        n7Var.j();
        this.f8745o = n7Var;
        z6 z6Var = new z6(this);
        z6Var.j();
        this.f8746p = z6Var;
        d9 d9Var = new d9(this);
        d9Var.j();
        this.f8741k = d9Var;
        c7 c7Var = new c7(this);
        c7Var.l();
        this.f8748r = c7Var;
        s4 s4Var = new s4(this);
        s4Var.l();
        this.f8740j = s4Var;
        zzcl zzclVar2 = x5Var.f8828g;
        boolean z6 = zzclVar2 == null || zzclVar2.zzb == 0;
        if (context.getApplicationContext() instanceof Application) {
            z6 I = I();
            if (I.f8546a.f8731a.getApplicationContext() instanceof Application) {
                Application application = (Application) I.f8546a.f8731a.getApplicationContext();
                if (I.f8866c == null) {
                    I.f8866c = new y6(I, null);
                }
                if (z6) {
                    application.unregisterActivityLifecycleCallbacks(I.f8866c);
                    application.registerActivityLifecycleCallbacks(I.f8866c);
                    I.f8546a.b().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            b().w().a("Application context is not an Application");
        }
        s4Var.z(new u4(this, x5Var));
    }

    public static v4 H(Context context, zzcl zzclVar, Long l6) {
        Bundle bundle;
        if (zzclVar != null && (zzclVar.zze == null || zzclVar.zzf == null)) {
            zzclVar = new zzcl(zzclVar.zza, zzclVar.zzb, zzclVar.zzc, zzclVar.zzd, null, null, zzclVar.zzg, null);
        }
        t1.e.m(context);
        t1.e.m(context.getApplicationContext());
        if (H == null) {
            synchronized (v4.class) {
                try {
                    if (H == null) {
                        H = new v4(new x5(context, zzclVar, l6));
                    }
                } finally {
                }
            }
        } else if (zzclVar != null && (bundle = zzclVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            t1.e.m(H);
            H.A = Boolean.valueOf(zzclVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        t1.e.m(H);
        return H;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void e(v4 v4Var, x5 x5Var) {
        v4Var.a().h();
        v4Var.f8737g.w();
        p pVar = new p(v4Var);
        pVar.l();
        v4Var.f8752v = pVar;
        e3 e3Var = new e3(v4Var, x5Var.f8827f);
        e3Var.j();
        v4Var.f8753w = e3Var;
        g3 g3Var = new g3(v4Var);
        g3Var.j();
        v4Var.f8750t = g3Var;
        n8 n8Var = new n8(v4Var);
        n8Var.j();
        v4Var.f8751u = n8Var;
        v4Var.f8742l.m();
        v4Var.f8738h.m();
        v4Var.f8753w.k();
        k3 u6 = v4Var.b().u();
        v4Var.f8737g.q();
        u6.b("App measurement initialized, version", 73000L);
        v4Var.b().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String s6 = e3Var.s();
        if (TextUtils.isEmpty(v4Var.f8732b)) {
            if (v4Var.N().T(s6)) {
                v4Var.b().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                v4Var.b().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(s6)));
            }
        }
        v4Var.b().q().a("Debug-level message logging enabled");
        if (v4Var.E != v4Var.F.get()) {
            v4Var.b().r().c("Not all components initialized", Integer.valueOf(v4Var.E), Integer.valueOf(v4Var.F.get()));
        }
        v4Var.f8754x = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void u(p5 p5Var) {
        if (p5Var != null) {
        } else {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void v(x3 x3Var) {
        if (x3Var != null) {
            if (x3Var.m()) {
                return;
            } else {
                throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(x3Var.getClass())));
            }
        }
        throw new IllegalStateException("Component not created");
    }

    private static final void w(q5 q5Var) {
        if (q5Var != null) {
            if (q5Var.n()) {
                return;
            } else {
                throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(q5Var.getClass())));
            }
        }
        throw new IllegalStateException("Component not created");
    }

    public final p A() {
        w(this.f8752v);
        return this.f8752v;
    }

    public final e3 B() {
        v(this.f8753w);
        return this.f8753w;
    }

    public final g3 C() {
        v(this.f8750t);
        return this.f8750t;
    }

    public final h3 D() {
        return this.f8743m;
    }

    public final m3 E() {
        m3 m3Var = this.f8739i;
        if (m3Var != null && m3Var.n()) {
            return m3Var;
        }
        return null;
    }

    public final b4 F() {
        u(this.f8738h);
        return this.f8738h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final s4 G() {
        return this.f8740j;
    }

    public final z6 I() {
        v(this.f8746p);
        return this.f8746p;
    }

    public final c7 J() {
        w(this.f8748r);
        return this.f8748r;
    }

    public final n7 K() {
        v(this.f8745o);
        return this.f8745o;
    }

    public final n8 L() {
        v(this.f8751u);
        return this.f8751u;
    }

    public final d9 M() {
        v(this.f8741k);
        return this.f8741k;
    }

    public final ba N() {
        u(this.f8742l);
        return this.f8742l;
    }

    public final String O() {
        return this.f8732b;
    }

    public final String P() {
        return this.f8733c;
    }

    public final String Q() {
        return this.f8734d;
    }

    public final String R() {
        return this.f8749s;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final s4 a() {
        w(this.f8740j);
        return this.f8740j;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final m3 b() {
        w(this.f8739i);
        return this.f8739i;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final Clock c() {
        return this.f8744n;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final c d() {
        return this.f8736f;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final Context f() {
        return this.f8731a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g() {
        this.F.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, int i6, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> queryIntentActivities;
        if (i6 != 200 && i6 != 204) {
            if (i6 == 304) {
                i6 = 304;
            }
            b().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i6), th);
        }
        if (th == null) {
            F().f8130r.a(true);
            if (bArr != null && bArr.length != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String optString = jSONObject.optString("deeplink", "");
                    String optString2 = jSONObject.optString("gclid", "");
                    double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                    if (TextUtils.isEmpty(optString)) {
                        b().q().a("Deferred Deep Link is empty.");
                        return;
                    }
                    ba N = N();
                    v4 v4Var = N.f8546a;
                    if (!TextUtils.isEmpty(optString) && (queryIntentActivities = N.f8546a.f8731a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0)) != null && !queryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", optString2);
                        bundle.putString("_cis", "ddp");
                        this.f8746p.u("auto", "_cmp", bundle);
                        ba N2 = N();
                        if (!TextUtils.isEmpty(optString)) {
                            try {
                                SharedPreferences.Editor edit = N2.f8546a.f8731a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                edit.putString("deeplink", optString);
                                edit.putLong("timestamp", Double.doubleToRawLongBits(optDouble));
                                if (edit.commit()) {
                                    N2.f8546a.f8731a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                    return;
                                }
                                return;
                            } catch (RuntimeException e6) {
                                N2.f8546a.b().r().b("Failed to persist Deferred Deep Link. exception", e6);
                                return;
                            }
                        }
                        return;
                    }
                    b().w().c("Deferred Deep Link validation failed. gclid, deep link", optString2, optString);
                    return;
                } catch (JSONException e7) {
                    b().r().b("Failed to parse the Deferred Deep Link response. exception", e7);
                    return;
                }
            }
            b().q().a("Deferred Deep Link response empty.");
            return;
        }
        b().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i6), th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i() {
        this.E++;
    }

    public final void j() {
        a().h();
        w(J());
        String s6 = B().s();
        Pair p6 = F().p(s6);
        if (this.f8737g.A() && !((Boolean) p6.second).booleanValue() && !TextUtils.isEmpty((CharSequence) p6.first)) {
            c7 J = J();
            J.k();
            ConnectivityManager connectivityManager = (ConnectivityManager) J.f8546a.f8731a.getSystemService("connectivity");
            NetworkInfo networkInfo = null;
            if (connectivityManager != null) {
                try {
                    networkInfo = connectivityManager.getActiveNetworkInfo();
                } catch (SecurityException unused) {
                }
            }
            if (networkInfo != null && networkInfo.isConnected()) {
                ba N = N();
                B().f8546a.f8737g.q();
                URL s7 = N.s(73000L, s6, (String) p6.first, F().f8131s.a() - 1);
                if (s7 != null) {
                    c7 J2 = J();
                    t4 t4Var = new t4(this);
                    J2.h();
                    J2.k();
                    t1.e.m(s7);
                    t1.e.m(t4Var);
                    J2.f8546a.a().y(new b7(J2, s6, s7, null, null, t4Var, null));
                    return;
                }
                return;
            }
            b().w().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        b().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k(boolean z6) {
        this.A = Boolean.valueOf(z6);
    }

    public final void l(boolean z6) {
        a().h();
        this.D = z6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void m(zzcl zzclVar) {
        h hVar;
        a().h();
        h q6 = F().q();
        b4 F = F();
        v4 v4Var = F.f8546a;
        F.h();
        int i6 = 100;
        int i7 = F.o().getInt("consent_source", 100);
        f fVar = this.f8737g;
        v4 v4Var2 = fVar.f8546a;
        Boolean t6 = fVar.t("google_analytics_default_allow_ad_storage");
        f fVar2 = this.f8737g;
        v4 v4Var3 = fVar2.f8546a;
        Boolean t7 = fVar2.t("google_analytics_default_allow_analytics_storage");
        if ((t6 != null || t7 != null) && F().w(-10)) {
            hVar = new h(t6, t7);
            i6 = -10;
        } else {
            if (!TextUtils.isEmpty(B().t()) && (i7 == 0 || i7 == 30 || i7 == 10 || i7 == 30 || i7 == 30 || i7 == 40)) {
                I().G(h.f8294b, -10, this.G);
            } else if (TextUtils.isEmpty(B().t()) && zzclVar != null && zzclVar.zzg != null && F().w(30)) {
                hVar = h.a(zzclVar.zzg);
                if (!hVar.equals(h.f8294b)) {
                    i6 = 30;
                }
            }
            hVar = null;
        }
        if (hVar != null) {
            I().G(hVar, i6, this.G);
            q6 = hVar;
        }
        I().J(q6);
        if (F().f8117e.a() == 0) {
            b().v().b("Persisting first open", Long.valueOf(this.G));
            F().f8117e.b(this.G);
        }
        I().f8877n.c();
        if (!r()) {
            if (o()) {
                if (!N().S("android.permission.INTERNET")) {
                    b().r().a("App is missing INTERNET permission");
                }
                if (!N().S("android.permission.ACCESS_NETWORK_STATE")) {
                    b().r().a("App is missing ACCESS_NETWORK_STATE permission");
                }
                if (!c2.c.a(this.f8731a).f() && !this.f8737g.G()) {
                    if (!ba.Y(this.f8731a)) {
                        b().r().a("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!ba.Z(this.f8731a, false)) {
                        b().r().a("AppMeasurementService not registered/enabled");
                    }
                }
                b().r().a("Uploading is not possible. App measurement disabled");
            }
        } else {
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                ba N = N();
                String t8 = B().t();
                b4 F2 = F();
                F2.h();
                String string = F2.o().getString("gmp_app_id", null);
                String r6 = B().r();
                b4 F3 = F();
                F3.h();
                if (N.b0(t8, string, r6, F3.o().getString("admob_app_id", null))) {
                    b().u().a("Rechecking which service to use due to a GMP App Id change");
                    b4 F4 = F();
                    F4.h();
                    Boolean r7 = F4.r();
                    SharedPreferences.Editor edit = F4.o().edit();
                    edit.clear();
                    edit.apply();
                    if (r7 != null) {
                        F4.s(r7);
                    }
                    C().q();
                    this.f8751u.Q();
                    this.f8751u.P();
                    F().f8117e.b(this.G);
                    F().f8119g.b(null);
                }
                b4 F5 = F();
                String t9 = B().t();
                F5.h();
                SharedPreferences.Editor edit2 = F5.o().edit();
                edit2.putString("gmp_app_id", t9);
                edit2.apply();
                b4 F6 = F();
                String r8 = B().r();
                F6.h();
                SharedPreferences.Editor edit3 = F6.o().edit();
                edit3.putString("admob_app_id", r8);
                edit3.apply();
            }
            if (!F().q().i(g.ANALYTICS_STORAGE)) {
                F().f8119g.b(null);
            }
            I().C(F().f8119g.a());
            zznv.zzc();
            if (this.f8737g.B(null, b3.f8071e0)) {
                try {
                    N().f8546a.f8731a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().f8132t.a())) {
                        b().w().a("Remote config removed with active feature rollouts");
                        F().f8132t.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean o6 = o();
                if (!F().u() && !this.f8737g.E()) {
                    F().t(!o6);
                }
                if (o6) {
                    I().f0();
                }
                M().f8195d.a();
                L().S(new AtomicReference());
                L().v(F().f8135w.a());
            }
        }
        F().f8126n.a(true);
    }

    public final boolean n() {
        if (this.A != null && this.A.booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        if (x() == 0) {
            return true;
        }
        return false;
    }

    public final boolean p() {
        a().h();
        return this.D;
    }

    public final boolean q() {
        return TextUtils.isEmpty(this.f8732b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean r() {
        boolean z6;
        if (this.f8754x) {
            a().h();
            Boolean bool = this.f8755y;
            if (bool == null || this.f8756z == 0 || (!bool.booleanValue() && Math.abs(this.f8744n.b() - this.f8756z) > 1000)) {
                this.f8756z = this.f8744n.b();
                boolean z7 = true;
                if (N().S("android.permission.INTERNET") && N().S("android.permission.ACCESS_NETWORK_STATE") && (c2.c.a(this.f8731a).f() || this.f8737g.G() || (ba.Y(this.f8731a) && ba.Z(this.f8731a, false)))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Boolean valueOf = Boolean.valueOf(z6);
                this.f8755y = valueOf;
                if (valueOf.booleanValue()) {
                    if (!N().L(B().t(), B().r()) && TextUtils.isEmpty(B().r())) {
                        z7 = false;
                    }
                    this.f8755y = Boolean.valueOf(z7);
                }
            }
            return this.f8755y.booleanValue();
        }
        throw new IllegalStateException("AppMeasurement is not initialized");
    }

    public final boolean s() {
        return this.f8735e;
    }

    public final int x() {
        a().h();
        if (this.f8737g.E()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        a().h();
        if (!this.D) {
            return 8;
        }
        Boolean r6 = F().r();
        if (r6 != null) {
            if (r6.booleanValue()) {
                return 0;
            }
            return 3;
        }
        f fVar = this.f8737g;
        c cVar = fVar.f8546a.f8736f;
        Boolean t6 = fVar.t("firebase_analytics_collection_enabled");
        if (t6 != null) {
            if (t6.booleanValue()) {
                return 0;
            }
            return 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            if (bool2.booleanValue()) {
                return 0;
            }
            return 5;
        }
        if (this.A == null || this.A.booleanValue()) {
            return 0;
        }
        return 7;
    }

    public final z1 y() {
        z1 z1Var = this.f8747q;
        if (z1Var != null) {
            return z1Var;
        }
        throw new IllegalStateException("Component not created");
    }

    public final f z() {
        return this.f8737g;
    }
}
