package h2;

import com.medallia.digital.mobilesdk.o2;
import java.util.Date;
import java.util.Hashtable;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class u0 extends k6.e {

    /* renamed from: p, reason: collision with root package name */
    public static v6.u f28569p = v6.q.a();

    /* renamed from: q, reason: collision with root package name */
    private static final p6.a f28570q = p6.b.a(u0.class);

    /* renamed from: c, reason: collision with root package name */
    private String f28571c;

    /* renamed from: d, reason: collision with root package name */
    private p0 f28572d;

    /* renamed from: f, reason: collision with root package name */
    private String f28574f;

    /* renamed from: g, reason: collision with root package name */
    public Class f28575g;

    /* renamed from: m, reason: collision with root package name */
    protected l6.u f28581m;

    /* renamed from: e, reason: collision with root package name */
    private v6.t f28573e = new v6.k();

    /* renamed from: h, reason: collision with root package name */
    public boolean f28576h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f28577i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f28578j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f28579k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f28580l = false;

    /* renamed from: n, reason: collision with root package name */
    private Hashtable f28582n = new Hashtable();

    /* renamed from: o, reason: collision with root package name */
    int f28583o = 9999;

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u0(Class cls) {
        p0 p0Var;
        String o10;
        String str;
        this.f28572d = l6.v.f30570r.j();
        this.f28574f = "";
        l6.v.f30570r.h(this, cls);
        if (f28569p.get() != null) {
            this.f28572d = ((u0) f28569p.get()).j();
        }
        l6.v.f30554b.d(this.f28575g);
        if (f28569p.get() == null) {
            f28569p.set(this);
        }
        try {
            o10 = h().o();
            this.f28574f = o10;
        } catch (InternalError unused) {
            this.f28574f = "";
        }
        if (!o10.startsWith(o2.f23978c) && !this.f28574f.startsWith("http") && (this.f28574f.length() <= 2 || this.f28574f.charAt(1) != ':')) {
            str = o2.f23978c + this.f28574f;
            this.f28574f = str;
            p0Var = this.f28572d;
            if (p0Var == null) {
                p0Var.d(this.f28574f);
                return;
            }
            return;
        }
        str = this.f28574f;
        this.f28574f = str;
        p0Var = this.f28572d;
        if (p0Var == null) {
        }
    }

    public static u0 m() {
        u0 u0Var = (u0) f28569p.get();
        if (u0Var == null) {
            p6.a aVar = f28570q;
            if (aVar.g()) {
                aVar.b(new Date() + " - Cannot find ModelContext for thread " + Thread.currentThread());
            }
        }
        return u0Var;
    }

    public static u0 n(Class cls) {
        u0 m10 = m();
        return m10 != null ? m10 : new u0(cls);
    }

    public static Class o() {
        return m() == null ? l6.v.f30554b.e() : m().f28575g;
    }

    public Date b(Date date, boolean z10) {
        return l6.v.f30570r.c(this, date, z10);
    }

    public void c(int i10, k6.a aVar) {
        l6.v.f30570r.b(this, i10, aVar);
    }

    public k6.a d(int i10, k6.a aVar) {
        return l6.v.f30570r.i(this, i10, aVar);
    }

    public String e(String str) {
        return j().f(str);
    }

    public String f(String str) {
        return j().b(str);
    }

    public String g(String str) {
        return j().a(str);
    }

    public l6.a h() {
        return l6.v.f30570r.e(this.f28575g);
    }

    public TimeZone i() {
        return l6.v.f30570r.g(this);
    }

    public p0 j() {
        return this.f28572d;
    }

    public String k() {
        return j().getLanguage();
    }

    public String l(String str) {
        return j().e(str);
    }

    public String p() {
        if (this.f28571c == null) {
            this.f28571c = r().i();
        }
        return this.f28571c;
    }

    public String q() {
        return g.I0(this.f28575g);
    }

    public l6.u r() {
        if (this.f28581m == null) {
            this.f28581m = l6.v.f30570r.f(this.f28575g);
        }
        return this.f28581m;
    }

    public String s() {
        return this.f30175b.f28486n;
    }

    public boolean t() {
        return l6.v.f30570r.d(this);
    }

    public Date u(Date date, boolean z10) {
        return l6.v.f30570r.a(this, date, z10);
    }

    public void v(String str) {
        this.f30175b.f28486n = str;
    }
}
