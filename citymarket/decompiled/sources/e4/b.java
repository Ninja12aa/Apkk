package e4;

import android.app.Activity;
import android.view.Menu;
import com.genexus.android.core.controls.b1;
import com.genexus.android.core.controls.e1;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import k3.n;
import x2.v0;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f27273a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f27274b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final BitSet f27275c = new BitSet();

    private class a {

        /* renamed from: a, reason: collision with root package name */
        private final s4.j f27276a;

        /* renamed from: b, reason: collision with root package name */
        private final int f27277b;

        /* renamed from: c, reason: collision with root package name */
        private e4.a f27278c;

        public a(s4.j jVar, int i10) {
            this.f27276a = jVar;
            this.f27277b = i10;
            e();
        }

        private void e() {
            if (this.f27278c != null || this.f27276a.O() == null) {
                return;
            }
            this.f27278c = new e4.a(b.this.f27273a, this.f27276a, this.f27277b);
        }

        public b1 c(String str) {
            e();
            e4.a aVar = this.f27278c;
            if (aVar != null) {
                return aVar.b(str);
            }
            return null;
        }

        public e3.a d(int i10) {
            e();
            e4.a aVar = this.f27278c;
            if (aVar != null) {
                return aVar.d(i10);
            }
            return null;
        }

        public void f(Menu menu) {
            e();
            e4.a aVar = this.f27278c;
            if (aVar != null) {
                aVar.k(menu);
            }
        }
    }

    public b(Activity activity) {
        this.f27273a = activity;
    }

    private a c(s4.j jVar) {
        int nextClearBit = this.f27275c.nextClearBit(0);
        a aVar = new a(jVar, nextClearBit);
        this.f27274b.add(aVar);
        this.f27275c.set(nextClearBit);
        return aVar;
    }

    private a e(int i10) {
        Iterator it = this.f27274b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f27277b == i10) {
                return aVar;
            }
        }
        return null;
    }

    private a f(s4.j jVar) {
        Iterator it = this.f27274b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f27276a == jVar) {
                return aVar;
            }
        }
        return null;
    }

    public void b(s4.j jVar) {
        j(jVar);
        c(jVar);
    }

    public void d() {
        this.f27274b.clear();
        this.f27275c.clear();
    }

    public b1 g(s4.j jVar, String str) {
        a f10 = f(jVar);
        if (f10 != null) {
            return f10.c(str);
        }
        return null;
    }

    public void h(Menu menu, Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            s4.j jVar = (s4.j) it.next();
            a f10 = f(jVar);
            if (f10 == null) {
                f10 = c(jVar);
            }
            if (f10 != null) {
                f10.f(menu);
            }
            if (jVar instanceof v0) {
                ((v0) jVar).j(menu);
            }
        }
    }

    public boolean i(int i10) {
        e3.a d10;
        s4.n nVar;
        a e10 = e((2147418112 & i10) / 65536);
        if (e10 == null || (d10 = e10.d(i10)) == null) {
            return false;
        }
        String b22 = k3.n.b2(d10);
        e1 e1Var = (b22 == null || (nVar = (s4.n) n5.d.a(s4.n.class, e10.f27276a)) == null) ? null : (e1) n5.d.a(e1.class, nVar.b0().c(b22));
        if (e1Var == null || e1Var.getDefinition().h2() != n.c.OnAction) {
            e10.f27276a.a(d10, d5.b.a(this.f27273a, i10));
        } else {
            e1Var.d(true, d10);
        }
        return true;
    }

    public void j(s4.j jVar) {
        Iterator it = this.f27274b.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f27276a == jVar) {
                this.f27274b.remove(aVar);
                this.f27275c.clear(aVar.f27277b);
                return;
            }
        }
    }
}
