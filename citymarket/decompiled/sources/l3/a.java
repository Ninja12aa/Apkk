package l3;

import android.content.Context;
import android.os.Build;
import android.webkit.URLUtil;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.activities.d0;
import com.medallia.digital.mobilesdk.o2;
import e3.h0;
import e3.i0;
import e3.z;
import i2.w;
import java.util.Arrays;
import java.util.Iterator;
import l3.l;
import n5.u;
import org.sqldroid.SQLDroidHelper;
import u3.g0;
import u4.e;
import x3.v;

/* loaded from: classes.dex */
public class a implements u4.e {

    /* renamed from: a, reason: collision with root package name */
    private final z f30461a;

    /* renamed from: b, reason: collision with root package name */
    private Context f30462b;

    /* renamed from: c, reason: collision with root package name */
    private b2.c f30463c;

    /* renamed from: d, reason: collision with root package name */
    private e.b f30464d;

    /* renamed from: e, reason: collision with root package name */
    private l.a f30465e;

    /* renamed from: h, reason: collision with root package name */
    private u3.c f30468h;

    /* renamed from: f, reason: collision with root package name */
    private boolean f30466f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f30467g = false;

    /* renamed from: i, reason: collision with root package name */
    private final Runnable f30469i = new RunnableC0253a();

    /* renamed from: l3.a$a, reason: collision with other inner class name */
    class RunnableC0253a implements Runnable {
        RunnableC0253a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.e();
        }
    }

    public a(z zVar) {
        this.f30461a = zVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (r(new i2.e(this.f30462b))) {
            this.f30462b.startActivity(d0.o(this.f30462b));
        }
    }

    private void f() {
        new Thread(null, this.f30469i, "BackgroundCheckMetadata").start();
    }

    private void j() {
        String R0 = this.f30461a.n().R0();
        if (R0 == null) {
            return;
        }
        h0 x10 = this.f30461a.h().x(R0);
        if (x10 instanceof e3.g) {
            g0.f34477v.a((e3.g) x10);
        }
    }

    private void k() {
        h0 x10 = this.f30461a.h().x(this.f30461a.e());
        if (x10 != null) {
            this.f30461a.s0(x10);
            return;
        }
        throw new IllegalArgumentException("Could not find the DataView for the main: " + this.f30461a.e());
    }

    private void l(i0 i0Var) {
        g6.a.f28179a.o();
    }

    public static boolean m(z zVar, String str) {
        String name = Thread.currentThread().getName();
        u3.h0 h0Var = zVar.f27247h;
        boolean z10 = name.equalsIgnoreCase("BackgroundCheckMetadata") && str.equalsIgnoreCase(h0Var != null ? h0Var.d(zVar.e()) : "");
        u3.h0 h0Var2 = zVar.f27247h;
        return z10 || (name.equalsIgnoreCase("AppInitialization") && str.equalsIgnoreCase(h0Var2 != null ? h0Var2.b() : ""));
    }

    private boolean o(Context context) {
        t3.b c10;
        t3.b c11 = i.c(context, String.format("%s.properties", v.i(this.f30461a.e())));
        if (c11 == null || (c10 = c11.c("properties")) == null) {
            return false;
        }
        i0 i0Var = new i0();
        i0Var.g0(c10);
        this.f30461a.t0(i0Var);
        return true;
    }

    private void p(Context context) {
        g gVar = new g(context, this.f30461a.e());
        Iterator it = Arrays.asList(new m3.j(context, this.f30461a), new m3.f(context, true, this.f30461a), new m3.k(context), new m3.h(context, this.f30461a), new m3.c(context), new m3.a(gVar), new m3.i(gVar), new m3.d(context, gVar), new m3.e(context, gVar), new m3.g(gVar), new m3.b(context, this.f30461a)).iterator();
        while (it.hasNext()) {
            ((h) it.next()).a();
        }
    }

    private boolean r(b2.c cVar) {
        if (g0.f34461f.d() && g0.f34461f.c(this.f30461a.d())) {
            g0.f34465j.b("start get remote version");
            k h10 = h();
            g0.f34465j.b("end get remote version");
            g0.f34465j.b("start check for update");
            if (h10 != null) {
                if (this.f30461a.o() < h10.b()) {
                    this.f30461a.h().Q(false);
                    this.f30461a.h().P(false);
                    return true;
                }
                int h11 = (int) cVar.h(i.h(this.f30461a) + this.f30461a.o() + "-MinorVersion", this.f30461a.p());
                if (this.f30461a.o() == h10.b() && h11 < h10.c()) {
                    this.f30461a.h().Q(false);
                    return true;
                }
            }
            g0.f34465j.b("end check for update");
        }
        return false;
    }

    private void t(Context context, z zVar) {
        h6.d h10;
        if (g0.f34469n.a() && (h10 = g0.f34469n.h()) != null) {
            h10.a(context, zVar);
            if (g0.f34469n.d() || Build.VERSION.SDK_INT < 33) {
                h10.d();
                return;
            }
            h10.c();
            if (this.f30461a.t()) {
                g0.f34478w.i(ActivityHelper.j(), g0.f34469n.l(), h10);
            }
        }
    }

    private void u() {
        String O0 = this.f30461a.n().O0();
        if (v.d(O0)) {
            this.f30468h.setString("NotificationsPanelName", O0);
        }
    }

    @Override // u4.e
    public z a() {
        return this.f30461a;
    }

    @Override // u4.e
    public final f b(b2.c cVar, Context context, l.a aVar, e.b bVar) {
        this.f30463c = cVar;
        this.f30462b = context;
        this.f30464d = bVar;
        this.f30465e = aVar;
        this.f30468h = g0.f34470o.d(this.f30461a);
        return n();
    }

    @Override // u4.e
    public void c(Context context) {
        new m3.f(context, false, this.f30461a).a();
        if (o(context)) {
            i(this.f30461a);
        }
    }

    public void g(Context context) {
        this.f30462b = context;
        f();
    }

    protected k h() {
        return g0.f34461f.r();
    }

    protected void i(z zVar) {
        g0.f34465j.l(zVar.n());
    }

    protected f n() {
        String d10 = this.f30461a.d();
        if (d10 != null && d10.endsWith(o2.f23978c)) {
            d10 = d10.substring(0, d10.length() - 1);
        }
        if (!URLUtil.isNetworkUrl(d10)) {
            if (!this.f30461a.X()) {
                return f.e(3);
            }
            this.f30467g = true;
        }
        this.f30461a.f27247h = new u3.h0(d10);
        this.f30461a.f27247h.x(u.f31618a.a());
        this.f30461a.h().Q(true);
        if (!this.f30467g) {
            f s10 = s();
            if (s10.b() == 1 || s10.b() == 2) {
                return s10;
            }
        }
        p(this.f30462b);
        this.f30461a.h().P(true);
        this.f30461a.h().Q(false);
        if (this.f30467g) {
            return f.e(3);
        }
        k();
        i(this.f30461a);
        Context context = this.f30462b;
        SQLDroidHelper.initialize(context, new a3.d(context));
        if (this.f30461a.a0()) {
            g0.f34465j.b("Is OfflineApplication");
            if (!l.d(this.f30461a)) {
                return f.a(new Exception("Database creation failed: could not find Reorganization programs."));
            }
        }
        this.f30461a.A().y();
        t(this.f30462b, this.f30461a);
        q();
        l.a aVar = this.f30465e;
        if (aVar != null) {
            l.h(this.f30461a, aVar);
        }
        if (!v.d(o5.d.d()) && this.f30461a.b0() && this.f30461a.j() && !this.f30461a.A().C()) {
            return f.a(new Exception(g0.f34473r.n(w.f29207z, "connection failed")));
        }
        if (this.f30461a.T() && ((!this.f30461a.a0() || g0.f34461f.d()) && !g0.f34461f.e(this.f30461a.getName(), this.f30461a.d()))) {
            return f.e(3);
        }
        if (this.f30466f) {
            f();
        }
        if (Build.VERSION.SDK_INT >= 25) {
            j();
        }
        u();
        l(this.f30461a.n());
        return f.e(0);
    }

    protected void q() {
        g0.f34465j.b("Device Information");
        g0.f34465j.b("Name: " + Build.MODEL);
        g0.f34465j.b("Brand: " + Build.BRAND);
        g0.f34465j.b("Product: " + Build.PRODUCT);
        g0.f34465j.b("SDK: " + g0.f34458c.getSDKVersion());
        g0.f34465j.b("OS: " + g0.f34458c.getOSVersion());
        g0.f34465j.b("Version: " + g0.f34458c.getOSVersion());
        int i10 = g0.f34458c.i();
        int a10 = g0.f34458c.a();
        g0.f34465j.b("Smallest width (dips): " + g0.f34458c.j());
        g0.f34465j.b("Screen size (dips): " + i10 + "x" + a10);
        g0.f34465j.b("Screen size (pixels): " + g0.f34458c.f(i10) + "x" + g0.f34458c.f(a10));
    }

    protected f s() {
        boolean z10 = !i.i(this.f30462b) || (this.f30461a.a0() && l.e(this.f30461a) && l.f(this.f30461a)) || this.f30461a.F();
        this.f30466f = false;
        long c10 = this.f30468h.c("API_VERSION", 0L);
        if (c10 != 0) {
            this.f30461a.G0(false);
        }
        if (z10) {
            k h10 = h();
            if (h10 != null) {
                if (this.f30461a.o() < h10.b()) {
                    this.f30461a.h().Q(false);
                    return f.f(1, h10.a());
                }
                String str = i.h(this.f30461a) + this.f30461a.o() + "-MinorVersion";
                if (((int) this.f30463c.h(str, this.f30461a.p())) < h10.c() || !i.i(this.f30462b)) {
                    long t10 = g0.f34461f.t(c10);
                    if (c10 != t10) {
                        e.b bVar = this.f30464d;
                        if (bVar != null) {
                            bVar.a();
                        }
                        g0.f34461f.g(this.f30462b);
                        this.f30468h.setLong("API_VERSION", t10);
                        this.f30468h.setString("DOWNLOADED_ZIP_VERSION", h10.b() + "." + h10.c());
                        this.f30463c.v(str, (long) h10.c());
                        this.f30461a.G0(false);
                        this.f30461a.H0(false);
                    }
                }
            }
        } else {
            this.f30466f = true;
        }
        return f.e(0);
    }
}
