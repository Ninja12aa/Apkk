package l3;

import android.content.Context;
import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import e3.a0;
import e3.k0;
import e3.o0;
import e3.z;
import ha.q;
import java.util.Iterator;
import p3.o;
import p3.s;
import p3.t;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f30478a = new j();

    private j() {
    }

    public static final f3.b c(t3.b bVar) {
        aa.k.f(bVar, "obj");
        String l10 = bVar.l("@idConnectivitySupport");
        if (!g0.f34473r.i(l10)) {
            l10 = bVar.l("idConnectivitySupport");
        }
        if (g0.f34473r.i(l10)) {
            if (q.n(l10, "idOffline", true)) {
                return f3.b.Offline;
            }
            if (q.n(l10, "idOnline", true)) {
                return f3.b.Online;
            }
        }
        return f3.b.Inherit;
    }

    public static final a0 d(t3.b bVar) {
        aa.k.f(bVar, "obj");
        String string = bVar.getString("n");
        a0 kVar = q.n(bVar.l("t"), "D", true) ? new e3.k(string) : new o0(string);
        kVar.e(c(bVar));
        for (t3.b bVar2 : bVar.e("p")) {
            String string2 = bVar2.getString("Name");
            if (string2 == null) {
                string2 = bVar2.l("n");
            }
            k0 k0Var = new k0(string2, bVar2.getString("m"));
            k0Var.m1(bVar2);
            kVar.c().add(k0Var);
        }
        return kVar;
    }

    public static final p3.j e(p3.l lVar, p3.j jVar, t3.b bVar) {
        aa.k.f(lVar, "theme");
        aa.k.f(bVar, "styleJson");
        String string = bVar.getString("Name");
        p3.j a10 = p3.k.a(lVar, string, jVar);
        a10.setName(string);
        a10.g0(bVar);
        Iterator it = bVar.e("Styles").iterator();
        while (it.hasNext()) {
            p3.j e10 = e(lVar, a10, (t3.b) it.next());
            a10.b1().add(e10);
            lVar.q(e10);
        }
        aa.k.e(a10, "themeClass");
        return a10;
    }

    public static final p3.l g(Context context, String str, boolean z10) {
        aa.k.f(context, "context");
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        t3.b c10 = i.c(context, v.i(str) + ".theme");
        if (c10 != null) {
            return f30478a.f(context, str, c10, z10);
        }
        return null;
    }

    private final void h(Context context, p3.l lVar) {
        t3.b c10 = i.c(context, v.i(lVar.j()) + ".theme");
        if (c10 != null) {
            i(context, lVar, c10);
        }
    }

    private final void i(Context context, p3.l lVar, t3.b bVar) {
        p3.l b10;
        String a10;
        t3.b c10 = bVar.c(PropertiesTypeAPI.TYPE_NAME);
        if (c10 != null && (a10 = i.a(c10.l("dark_theme"))) != null && !aa.k.a(a10, "(none)")) {
            lVar.x(b(context, a10));
        }
        for (t3.b bVar2 : bVar.e("Imports")) {
            String l10 = bVar2.l("Name");
            String l11 = bVar2.l("Type");
            String l12 = bVar2.l("Part");
            if (aa.k.a(l11, "DSO") && (b10 = b(context, l10)) != null) {
                if (aa.k.a(l12, "all") || aa.k.a(l12, "styles")) {
                    lVar.s(b10);
                }
                if (aa.k.a(l12, "all") || aa.k.a(l12, "tokens")) {
                    lVar.t(b10);
                }
            }
        }
        Iterator it = bVar.e("Tokens").iterator();
        while (it.hasNext()) {
            lVar.u(new t((t3.b) it.next()));
        }
        t3.b c11 = bVar.c("TokensDefaultOptions");
        if (c11 != null) {
            lVar.y(new s(c11));
        }
        Iterator it2 = bVar.e("Styles").iterator();
        int i10 = 1;
        while (it2.hasNext()) {
            p3.j e10 = e(lVar, null, (t3.b) it2.next());
            e10.v2(i10);
            lVar.q(e10);
            i10++;
        }
        Iterator it3 = bVar.e("Transformations").iterator();
        while (it3.hasNext()) {
            lVar.v(new p3.v(lVar, (t3.b) it3.next()));
        }
        Iterator it4 = bVar.e("Fonts").iterator();
        while (it4.hasNext()) {
            lVar.r(new o((t3.b) it4.next()));
        }
        lVar.w();
    }

    public final p3.l a(Context context, z zVar, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        p3.l w10 = (zVar != null ? zVar.h() : g0.f34456a.getDefinition()).w(str);
        if (w10 == null) {
            w10 = g(context, str, false);
            if (w10 != null) {
                (zVar != null ? zVar.h() : g0.f34456a.getDefinition()).L(w10);
            }
        } else if (!w10.p()) {
            h(context, w10);
        }
        return w10;
    }

    public final p3.l b(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        return a(context, null, str);
    }

    public final p3.l f(Context context, String str, t3.b bVar, boolean z10) {
        aa.k.f(context, "context");
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(bVar, "theme");
        p3.l lVar = new p3.l(str, z10);
        i(context, lVar, bVar);
        return lVar;
    }
}
