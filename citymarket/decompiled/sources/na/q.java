package na;

import android.os.Handler;
import java.util.Timer;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class q extends h {

    /* renamed from: q, reason: collision with root package name */
    private static q f31908q;

    /* renamed from: m, reason: collision with root package name */
    private qa.n f31919m;

    /* renamed from: n, reason: collision with root package name */
    private e f31920n;

    /* renamed from: o, reason: collision with root package name */
    private Handler f31921o;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f31909c = new JSONObject();

    /* renamed from: d, reason: collision with root package name */
    private JSONArray f31910d = new JSONArray();

    /* renamed from: e, reason: collision with root package name */
    private JSONArray f31911e = new JSONArray();

    /* renamed from: f, reason: collision with root package name */
    private long f31912f = -1000;

    /* renamed from: g, reason: collision with root package name */
    private boolean f31913g = false;

    /* renamed from: h, reason: collision with root package name */
    private int f31914h = 0;

    /* renamed from: i, reason: collision with root package name */
    private boolean f31915i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f31916j = true;

    /* renamed from: k, reason: collision with root package name */
    private int f31917k = 0;

    /* renamed from: l, reason: collision with root package name */
    private String f31918l = "";

    /* renamed from: p, reason: collision with root package name */
    private Timer f31922p = new Timer();

    q() {
    }

    static synchronized q r() {
        q qVar;
        synchronized (q.class) {
            try {
                if (f31908q == null) {
                    f31908q = new q();
                }
                qVar = f31908q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    @Override // na.h
    JSONObject d() {
        return null;
    }

    void q(qa.n nVar, e eVar, Handler handler) {
        this.f31919m = nVar;
        this.f31920n = eVar;
        this.f31921o = handler;
    }
}
