package com.medallia.digital.mobilesdk;

import android.os.Handler;
import android.os.Looper;
import com.medallia.digital.mobilesdk.e0;
import com.medallia.digital.mobilesdk.n6;
import com.medallia.digital.mobilesdk.q3;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class i6 implements q3.h {

    /* renamed from: q, reason: collision with root package name */
    private static final int f23656q = 401;

    /* renamed from: r, reason: collision with root package name */
    private static final int f23657r = 403;

    /* renamed from: s, reason: collision with root package name */
    private static final double f23658s = 2.0d;

    /* renamed from: a, reason: collision with root package name */
    private n6.a f23659a;

    /* renamed from: b, reason: collision with root package name */
    private e0.d f23660b;

    /* renamed from: c, reason: collision with root package name */
    private String f23661c;

    /* renamed from: d, reason: collision with root package name */
    private int f23662d;

    /* renamed from: e, reason: collision with root package name */
    private int f23663e;

    /* renamed from: f, reason: collision with root package name */
    private ExecutorService f23664f;

    /* renamed from: g, reason: collision with root package name */
    private HashMap<String, String> f23665g;

    /* renamed from: h, reason: collision with root package name */
    private JSONObject f23666h;

    /* renamed from: i, reason: collision with root package name */
    private n6.b f23667i;

    /* renamed from: j, reason: collision with root package name */
    private e0 f23668j;

    /* renamed from: k, reason: collision with root package name */
    private int f23669k;

    /* renamed from: l, reason: collision with root package name */
    private long f23670l;

    /* renamed from: m, reason: collision with root package name */
    private long f23671m;

    /* renamed from: n, reason: collision with root package name */
    private Handler f23672n;

    /* renamed from: o, reason: collision with root package name */
    private String f23673o;

    /* renamed from: p, reason: collision with root package name */
    private final t4 f23674p;

    class a extends t4 {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            i6.this.a();
        }
    }

    class b implements n6.a {
        b() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            i6.this.a(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            i6.this.a(j6Var);
        }
    }

    class c implements n6.a {
        c() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            i6.this.a(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            i6.this.a(j6Var);
        }
    }

    class d implements n6.a {
        d() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            i6.this.a(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            i6.this.a(j6Var);
        }
    }

    i6() {
        this.f23669k = 0;
        this.f23672n = new Handler(Looper.getMainLooper());
        this.f23674p = new a();
        q3.b().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        z3.b("Retrying: " + this.f23669k + o2.f23978c + this.f23662d + " (" + this.f23668j.i() + ")");
        try {
            this.f23664f.submit(this.f23668j);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private boolean c() {
        return System.currentTimeMillis() - this.f23670l < this.f23671m;
    }

    private boolean d() {
        return c() && this.f23669k > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.medallia.digital.mobilesdk.d7] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.medallia.digital.mobilesdk.d7] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.medallia.digital.mobilesdk.d7] */
    protected void b() {
        i0 i0Var;
        ?? r12;
        z3.b("Rest call started = " + this.f23661c);
        this.f23670l = System.currentTimeMillis();
        n6.b bVar = this.f23667i;
        if (bVar != n6.b.String) {
            if (bVar == n6.b.BYTES) {
                i0Var = new i0(this.f23660b, this.f23661c, this.f23665g, this.f23663e, new d());
            }
            this.f23664f.submit(this.f23668j);
        } else {
            String str = this.f23673o;
            if (str != null) {
                i0Var = r12;
                r12 = new d7(this.f23660b, this.f23661c, this.f23665g, this.f23666h, str, this.f23663e, new b());
            } else {
                i0Var = r12;
                r12 = new d7(this.f23660b, this.f23661c, this.f23665g, this.f23666h, this.f23663e, new c());
            }
        }
        this.f23668j = i0Var;
        this.f23664f.submit(this.f23668j);
    }

    protected void e() {
        if (q3.b().f()) {
            return;
        }
        long pow = ((long) Math.pow(f23658s, this.f23669k)) * 1000;
        f();
        if (this.f23672n == null) {
            this.f23672n = new Handler(Looper.getMainLooper());
        }
        this.f23672n.postDelayed(this.f23674p, pow);
    }

    protected void f() {
        this.f23672n.removeCallbacks(this.f23674p);
        this.f23672n.removeCallbacksAndMessages(null);
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onBackground() {
        f();
    }

    @Override // com.medallia.digital.mobilesdk.q3.h
    public void onForeground() {
        if (d()) {
            e();
            return;
        }
        if (c()) {
            return;
        }
        z3.b("Request = " + this.f23668j.i() + " was paused because of refresh session");
    }

    i6(ExecutorService executorService, n6.b bVar, e0.d dVar, String str, HashMap<String, String> hashMap, JSONObject jSONObject, int i10, int i11, n6.a aVar, long j10) {
        this();
        a(executorService, bVar, dVar, str, hashMap, jSONObject, i10, i11, aVar, j10);
        b();
    }

    protected void a(h6 h6Var) {
        if (h6Var.b() == 401 || h6Var.b() == 403) {
            q3.b().b(this);
            z3.b("Rest call error = " + this.f23661c);
            n6.a aVar = this.f23659a;
            if (aVar != null) {
                aVar.a(h6Var);
                return;
            }
            return;
        }
        int i10 = this.f23669k;
        if (i10 != this.f23662d) {
            this.f23669k = i10 + 1;
            e();
            return;
        }
        q3.b().b(this);
        n6.a aVar2 = this.f23659a;
        if (aVar2 != null) {
            aVar2.a(h6Var);
        }
        AnalyticsBridge.getInstance().reportRestClientEvent(this.f23670l, System.currentTimeMillis(), this.f23661c, h6Var.b(), this.f23669k, this.f23660b == e0.d.GET ? Double.valueOf(0.0d) : null);
    }

    i6(ExecutorService executorService, n6.b bVar, e0.d dVar, String str, HashMap<String, String> hashMap, JSONObject jSONObject, String str2, int i10, int i11, n6.a aVar, long j10) {
        this();
        a(executorService, bVar, dVar, str, hashMap, jSONObject, str2, i10, i11, aVar, j10);
        b();
    }

    protected void a(j6 j6Var) {
        Double d10;
        int length;
        if (this.f23660b == e0.d.GET) {
            d10 = Double.valueOf(0.0d);
            if (j6Var != null) {
                if (j6Var.b() != null && j6Var.b().getBytes() != null) {
                    length = j6Var.b().getBytes().length;
                } else if (j6Var.a() != null) {
                    length = j6Var.a().length;
                }
                d10 = Double.valueOf(length / 1024.0d);
            }
        } else {
            d10 = null;
        }
        AnalyticsBridge.getInstance().reportRestClientEvent(this.f23670l, System.currentTimeMillis(), this.f23661c, j6Var != null ? j6Var.c() : -1, this.f23669k, d10);
        q3.b().b(this);
        z3.b("Rest call success = " + this.f23661c);
        n6.a aVar = this.f23659a;
        if (aVar != null) {
            aVar.a(j6Var);
        }
    }

    protected void a(ExecutorService executorService, n6.b bVar, e0.d dVar, String str, HashMap<String, String> hashMap, JSONObject jSONObject, int i10, int i11, n6.a aVar, long j10) {
        a(executorService, bVar, dVar, str, hashMap, jSONObject, null, i10, i11, aVar, j10);
    }

    protected void a(ExecutorService executorService, n6.b bVar, e0.d dVar, String str, HashMap<String, String> hashMap, JSONObject jSONObject, String str2, int i10, int i11, n6.a aVar, long j10) {
        this.f23667i = bVar;
        this.f23660b = dVar;
        this.f23661c = str;
        this.f23665g = hashMap;
        this.f23666h = jSONObject;
        this.f23662d = i10;
        this.f23663e = i11;
        this.f23659a = aVar;
        this.f23664f = executorService;
        this.f23671m = j10;
        this.f23673o = str2;
    }
}
