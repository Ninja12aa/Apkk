package com.medallia.digital.mobilesdk;

import android.os.Handler;
import android.os.Looper;
import com.medallia.digital.mobilesdk.v5;

/* loaded from: classes3.dex */
abstract class w5<T> extends m0<T> {

    /* renamed from: f, reason: collision with root package name */
    private long f24721f;

    /* renamed from: g, reason: collision with root package name */
    protected o0 f24722g;

    /* renamed from: h, reason: collision with root package name */
    private v5 f24723h;

    /* renamed from: i, reason: collision with root package name */
    private final Handler f24724i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f24725j;

    class a extends t4 {

        /* renamed from: com.medallia.digital.mobilesdk.w5$a$a, reason: collision with other inner class name */
        class C0173a extends t4 {
            C0173a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.medallia.digital.mobilesdk.t4
            public void a() {
                w5 w5Var = w5.this;
                w5Var.a((w5) w5Var.j());
                w5.this.f24724i.postDelayed(w5.this.f24725j, w5.this.k().a());
            }
        }

        a() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            v7.b().a().execute(new C0173a());
        }
    }

    protected w5(v5 v5Var, n0 n0Var) {
        super(n0Var);
        this.f24724i = new Handler(Looper.getMainLooper());
        this.f24725j = new a();
        this.f24723h = v5Var == null ? new v5() : v5Var;
        this.f24722g = new o0();
    }

    private boolean l() {
        return System.currentTimeMillis() - this.f24721f >= this.f24723h.a();
    }

    private void o() {
        if (k().b() == v5.a.ONCE) {
            a((w5<T>) j());
        } else {
            n();
        }
    }

    private void p() {
        this.f24724i.removeCallbacks(this.f24725j);
    }

    protected T j() {
        return null;
    }

    protected v5 k() {
        return this.f24723h;
    }

    protected void m() {
        if (h()) {
            a((w5<T>) j());
        }
    }

    protected void n() {
        if (h() && this.f24723h.b() == v5.a.FREQUENCY) {
            p();
            if (l()) {
                this.f24724i.post(this.f24725j);
            } else {
                this.f24724i.postDelayed(this.f24725j, this.f24723h.a());
            }
            this.f24721f = System.currentTimeMillis();
        }
    }

    protected void q() {
        p();
    }

    protected void a(o0 o0Var) {
        this.f24722g = o0Var;
    }

    protected void a(v5 v5Var) {
        this.f24723h = v5Var;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected void a(boolean z10) {
        super.a(z10);
        if (z10) {
            o();
        } else {
            p();
        }
    }
}
