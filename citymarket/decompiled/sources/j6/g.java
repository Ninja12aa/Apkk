package j6;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.WindowManager;
import com.genexus.android.core.controls.r1;
import e3.u;
import p3.j;
import u3.g0;

/* loaded from: classes.dex */
class g implements r1.d {

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r1.c f29736a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f29737b;

        a(r1.c cVar, Activity activity) {
            this.f29736a = cVar;
            this.f29737b = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            j N1;
            r1.e(this.f29736a);
            this.f29736a.f6985h = new j6.b(this.f29737b);
            this.f29736a.f6985h.setCancelable(false);
            g.this.t(this.f29736a);
            this.f29736a.f6985h.show();
            int f10 = g0.f34458c.f(124);
            int f11 = g0.f34458c.f(124);
            if (this.f29736a.j() && this.f29736a.f6985h.getWindow() != null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.copyFrom(this.f29736a.f6985h.getWindow().getAttributes());
                j jVar = this.f29736a.f6984g;
                if (jVar != null && (N1 = jVar.N1()) != null) {
                    u T0 = N1.T0();
                    u R0 = N1.R0();
                    if (T0 != null || R0 != null) {
                        int s10 = y2.a.s(this.f29737b);
                        int p10 = y2.a.p(this.f29737b, null);
                        if (T0 != null) {
                            f10 = x3.h.d(u.d(T0, s10));
                        }
                        if (R0 != null) {
                            f11 = x3.h.d(u.d(R0, p10));
                        }
                    }
                }
                layoutParams.width = f10;
                layoutParams.height = f11;
                this.f29736a.f6985h.getWindow().setAttributes(layoutParams);
            }
            r1.c cVar = this.f29736a;
            r1.a(cVar.f6984g, cVar.f6985h, cVar.j());
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AlertDialog f29739a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r1.c f29740b;

        b(AlertDialog alertDialog, r1.c cVar) {
            this.f29739a = alertDialog;
            this.f29740b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f29739a.setTitle(this.f29740b.f6979b);
            this.f29739a.setMessage(this.f29740b.f6980c);
            AlertDialog alertDialog = this.f29739a;
            if (alertDialog instanceof j6.b) {
                j6.b bVar = (j6.b) alertDialog;
                bVar.l(this.f29740b.f6978a == 1 ? 1 : 0);
                bVar.g(this.f29740b.f6978a == 0);
                bVar.i(this.f29740b.f6981d);
                bVar.j(this.f29740b.f6982e);
                if (g0.f34473r.i(this.f29740b.f6983f)) {
                    r1.c cVar = this.f29740b;
                    int i10 = cVar.f6978a;
                    String str = cVar.f6983f;
                    if (i10 == 1) {
                        bVar.f(str, false);
                    } else {
                        bVar.f(str, true);
                    }
                    bVar.e();
                }
            }
        }
    }

    g() {
    }

    private r1.c q(Activity activity) {
        return (r1.c) i2.b.c(activity, r1.c.class, new x3.b() { // from class: j6.f
            @Override // x3.b
            public final Object a(Object obj) {
                r1.c r10;
                r10 = g.r((Activity) obj);
                return r10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r1.c r(Activity activity) {
        return new r1.c();
    }

    @Override // com.genexus.android.core.controls.r1.d
    public int a(Activity activity) {
        return q(activity).f6982e;
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void b(Activity activity, int i10) {
        r1.c q10 = q(activity);
        q10.f6981d = i10;
        t(q10);
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void c(Activity activity, String str) {
        r1.c q10 = q(activity);
        q10.f6979b = str;
        t(q10);
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void d(Activity activity, String str, String str2) {
        r1.c q10 = q(activity);
        if (activity.isFinishing()) {
            return;
        }
        if (str != null) {
            q10.f6979b = str;
        }
        if (str2 != null) {
            q10.f6980c = str2;
        }
        s(activity, q10);
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void e(Activity activity, int i10) {
        r1.c q10 = q(activity);
        q10.f6978a = i10;
        t(q10);
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void f(Activity activity) {
        r1.e(q(activity));
    }

    @Override // com.genexus.android.core.controls.r1.d
    public String g(Activity activity) {
        return q(activity).f6980c;
    }

    @Override // com.genexus.android.core.controls.r1.d
    public String getType() {
        return "idLottie";
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void h(Activity activity, int i10) {
        r1.c q10 = q(activity);
        q10.f6982e = i10;
        t(q10);
    }

    @Override // com.genexus.android.core.controls.r1.d
    public r1.c i(Activity activity) {
        return q(activity);
    }

    @Override // com.genexus.android.core.controls.r1.d
    public int j(Activity activity) {
        return q(activity).f6978a;
    }

    @Override // com.genexus.android.core.controls.r1.d
    public int k(Activity activity) {
        return q(activity).f6981d;
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void l(Activity activity) {
        t(q(activity));
    }

    @Override // com.genexus.android.core.controls.r1.d
    public String m(Activity activity) {
        return q(activity).f6979b;
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void n(Activity activity, String str) {
        r1.c q10 = q(activity);
        q10.f6980c = str;
        t(q10);
    }

    @Override // com.genexus.android.core.controls.r1.d
    public void o(Activity activity, String str) {
        r1.c q10 = q(activity);
        q10.f6983f = str;
        t(q10);
    }

    public void s(Activity activity, r1.c cVar) {
        g0.f34458c.h(new a(cVar, activity));
    }

    public void t(r1.c cVar) {
        AlertDialog alertDialog = cVar.f6985h;
        if (alertDialog == null) {
            return;
        }
        g0.f34458c.h(new b(alertDialog, cVar));
    }
}
