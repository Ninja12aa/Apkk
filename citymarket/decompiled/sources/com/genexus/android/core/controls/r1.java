package com.genexus.android.core.controls;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import java.util.HashMap;

/* loaded from: classes.dex */
public class r1 {

    /* renamed from: a, reason: collision with root package name */
    private static d f6967a;

    /* renamed from: b, reason: collision with root package name */
    private static d f6968b = new b(null);

    /* renamed from: c, reason: collision with root package name */
    private static HashMap f6969c = new HashMap();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AlertDialog f6970a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f6971b;

        a(AlertDialog alertDialog, c cVar) {
            this.f6970a = alertDialog;
            this.f6971b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f6970a.dismiss();
            } catch (IllegalArgumentException e10) {
                u3.g0.f34465j.b("Cannot dismiss progress dialog " + e10.getMessage());
            }
            if (this.f6971b.f6985h != null) {
                u3.g0.f34456a.getLifecycle().k(this.f6971b.f6985h);
                this.f6971b.f6985h = null;
            }
        }
    }

    private static class b implements d {

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f6972a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Activity f6973b;

            a(c cVar, Activity activity) {
                this.f6972a = cVar;
                this.f6973b = activity;
            }

            @Override // java.lang.Runnable
            public void run() {
                r1.e(this.f6972a);
                this.f6972a.f6985h = new ProgressDialog(this.f6973b);
                this.f6972a.f6985h.setCancelable(false);
                b.this.r(this.f6972a);
                this.f6972a.f6985h.show();
                u3.g0.f34456a.getLifecycle().j(this.f6972a.f6985h);
                c cVar = this.f6972a;
                r1.a(cVar.f6984g, cVar.f6985h, false);
            }
        }

        /* renamed from: com.genexus.android.core.controls.r1$b$b, reason: collision with other inner class name */
        class RunnableC0114b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ AlertDialog f6975a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f6976b;

            RunnableC0114b(AlertDialog alertDialog, c cVar) {
                this.f6975a = alertDialog;
                this.f6976b = cVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f6975a.setTitle(this.f6976b.f6979b);
                this.f6975a.setMessage(this.f6976b.f6980c);
                AlertDialog alertDialog = this.f6975a;
                if (alertDialog instanceof ProgressDialog) {
                    ProgressDialog progressDialog = (ProgressDialog) alertDialog;
                    progressDialog.setProgressStyle(this.f6976b.f6978a == 1 ? 1 : 0);
                    progressDialog.setIndeterminate(this.f6976b.f6978a == 0);
                    progressDialog.setMax(this.f6976b.f6981d);
                    progressDialog.setProgress(this.f6976b.f6982e);
                }
            }
        }

        class c implements x3.b {
            c() {
            }

            @Override // x3.b
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public c a(Activity activity) {
                return new c();
            }
        }

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        private static c p(Activity activity) {
            return (c) i2.b.c(activity, c.class, new c());
        }

        @Override // com.genexus.android.core.controls.r1.d
        public int a(Activity activity) {
            return p(activity).f6982e;
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void b(Activity activity, int i10) {
            c p10 = p(activity);
            p10.f6981d = i10;
            r(p10);
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void c(Activity activity, String str) {
            c p10 = p(activity);
            p10.f6979b = str;
            r(p10);
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void d(Activity activity, String str, String str2) {
            c p10 = p(activity);
            if (activity == null || !activity.isFinishing()) {
                if (str != null) {
                    p10.f6979b = str;
                }
                if (str2 != null) {
                    p10.f6980c = str2;
                }
                q(activity, p10);
            }
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void e(Activity activity, int i10) {
            c p10 = p(activity);
            p10.f6978a = i10;
            r(p10);
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void f(Activity activity) {
            r1.e(p(activity));
        }

        @Override // com.genexus.android.core.controls.r1.d
        public String g(Activity activity) {
            return p(activity).f6980c;
        }

        @Override // com.genexus.android.core.controls.r1.d
        public String getType() {
            return "default";
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void h(Activity activity, int i10) {
            c p10 = p(activity);
            p10.f6982e = i10;
            r(p10);
        }

        @Override // com.genexus.android.core.controls.r1.d
        public c i(Activity activity) {
            return p(activity);
        }

        @Override // com.genexus.android.core.controls.r1.d
        public int j(Activity activity) {
            return p(activity).f6978a;
        }

        @Override // com.genexus.android.core.controls.r1.d
        public int k(Activity activity) {
            return p(activity).f6981d;
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void l(Activity activity) {
            r(p(activity));
        }

        @Override // com.genexus.android.core.controls.r1.d
        public String m(Activity activity) {
            return p(activity).f6979b;
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void n(Activity activity, String str) {
            c p10 = p(activity);
            p10.f6980c = str;
            r(p10);
        }

        @Override // com.genexus.android.core.controls.r1.d
        public void o(Activity activity, String str) {
        }

        public void q(Activity activity, c cVar) {
            u3.g0.f34458c.h(new a(cVar, activity));
        }

        public void r(c cVar) {
            AlertDialog alertDialog = cVar.f6985h;
            if (alertDialog == null) {
                return;
            }
            u3.g0.f34458c.h(new RunnableC0114b(alertDialog, cVar));
        }
    }

    public static class c extends i2.a {

        /* renamed from: h, reason: collision with root package name */
        public AlertDialog f6985h;

        /* renamed from: a, reason: collision with root package name */
        public int f6978a = 0;

        /* renamed from: b, reason: collision with root package name */
        public String f6979b = null;

        /* renamed from: c, reason: collision with root package name */
        public String f6980c = null;

        /* renamed from: d, reason: collision with root package name */
        public int f6981d = 100;

        /* renamed from: e, reason: collision with root package name */
        public int f6982e = 0;

        /* renamed from: f, reason: collision with root package name */
        public String f6983f = null;

        /* renamed from: g, reason: collision with root package name */
        public p3.j f6984g = null;

        /* renamed from: i, reason: collision with root package name */
        public String f6986i = null;

        @Override // i2.a, i2.i
        public void e(Activity activity) {
            if (this.f6985h != null) {
                r1.e(this);
            }
        }

        public boolean j() {
            return (u3.g0.f34473r.i(this.f6979b) || u3.g0.f34473r.i(this.f6980c)) ? false : true;
        }
    }

    public interface d {
        int a(Activity activity);

        void b(Activity activity, int i10);

        void c(Activity activity, String str);

        void d(Activity activity, String str, String str2);

        void e(Activity activity, int i10);

        void f(Activity activity);

        String g(Activity activity);

        String getType();

        void h(Activity activity, int i10);

        c i(Activity activity);

        int j(Activity activity);

        int k(Activity activity);

        void l(Activity activity);

        String m(Activity activity);

        void n(Activity activity, String str);

        void o(Activity activity, String str);
    }

    public static void a(p3.j jVar, AlertDialog alertDialog, boolean z10) {
        if (jVar != null) {
            n5.t.B(jVar, alertDialog);
            p3.j P1 = jVar.P1();
            if (P1 != null) {
                n5.t.A(P1, alertDialog);
            }
            Integer t10 = n5.t.t(jVar.O1());
            if (t10 == null || alertDialog.getWindow() == null) {
                return;
            }
            alertDialog.getWindow().getDecorView().setBackgroundColor(t10.intValue());
        }
    }

    public static c b(Activity activity) {
        return new r1().d().i(activity);
    }

    public static void e(c cVar) {
        AlertDialog alertDialog = cVar.f6985h;
        if (alertDialog == null) {
            return;
        }
        u3.g0.f34458c.h(new a(alertDialog, cVar));
    }

    public static boolean f(Activity activity) {
        return b(activity).f6985h != null;
    }

    public static void g(x2.b bVar, boolean z10) {
        Activity e10 = bVar.getContext().e();
        d d10 = new r1().d();
        String name = bVar.p() != null ? bVar.p().getName() : null;
        c i10 = d10.i(e10);
        if (i10 == null || !u3.g0.f34473r.i(i10.f6986i) || i10.f6986i.equalsIgnoreCase(name)) {
            d10.f(e10);
        }
    }

    public static void h(d dVar) {
        f6969c.put(dVar.getType(), dVar);
    }

    public p3.j c(Activity activity) {
        d dVar = f6967a;
        if (dVar == null) {
            return null;
        }
        return dVar.i(activity).f6984g;
    }

    public d d() {
        d dVar = f6967a;
        return dVar != null ? dVar : f6968b;
    }

    public void i(Activity activity, p3.j jVar) {
        if (jVar != null) {
            if (jVar.N1() != null) {
                p3.j N1 = jVar.N1();
                if (f6969c.containsKey(N1.S0())) {
                    d dVar = (d) f6969c.get(N1.S0());
                    if (dVar != null && !dVar.equals(f6967a)) {
                        f6967a = dVar;
                    } else if (dVar == null) {
                        return;
                    } else {
                        dVar = f6967a;
                    }
                    dVar.o(activity, N1.getName());
                    f6967a.i(activity).f6984g = jVar;
                    return;
                }
            }
            if (f6967a != null) {
                f6967a = null;
                f6968b.i(activity).f6984g = jVar;
            }
        }
    }
}
