package h2;

import java.util.Vector;

/* loaded from: classes.dex */
public abstract class z {

    /* renamed from: f, reason: collision with root package name */
    protected static t0 f28606f = null;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f28607g = false;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f28608h = false;

    /* renamed from: i, reason: collision with root package name */
    private static Vector f28609i = new Vector();

    /* renamed from: j, reason: collision with root package name */
    private static boolean f28610j = false;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f28611k = false;

    /* renamed from: l, reason: collision with root package name */
    private static final String f28612l = g.v1();

    /* renamed from: m, reason: collision with root package name */
    private static boolean f28613m = false;

    /* renamed from: c, reason: collision with root package name */
    int f28616c;

    /* renamed from: d, reason: collision with root package name */
    protected u0 f28617d;

    /* renamed from: a, reason: collision with root package name */
    protected boolean f28614a = false;

    /* renamed from: b, reason: collision with root package name */
    protected boolean f28615b = true;

    /* renamed from: e, reason: collision with root package name */
    private boolean f28618e = false;

    public z(Class cls) {
        c.b().k(true);
        b.z(cls);
        z0.f28619h = "reorg.cfg";
        this.f28617d = new u0(cls);
        this.f28616c = b.r().d(m6.t.i(this.f28617d.p())).d();
        f28606f = b.r().o(this.f28616c).e().getMessages();
    }

    public static void a(String str) {
    }

    public static void b(String str) {
        if (f28607g) {
            return;
        }
        a.c(str);
    }

    public static boolean d(String str) {
        if (f28610j) {
            return f28609i.contains(str);
        }
        return false;
    }

    public static boolean f() {
        return f28608h;
    }

    public abstract void c();

    protected int e() {
        return this.f28616c;
    }
}
