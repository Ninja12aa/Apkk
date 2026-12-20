package na;

import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class p extends h {

    /* renamed from: p, reason: collision with root package name */
    private static p f31887p;

    /* renamed from: d, reason: collision with root package name */
    private qa.n f31889d;

    /* renamed from: e, reason: collision with root package name */
    private e f31890e;

    /* renamed from: f, reason: collision with root package name */
    private Handler f31891f;

    /* renamed from: c, reason: collision with root package name */
    private Context f31888c = null;

    /* renamed from: g, reason: collision with root package name */
    private List f31892g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private long f31893h = qa.g.f33030b;

    /* renamed from: i, reason: collision with root package name */
    private boolean f31894i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f31895j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f31896k = false;

    /* renamed from: l, reason: collision with root package name */
    private final int f31897l = -1000000;

    /* renamed from: m, reason: collision with root package name */
    private final String f31898m = "";

    /* renamed from: n, reason: collision with root package name */
    private a f31899n = a.a();

    /* renamed from: o, reason: collision with root package name */
    private HashMap f31900o = new HashMap();

    static class a {

        /* renamed from: g, reason: collision with root package name */
        private static a f31901g;

        /* renamed from: a, reason: collision with root package name */
        boolean f31902a = false;

        /* renamed from: b, reason: collision with root package name */
        boolean f31903b = false;

        /* renamed from: c, reason: collision with root package name */
        boolean f31904c = false;

        /* renamed from: d, reason: collision with root package name */
        boolean f31905d = false;

        /* renamed from: e, reason: collision with root package name */
        boolean f31906e = false;

        /* renamed from: f, reason: collision with root package name */
        boolean f31907f = false;

        private a() {
        }

        static synchronized a a() {
            a aVar;
            synchronized (a.class) {
                try {
                    if (f31901g == null) {
                        f31901g = new a();
                    }
                    aVar = f31901g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return aVar;
        }
    }

    p() {
    }

    static synchronized p r() {
        p pVar;
        synchronized (p.class) {
            try {
                if (f31887p == null) {
                    f31887p = new p();
                }
                pVar = f31887p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVar;
    }

    @Override // na.h
    JSONObject d() {
        return null;
    }

    void q(qa.n nVar, e eVar, Handler handler) {
        this.f31889d = nVar;
        this.f31890e = eVar;
        this.f31891f = handler;
    }
}
