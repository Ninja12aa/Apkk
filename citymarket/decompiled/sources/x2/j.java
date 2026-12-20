package x2;

import android.app.Activity;
import com.google.firebase.messaging.Constants;
import d3.a;
import java.util.Arrays;
import java.util.Iterator;
import x2.f0;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f35959a;

    public j(Activity activity) {
        aa.k.f(activity, "activity");
        this.f35959a = activity;
    }

    private final g b(r3.b bVar) {
        r3.b a10 = r3.e.a(bVar);
        return a10 != null ? new g(a10) : new g(bVar);
    }

    private final void e(h1 h1Var, e3.a aVar, g gVar, boolean z10, f0.a aVar2) {
        u3.q qVar = u3.g0.f34465j;
        aa.x xVar = aa.x.f550a;
        String format = String.format("runAction Start executing %s", Arrays.copyOf(new Object[]{aVar.getName()}, 1));
        aa.k.e(format, "format(format, *args)");
        qVar.b(format);
        if (d.N(aVar, h1Var, gVar) && !z10) {
            u3.g0.f34465j.d("runAction Not execute event " + aVar.getName() + " because it is already running.");
            return;
        }
        com.genexus.android.layout.u.l(this.f35959a, "GX::RunningEvent");
        f0 a10 = e.a(h1Var, aVar, gVar, aVar.W0());
        if (a10.X()) {
            u3.q qVar2 = u3.g0.f34465j;
            String format2 = String.format("runAction Not execute empty action %s", Arrays.copyOf(new Object[]{aVar.getName()}, 1));
            aa.k.e(format2, "format(format, *args)");
            qVar2.b(format2);
            return;
        }
        if (aVar2 != null) {
            a10.g0(aVar2);
        }
        d dVar = new d(a10);
        u3.q qVar3 = u3.g0.f34465j;
        String format3 = String.format("runAction Execute action %s", Arrays.copyOf(new Object[]{aVar.getName()}, 1));
        aa.k.e(format3, "format(format, *args)");
        qVar3.b(format3);
        dVar.C();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(h1 h1Var, a.EnumC0187a enumC0187a) {
        aa.k.f(h1Var, "context");
        aa.k.f(enumC0187a, Constants.FirelogAnalytics.PARAM_EVENT);
        Iterator it = h1Var.n(d3.a.class).iterator();
        while (it.hasNext()) {
            ((d3.a) it.next()).s(enumC0187a);
        }
    }

    public final void c(h1 h1Var, e3.a aVar, r3.b bVar, boolean z10) {
        aa.k.f(h1Var, "context");
        aa.k.f(bVar, "entity");
        d(h1Var, aVar, bVar, z10, null);
    }

    public final void d(h1 h1Var, e3.a aVar, r3.b bVar, boolean z10, f0.a aVar2) {
        aa.k.f(h1Var, "context");
        aa.k.f(bVar, "entity");
        if (aVar == null) {
            return;
        }
        a(h1Var, a.EnumC0187a.ACTION_CALLED);
        u3.g0.f34479x.j(h1Var, aVar);
        e(h1Var, aVar, b(bVar), z10, aVar2);
    }

    public final void f(b bVar, e3.a aVar) {
        aa.k.f(bVar, "action");
        if (aVar != null) {
            u3.b bVar2 = u3.g0.f34479x;
            h1 context = bVar.getContext();
            aa.k.e(context, "action.context");
            bVar2.j(context, aVar);
        }
        new d(bVar).C();
    }
}
