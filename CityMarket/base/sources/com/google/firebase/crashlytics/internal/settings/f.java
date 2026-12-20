package com.google.firebase.crashlytics.internal.settings;

import W5.C1246k;
import W5.K;
import W5.m;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.G;
import com.google.firebase.crashlytics.internal.common.H;
import com.google.firebase.crashlytics.internal.common.a0;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsController.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f22082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f22083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G f22084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f22085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f22086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final H f22087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference<d> f22088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicReference<C1246k<d>> f22089i;

    public f(Context context, j jVar, G g10, g gVar, a aVar, k kVar, H h10) {
        AtomicReference<d> atomicReference = new AtomicReference<>();
        this.f22088h = atomicReference;
        this.f22089i = new AtomicReference<>(new C1246k());
        this.f22081a = context;
        this.f22082b = jVar;
        this.f22084d = g10;
        this.f22083c = gVar;
        this.f22085e = aVar;
        this.f22086f = kVar;
        this.f22087g = h10;
        atomicReference.set(b.b(g10));
    }

    public final d a(SettingsCacheBehavior settingsCacheBehavior) {
        d dVar = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject jSONObjectA = this.f22085e.a();
                if (jSONObjectA != null) {
                    d dVarA = this.f22083c.a(jSONObjectA);
                    p293s7.f fVar = p293s7.f.f35828b;
                    fVar.b("Loaded cached settings: " + jSONObjectA.toString(), null);
                    ((a0) this.f22084d).getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) || dVarA.f22068c >= jCurrentTimeMillis) {
                        try {
                            fVar.f("Returning cached settings.");
                            dVar = dVarA;
                        } catch (Exception e10) {
                            e = e10;
                            dVar = dVarA;
                            p293s7.f.f35828b.c("Failed to get cached settings", e);
                        }
                    } else {
                        fVar.f("Cached settings have expired.");
                    }
                } else {
                    p293s7.f.f35828b.b("No cached settings data found.", null);
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
        return dVar;
    }

    public final d b() {
        return this.f22088h.get();
    }

    public final Task<Void> c(p341v7.f fVar) {
        K k10;
        d dVarA;
        SettingsCacheBehavior settingsCacheBehavior = SettingsCacheBehavior.USE_CACHE;
        boolean zEquals = this.f22081a.getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(this.f22082b.f22096f);
        AtomicReference<C1246k<d>> atomicReference = this.f22089i;
        AtomicReference<d> atomicReference2 = this.f22088h;
        if (zEquals && (dVarA = a(settingsCacheBehavior)) != null) {
            atomicReference2.set(dVarA);
            atomicReference.get().d(dVarA);
            return m.e(null);
        }
        d dVarA2 = a(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if (dVarA2 != null) {
            atomicReference2.set(dVarA2);
            atomicReference.get().d(dVarA2);
        }
        H h10 = this.f22087g;
        K k11 = h10.f21516h.f8920a;
        synchronized (h10.f21511c) {
            k10 = h10.f21512d.f8920a;
        }
        return p341v7.a.a(k11, k10).m(fVar.f36690a, new e(this, fVar));
    }
}
