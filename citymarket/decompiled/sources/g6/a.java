package g6;

import a3.k;
import aa.g;
import aa.l;
import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import g6.a;
import h2.d0;
import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import n9.u;
import u3.g0;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: g, reason: collision with root package name */
    private static g6.c f28185g;

    /* renamed from: h, reason: collision with root package name */
    private static g6.c f28186h;

    /* renamed from: i, reason: collision with root package name */
    private static ScheduledExecutorService f28187i;

    /* renamed from: j, reason: collision with root package name */
    private static ScheduledFuture f28188j;

    /* renamed from: a, reason: collision with root package name */
    public static final e f28179a = new e(null);

    /* renamed from: b, reason: collision with root package name */
    private static long f28180b = 86400000;

    /* renamed from: c, reason: collision with root package name */
    private static f f28181c = f.WhenActivated;

    /* renamed from: d, reason: collision with root package name */
    private static EnumC0215a f28182d = EnumC0215a.WhenLaunched;

    /* renamed from: e, reason: collision with root package name */
    private static long f28183e = g0.f34470o.a().c("FIREBASE_LAST_FETCH_STAMP", 0);

    /* renamed from: f, reason: collision with root package name */
    private static long f28184f = g0.f34470o.a().c("FIREBASE_LAST_FETCH_STATUS", -1);

    /* renamed from: k, reason: collision with root package name */
    private static final d f28189k = new d();

    /* renamed from: l, reason: collision with root package name */
    private static final g6.c f28190l = new c();

    /* renamed from: m, reason: collision with root package name */
    private static final g6.c f28191m = new b();

    /* renamed from: g6.a$a, reason: collision with other inner class name */
    public enum EnumC0215a {
        WhenLaunched,
        Immediately,
        Manual
    }

    public static final class b implements g6.c {
        b() {
        }
    }

    public static final class c implements g6.c {
        c() {
        }
    }

    public static final class d implements k {
        d() {
        }

        @Override // a3.k
        public void a(Activity activity) {
            a.f28179a.i();
        }

        @Override // a3.k
        public void b(Activity activity) {
            ScheduledFuture scheduledFuture = a.f28188j;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            a.f28188j = null;
        }
    }

    public static final class e {

        /* renamed from: g6.a$e$a, reason: collision with other inner class name */
        static final class C0216a extends l implements z9.a {

            /* renamed from: b, reason: collision with root package name */
            public static final C0216a f28196b = new C0216a();

            C0216a() {
                super(0);
            }

            public final void a() {
                a.f28179a.h();
            }

            @Override // z9.a
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return u.f31761a;
            }
        }

        private e() {
        }

        public /* synthetic */ e(g gVar) {
            this();
        }

        private final void d() {
            o();
        }

        private final void f() {
            o();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            if (q()) {
                f();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void i() {
            if (w()) {
                h();
            } else if (x()) {
                u();
            }
        }

        private final boolean q() {
            if (a.f28183e == 0) {
                return true;
            }
            return System.currentTimeMillis() - a.f28183e >= a.f28180b && a.f28181c != f.Manual;
        }

        private final void u() {
            final C0216a c0216a = C0216a.f28196b;
            if (a.f28187i == null) {
                a.f28187i = Executors.newSingleThreadScheduledExecutor();
            }
            ScheduledExecutorService scheduledExecutorService = a.f28187i;
            a.f28188j = scheduledExecutorService != null ? scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: g6.b
                @Override // java.lang.Runnable
                public final void run() {
                    a.e.v(z9.a.this);
                }
            }, a.f28180b, a.f28180b, TimeUnit.MILLISECONDS) : null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void v(z9.a aVar) {
            aa.k.f(aVar, "$tmp0");
            aVar.b();
        }

        private final boolean w() {
            return a.f28181c == f.WhenActivated;
        }

        private final boolean x() {
            return a.f28181c == f.AfterElapsedTime;
        }

        public final void e(g6.c cVar) {
            aa.k.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a.f28185g = cVar;
            d();
        }

        public final void g(g6.c cVar) {
            aa.k.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            a.f28186h = cVar;
            f();
        }

        public final boolean j(String str) {
            aa.k.f(str, "key");
            o();
            return false;
        }

        public final Date k(String str) {
            aa.k.f(str, "key");
            o();
            Date nullDate = d0.nullDate();
            aa.k.e(nullDate, "nullDate()");
            return nullDate;
        }

        public final Date l(String str) {
            aa.k.f(str, "key");
            o();
            Date nullDate = d0.nullDate();
            aa.k.e(nullDate, "nullDate()");
            return nullDate;
        }

        public final double m(String str) {
            aa.k.f(str, "key");
            o();
            return 0.0d;
        }

        public final int n(String str) {
            aa.k.f(str, "key");
            o();
            return 0;
        }

        public final g6.d o() {
            a.g();
            return null;
        }

        public final String p(String str) {
            aa.k.f(str, "key");
            o();
            return "";
        }

        public final boolean r(String str) {
            o();
            return false;
        }

        public final long s() {
            return a.f28184f;
        }

        public final Date t() {
            if (a.f28183e != 0) {
                return new Date(a.f28183e);
            }
            Date nullDate = d0.nullDate();
            aa.k.e(nullDate, "nullDate()");
            return nullDate;
        }
    }

    public enum f {
        WhenActivated,
        AfterElapsedTime,
        Manual
    }

    public static final /* synthetic */ g6.d g() {
        return null;
    }
}
