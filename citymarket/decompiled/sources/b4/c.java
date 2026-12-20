package b4;

import aa.k;
import aa.l;
import android.net.TrafficStats;
import android.os.Build;
import e3.z;
import i2.p;
import java.net.CookieManager;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import n9.h;
import n9.j;
import u3.g0;
import u3.h0;
import va.b0;
import va.c0;
import va.g;
import va.i;
import va.l;
import va.v;
import va.x;
import va.y;
import va.z;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f5238d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final y f5239e = y.f35145g.a("application/json; charset=utf-8");

    /* renamed from: f, reason: collision with root package name */
    private static final i[] f5240f = {i.f35019n1, i.f35022o1, i.f35025p1, i.Z0, i.f34989d1, i.f34980a1, i.f34992e1, i.f35010k1, i.f35007j1, i.K0, i.L0, i.f35003i0, i.f35006j0, i.G, i.K, i.f35008k, i.f35009k0};

    /* renamed from: a, reason: collision with root package name */
    private final z f5241a;

    /* renamed from: b, reason: collision with root package name */
    private final CookieManager f5242b;

    /* renamed from: c, reason: collision with root package name */
    private final h f5243c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String[] b() {
            String[] stringArray = g0.f34456a.i().getResources().getStringArray(p.f29043a);
            k.e(stringArray, "Application.appContext.r…ray(R.array.serverPinSet)");
            return stringArray;
        }

        public final c0 c(String str) {
            k.f(str, "sData");
            return c0.f34895a.a(str, c.f5239e);
        }

        public final b0.a d(String str) {
            k.f(str, "uri");
            b0.a aVar = new b0.a();
            aVar.m(str);
            return aVar;
        }

        public final boolean e(String str) {
            return (str == null || str.length() == 0 || v.f35122l.f(str) == null) ? false : true;
        }
    }

    static final class b extends l implements z9.a {
        b() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final va.z b() {
            c cVar = c.this;
            return cVar.h(cVar.i());
        }
    }

    public c(z zVar) {
        h a10;
        k.f(zVar, "app");
        this.f5241a = zVar;
        this.f5242b = new CookieManager();
        a10 = j.a(new b());
        this.f5243c = a10;
    }

    private final va.z e(int i10, boolean z10) {
        z.a i11 = i();
        i11.i(z10);
        if (i10 > 0) {
            long j10 = i10;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            i11.Q(j10, timeUnit);
            i11.R(j10, timeUnit);
        }
        return h(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final va.z h(z.a aVar) {
        va.z b10 = aVar.b();
        g0.f34456a.getLifecycle().l(b10);
        return b10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z.a i() {
        z.a aVar = new z.a();
        TrafficStats.setThreadStatsTag(10042);
        if (Build.VERSION.SDK_INT < 24) {
            h0 h0Var = this.f5241a.f27247h;
            String t10 = h0Var != null ? h0Var.t() : null;
            a aVar2 = f5238d;
            if ((!(aVar2.b().length == 0)) && t10 != null && t10.length() != 0) {
                g.a aVar3 = new g.a();
                for (String str : aVar2.b()) {
                    aVar3.a(t10, "sha256/" + str);
                }
                aVar.d(aVar3.b());
            }
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.e(5L, timeUnit).Q(60L, timeUnit);
        aVar.g(new x(this.f5242b));
        if (Build.VERSION.SDK_INT < 26) {
            l.a aVar4 = new l.a(va.l.f35054h);
            i[] iVarArr = f5240f;
            aVar.f(wa.c.t(aVar4.c((i[]) Arrays.copyOf(iVarArr, iVarArr.length)).a(), va.l.f35056j));
        }
        return aVar;
    }

    public static final c0 j(String str) {
        return f5238d.c(str);
    }

    public static final b0.a k(String str) {
        return f5238d.d(str);
    }

    public static final boolean m(String str) {
        return f5238d.e(str);
    }

    public final CookieManager d() {
        return this.f5242b;
    }

    public final va.z f(boolean z10) {
        return e(0, z10);
    }

    public final va.z g() {
        return (va.z) this.f5243c.getValue();
    }

    public final va.z l() {
        int R = (int) this.f5241a.R();
        return R <= 0 ? g() : e(R, true);
    }
}
