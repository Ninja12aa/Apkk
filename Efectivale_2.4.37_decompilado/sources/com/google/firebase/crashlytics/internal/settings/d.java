package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.common.b0;
import com.google.firebase.crashlytics.internal.common.g;
import com.google.firebase.crashlytics.internal.common.p;
import com.google.firebase.crashlytics.internal.common.q;
import com.google.firebase.crashlytics.internal.common.t;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import com.google.firebase.crashlytics.internal.settings.network.SettingsSpiCall;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements SettingsDataProvider {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10879a;

    /* renamed from: b, reason: collision with root package name */
    private final u3.e f10880b;

    /* renamed from: c, reason: collision with root package name */
    private final e f10881c;

    /* renamed from: d, reason: collision with root package name */
    private final CurrentTimeProvider f10882d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.settings.a f10883e;

    /* renamed from: f, reason: collision with root package name */
    private final SettingsSpiCall f10884f;

    /* renamed from: g, reason: collision with root package name */
    private final p f10885g;

    /* renamed from: h, reason: collision with root package name */
    private final AtomicReference f10886h;

    /* renamed from: i, reason: collision with root package name */
    private final AtomicReference f10887i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements SuccessContinuation {
        a() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.c a(Void r52) {
            JSONObject a7 = d.this.f10884f.a(d.this.f10880b, true);
            if (a7 != null) {
                u3.d b7 = d.this.f10881c.b(a7);
                d.this.f10883e.c(b7.d(), a7);
                d.this.q(a7, "Loaded settings: ");
                d dVar = d.this;
                dVar.r(dVar.f10880b.f15284f);
                d.this.f10886h.set(b7);
                ((com.google.android.gms.tasks.d) d.this.f10887i.get()).e(b7.c());
                com.google.android.gms.tasks.d dVar2 = new com.google.android.gms.tasks.d();
                dVar2.e(b7.c());
                d.this.f10887i.set(dVar2);
            }
            return com.google.android.gms.tasks.f.e(null);
        }
    }

    d(Context context, u3.e eVar, CurrentTimeProvider currentTimeProvider, e eVar2, com.google.firebase.crashlytics.internal.settings.a aVar, SettingsSpiCall settingsSpiCall, p pVar) {
        AtomicReference atomicReference = new AtomicReference();
        this.f10886h = atomicReference;
        this.f10887i = new AtomicReference(new com.google.android.gms.tasks.d());
        this.f10879a = context;
        this.f10880b = eVar;
        this.f10882d = currentTimeProvider;
        this.f10881c = eVar2;
        this.f10883e = aVar;
        this.f10884f = settingsSpiCall;
        this.f10885g = pVar;
        atomicReference.set(b.e(currentTimeProvider));
    }

    public static d l(Context context, String str, t tVar, r3.b bVar, String str2, String str3, p pVar) {
        String g6 = tVar.g();
        b0 b0Var = new b0();
        return new d(context, new u3.e(str, tVar.h(), tVar.i(), tVar.j(), tVar, g.h(g.n(context), str, str3, str2), str3, str2, q.a(g6).b()), b0Var, new e(b0Var), new com.google.firebase.crashlytics.internal.settings.a(context), new v3.a(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), bVar), pVar);
    }

    private u3.d m(c cVar) {
        u3.d dVar = null;
        try {
            if (!c.SKIP_CACHE_LOOKUP.equals(cVar)) {
                JSONObject b7 = this.f10883e.b();
                if (b7 != null) {
                    u3.d b8 = this.f10881c.b(b7);
                    if (b8 != null) {
                        q(b7, "Loaded cached settings: ");
                        long currentTimeMillis = this.f10882d.getCurrentTimeMillis();
                        if (!c.IGNORE_CACHE_EXPIRATION.equals(cVar) && b8.e(currentTimeMillis)) {
                            n3.e.f().i("Cached settings have expired.");
                            return null;
                        }
                        try {
                            n3.e.f().i("Returning cached settings.");
                            return b8;
                        } catch (Exception e6) {
                            e = e6;
                            dVar = b8;
                            n3.e.f().e("Failed to get cached settings", e);
                            return dVar;
                        }
                    }
                    n3.e.f().e("Failed to parse cached settings data.", null);
                    return null;
                }
                n3.e.f().b("No cached settings data found.");
            }
            return null;
        } catch (Exception e7) {
            e = e7;
        }
    }

    private String n() {
        return g.r(this.f10879a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(JSONObject jSONObject, String str) {
        n3.e.f().b(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(String str) {
        SharedPreferences.Editor edit = g.r(this.f10879a).edit();
        edit.putString("existing_instance_identifier", str);
        edit.apply();
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsDataProvider
    public com.google.android.gms.tasks.c a() {
        return ((com.google.android.gms.tasks.d) this.f10887i.get()).a();
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsDataProvider
    public Settings b() {
        return (Settings) this.f10886h.get();
    }

    boolean k() {
        return !n().equals(this.f10880b.f15284f);
    }

    public com.google.android.gms.tasks.c o(c cVar, Executor executor) {
        u3.d m6;
        if (!k() && (m6 = m(cVar)) != null) {
            this.f10886h.set(m6);
            ((com.google.android.gms.tasks.d) this.f10887i.get()).e(m6.c());
            return com.google.android.gms.tasks.f.e(null);
        }
        u3.d m7 = m(c.IGNORE_CACHE_EXPIRATION);
        if (m7 != null) {
            this.f10886h.set(m7);
            ((com.google.android.gms.tasks.d) this.f10887i.get()).e(m7.c());
        }
        return this.f10885g.h().p(executor, new a());
    }

    public com.google.android.gms.tasks.c p(Executor executor) {
        return o(c.USE_CACHE, executor);
    }
}
