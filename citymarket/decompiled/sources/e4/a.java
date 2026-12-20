package e4;

import android.app.Activity;
import com.genexus.android.core.activities.ActivityHelper;
import e4.m;
import i2.w;
import u3.g0;

/* loaded from: classes.dex */
class a extends n {

    /* renamed from: d, reason: collision with root package name */
    private final Activity f27267d;

    /* renamed from: e, reason: collision with root package name */
    private final s4.j f27268e;

    /* renamed from: f, reason: collision with root package name */
    private final int f27269f;

    /* renamed from: g, reason: collision with root package name */
    private final m.b f27270g;

    /* renamed from: e4.a$a, reason: collision with other inner class name */
    class C0202a implements m.b {

        /* renamed from: e4.a$a$a, reason: collision with other inner class name */
        class RunnableC0203a implements Runnable {
            RunnableC0203a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c4.a.d(a.this.f27267d);
            }
        }

        C0202a() {
        }

        @Override // e4.m.b
        public void a(m mVar) {
            g0.f34458c.h(new RunnableC0203a());
        }
    }

    public a(Activity activity, s4.j jVar, int i10) {
        super(activity);
        this.f27270g = new C0202a();
        this.f27267d = activity;
        this.f27268e = jVar;
        this.f27269f = i10;
        if (jVar.O() != null) {
            h(jVar.O().c());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // e4.n, e4.f
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public m g(k3.f fVar, int i10) {
        m g10 = super.g(fVar, (this.f27269f * 65536) + i10);
        if (!ActivityHelper.o(this.f27267d)) {
            g10.f(1);
        }
        if (this.f27268e.D() == 2 && g10.a() != null && "Save".equalsIgnoreCase(g10.a().c0())) {
            g10.setCaption(g0.f34473r.q(w.f29181k0));
        }
        if (ActivityHelper.o(this.f27267d)) {
            g10.s(this.f27270g);
        }
        return g10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // e4.f
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public m c(int i10) {
        return (m) super.c(i10 & 65535);
    }
}
