package na;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.HashMap;
import na.e;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: j, reason: collision with root package name */
    private static d f31768j;

    /* renamed from: a, reason: collision with root package name */
    public qa.p f31769a;

    /* renamed from: b, reason: collision with root package name */
    e f31770b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f31771c;

    /* renamed from: d, reason: collision with root package name */
    private Handler f31772d;

    /* renamed from: e, reason: collision with root package name */
    private HandlerThread f31773e;

    /* renamed from: f, reason: collision with root package name */
    private i f31774f;

    /* renamed from: g, reason: collision with root package name */
    private qa.n f31775g;

    /* renamed from: h, reason: collision with root package name */
    private p f31776h = p.r();

    /* renamed from: i, reason: collision with root package name */
    private q f31777i = q.r();

    private d() {
    }

    private c a(Context context, String str, HashMap hashMap, boolean z10) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("COLLECT method called with paypalClientMetaDataId : ");
        sb2.append(str);
        sb2.append(" , Is pass in additionalData null? : ");
        sb2.append(Boolean.toString(hashMap == null));
        pa.a.a(d.class, 0, sb2.toString());
        if (str != null && str.length() > 32) {
            throw new b("PayPal-Client-Metadata-Id exceeds the maximum length allowed. This is your own unique identifier for the payload. If you do not pass in this value, a new PayPal-Client-Metadata-Id is generated per method call. ***Maximum length: 32 characters***");
        }
        if (this.f31770b == null) {
            pa.a.a(d.class, 2, "No MagnesSettings specified, using platform default.");
            e j10 = new e.b(context).j();
            this.f31770b = j10;
            i(j10);
        }
        if (this.f31769a.m()) {
            pa.a.a(d.class, 0, "nc presents, collecting coreData.");
            i iVar = new i();
            this.f31774f = iVar;
            this.f31771c = iVar.r(this.f31770b, this.f31775g, this.f31769a);
            this.f31769a.d(false);
        }
        JSONObject g10 = this.f31774f.g(new n(z10).w(this.f31770b, this.f31775g, this.f31769a, this.f31774f.v(), str, hashMap, this.f31772d));
        try {
            pa.a.a(d.class, 0, "Device Info JSONObject : " + g10.toString(2));
            str2 = g10.getString("pairing_id");
        } catch (JSONException e10) {
            pa.a.b(d.class, 3, e10);
            str2 = null;
        }
        return new c().c(g10).d(str2);
    }

    private void c(Context context, JSONObject jSONObject) {
        new qa.e(jSONObject, this.f31770b, this.f31772d).d();
        if (e()) {
            new qa.d(jSONObject, this.f31770b, this.f31772d).b();
        }
    }

    private void d() {
        if (this.f31773e == null) {
            HandlerThread handlerThread = new HandlerThread("MagnesHandlerThread");
            this.f31773e = handlerThread;
            handlerThread.start();
            this.f31772d = qa.m.a(this.f31773e.getLooper(), this);
        }
    }

    private boolean e() {
        return !this.f31770b.g() && this.f31770b.c() == a.LIVE;
    }

    public static synchronized d h() {
        d dVar;
        synchronized (d.class) {
            try {
                if (f31768j == null) {
                    f31768j = new d();
                }
                dVar = f31768j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    qa.n b() {
        if (this.f31775g == null) {
            this.f31775g = new qa.n(this.f31770b, this.f31772d);
        }
        return this.f31775g;
    }

    public c f(Context context) {
        try {
            return g(context, null, null);
        } catch (b unused) {
            return null;
        }
    }

    public c g(Context context, String str, HashMap hashMap) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SUBMIT method called with paypalClientMetaDataId : ");
        sb2.append(str);
        sb2.append(" , Is pass in additionalData null? : ");
        sb2.append(Boolean.toString(hashMap == null));
        pa.a.a(d.class, 0, sb2.toString());
        if (str != null && str.length() > 32) {
            throw new b("PayPal-Client-Metadata-Id exceeds the maximum length allowed. This is your own unique identifier for the payload. If you do not pass in this value, a new PayPal-Client-Metadata-Id is generated per method call. ***Maximum length: 32 characters***");
        }
        c a10 = a(context, str, hashMap, true);
        c(context, a10.a());
        return a10;
    }

    public e i(e eVar) {
        this.f31770b = eVar;
        d();
        this.f31769a = new qa.p(eVar, this.f31772d);
        qa.n nVar = new qa.n(eVar, this.f31772d);
        this.f31775g = nVar;
        this.f31776h.q(nVar, this.f31770b, this.f31772d);
        this.f31777i.q(this.f31775g, this.f31770b, this.f31772d);
        if (this.f31774f == null) {
            i iVar = new i();
            this.f31774f = iVar;
            this.f31771c = iVar.r(eVar, this.f31775g, this.f31769a);
        }
        return eVar;
    }
}
