package e4;

import com.genexus.android.core.controls.b1;
import java.util.ArrayList;
import java.util.Iterator;
import u3.g0;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final s4.j f27293a;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f27294b;

    public g(s4.j jVar) {
        this.f27293a = jVar;
        if (jVar.O() != null) {
            b();
        }
    }

    private void b() {
        b1 b1Var;
        if (this.f27294b != null || this.f27293a.O() == null) {
            return;
        }
        this.f27294b = new ArrayList();
        for (k3.d dVar : this.f27293a.O().f()) {
            String d10 = dVar.d();
            if ("Action Sheet".equalsIgnoreCase(d10)) {
                b1Var = new i(this.f27293a, dVar);
            } else if ("Bar".equalsIgnoreCase(d10)) {
                b1Var = new c(this.f27293a, dVar);
            } else if ("Menu".equalsIgnoreCase(d10)) {
                b1Var = new h(this.f27293a, dVar);
            } else {
                g0.f34465j.d(String.format("Unknown action group control type: '%s'", d10));
                b1Var = null;
            }
            if (b1Var != null) {
                this.f27294b.add(b1Var);
            }
        }
    }

    public b1 a(String str) {
        if (this.f27294b == null) {
            b();
        }
        Iterator it = this.f27294b.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.getName().equalsIgnoreCase(str)) {
                return dVar;
            }
            b1 c10 = dVar.c(str);
            if (c10 != null) {
                return c10;
            }
        }
        return null;
    }

    public void c() {
        ArrayList arrayList = this.f27294b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f();
            }
        }
    }
}
