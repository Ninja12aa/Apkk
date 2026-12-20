package e5;

import android.app.Activity;
import android.content.Intent;
import e3.c0;
import e3.h0;
import e3.u;
import k3.d0;
import k3.g0;
import k3.v;
import y3.f1;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final x3.l f27323a = new x3.l();

    /* JADX WARN: Multi-variable type inference failed */
    public static a a(h0 h0Var, short s10) {
        a aVar;
        v d02;
        a aVar2 = new a();
        if ((h0Var instanceof c0) && (d02 = ((c0) h0Var).d0(s10)) != null && d02.s() != null) {
            aVar2.l(d02.s());
        }
        if (h0Var != null && (aVar = (a) f27323a.get(h0Var.Y())) != null) {
            aVar2.m(aVar);
        }
        return aVar2;
    }

    public static a b(Intent intent) {
        if (intent != null) {
            return (a) f1.i(intent, "com.artech.ui.navigation.CallOptionsHelper.CallOptions", a.class);
        }
        return null;
    }

    private static float c(a aVar, g0 g0Var, int i10, int i11) {
        if (aVar.f() == null) {
            return (g0Var == null || g0Var.Z1().f27218a != u.a.PIXELS) ? u.d(a.b(), i10) : g0Var.Z1().f27219b;
        }
        float d10 = u.d(aVar.f(), i10);
        return !f(aVar) ? Math.min(d10, i10 - i11) : d10;
    }

    public static d0 d(l lVar, a aVar) {
        if (aVar.a() != d.POPUP && aVar.a() != d.CALLOUT) {
            return null;
        }
        Activity e10 = lVar.a().e();
        int s10 = y2.a.s(e10);
        int p10 = y2.a.p(e10, lVar.e());
        int o10 = y2.a.o(e10, lVar.e());
        if (lVar.e() != null && lVar.e().b()) {
            o10 = 0;
        }
        int i10 = p10 + o10;
        g0 r10 = lVar.e() instanceof v ? ((v) lVar.e()).r() : null;
        int f10 = u3.g0.f34458c.f(16) * 2;
        return new d0(x3.h.d(e(aVar, r10, s10, f10)), x3.h.d(c(aVar, r10, i10, f10)));
    }

    private static float e(a aVar, g0 g0Var, int i10, int i11) {
        if (aVar.h() == null) {
            return (g0Var == null || g0Var.b2().f27218a != u.a.PIXELS) ? u.d(a.c(), i10) : g0Var.b2().f27219b;
        }
        float d10 = u.d(aVar.h(), i10);
        return !f(aVar) ? Math.min(d10, i10 - i11) : d10;
    }

    public static boolean f(a aVar) {
        if (aVar.h() != null) {
            u h10 = aVar.h();
            u uVar = u.f27217d;
            if (h10.equals(uVar) && aVar.f() != null && aVar.f().equals(uVar)) {
                return true;
            }
        }
        return false;
    }

    public static void g(String str) {
        if (str != null) {
            f27323a.remove(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(String str, String str2, String str3) {
        x3.l lVar = f27323a;
        a aVar = (a) lVar.get(str);
        if (aVar == null) {
            aVar = new a();
            lVar.put(str, aVar);
        }
        if ("Type".equalsIgnoreCase(str2)) {
            d b10 = d.b(str3);
            if (b10 != null) {
                aVar.i(b10);
                return;
            }
            return;
        }
        if ("EnterEffect".equalsIgnoreCase(str2)) {
            m2.c b11 = m2.d.b(str3);
            if (b11 != null) {
                aVar.j(b11);
                return;
            }
            return;
        }
        if ("ExitEffect".equalsIgnoreCase(str2)) {
            m2.c b12 = m2.d.b(str3);
            if (b12 != null) {
                aVar.k(b12);
                return;
            }
            return;
        }
        if ("Target".equalsIgnoreCase(str2)) {
            aVar.o(str3);
            return;
        }
        if ("TargetSize".equalsIgnoreCase(str2)) {
            aVar.p(str3);
            return;
        }
        if ("TargetHeight".equalsIgnoreCase(str2)) {
            u a10 = u.a(str3);
            if (a10 != null) {
                aVar.n(a10);
                return;
            }
            return;
        }
        if (!"TargetWidth".equalsIgnoreCase(str2)) {
            u3.g0.f34465j.d(String.format("Unknown CallOptions parameter: '%s'.", str2));
            return;
        }
        u a11 = u.a(str3);
        if (a11 != null) {
            aVar.s(a11);
        }
    }

    public static void i(Intent intent, a aVar) {
        intent.putExtra("com.artech.ui.navigation.CallOptionsHelper.CallOptions", aVar);
    }
}
