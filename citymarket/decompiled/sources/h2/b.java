package h2;

import java.sql.SQLException;
import java.util.Date;
import java.util.Enumeration;
import java.util.Vector;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: b, reason: collision with root package name */
    public static Object f28413b;

    /* renamed from: g, reason: collision with root package name */
    private static Thread f28418g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile boolean f28419h;

    /* renamed from: i, reason: collision with root package name */
    static Date f28420i;

    /* renamed from: j, reason: collision with root package name */
    private static boolean f28421j;

    /* renamed from: k, reason: collision with root package name */
    public static boolean f28422k;

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f28412a = j.f28512a;

    /* renamed from: c, reason: collision with root package name */
    public static Object f28414c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static Class f28415d = c.b().getClass();

    /* renamed from: e, reason: collision with root package name */
    private static Vector f28416e = new Vector();

    /* renamed from: f, reason: collision with root package name */
    static Class f28417f = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread unused = b.f28418g = null;
            b.B();
        }
    }

    static {
        f28418g = null;
        try {
            if (!t6.c.c() && !t6.c.b() && !x0.isClassPresent("org.eclipse.swt.widgets.Shell")) {
                f28418g = new Thread(new a(), "ShutdownThread");
                Runtime.getRuntime().addShutdownHook(f28418g);
            }
        } catch (Throwable unused) {
        }
        f28419h = false;
        f28421j = true;
        f28422k = false;
    }

    public static void A(Class cls, boolean z10) {
        if (f28419h) {
            return;
        }
        u6.c.a();
        f28419h = true;
        f28415d = cls;
        e.f(new u0(cls));
        j.f28512a = e.c().h().k();
        m6.t.c(e.c().r().p());
        f28420i = new Date();
    }

    public static void B() {
        C();
        if (f28416e != null) {
            for (int i10 = 0; i10 < f28416e.size(); i10++) {
                try {
                    ((m0) f28416e.elementAt(i10)).a();
                } catch (Throwable th) {
                    System.err.println("[Shutdown] " + th.toString());
                }
            }
            f28416e.removeAllElements();
        }
        m6.d.l().f();
    }

    public static void C() {
        if (f28418g != null) {
            try {
                Runtime.getRuntime().removeShutdownHook(f28418g);
                f28418g = null;
            } catch (Throwable unused) {
            }
        }
    }

    public static void D(u0 u0Var, int i10, String str, m6.n nVar) {
        E(u0Var, i10, str, nVar, "<unknown>");
    }

    public static void E(u0 u0Var, int i10, String str, m6.n nVar, String str2) {
        m6.x o10 = r().o(i10);
        l(u0Var, o10, str2, "before_rollback", str);
        try {
            s(u0Var).t(u0Var, i10, str);
            l(u0Var, o10, str2, "after_rollback", str);
        } catch (SQLException e10) {
            c(u0Var, i10, "Application.rollback", e10);
        }
    }

    public static void F(u0 u0Var, int i10, m6.n nVar, String str) {
        Enumeration g10 = r().o(i10).f().g();
        while (g10.hasMoreElements()) {
            E(u0Var, i10, ((n6.a) g10.nextElement()).a(), nVar, str);
        }
    }

    public static void G(Class cls) {
        f28417f = cls;
    }

    public static void a(int i10, String str, Exception exc) {
        c.b().a().a(i10, exc, "runtimedb", str, 0);
    }

    public static void b(u0 u0Var, int i10, String str, Exception exc) {
        a(i10, str, exc);
    }

    public static void c(u0 u0Var, int i10, String str, SQLException sQLException) {
        b(u0Var, i10, str, sQLException);
    }

    public static void e() {
        h();
        m();
    }

    public static void f(u0 u0Var, Object obj, int i10) {
        if (f28413b == obj) {
            if (o().h().e() || !o().h().g()) {
                f28413b = f28413b;
            }
            g(u0Var, i10);
            e();
            f28413b = null;
        }
        if (obj instanceof y) {
            ((y) obj).f(obj.getClass().getName());
        }
    }

    public static void g(u0 u0Var, int i10) {
        try {
            s(u0Var).e(i10);
        } catch (SQLException e10) {
            System.err.println("cleanupConnection/Can't disconnect " + i10 + " text: " + e10.getMessage());
        }
    }

    public static void h() {
        v6.z.b().a();
        for (int i10 = 0; i10 < f28416e.size(); i10++) {
            ((m0) f28416e.elementAt(i10)).a();
        }
        f28416e.removeAllElements();
    }

    public static void i(u0 u0Var, int i10, String str) {
        j(u0Var, i10, str, null, "<unknown>");
    }

    public static void j(u0 u0Var, int i10, String str, m6.n nVar, String str2) {
        m6.x o10 = r().o(i10);
        l(u0Var, o10, str2, "before_commit", str);
        try {
            s(u0Var).b(u0Var, i10, str);
            l(u0Var, o10, str2, "after_commit", str);
        } catch (SQLException e10) {
            c(u0Var, i10, "Application.commit", e10);
        }
    }

    public static void k(u0 u0Var, int i10, m6.n nVar, String str) {
        Enumeration g10 = r().o(i10).f().g();
        while (g10.hasMoreElements()) {
            j(u0Var, i10, ((n6.a) g10.nextElement()).a(), nVar, str);
        }
    }

    private static void l(u0 u0Var, m6.x xVar, String str, String str2, String str3) {
        if (str3.equals("DEFAULT")) {
            String f10 = u0Var.r().f(str2);
            if (xVar == null || f10.equals("")) {
                return;
            }
            try {
                if (m6.j.a(u0Var, xVar.d(), f28415d, d0.getClassName(f10.toLowerCase()), new Object[]{str})) {
                    return;
                }
                b(u0Var, xVar.d(), "EventHandling(" + str2 + ")", new RuntimeException(" Can't execute dynamic call " + d0.getClassName(f10.toLowerCase())));
            } catch (Exception e10) {
                System.err.println("Event" + str2 + " -> " + e10.toString());
                b(u0Var, xVar.d(), "EventHandling(" + str2 + ")", e10);
            }
        }
    }

    public static void m() {
        n();
    }

    public static void n() {
        if (c.b().c()) {
            v6.b0.c();
        } else {
            v6.d0.f();
        }
        try {
            if (c.b().g()) {
                if (f28412a) {
                    System.err.println("Exiting VM (1)...");
                }
                B();
                System.exit((c.b().c() && v6.b0.a()) ? 1 : 0);
            }
        } catch (SecurityException unused) {
        }
    }

    public static u0 o() {
        return e.c();
    }

    public static s0 p() {
        return e.b();
    }

    public static f q() {
        return (f) e.c().r();
    }

    public static m6.d r() {
        return m6.d.l();
    }

    public static m6.d s(u0 u0Var) {
        return m6.d.m(u0Var);
    }

    public static Class t() {
        return f28417f;
    }

    public static String u(u0 u0Var, int i10, String str) {
        r().o(i10);
        try {
            return s(u0Var).q(u0Var, i10, str);
        } catch (SQLException e10) {
            x0.errorHandler("getDBMSUser()" + e10.getErrorCode() + " SQLState " + e10.getSQLState() + " Statement", e10);
            return null;
        }
    }

    public static String v(u0 u0Var, int i10, String str) {
        try {
            return s(u0Var).i(u0Var, i10, str);
        } catch (SQLException e10) {
            x0.errorHandler("getDBMSVersion()" + e10.getErrorCode() + " SQLState " + e10.getSQLState() + " Statement", e10);
            return null;
        }
    }

    public static int w(u0 u0Var) {
        return r().d(m6.t.i(u0Var.p())).d();
    }

    public static boolean x() {
        return f28421j;
    }

    public static boolean y() {
        return e.c() != null;
    }

    public static void z(Class cls) {
        A(cls, true);
    }
}
