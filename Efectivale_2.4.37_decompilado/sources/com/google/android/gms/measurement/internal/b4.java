package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import l1.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b4 extends q5 {

    /* renamed from: x, reason: collision with root package name */
    static final Pair f8114x = new Pair("", 0L);

    /* renamed from: c, reason: collision with root package name */
    private SharedPreferences f8115c;

    /* renamed from: d, reason: collision with root package name */
    public z3 f8116d;

    /* renamed from: e, reason: collision with root package name */
    public final w3 f8117e;

    /* renamed from: f, reason: collision with root package name */
    public final w3 f8118f;

    /* renamed from: g, reason: collision with root package name */
    public final a4 f8119g;

    /* renamed from: h, reason: collision with root package name */
    private String f8120h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8121i;

    /* renamed from: j, reason: collision with root package name */
    private long f8122j;

    /* renamed from: k, reason: collision with root package name */
    public final w3 f8123k;

    /* renamed from: l, reason: collision with root package name */
    public final u3 f8124l;

    /* renamed from: m, reason: collision with root package name */
    public final a4 f8125m;

    /* renamed from: n, reason: collision with root package name */
    public final u3 f8126n;

    /* renamed from: o, reason: collision with root package name */
    public final w3 f8127o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8128p;

    /* renamed from: q, reason: collision with root package name */
    public final u3 f8129q;

    /* renamed from: r, reason: collision with root package name */
    public final u3 f8130r;

    /* renamed from: s, reason: collision with root package name */
    public final w3 f8131s;

    /* renamed from: t, reason: collision with root package name */
    public final a4 f8132t;

    /* renamed from: u, reason: collision with root package name */
    public final a4 f8133u;

    /* renamed from: v, reason: collision with root package name */
    public final w3 f8134v;

    /* renamed from: w, reason: collision with root package name */
    public final v3 f8135w;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b4(v4 v4Var) {
        super(v4Var);
        this.f8123k = new w3(this, "session_timeout", 1800000L);
        this.f8124l = new u3(this, "start_new_session", true);
        this.f8127o = new w3(this, "last_pause_time", 0L);
        this.f8125m = new a4(this, "non_personalized_ads", null);
        this.f8126n = new u3(this, "allow_remote_dynamite", false);
        this.f8117e = new w3(this, "first_open_time", 0L);
        this.f8118f = new w3(this, "app_install_time", 0L);
        this.f8119g = new a4(this, "app_instance_id", null);
        this.f8129q = new u3(this, "app_backgrounded", false);
        this.f8130r = new u3(this, "deep_link_retrieval_complete", false);
        this.f8131s = new w3(this, "deep_link_retrieval_attempts", 0L);
        this.f8132t = new a4(this, "firebase_feature_rollouts", null);
        this.f8133u = new a4(this, "deferred_attribution_cache", null);
        this.f8134v = new w3(this, "deferred_attribution_cache_timestamp", 0L);
        this.f8135w = new v3(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.q5
    protected final void i() {
        SharedPreferences sharedPreferences = this.f8546a.f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f8115c = sharedPreferences;
        boolean z6 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f8128p = z6;
        if (!z6) {
            SharedPreferences.Editor edit = this.f8115c.edit();
            edit.putBoolean("has_been_opened", true);
            edit.apply();
        }
        this.f8546a.z();
        this.f8116d = new z3(this, "health_monitor", Math.max(0L, ((Long) b3.f8068d.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.q5
    protected final boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final SharedPreferences o() {
        h();
        k();
        t1.e.m(this.f8115c);
        return this.f8115c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Pair p(String str) {
        h();
        long b7 = this.f8546a.c().b();
        String str2 = this.f8120h;
        if (str2 != null && b7 < this.f8122j) {
            return new Pair(str2, Boolean.valueOf(this.f8121i));
        }
        this.f8122j = b7 + this.f8546a.z().r(str, b3.f8066c);
        l1.a.b(true);
        try {
            a.C0150a a7 = l1.a.a(this.f8546a.f());
            this.f8120h = "";
            String a8 = a7.a();
            if (a8 != null) {
                this.f8120h = a8;
            }
            this.f8121i = a7.b();
        } catch (Exception e6) {
            this.f8546a.b().q().b("Unable to get advertising id", e6);
            this.f8120h = "";
        }
        l1.a.b(false);
        return new Pair(this.f8120h, Boolean.valueOf(this.f8121i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final h q() {
        h();
        return h.b(o().getString("consent_settings", "G1"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Boolean r() {
        h();
        if (o().contains("measurement_enabled")) {
            return Boolean.valueOf(o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void s(Boolean bool) {
        h();
        SharedPreferences.Editor edit = o().edit();
        if (bool != null) {
            edit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            edit.remove("measurement_enabled");
        }
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void t(boolean z6) {
        h();
        this.f8546a.b().v().b("App measurement setting deferred collection", Boolean.valueOf(z6));
        SharedPreferences.Editor edit = o().edit();
        edit.putBoolean("deferred_analytics_collection", z6);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean u() {
        SharedPreferences sharedPreferences = this.f8115c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean v(long j6) {
        if (j6 - this.f8123k.a() > this.f8127o.a()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean w(int i6) {
        return h.j(i6, o().getInt("consent_source", 100));
    }
}
