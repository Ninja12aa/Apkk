package g3;

import C0.C0058o;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import e0.C1280c;

/* renamed from: g3.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1366g0 extends AbstractC1416x0 {

    /* renamed from: r0, reason: collision with root package name */
    public static final Pair f9557r0 = new Pair(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 0L);

    /* renamed from: U, reason: collision with root package name */
    public SharedPreferences f9558U;

    /* renamed from: V, reason: collision with root package name */
    public SharedPreferences f9559V;

    /* renamed from: W, reason: collision with root package name */
    public C1280c f9560W;

    /* renamed from: X, reason: collision with root package name */
    public final C1363f0 f9561X;

    /* renamed from: Y, reason: collision with root package name */
    public final K3.l f9562Y;

    /* renamed from: Z, reason: collision with root package name */
    public String f9563Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f9564a0;

    /* renamed from: b0, reason: collision with root package name */
    public long f9565b0;

    /* renamed from: c0, reason: collision with root package name */
    public final C1363f0 f9566c0;

    /* renamed from: d0, reason: collision with root package name */
    public final C1360e0 f9567d0;

    /* renamed from: e0, reason: collision with root package name */
    public final K3.l f9568e0;

    /* renamed from: f0, reason: collision with root package name */
    public final C0058o f9569f0;

    /* renamed from: g0, reason: collision with root package name */
    public final C1360e0 f9570g0;

    /* renamed from: h0, reason: collision with root package name */
    public final C1363f0 f9571h0;

    /* renamed from: i0, reason: collision with root package name */
    public final C1363f0 f9572i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f9573j0;

    /* renamed from: k0, reason: collision with root package name */
    public final C1360e0 f9574k0;

    /* renamed from: l0, reason: collision with root package name */
    public final C1360e0 f9575l0;
    public final C1363f0 m0;

    /* renamed from: n0, reason: collision with root package name */
    public final K3.l f9576n0;

    /* renamed from: o0, reason: collision with root package name */
    public final K3.l f9577o0;
    public final C1363f0 p0;
    public final C0058o q0;

    public C1366g0(C1396q0 c1396q0) {
        super(c1396q0);
        this.f9566c0 = new C1363f0(this, "session_timeout", 1800000L);
        this.f9567d0 = new C1360e0(this, "start_new_session", true);
        this.f9571h0 = new C1363f0(this, "last_pause_time", 0L);
        this.f9572i0 = new C1363f0(this, "session_id", 0L);
        this.f9568e0 = new K3.l(this, "non_personalized_ads");
        this.f9569f0 = new C0058o(this, "last_received_uri_timestamps_by_source");
        this.f9570g0 = new C1360e0(this, "allow_remote_dynamite", false);
        this.f9561X = new C1363f0(this, "first_open_time", 0L);
        F2.C.e("app_install_time");
        this.f9562Y = new K3.l(this, "app_instance_id");
        this.f9574k0 = new C1360e0(this, "app_backgrounded", false);
        this.f9575l0 = new C1360e0(this, "deep_link_retrieval_complete", false);
        this.m0 = new C1363f0(this, "deep_link_retrieval_attempts", 0L);
        this.f9576n0 = new K3.l(this, "firebase_feature_rollouts");
        this.f9577o0 = new K3.l(this, "deferred_attribution_cache");
        this.p0 = new C1363f0(this, "deferred_attribution_cache_timestamp", 0L);
        this.q0 = new C0058o(this, "default_event_parameters");
    }

    @Override // g3.AbstractC1416x0
    public final boolean D() {
        return true;
    }

    public final SharedPreferences G() {
        C();
        E();
        F2.C.h(this.f9558U);
        return this.f9558U;
    }

    public final SharedPreferences H() {
        C();
        E();
        if (this.f9559V == null) {
            C1396q0 c1396q0 = (C1396q0) this.f2277S;
            String valueOf = String.valueOf(c1396q0.f9708S.getPackageName());
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            String concat = valueOf.concat("_preferences");
            x6.f9403f0.b(concat, "Default prefs file");
            this.f9559V = c1396q0.f9708S.getSharedPreferences(concat, 0);
        }
        return this.f9559V;
    }

    public final SparseArray I() {
        Bundle x6 = this.f9569f0.x();
        int[] intArray = x6.getIntArray("uriSources");
        long[] longArray = x6.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            X x7 = ((C1396q0) this.f2277S).f9713X;
            C1396q0.i(x7);
            x7.f9395X.a("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i5 = 0; i5 < intArray.length; i5++) {
            sparseArray.put(intArray[i5], Long.valueOf(longArray[i5]));
        }
        return sparseArray;
    }

    public final C0 J() {
        C();
        return C0.c(G().getInt("consent_source", 100), G().getString("consent_settings", "G1"));
    }

    public final void K(boolean z2) {
        C();
        X x6 = ((C1396q0) this.f2277S).f9713X;
        C1396q0.i(x6);
        x6.f9403f0.b(Boolean.valueOf(z2), "App measurement setting deferred collection");
        SharedPreferences.Editor edit = G().edit();
        edit.putBoolean("deferred_analytics_collection", z2);
        edit.apply();
    }

    public final boolean L(long j) {
        return j - this.f9566c0.a() > this.f9571h0.a();
    }
}
