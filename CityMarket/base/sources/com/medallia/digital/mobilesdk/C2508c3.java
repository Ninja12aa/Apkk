package com.medallia.digital.mobilesdk;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2508c3 implements A1.h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f24615q = 401;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f24616r = 403;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final double f24617s = 2.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2538h3.a f24618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E.c f24619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f24622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ExecutorService f24623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<String, String> f24624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f24625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C2538h3.b f24626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private E f24627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f24628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f24629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f24630m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Handler f24631n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f24632o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RunnableC2573n2 f24633p;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c3$a */
    public class a extends RunnableC2573n2 {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            C2508c3.this.a();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c3$b */
    public class b implements C2538h3.a {
        public b() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            C2508c3.this.a(c2502b3);
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            C2508c3.this.a(c2514d3);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c3$c */
    public class c implements C2538h3.a {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            C2508c3.this.a(c2502b3);
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            C2508c3.this.a(c2514d3);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c3$d */
    public class d implements C2538h3.a {
        public d() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            C2508c3.this.a(c2502b3);
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            C2508c3.this.a(c2514d3);
        }
    }

    public C2508c3() {
        this.f24628k = 0;
        this.f24631n = new Handler(Looper.getMainLooper());
        this.f24633p = new a();
        A1.b().a(this);
    }

    public C2508c3(ExecutorService executorService, C2538h3.b bVar, E.c cVar, String str, HashMap<String, String> map, JSONObject jSONObject, int i10, int i11, C2538h3.a aVar, long j10) {
        this();
        a(executorService, bVar, cVar, str, map, jSONObject, i10, i11, aVar, j10);
        b();
    }

    public C2508c3(ExecutorService executorService, C2538h3.b bVar, E.c cVar, String str, HashMap<String, String> map, JSONObject jSONObject, String str2, int i10, int i11, C2538h3.a aVar, long j10) {
        this();
        a(executorService, bVar, cVar, str, map, jSONObject, str2, i10, i11, aVar, j10);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        StringBuilder sb2 = new StringBuilder("Retrying: ");
        sb2.append(this.f24628k);
        sb2.append(W0.f24417c);
        sb2.append(this.f24621d);
        sb2.append(" (");
        J1.b(p246p8.a.h(this.f24627j.i(), ")", sb2));
        try {
            this.f24623f.submit(this.f24627j);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    private boolean c() {
        return System.currentTimeMillis() - this.f24629l < this.f24630m;
    }

    private boolean d() {
        return c() && this.f24628k > 0;
    }

    public void a(C2502b3 c2502b3) {
        if (c2502b3.b() == f24615q || c2502b3.b() == 403) {
            A1.b().b(this);
            J1.b("Rest call error = " + this.f24620c);
            C2538h3.a aVar = this.f24618a;
            if (aVar != null) {
                aVar.a(c2502b3);
                return;
            }
            return;
        }
        int i10 = this.f24628k;
        if (i10 != this.f24621d) {
            this.f24628k = i10 + 1;
            e();
            return;
        }
        A1.b().b(this);
        C2538h3.a aVar2 = this.f24618a;
        if (aVar2 != null) {
            aVar2.a(c2502b3);
        }
        AnalyticsBridge.getInstance().reportRestClientEvent(this.f24629l, System.currentTimeMillis(), this.f24620c, c2502b3.b(), this.f24628k, this.f24619b == E.c.GET ? Double.valueOf(0.0d) : null);
    }

    public void a(C2514d3 c2514d3) {
        Double dValueOf;
        if (this.f24619b == E.c.GET) {
            dValueOf = Double.valueOf(0.0d);
            if (c2514d3 != null) {
                if (c2514d3.b() != null && c2514d3.b().getBytes() != null) {
                    dValueOf = Double.valueOf(((double) c2514d3.b().getBytes().length) / 1024.0d);
                } else if (c2514d3.a() != null) {
                    dValueOf = Double.valueOf(((double) c2514d3.a().length) / 1024.0d);
                }
            }
        } else {
            dValueOf = null;
        }
        AnalyticsBridge.getInstance().reportRestClientEvent(this.f24629l, System.currentTimeMillis(), this.f24620c, c2514d3 != null ? c2514d3.c() : -1, this.f24628k, dValueOf);
        A1.b().b(this);
        J1.b("Rest call success = " + this.f24620c);
        C2538h3.a aVar = this.f24618a;
        if (aVar != null) {
            aVar.a(c2514d3);
        }
    }

    public void a(ExecutorService executorService, C2538h3.b bVar, E.c cVar, String str, HashMap<String, String> map, JSONObject jSONObject, int i10, int i11, C2538h3.a aVar, long j10) {
        a(executorService, bVar, cVar, str, map, jSONObject, null, i10, i11, aVar, j10);
    }

    public void a(ExecutorService executorService, C2538h3.b bVar, E.c cVar, String str, HashMap<String, String> map, JSONObject jSONObject, String str2, int i10, int i11, C2538h3.a aVar, long j10) {
        this.f24626i = bVar;
        this.f24619b = cVar;
        this.f24620c = str;
        this.f24624g = map;
        this.f24625h = jSONObject;
        this.f24621d = i10;
        this.f24622e = i11;
        this.f24618a = aVar;
        this.f24623f = executorService;
        this.f24630m = j10;
        this.f24632o = str2;
    }

    public void b() {
        J1.b("Rest call started = " + this.f24620c);
        this.f24629l = System.currentTimeMillis();
        C2538h3.b bVar = this.f24626i;
        if (bVar == C2538h3.b.String) {
            String str = this.f24632o;
            if (str != null) {
                this.f24627j = new B3(this.f24619b, this.f24620c, this.f24624g, this.f24625h, str, this.f24622e, new b());
            } else {
                this.f24627j = new B3(this.f24619b, this.f24620c, this.f24624g, this.f24625h, this.f24622e, new c());
            }
        } else if (bVar == C2538h3.b.BYTES) {
            this.f24627j = new H(this.f24619b, this.f24620c, this.f24624g, this.f24622e, new d());
        }
        this.f24623f.submit(this.f24627j);
    }

    public void e() {
        if (A1.b().f()) {
            return;
        }
        long jPow = ((long) Math.pow(f24617s, this.f24628k)) * 1000;
        f();
        if (this.f24631n == null) {
            this.f24631n = new Handler(Looper.getMainLooper());
        }
        this.f24631n.postDelayed(this.f24633p, jPow);
    }

    public void f() {
        this.f24631n.removeCallbacks(this.f24633p);
        this.f24631n.removeCallbacksAndMessages(null);
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onBackground() {
        f();
    }

    @Override // com.medallia.digital.mobilesdk.A1.h
    public void onForeground() {
        if (d()) {
            e();
        } else {
            if (c()) {
                return;
            }
            J1.b(p246p8.a.h(this.f24627j.i(), " was paused because of refresh session", new StringBuilder("Request = ")));
        }
    }
}
