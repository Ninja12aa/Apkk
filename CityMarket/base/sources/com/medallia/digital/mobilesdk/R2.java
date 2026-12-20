package com.medallia.digital.mobilesdk;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
abstract class R2<T> extends L<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f24277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected N f24278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Q2 f24279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Handler f24280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f24281j;

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.R2$a$a, reason: collision with other inner class name */
        public class C0288a extends RunnableC2573n2 {
            public C0288a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                R2 r10 = R2.this;
                r10.a(r10.j());
                R2 r11 = R2.this;
                r11.f24280i.postDelayed(r11.f24281j, r11.k().a());
            }
        }

        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            S3.b().a().execute(new C0288a());
        }
    }

    public R2(Q2 q10, M m10) {
        super(m10);
        this.f24280i = new Handler(Looper.getMainLooper());
        this.f24281j = new a();
        this.f24279h = q10 == null ? new Q2() : q10;
        this.f24278g = new N();
    }

    private boolean l() {
        return System.currentTimeMillis() - this.f24277f >= this.f24279h.a();
    }

    private void o() {
        if (k().b() == Q2.a.ONCE) {
            a(j());
        } else {
            n();
        }
    }

    private void p() {
        this.f24280i.removeCallbacks(this.f24281j);
    }

    public void a(N n10) {
        this.f24278g = n10;
    }

    public void a(Q2 q10) {
        this.f24279h = q10;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public void a(boolean z10) {
        super.a(z10);
        if (z10) {
            o();
        } else {
            p();
        }
    }

    public T j() {
        return null;
    }

    public Q2 k() {
        return this.f24279h;
    }

    public void m() {
        if (h()) {
            a(j());
        }
    }

    public void n() {
        if (h() && this.f24279h.b() == Q2.a.FREQUENCY) {
            p();
            if (l()) {
                this.f24280i.post(this.f24281j);
            } else {
                this.f24280i.postDelayed(this.f24281j, this.f24279h.a());
            }
            this.f24277f = System.currentTimeMillis();
        }
    }

    public void q() {
        p();
    }
}
