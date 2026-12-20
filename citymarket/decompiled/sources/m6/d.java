package m6;

import h2.u0;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: d, reason: collision with root package name */
    private static d f31112d;

    /* renamed from: e, reason: collision with root package name */
    private static Hashtable f31113e = new Hashtable();

    /* renamed from: f, reason: collision with root package name */
    private static Object f31114f = new Object();

    /* renamed from: g, reason: collision with root package name */
    private static boolean f31115g = false;

    /* renamed from: a, reason: collision with root package name */
    private Object f31116a = new Object();

    /* renamed from: b, reason: collision with root package name */
    protected Hashtable f31117b = new Hashtable();

    /* renamed from: c, reason: collision with root package name */
    private Object f31118c = new Object();

    d() {
    }

    public static void a() {
    }

    public static d l() {
        synchronized (f31114f) {
            try {
                if (f31112d == null) {
                    f31112d = new r();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f31112d;
    }

    public static d m(u0 u0Var) {
        return l();
    }

    private void s(int i10) {
        synchronized (this.f31116a) {
            this.f31117b.remove(new Integer(i10));
        }
    }

    public void b(u0 u0Var, int i10, String str) {
        if (r(i10, str)) {
            h(u0Var, i10, str, false, true).commit();
        }
    }

    protected int c() {
        int I1;
        do {
            I1 = (int) (h2.g.I1() * 2.147483647E9d);
        } while (this.f31117b.get(new Integer(I1)) != null);
        return I1;
    }

    public x d(t tVar) {
        x n10 = n(tVar);
        synchronized (this.f31116a) {
            try {
                int c10 = c();
                n10.h(c10);
                this.f31117b.put(new Integer(c10), n10);
                h2.e.e(n10.e());
                if (h2.e.a() == -1) {
                    h2.e.d(c10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (t.e()) {
            t.a(n10.d());
        }
        return n10;
    }

    public void e(int i10) {
        x o10 = o(i10);
        if (o10 != null) {
            try {
                o10.c();
            } finally {
                s(i10);
            }
        }
    }

    public void f() {
        Vector vector = new Vector();
        Enumeration keys = this.f31117b.keys();
        while (keys.hasMoreElements()) {
            vector.addElement((Integer) keys.nextElement());
        }
        Enumeration elements = vector.elements();
        while (elements.hasMoreElements()) {
            try {
                e(((Integer) elements.nextElement()).intValue());
            } catch (Throwable th) {
                System.err.println("DBConnectionManager.disconnectAll: " + th.toString());
            }
        }
    }

    public void g(u0 u0Var, int i10, String str, String str2) {
        n6.d h10 = h(u0Var, i10, str, false, true);
        synchronized (this.f31118c) {
            try {
                if (f31115g) {
                    f31115g = false;
                    h10 = h(u0Var, i10, str, false, true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Statement createStatement = h10.createStatement();
        if (h2.c.b().c() && h10.v().f31636n.i() && !h10.getAutoCommit()) {
            h10.setAutoCommit(true);
        }
        try {
            createStatement.executeUpdate(str2);
            createStatement.close();
        } catch (SQLException e10) {
            try {
                createStatement.close();
            } catch (SQLException e11) {
                System.err.println(e11.getMessage());
            }
            throw e10;
        }
    }

    public abstract n6.d h(u0 u0Var, int i10, String str, boolean z10, boolean z11);

    public String i(u0 u0Var, int i10, String str) {
        return h(u0Var, i10, str, true, false).u();
    }

    public n6.a j(int i10, String str) {
        return o(i10).f().f(str);
    }

    public n6.a k(int i10, String str) {
        x p10 = p(i10);
        if (p10 != null) {
            return p10.f().f(str);
        }
        return null;
    }

    protected abstract x n(t tVar);

    public x o(int i10) {
        x xVar = (x) this.f31117b.get(new Integer(i10));
        if (xVar != null) {
            return xVar;
        }
        throw new IllegalArgumentException("Can't find user information for handle " + i10);
    }

    public x p(int i10) {
        return (x) this.f31117b.get(new Integer(i10));
    }

    public String q(u0 u0Var, int i10, String str) {
        return h(u0Var, i10, str, true, false).getUserName();
    }

    public abstract boolean r(int i10, String str);

    public void t(u0 u0Var, int i10, String str) {
        if (r(i10, str)) {
            h(u0Var, i10, str, false, true).rollback();
        }
    }
}
