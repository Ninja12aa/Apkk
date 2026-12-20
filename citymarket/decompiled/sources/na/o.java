package na;

import android.content.Context;
import android.os.Handler;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
final class o extends h {

    /* renamed from: l, reason: collision with root package name */
    private static o f31875l;

    /* renamed from: c, reason: collision with root package name */
    private String f31876c = "";

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f31877d;

    /* renamed from: e, reason: collision with root package name */
    private qa.n f31878e;

    /* renamed from: f, reason: collision with root package name */
    private qa.p f31879f;

    /* renamed from: g, reason: collision with root package name */
    private JSONArray f31880g;

    /* renamed from: h, reason: collision with root package name */
    private Handler f31881h;

    /* renamed from: i, reason: collision with root package name */
    private e f31882i;

    /* renamed from: j, reason: collision with root package name */
    private r f31883j;

    /* renamed from: k, reason: collision with root package name */
    private r f31884k;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f31885a;

        a(JSONObject jSONObject) {
            this.f31885a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.this.f31883j != null && this.f31885a.optBoolean("ac", false)) {
                o.this.f31880g.put(o.this.f31883j.d());
            }
            if (o.this.f31884k != null && this.f31885a.optBoolean("gy", false)) {
                o.this.f31880g.put(o.this.f31884k.d());
            }
            o.this.x();
        }
    }

    o() {
    }

    static synchronized o u() {
        o oVar;
        synchronized (o.class) {
            try {
                if (f31875l == null) {
                    f31875l = new o();
                }
                oVar = f31875l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        try {
            boolean j10 = h.j("s");
            JSONObject p10 = j10 ? h.p(this.f31876c, this.f31880g, "s") : h.e(this.f31876c, this.f31880g, "s");
            if (p10 != null) {
                new qa.c(this.f31876c, p10, this.f31882i, this.f31881h, j10).b();
            }
        } catch (Exception unused) {
            System.out.println(qa.g.f33029a);
        }
    }

    @Override // na.h
    JSONObject d() {
        return null;
    }

    JSONObject r(e eVar, String str, JSONObject jSONObject) {
        this.f31876c = str;
        this.f31877d = jSONObject;
        s(96, eVar);
        s(97, eVar);
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        newSingleThreadScheduledExecutor.schedule(new a(jSONObject), this.f31879f.k(), TimeUnit.SECONDS);
        newSingleThreadScheduledExecutor.shutdown();
        return null;
    }

    void s(int i10, e eVar) {
        r rVar;
        try {
            Context b10 = eVar.b();
            if (i10 != 96) {
                if (i10 != 97 || !this.f31879f.e(i10)) {
                    return;
                }
                this.f31884k = new r(b10, d.h().f31770b, this.f31881h, 4);
                if (!this.f31877d.optBoolean("gy", false)) {
                    return;
                } else {
                    rVar = this.f31884k;
                }
            } else {
                if (!this.f31879f.e(i10)) {
                    return;
                }
                this.f31883j = new r(b10, d.h().f31770b, this.f31881h, 1);
                if (!this.f31877d.optBoolean("ac", false)) {
                    return;
                } else {
                    rVar = this.f31883j;
                }
            }
            rVar.b();
        } catch (Exception e10) {
            pa.a.b(o.class, 3, e10);
        }
    }

    void t(qa.n nVar, qa.p pVar, Handler handler, e eVar) {
        this.f31878e = nVar;
        this.f31881h = handler;
        this.f31879f = pVar;
        this.f31882i = eVar;
        this.f31880g = new JSONArray();
    }
}
