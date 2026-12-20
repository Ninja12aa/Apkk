package S5;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.zzfg;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1042a3 extends W3 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Pair f7187x = new Pair("", 0L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f7188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f7189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Y2 f7190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final X2 f7191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z2 f7192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f7193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final X2 f7196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final V2 f7197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Z2 f7198m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final V2 f7199n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final X2 f7200o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final X2 f7201p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7202q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final V2 f7203r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final X2 f7204s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Z2 f7205t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Z2 f7206u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final X2 f7207v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final W2 f7208w;

    public C1042a3(C1178s3 c1178s3) {
        super(c1178s3);
        this.f7196k = new X2(this, "session_timeout", 1800000L);
        this.f7197l = new V2(this, "start_new_session", true);
        this.f7200o = new X2(this, "last_pause_time", 0L);
        this.f7201p = new X2(this, "session_id", 0L);
        this.f7198m = new Z2(this, "non_personalized_ads", null);
        new W2(this, "last_received_uri_timestamps_by_source", null);
        this.f7199n = new V2(this, "allow_remote_dynamite", false);
        this.f7191f = new X2(this, "first_open_time", 0L);
        new X2(this, "app_install_time", 0L);
        this.f7192g = new Z2(this, "app_instance_id", null);
        this.f7203r = new V2(this, "deep_link_retrieval_complete", false);
        this.f7204s = new X2(this, "deep_link_retrieval_attempts", 0L);
        this.f7205t = new Z2(this, "firebase_feature_rollouts", null);
        this.f7206u = new Z2(this, "deferred_attribution_cache", null);
        this.f7207v = new X2(this, "deferred_attribution_cache_timestamp", 0L);
        this.f7208w = new W2(this, "default_event_parameters", null);
    }

    @Override // S5.W3
    public final boolean h() {
        return true;
    }

    public final Pair k(String str) {
        g();
        if (!n().j(zzfg.AD_STORAGE)) {
            return new Pair("", Boolean.FALSE);
        }
        C1178s3 c1178s3 = this.f7124a;
        c1178s3.f7585k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = this.f7193h;
        if (str2 != null && jElapsedRealtime < this.f7195j) {
            return new Pair(str2, Boolean.valueOf(this.f7194i));
        }
        this.f7195j = c1178s3.f7578d.n(str, C1198v2.f7717b) + jElapsedRealtime;
        try {
            p148j5.a.C0371a c0371aA = p148j5.a.a(c1178s3.f7575a);
            this.f7193h = "";
            String str3 = c0371aA.f30541a;
            if (str3 != null) {
                this.f7193h = str3;
            }
            this.f7194i = c0371aA.f30542b;
        } catch (Exception e10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7002m.b(e10, "Unable to get advertising id");
            this.f7193h = "";
        }
        return new Pair(this.f7193h, Boolean.valueOf(this.f7194i));
    }

    public final SharedPreferences l() {
        g();
        i();
        C3247p.h(this.f7188c);
        return this.f7188c;
    }

    public final SharedPreferences m() {
        g();
        i();
        if (this.f7189d == null) {
            C1178s3 c1178s3 = this.f7124a;
            String strValueOf = String.valueOf(c1178s3.f7575a.getPackageName());
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            String strConcat = strValueOf.concat("_preferences");
            n10.f7003n.b(strConcat, "Default prefs file");
            this.f7189d = c1178s3.f7575a.getSharedPreferences(strConcat, 0);
        }
        return this.f7189d;
    }

    public final C1945x6 n() {
        g();
        return C1945x6.d(l().getInt("consent_source", 100), l().getString("consent_settings", "G1"));
    }

    public final void o(boolean z10) {
        g();
        N2 n10 = this.f7124a.f7580f;
        C1178s3.m(n10);
        n10.f7003n.b(Boolean.valueOf(z10), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = l().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z10);
        editorEdit.apply();
    }

    public final boolean p(long j10) {
        return j10 - this.f7196k.a() > this.f7200o.a();
    }
}
