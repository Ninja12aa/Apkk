package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.AnalyticsBridge;
import com.medallia.digital.mobilesdk.f4;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class g7 extends k0<String> {

    /* renamed from: g, reason: collision with root package name */
    private b5 f23481g;

    /* renamed from: h, reason: collision with root package name */
    private final z4 f23482h;

    /* renamed from: i, reason: collision with root package name */
    private final c5 f23483i;

    g7(c5 c5Var, z4 z4Var, n6 n6Var, l0 l0Var, m6<String> m6Var) {
        super(n6Var, l0Var, m6Var);
        this.f23483i = c5Var;
        this.f23482h = z4Var;
        a(false);
    }

    protected void c(m6<String> m6Var) {
        z3.b("LivingLens uploadMediaCapture was called");
        new m8(this.f23751a, new l0(), new c(m6Var), this.f23481g, this.f23483i).c();
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 d() {
        if (TextUtils.isEmpty(this.f23752b.e())) {
            f4.a aVar = f4.a.Y;
            z3.c(aVar.toString());
            return new q1(aVar);
        }
        if (this.f23483i != null) {
            return null;
        }
        f4.a aVar2 = f4.a.W;
        z3.c(aVar2.toString());
        return new q1(aVar2);
    }

    protected void e() {
        if (this.f23483i == null) {
            return;
        }
        z3.b("LivingLens Media Feedback Delete from DB? " + e1.a().a(this.f23483i) + " " + this.f23483i.d());
        boolean delete = new File(this.f23483i.e()).delete();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LivingLens Media File deleted? ");
        sb2.append(delete);
        z3.b(sb2.toString());
    }

    protected boolean f() {
        if (this.f23483i == null) {
            return false;
        }
        z3.b("LivingLens Media Feedback Saved in DB: " + this.f23483i.d());
        return e1.a().c(this.f23483i);
    }

    class a implements m6<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f23484a;

        /* renamed from: com.medallia.digital.mobilesdk.g7$a$a, reason: collision with other inner class name */
        class C0165a implements m6<String> {
            C0165a() {
            }

            @Override // com.medallia.digital.mobilesdk.m6
            public void a(f4 f4Var) {
                g7.this.f23754d.a(f4Var);
            }

            /* renamed from: com.medallia.digital.mobilesdk.g7$a$a$a, reason: collision with other inner class name */
            class C0166a implements m6<String> {
                C0166a() {
                }

                @Override // com.medallia.digital.mobilesdk.m6
                public void a(f4 f4Var) {
                    g7.this.f23754d.a(f4Var);
                }

                @Override // com.medallia.digital.mobilesdk.m6
                public void a(String str) {
                    g7.this.e();
                    AnalyticsBridge.getInstance().reportMediaCaptureSubmitEvent(g7.this.f23483i, AnalyticsBridge.c.success, null, g7.this.f23482h.b());
                    g7.this.f23754d.a((m6<T>) str);
                }
            }

            @Override // com.medallia.digital.mobilesdk.m6
            public void a(String str) {
                g7.this.b(new C0166a());
            }
        }

        a(boolean z10) {
            this.f23484a = z10;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            g7.this.f23754d.a(f4Var);
            g7 g7Var = g7.this;
            g7Var.a(g7Var.f23483i, this.f23484a);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(String str) {
            try {
                g7.this.f23481g = new b5(new JSONObject(str));
                g7.this.c(new C0165a());
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    class b implements m6<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m6 f23488a;

        b(m6 m6Var) {
            this.f23488a = m6Var;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            this.f23488a.a(f4Var);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(String str) {
            this.f23488a.a((m6) str);
        }
    }

    class c implements m6<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m6 f23490a;

        c(m6 m6Var) {
            this.f23490a = m6Var;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            this.f23490a.a(f4Var);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(String str) {
            this.f23490a.a((m6) str);
        }
    }

    class d implements m6<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m6 f23492a;

        d(m6 m6Var) {
            this.f23492a = m6Var;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            this.f23492a.a(f4Var);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(String str) {
            this.f23492a.a((m6) str);
        }
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected void b() {
        f4 d10 = d();
        if (d10 != null) {
            m6<T> m6Var = this.f23754d;
            if (m6Var != 0) {
                m6Var.a(d10);
                return;
            }
            return;
        }
        boolean f10 = f();
        if (u8.b()) {
            a(new a(f10));
        } else {
            this.f23754d.a((f4) new q1(f4.a.Z));
        }
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 a(h6 h6Var) {
        return new q1(f4.a.X);
    }

    protected void b(m6<String> m6Var) {
        z3.b("LivingLens processMedia was called");
        new z5(this.f23751a, new l0(), this.f23483i, this.f23482h, this.f23481g, new d(m6Var)).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(c5 c5Var, boolean z10) {
        AnalyticsBridge analyticsBridge;
        AnalyticsBridge.c cVar;
        if (z10) {
            analyticsBridge = AnalyticsBridge.getInstance();
            cVar = AnalyticsBridge.c.pending;
        } else {
            analyticsBridge = AnalyticsBridge.getInstance();
            cVar = AnalyticsBridge.c.failure;
        }
        analyticsBridge.reportMediaCaptureSubmitEvent(c5Var, cVar, null, this.f23482h.b());
    }

    protected void a(m6<String> m6Var) {
        z3.b("LivingLens getMediaPresignedUrl URL was called");
        new s2(this.f23751a, new l0(this.f23752b.e(), null, this.f23752b.c(), null), new b(m6Var)).c();
    }
}
