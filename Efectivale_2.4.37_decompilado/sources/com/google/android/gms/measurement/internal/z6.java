package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zznv;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.internal.measurement.zzoz;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class z6 extends x3 {

    /* renamed from: c, reason: collision with root package name */
    protected y6 f8866c;

    /* renamed from: d, reason: collision with root package name */
    private zzgy f8867d;

    /* renamed from: e, reason: collision with root package name */
    private final Set f8868e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8869f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicReference f8870g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f8871h;

    /* renamed from: i, reason: collision with root package name */
    private h f8872i;

    /* renamed from: j, reason: collision with root package name */
    private int f8873j;

    /* renamed from: k, reason: collision with root package name */
    private final AtomicLong f8874k;

    /* renamed from: l, reason: collision with root package name */
    private long f8875l;

    /* renamed from: m, reason: collision with root package name */
    private int f8876m;

    /* renamed from: n, reason: collision with root package name */
    final ha f8877n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f8878o;

    /* renamed from: p, reason: collision with root package name */
    private final zzlg f8879p;

    /* JADX INFO: Access modifiers changed from: protected */
    public z6(v4 v4Var) {
        super(v4Var);
        this.f8868e = new CopyOnWriteArraySet();
        this.f8871h = new Object();
        this.f8878o = true;
        this.f8879p = new m6(this);
        this.f8870g = new AtomicReference();
        this.f8872i = new h(null, null);
        this.f8873j = 100;
        this.f8875l = -1L;
        this.f8876m = 100;
        this.f8874k = new AtomicLong(0L);
        this.f8877n = new ha(v4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(Boolean bool, boolean z6) {
        h();
        i();
        this.f8546a.b().q().b("Setting app measurement enabled (FE)", bool);
        this.f8546a.F().s(bool);
        if (z6) {
            b4 F = this.f8546a.F();
            v4 v4Var = F.f8546a;
            F.h();
            SharedPreferences.Editor edit = F.o().edit();
            if (bool != null) {
                edit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit.remove("measurement_enabled_from_api");
            }
            edit.apply();
        }
        if (!this.f8546a.p() && (bool == null || bool.booleanValue())) {
            return;
        }
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        z6 z6Var;
        long j6;
        h();
        String a7 = this.f8546a.F().f8125m.a();
        if (a7 != null) {
            if ("unset".equals(a7)) {
                z6Var = this;
                z6Var.M("app", "_npa", null, this.f8546a.c().a());
            } else {
                z6Var = this;
                if (true != "true".equals(a7)) {
                    j6 = 0;
                } else {
                    j6 = 1;
                }
                z6Var.M("app", "_npa", Long.valueOf(j6), z6Var.f8546a.c().a());
            }
        } else {
            z6Var = this;
        }
        if (z6Var.f8546a.o() && z6Var.f8878o) {
            z6Var.f8546a.b().q().a("Recording app launch after enabling measurement for the first time (FE)");
            f0();
            zzoe.zzc();
            if (z6Var.f8546a.z().B(null, b3.f8073f0)) {
                z6Var.f8546a.M().f8195d.a();
            }
            z6Var.f8546a.a().z(new c6(this));
            return;
        }
        z6Var.f8546a.b().q().a("Updating Scion state (FE)");
        z6Var.f8546a.L().w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void b0(z6 z6Var, h hVar, h hVar2) {
        boolean z6;
        g[] gVarArr = {g.ANALYTICS_STORAGE, g.AD_STORAGE};
        int i6 = 0;
        while (true) {
            if (i6 < 2) {
                g gVar = gVarArr[i6];
                if (!hVar2.i(gVar) && hVar.i(gVar)) {
                    z6 = true;
                    break;
                }
                i6++;
            } else {
                z6 = false;
                break;
            }
        }
        boolean l6 = hVar.l(hVar2, g.ANALYTICS_STORAGE, g.AD_STORAGE);
        if (!z6 && !l6) {
            return;
        }
        z6Var.f8546a.B().v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void c0(z6 z6Var, h hVar, int i6, long j6, boolean z6, boolean z7) {
        z6Var.h();
        z6Var.i();
        if (j6 <= z6Var.f8875l && h.j(z6Var.f8876m, i6)) {
            z6Var.f8546a.b().u().b("Dropped out-of-date consent setting, proposed settings", hVar);
            return;
        }
        b4 F = z6Var.f8546a.F();
        v4 v4Var = F.f8546a;
        F.h();
        if (F.w(i6)) {
            SharedPreferences.Editor edit = F.o().edit();
            edit.putString("consent_settings", hVar.h());
            edit.putInt("consent_source", i6);
            edit.apply();
            z6Var.f8875l = j6;
            z6Var.f8876m = i6;
            z6Var.f8546a.L().t(z6);
            if (z7) {
                z6Var.f8546a.L().S(new AtomicReference());
                return;
            }
            return;
        }
        z6Var.f8546a.b().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i6));
    }

    protected final void A(String str, String str2, long j6, Bundle bundle, boolean z6, boolean z7, boolean z8, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i6 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i6 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i6];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i6] = new Bundle((Bundle) parcelable);
                        }
                        i6++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i6 < list.size()) {
                        Object obj2 = list.get(i6);
                        if (obj2 instanceof Bundle) {
                            list.set(i6, new Bundle((Bundle) obj2));
                        }
                        i6++;
                    }
                }
            }
        }
        this.f8546a.a().z(new e6(this, str, str2, j6, bundle2, z6, z7, z8, str3));
    }

    final void B(String str, String str2, long j6, Object obj) {
        this.f8546a.a().z(new f6(this, str, str2, obj, j6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void C(String str) {
        this.f8870g.set(str);
    }

    public final void D(Bundle bundle) {
        E(bundle, this.f8546a.c().a());
    }

    public final void E(Bundle bundle, long j6) {
        t1.e.m(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(OSOutcomeConstants.APP_ID))) {
            this.f8546a.b().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(OSOutcomeConstants.APP_ID);
        t1.e.m(bundle2);
        r5.a(bundle2, OSOutcomeConstants.APP_ID, String.class, null);
        r5.a(bundle2, "origin", String.class, null);
        r5.a(bundle2, "name", String.class, null);
        r5.a(bundle2, "value", Object.class, null);
        r5.a(bundle2, "trigger_event_name", String.class, null);
        r5.a(bundle2, "trigger_timeout", Long.class, 0L);
        r5.a(bundle2, "timed_out_event_name", String.class, null);
        r5.a(bundle2, "timed_out_event_params", Bundle.class, null);
        r5.a(bundle2, "triggered_event_name", String.class, null);
        r5.a(bundle2, "triggered_event_params", Bundle.class, null);
        r5.a(bundle2, "time_to_live", Long.class, 0L);
        r5.a(bundle2, "expired_event_name", String.class, null);
        r5.a(bundle2, "expired_event_params", Bundle.class, null);
        t1.e.g(bundle2.getString("name"));
        t1.e.g(bundle2.getString("origin"));
        t1.e.m(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j6);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.f8546a.N().n0(string) == 0) {
            if (this.f8546a.N().j0(string, obj) == 0) {
                Object p6 = this.f8546a.N().p(string, obj);
                if (p6 == null) {
                    this.f8546a.b().r().c("Unable to normalize conditional user property value", this.f8546a.D().f(string), obj);
                    return;
                }
                r5.b(bundle2, p6);
                long j7 = bundle2.getLong("trigger_timeout");
                if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
                    this.f8546a.z();
                    if (j7 > 15552000000L || j7 < 1) {
                        this.f8546a.b().r().c("Invalid conditional user property timeout", this.f8546a.D().f(string), Long.valueOf(j7));
                        return;
                    }
                }
                long j8 = bundle2.getLong("time_to_live");
                this.f8546a.z();
                if (j8 <= 15552000000L && j8 >= 1) {
                    this.f8546a.a().z(new h6(this, bundle2));
                    return;
                } else {
                    this.f8546a.b().r().c("Invalid conditional user property time to live", this.f8546a.D().f(string), Long.valueOf(j8));
                    return;
                }
            }
            this.f8546a.b().r().c("Invalid conditional user property value", this.f8546a.D().f(string), obj);
            return;
        }
        this.f8546a.b().r().b("Invalid conditional user property name", this.f8546a.D().f(string));
    }

    public final void F(Bundle bundle, int i6, long j6) {
        i();
        String g6 = h.g(bundle);
        if (g6 != null) {
            this.f8546a.b().x().b("Ignoring invalid consent setting", g6);
            this.f8546a.b().x().a("Valid consent values are 'granted', 'denied'");
        }
        G(h.a(bundle), i6, j6);
    }

    public final void G(h hVar, int i6, long j6) {
        h hVar2;
        boolean z6;
        boolean z7;
        h hVar3;
        int i7;
        boolean z8;
        i();
        if (i6 != -10 && hVar.e() == null && hVar.f() == null) {
            this.f8546a.b().x().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.f8871h) {
            try {
                hVar2 = this.f8872i;
                boolean z9 = false;
                if (h.j(i6, this.f8873j)) {
                    z6 = hVar.k(this.f8872i);
                    g gVar = g.ANALYTICS_STORAGE;
                    z7 = true;
                    if (hVar.i(gVar) && !this.f8872i.i(gVar)) {
                        z9 = true;
                    }
                    h d6 = hVar.d(this.f8872i);
                    this.f8872i = d6;
                    this.f8873j = i6;
                    boolean z10 = z9;
                    hVar3 = d6;
                    i7 = -10;
                    z8 = z10;
                } else {
                    z6 = false;
                    z7 = false;
                    hVar3 = hVar;
                    i7 = -10;
                    z8 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z7) {
            this.f8546a.b().u().b("Ignoring lower-priority consent settings, proposed settings", hVar3);
            return;
        }
        long andIncrement = this.f8874k.getAndIncrement();
        if (z6) {
            this.f8870g.set(null);
            this.f8546a.a().A(new s6(this, hVar3, j6, i6, andIncrement, z8, hVar2));
            return;
        }
        t6 t6Var = new t6(this, hVar3, i6, andIncrement, z8, hVar2);
        if (i6 != 30 && i6 != i7) {
            this.f8546a.a().z(t6Var);
        } else {
            this.f8546a.a().A(t6Var);
        }
    }

    public final void H(zzgy zzgyVar) {
        zzgy zzgyVar2;
        boolean z6;
        h();
        i();
        if (zzgyVar != null && zzgyVar != (zzgyVar2 = this.f8867d)) {
            if (zzgyVar2 == null) {
                z6 = true;
            } else {
                z6 = false;
            }
            t1.e.r(z6, "EventInterceptor already set.");
        }
        this.f8867d = zzgyVar;
    }

    public final void I(Boolean bool) {
        i();
        this.f8546a.a().z(new r6(this, bool));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void J(h hVar) {
        boolean z6;
        Boolean bool;
        h();
        if ((hVar.i(g.ANALYTICS_STORAGE) && hVar.i(g.AD_STORAGE)) || this.f8546a.L().A()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 != this.f8546a.p()) {
            this.f8546a.l(z6);
            b4 F = this.f8546a.F();
            v4 v4Var = F.f8546a;
            F.h();
            if (F.o().contains("measurement_enabled_from_api")) {
                bool = Boolean.valueOf(F.o().getBoolean("measurement_enabled_from_api", true));
            } else {
                bool = null;
            }
            if (!z6 || bool == null || bool.booleanValue()) {
                O(Boolean.valueOf(z6), false);
            }
        }
    }

    public final void K(String str, String str2, Object obj, boolean z6) {
        L("auto", "_ldl", obj, true, this.f8546a.c().a());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(String str, String str2, Object obj, boolean z6, long j6) {
        String str3;
        int i6;
        int i7;
        if (str == null) {
            str3 = "app";
        } else {
            str3 = str;
        }
        int i8 = 0;
        if (z6) {
            i7 = this.f8546a.N().n0(str2);
        } else {
            ba N = this.f8546a.N();
            if (N.R("user property", str2)) {
                if (!N.N("user property", u5.f8684a, null, str2)) {
                    i7 = 15;
                } else {
                    N.f8546a.z();
                    if (N.M("user property", 24, str2)) {
                        i6 = 0;
                        if (i6 != 0) {
                            ba N2 = this.f8546a.N();
                            this.f8546a.z();
                            String r6 = N2.r(str2, 24, true);
                            if (str2 != null) {
                                i8 = str2.length();
                            }
                            this.f8546a.N().B(this.f8879p, null, i6, "_ev", r6, i8);
                            return;
                        }
                        if (obj != null) {
                            int j02 = this.f8546a.N().j0(str2, obj);
                            if (j02 != 0) {
                                ba N3 = this.f8546a.N();
                                this.f8546a.z();
                                String r7 = N3.r(str2, 24, true);
                                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                                    i8 = obj.toString().length();
                                }
                                this.f8546a.N().B(this.f8879p, null, j02, "_ev", r7, i8);
                                return;
                            }
                            Object p6 = this.f8546a.N().p(str2, obj);
                            if (p6 != null) {
                                B(str3, str2, j6, p6);
                                return;
                            }
                            return;
                        }
                        B(str3, str2, j6, null);
                        return;
                    }
                }
            }
            i6 = 6;
            if (i6 != 0) {
            }
        }
        i6 = i7;
        if (i6 != 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(String str, String str2, Object obj, long j6) {
        String str3;
        Object obj2;
        long j7;
        t1.e.g(str);
        t1.e.g(str2);
        h();
        i();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = "false";
                    if (true != "false".equals(str4.toLowerCase(Locale.ENGLISH))) {
                        j7 = 0;
                    } else {
                        j7 = 1;
                    }
                    Long valueOf = Long.valueOf(j7);
                    a4 a4Var = this.f8546a.F().f8125m;
                    if (j7 == 1) {
                        str5 = "true";
                    }
                    a4Var.b(str5);
                    obj2 = valueOf;
                    str3 = "_npa";
                    if (!this.f8546a.o()) {
                        this.f8546a.b().v().a("User property not set since app measurement is disabled");
                        return;
                    } else {
                        if (!this.f8546a.r()) {
                            return;
                        }
                        this.f8546a.L().y(new zzlc(str3, j6, obj2, str));
                        return;
                    }
                }
            }
            if (obj == null) {
                this.f8546a.F().f8125m.b("unset");
                obj2 = obj;
                str3 = "_npa";
                if (!this.f8546a.o()) {
                }
            }
        }
        str3 = str2;
        obj2 = obj;
        if (!this.f8546a.o()) {
        }
    }

    public final void N(zzgz zzgzVar) {
        i();
        t1.e.m(zzgzVar);
        if (!this.f8868e.remove(zzgzVar)) {
            this.f8546a.b().w().a("OnEventListener had not been registered");
        }
    }

    public final int Q(String str) {
        t1.e.g(str);
        this.f8546a.z();
        return 25;
    }

    public final Boolean R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f8546a.a().r(atomicReference, 15000L, "boolean test flag value", new k6(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f8546a.a().r(atomicReference, 15000L, "double test flag value", new q6(this, atomicReference));
    }

    public final Integer T() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f8546a.a().r(atomicReference, 15000L, "int test flag value", new p6(this, atomicReference));
    }

    public final Long U() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f8546a.a().r(atomicReference, 15000L, "long test flag value", new o6(this, atomicReference));
    }

    public final String V() {
        return (String) this.f8870g.get();
    }

    public final String W() {
        f7 r6 = this.f8546a.K().r();
        if (r6 != null) {
            return r6.f8256b;
        }
        return null;
    }

    public final String X() {
        f7 r6 = this.f8546a.K().r();
        if (r6 != null) {
            return r6.f8255a;
        }
        return null;
    }

    public final String Y() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f8546a.a().r(atomicReference, 15000L, "String test flag value", new n6(this, atomicReference));
    }

    public final ArrayList Z(String str, String str2) {
        if (this.f8546a.a().C()) {
            this.f8546a.b().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        this.f8546a.d();
        if (c.a()) {
            this.f8546a.b().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f8546a.a().r(atomicReference, 5000L, "get conditional user properties", new j6(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list == null) {
            this.f8546a.b().r().b("Timed out waiting for get conditional user properties", null);
            return new ArrayList();
        }
        return ba.v(list);
    }

    public final Map a0(String str, String str2, boolean z6) {
        if (this.f8546a.a().C()) {
            this.f8546a.b().r().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        this.f8546a.d();
        if (c.a()) {
            this.f8546a.b().r().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f8546a.a().r(atomicReference, 5000L, "get user properties", new l6(this, atomicReference, null, str, str2, z6));
        List<zzlc> list = (List) atomicReference.get();
        if (list == null) {
            this.f8546a.b().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z6));
            return Collections.EMPTY_MAP;
        }
        k.a aVar = new k.a(list.size());
        for (zzlc zzlcVar : list) {
            Object t02 = zzlcVar.t0();
            if (t02 != null) {
                aVar.put(zzlcVar.f8905e, t02);
            }
        }
        return aVar;
    }

    public final void f0() {
        h();
        i();
        if (this.f8546a.r()) {
            if (this.f8546a.z().B(null, b3.Z)) {
                f z6 = this.f8546a.z();
                z6.f8546a.d();
                Boolean t6 = z6.t("google_analytics_deferred_deep_link_enabled");
                if (t6 != null && t6.booleanValue()) {
                    this.f8546a.b().q().a("Deferred Deep Link feature enabled.");
                    this.f8546a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.b6
                        @Override // java.lang.Runnable
                        public final void run() {
                            z6 z6Var = z6.this;
                            z6Var.h();
                            if (!z6Var.f8546a.F().f8130r.b()) {
                                long a7 = z6Var.f8546a.F().f8131s.a();
                                z6Var.f8546a.F().f8131s.b(1 + a7);
                                z6Var.f8546a.z();
                                if (a7 >= 5) {
                                    z6Var.f8546a.b().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                    z6Var.f8546a.F().f8130r.a(true);
                                    return;
                                } else {
                                    z6Var.f8546a.j();
                                    return;
                                }
                            }
                            z6Var.f8546a.b().q().a("Deferred Deep Link already retrieved. Not fetching again.");
                        }
                    });
                }
            }
            this.f8546a.L().O();
            this.f8878o = false;
            b4 F = this.f8546a.F();
            F.h();
            String string = F.o().getString("previous_os_version", null);
            F.f8546a.A().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = F.o().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                this.f8546a.A().k();
                if (!string.equals(str)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", string);
                    u("auto", "_ou", bundle);
                }
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.x3
    protected final boolean n() {
        return false;
    }

    public final void o(String str, String str2, Bundle bundle) {
        long a7 = this.f8546a.c().a();
        t1.e.g(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", a7);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.f8546a.a().z(new i6(this, bundle2));
    }

    public final void p() {
        if ((this.f8546a.f().getApplicationContext() instanceof Application) && this.f8866c != null) {
            ((Application) this.f8546a.f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f8866c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(Bundle bundle) {
        if (bundle == null) {
            this.f8546a.F().f8135w.b(new Bundle());
            return;
        }
        Bundle a7 = this.f8546a.F().f8135w.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.f8546a.N().U(obj)) {
                    this.f8546a.N().B(this.f8879p, null, 27, null, null, 0);
                }
                this.f8546a.b().x().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (ba.W(str)) {
                this.f8546a.b().x().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                a7.remove(str);
            } else {
                ba N = this.f8546a.N();
                this.f8546a.z();
                if (N.P("param", str, 100, obj)) {
                    this.f8546a.N().C(a7, str, obj);
                }
            }
        }
        this.f8546a.N();
        int m6 = this.f8546a.z().m();
        if (a7.size() > m6) {
            int i6 = 0;
            for (String str2 : new TreeSet(a7.keySet())) {
                i6++;
                if (i6 > m6) {
                    a7.remove(str2);
                }
            }
            this.f8546a.N().B(this.f8879p, null, 26, null, null, 0);
            this.f8546a.b().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.f8546a.F().f8135w.b(a7);
        this.f8546a.L().v(a7);
    }

    public final void r(String str, String str2, Bundle bundle) {
        s(str, str2, bundle, true, true, this.f8546a.c().a());
    }

    public final void s(String str, String str2, Bundle bundle, boolean z6, boolean z7, long j6) {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (str2 != "screen_view" && (str2 == null || !str2.equals("screen_view"))) {
            boolean z8 = true;
            if (z7 && this.f8867d != null && !ba.W(str2)) {
                z8 = false;
            }
            A(str3, str2, j6, bundle2, z7, z8, z6, null);
            return;
        }
        this.f8546a.K().E(bundle2, j6);
    }

    public final void t(String str, String str2, Bundle bundle, String str3) {
        v4.t();
        A("auto", str2, this.f8546a.c().a(), bundle, false, true, true, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void u(String str, String str2, Bundle bundle) {
        h();
        v(str, str2, this.f8546a.c().a(), bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v(String str, String str2, long j6, Bundle bundle) {
        h();
        boolean z6 = true;
        if (this.f8867d != null && !ba.W(str2)) {
            z6 = false;
        }
        w(str, str2, j6, bundle, true, z6, true, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public final void w(String str, String str2, long j6, Bundle bundle, boolean z6, boolean z7, boolean z8, String str3) {
        long j7;
        boolean z9;
        int i6;
        long j8;
        String str4;
        ArrayList arrayList;
        long j9;
        Bundle[] bundleArr;
        Class<?> cls;
        String str5 = str;
        t1.e.g(str5);
        t1.e.m(bundle);
        h();
        i();
        if (this.f8546a.o()) {
            List u6 = this.f8546a.B().u();
            if (u6 != null && !u6.contains(str2)) {
                this.f8546a.b().q().c("Dropping non-safelisted event. event name, origin", str2, str5);
                return;
            }
            if (!this.f8869f) {
                this.f8869f = true;
                try {
                    if (!this.f8546a.s()) {
                        cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f8546a.f().getClassLoader());
                    } else {
                        cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                    }
                    try {
                        cls.getDeclaredMethod("initialize", Context.class).invoke(null, this.f8546a.f());
                    } catch (Exception e6) {
                        this.f8546a.b().w().b("Failed to invoke Tag Manager's initialize() method", e6);
                    }
                } catch (ClassNotFoundException unused) {
                    this.f8546a.b().u().a("Tag Manager is not found and thus will not be used");
                }
            }
            if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
                this.f8546a.d();
                M("auto", "_lgclid", bundle.getString("gclid"), this.f8546a.c().a());
            }
            z6 z6Var = this;
            z6Var.f8546a.d();
            if (z6 && ba.a0(str2)) {
                z6Var.f8546a.N().z(bundle, z6Var.f8546a.F().f8135w.a());
            }
            if (!z8) {
                z6Var.f8546a.d();
                if (!"_iap".equals(str2)) {
                    ba N = z6Var.f8546a.N();
                    int i7 = 2;
                    if (N.R("event", str2)) {
                        if (N.N("event", s5.f8636a, s5.f8637b, str2)) {
                            N.f8546a.z();
                            if (N.M("event", 40, str2)) {
                                i7 = 0;
                            }
                        } else {
                            i7 = 13;
                        }
                    }
                    if (i7 != 0) {
                        z6Var.f8546a.b().s().b("Invalid public event name. Event will not be logged (FE)", z6Var.f8546a.D().d(str2));
                        ba N2 = z6Var.f8546a.N();
                        z6Var.f8546a.z();
                        z6Var.f8546a.N().B(z6Var.f8879p, null, i7, "_ev", N2.r(str2, 40, true), str2 != null ? str2.length() : 0);
                        return;
                    }
                }
            }
            z6Var.f8546a.d();
            f7 s6 = z6Var.f8546a.K().s(false);
            if (s6 != null && !bundle.containsKey("_sc")) {
                s6.f8258d = true;
            }
            ba.y(s6, bundle, z6 && !z8);
            boolean equals = "am".equals(str5);
            boolean W = ba.W(str2);
            if (!z6 || z6Var.f8867d == null || W) {
                j7 = j6;
                z9 = equals;
            } else {
                if (!equals) {
                    z6Var.f8546a.b().q().c("Passing event to registered event handler (FE)", z6Var.f8546a.D().d(str2), z6Var.f8546a.D().b(bundle));
                    t1.e.m(z6Var.f8867d);
                    z6Var.f8867d.a(str5, str2, bundle, j6);
                    return;
                }
                j7 = j6;
                z9 = true;
            }
            if (z6Var.f8546a.r()) {
                int k02 = z6Var.f8546a.N().k0(str2);
                if (k02 != 0) {
                    z6Var.f8546a.b().s().b("Invalid event name. Event will not be logged (FE)", z6Var.f8546a.D().d(str2));
                    ba N3 = z6Var.f8546a.N();
                    z6Var.f8546a.z();
                    z6Var.f8546a.N().B(z6Var.f8879p, str3, k02, "_ev", N3.r(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
                Bundle v02 = z6Var.f8546a.N().v0(str3, str2, bundle, a2.e.b("_o", "_sn", "_sc", "_si"), z8);
                t1.e.m(v02);
                z6Var.f8546a.d();
                if (z6Var.f8546a.K().s(false) == null || !"_ae".equals(str2)) {
                    i6 = 0;
                    j8 = 0;
                } else {
                    b9 b9Var = z6Var.f8546a.M().f8196e;
                    j8 = 0;
                    long b7 = b9Var.f8150d.f8546a.c().b();
                    i6 = 0;
                    long j10 = b7 - b9Var.f8148b;
                    b9Var.f8148b = b7;
                    if (j10 > 0) {
                        z6Var.f8546a.N().w(v02, j10);
                    }
                }
                zznv.zzc();
                if (z6Var.f8546a.z().B(null, b3.f8071e0)) {
                    if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                        ba N4 = z6Var.f8546a.N();
                        String string = v02.getString("_ffr");
                        if (a2.o.a(string)) {
                            string = null;
                        } else if (string != null) {
                            string = string.trim();
                        }
                        if (!aa.a(string, N4.f8546a.F().f8132t.a())) {
                            N4.f8546a.F().f8132t.b(string);
                        } else {
                            N4.f8546a.b().q().a("Not logging duplicate session_start_with_rollout event");
                            return;
                        }
                    } else if ("_ae".equals(str2)) {
                        String a7 = z6Var.f8546a.N().f8546a.F().f8132t.a();
                        if (!TextUtils.isEmpty(a7)) {
                            v02.putString("_ffr", a7);
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(v02);
                if (z6Var.f8546a.F().f8127o.a() > j8 && z6Var.f8546a.F().v(j7) && z6Var.f8546a.F().f8129q.b()) {
                    z6Var.f8546a.b().v().a("Current session is expired, remove the session number, ID, and engagement time");
                    str4 = "_ae";
                    arrayList = arrayList2;
                    j9 = j8;
                    M("auto", "_sid", null, z6Var.f8546a.c().a());
                    M("auto", "_sno", null, this.f8546a.c().a());
                    M("auto", "_se", null, this.f8546a.c().a());
                    z6Var = this;
                } else {
                    str4 = "_ae";
                    arrayList = arrayList2;
                    j9 = j8;
                }
                if (v02.getLong("extend_session", j9) == 1) {
                    z6Var.f8546a.b().v().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                    z6Var.f8546a.M().f8195d.b(j7, true);
                }
                ArrayList arrayList3 = new ArrayList(v02.keySet());
                Collections.sort(arrayList3);
                int size = arrayList3.size();
                for (int i8 = i6; i8 < size; i8++) {
                    String str6 = (String) arrayList3.get(i8);
                    if (str6 != null) {
                        z6Var.f8546a.N();
                        Object obj = v02.get(str6);
                        if (obj instanceof Bundle) {
                            bundleArr = new Bundle[1];
                            bundleArr[i6] = (Bundle) obj;
                        } else if (obj instanceof Parcelable[]) {
                            Parcelable[] parcelableArr = (Parcelable[]) obj;
                            bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                        } else if (obj instanceof ArrayList) {
                            ArrayList arrayList4 = (ArrayList) obj;
                            bundleArr = (Bundle[]) arrayList4.toArray(new Bundle[arrayList4.size()]);
                        } else {
                            bundleArr = null;
                        }
                        if (bundleArr != null) {
                            v02.putParcelableArray(str6, bundleArr);
                        }
                    }
                }
                int i9 = i6;
                while (i9 < arrayList.size()) {
                    ArrayList arrayList5 = arrayList;
                    Bundle bundle2 = (Bundle) arrayList5.get(i9);
                    String str7 = i9 != 0 ? "_ep" : str2;
                    bundle2.putString("_o", str5);
                    if (z7) {
                        bundle2 = z6Var.f8546a.N().u0(bundle2);
                    }
                    String str8 = str5;
                    Bundle bundle3 = bundle2;
                    z6Var.f8546a.L().o(new zzaw(str7, new zzau(bundle2), str8, j7), str3);
                    if (!z9) {
                        Iterator it = z6Var.f8868e.iterator();
                        while (it.hasNext()) {
                            ((zzgz) it.next()).a(str, str2, new Bundle(bundle3), j6);
                        }
                    }
                    i9++;
                    str5 = str;
                    j7 = j6;
                    arrayList = arrayList5;
                }
                z6Var.f8546a.d();
                if (z6Var.f8546a.K().s(i6) == null || !str4.equals(str2)) {
                    return;
                }
                z6Var.f8546a.M().f8196e.d(true, true, z6Var.f8546a.c().b());
                return;
            }
            return;
        }
        this.f8546a.b().q().a("Event not sent since app measurement is disabled");
    }

    public final void x(zzgz zzgzVar) {
        i();
        t1.e.m(zzgzVar);
        if (!this.f8868e.add(zzgzVar)) {
            this.f8546a.b().w().a("OnEventListener already registered");
        }
    }

    public final void y(long j6) {
        this.f8870g.set(null);
        this.f8546a.a().z(new g6(this, j6));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void z(long j6, boolean z6) {
        h();
        i();
        this.f8546a.b().q().a("Resetting analytics data (FE)");
        d9 M = this.f8546a.M();
        M.h();
        M.f8196e.a();
        zzoz.zzc();
        if (this.f8546a.z().B(null, b3.f8103u0)) {
            this.f8546a.B().v();
        }
        boolean o6 = this.f8546a.o();
        b4 F = this.f8546a.F();
        F.f8117e.b(j6);
        if (!TextUtils.isEmpty(F.f8546a.F().f8132t.a())) {
            F.f8132t.b(null);
        }
        zzoe.zzc();
        f z7 = F.f8546a.z();
        a3 a3Var = b3.f8073f0;
        if (z7.B(null, a3Var)) {
            F.f8127o.b(0L);
        }
        if (!F.f8546a.z().E()) {
            F.t(!o6);
        }
        F.f8133u.b(null);
        F.f8134v.b(0L);
        F.f8135w.b(null);
        if (z6) {
            this.f8546a.L().q();
        }
        zzoe.zzc();
        if (this.f8546a.z().B(null, a3Var)) {
            this.f8546a.M().f8195d.a();
        }
        this.f8878o = !o6;
    }
}
