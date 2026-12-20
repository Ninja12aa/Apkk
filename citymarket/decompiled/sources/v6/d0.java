package v6;

import h2.q0;
import h2.w0;
import java.util.Vector;

/* loaded from: classes.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    private static c0[] f34697a;

    /* renamed from: b, reason: collision with root package name */
    private static Vector f34698b = new Vector();

    /* renamed from: c, reason: collision with root package name */
    private static int f34699c = -1;

    /* renamed from: d, reason: collision with root package name */
    private static int f34700d = 0;

    /* renamed from: e, reason: collision with root package name */
    private static h2.v f34701e;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0 f34702a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f34703b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object[] f34704c;

        a(q0 q0Var, int i10, Object[] objArr) {
            this.f34702a = q0Var;
            this.f34703b = i10;
            this.f34704c = objArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            m6.u.a();
            this.f34702a.b(this.f34703b, this.f34704c);
            m6.u.b();
            d0.a();
        }
    }

    protected static synchronized void a() {
        synchronized (d0.class) {
            f34700d--;
            d0.class.notify();
        }
    }

    public static synchronized void b() {
        synchronized (d0.class) {
            try {
                if (f34697a != null) {
                    int i10 = 0;
                    while (true) {
                        c0[] c0VarArr = f34697a;
                        if (i10 >= c0VarArr.length) {
                            break;
                        }
                        c0 c0Var = c0VarArr[i10];
                        if (c0Var != null) {
                            synchronized (c0Var) {
                                f34697a[i10].c();
                                f34697a[i10].notify();
                                f34697a[i10] = null;
                            }
                        }
                        i10++;
                    }
                }
                f34697a = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected static synchronized Object[] c() {
        synchronized (d0.class) {
            if (f34698b.size() <= 0) {
                return null;
            }
            Object[] objArr = (Object[]) f34698b.firstElement();
            f34698b.removeElement(objArr);
            return objArr;
        }
    }

    protected static synchronized void d() {
        synchronized (d0.class) {
            f34700d++;
        }
    }

    public static synchronized void e(q0 q0Var, int i10, Object[] objArr) {
        synchronized (d0.class) {
            try {
                if (f34697a == null) {
                    f34697a = new c0[w0.u().d()];
                    f34701e = new h2.v();
                }
                d();
                if (f34697a.length == 0) {
                    new Thread(new a(q0Var, i10, objArr), "SubmitThread-" + i10).start();
                    return;
                }
                f34701e.d();
                f34701e.j(objArr);
                int i11 = 0;
                while (true) {
                    c0[] c0VarArr = f34697a;
                    if (i11 >= c0VarArr.length) {
                        f34698b.addElement(new Object[]{q0Var, new Integer(i10), f34701e.f()});
                        return;
                    }
                    if (c0VarArr[i11] == null) {
                        c0VarArr[i11] = new c0(i11);
                        f34697a[i11].start();
                        while (!f34697a[i11].b()) {
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                    synchronized (f34697a[i11]) {
                        try {
                            if (!f34697a[i11].a()) {
                                f34697a[i11].d(q0Var, i10, (Object[]) new h2.w(f34701e.f()).d());
                                f34697a[i11].notify();
                                return;
                            }
                        } finally {
                        }
                    }
                    i11++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void f() {
        synchronized (d0.class) {
            try {
                if (f34700d > 0) {
                    System.err.println("Waiting for " + f34700d + " submitted procs to end...");
                }
                while (f34700d > 0) {
                    try {
                        d0.class.wait();
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
