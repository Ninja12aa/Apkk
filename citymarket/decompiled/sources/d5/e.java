package d5;

import android.view.View;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.d1;
import com.genexus.android.core.controls.p;
import com.genexus.android.core.controls.v;
import e3.c0;
import e3.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import k3.w;
import r3.b;
import u3.g0;
import x2.h1;
import x3.l;
import y3.v1;

/* loaded from: classes.dex */
public abstract class e implements d {

    /* renamed from: a, reason: collision with root package name */
    private h1 f26165a;

    /* renamed from: e, reason: collision with root package name */
    private r3.b f26169e;

    /* renamed from: g, reason: collision with root package name */
    private p f26171g;

    /* renamed from: h, reason: collision with root package name */
    private final v f26172h;

    /* renamed from: c, reason: collision with root package name */
    private final l f26167c = new l();

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f26166b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final TreeMap f26168d = new TreeMap(String.CASE_INSENSITIVE_ORDER);

    /* renamed from: f, reason: collision with root package name */
    private final b.a f26170f = new b();

    private class b implements b.a {
        private b() {
        }

        @Override // r3.b.a
        public void a(String str, Object obj, Object obj2) {
            Iterator it = e.this.h(str).iterator();
            while (it.hasNext()) {
                ((d1) it.next()).v(str, obj2);
            }
        }
    }

    protected e(h1 h1Var) {
        this.f26171g = null;
        this.f26165a = h1Var;
        this.f26171g = new p(this);
        this.f26172h = new v(this.f26165a.getBaseContext(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List h(String str) {
        String c10 = e3.i.c(str);
        List list = (List) this.f26168d.get(c10);
        if (list == null) {
            list = new ArrayList();
            for (d1 d1Var : n5.d.b(d1.class, this.f26166b)) {
                if (j(d1Var, c10)) {
                    list.add(d1Var);
                }
            }
            this.f26168d.put(c10, list);
        }
        return list;
    }

    private boolean i(View view) {
        return v1.d(view);
    }

    private static boolean j(d1 d1Var, String str) {
        if (d1Var.getDependencies() == null) {
            return false;
        }
        Iterator it = d1Var.getDependencies().iterator();
        while (it.hasNext()) {
            if (e3.i.c((String) it.next()).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(String str) {
        return str.endsWith(".ControlValueChanging");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l(c1 c1Var, boolean z10, String str, Runnable runnable, Runnable runnable2) {
        if (str != null) {
            c1Var.setGxValue(str);
        }
        r3.b bVar = this.f26169e;
        if (bVar != null) {
            y2.a.A(c1Var, bVar);
        }
        if (z10) {
            s((View) c1Var, "ControlValueChanged", runnable, runnable2);
        }
    }

    private boolean m(View view) {
        return v1.b(this, view);
    }

    @Override // d5.c
    public void A(c1 c1Var, boolean z10, Runnable runnable, Runnable runnable2) {
        l(c1Var, z10, null, runnable, runnable2);
    }

    @Override // d5.c
    public e3.a B(View view, String str) {
        w a10 = com.genexus.android.layout.f.a(view);
        if (a10 != null) {
            return a10.i1(str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d5.c
    public void C(c1 c1Var, String str) {
        View view = (View) c1Var;
        e3.a B = B(view, "ControlValueChanging");
        if (B != null) {
            List R0 = B.R0();
            if (R0.size() != 1) {
                throw new IllegalArgumentException("ControlValueChanging requires a parameter.");
            }
            z(((e3.b) R0.get(0)).c(), str);
            y(view, "ControlValueChanging");
        }
    }

    @Override // d5.c
    public final Object b(String str) {
        r3.b bVar = this.f26169e;
        if (bVar != null) {
            return bVar.a(str);
        }
        g0.f34465j.d(String.format("Asking for '%s' before Coordinator's data is set.", str));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d5.c
    public View c(String str) {
        return (View) this.f26167c.get(str);
    }

    @Override // d5.d
    public void d(View view, w wVar) {
        this.f26166b.add(view);
        this.f26167c.put(wVar.getName(), view);
        this.f26172h.f(view);
        if (view instanceof com.genexus.android.core.controls.d) {
            ((com.genexus.android.core.controls.d) view).getAttribute();
        }
        if (w(view, new String[]{"Drop"})) {
            view.setOnDragListener(this.f26171g);
        }
        this.f26168d.clear();
    }

    protected abstract h0 f();

    public r3.b g() {
        return this.f26169e;
    }

    public void n(r3.b bVar) {
        r3.b bVar2 = this.f26169e;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.r0(null);
            }
            this.f26169e = bVar;
            if (bVar != null) {
                bVar.r0(this.f26170f);
            }
        }
    }

    protected void o(h1 h1Var) {
        this.f26165a = h1Var;
    }

    @Override // d5.c
    public h1 p() {
        return this.f26165a;
    }

    @Override // d5.c
    public final boolean q(String str, d5.b bVar) {
        e3.a f10;
        c0 c0Var = (c0) n5.d.a(c0.class, f());
        if (c0Var == null || (f10 = c0Var.f(str)) == null) {
            return false;
        }
        return a(f10, bVar);
    }

    @Override // d5.c
    public final String r(String str) {
        Object b10 = b(str);
        return b10 != null ? b10.toString() : "";
    }

    @Override // d5.c
    public final boolean s(View view, String str, Runnable runnable, Runnable runnable2) {
        if ("Tap".equals(str) && m(view)) {
            return true;
        }
        e3.a B = B(view, str);
        if (B == null) {
            return false;
        }
        if (runnable != null || runnable2 != null) {
            B = new x2.c(B, runnable, runnable2);
        }
        return a(B, new d5.b(view));
    }

    @Override // d5.c
    public e3.a t(String str) {
        c0 c0Var = (c0) n5.d.a(c0.class, f());
        if (c0Var != null) {
            return c0Var.f(str);
        }
        return null;
    }

    @Override // d5.c
    public c0 u() {
        c0 c0Var = (c0) n5.d.a(c0.class, f());
        if (c0Var != null) {
            return c0Var;
        }
        return null;
    }

    @Override // d5.c
    public void v(c1 c1Var, boolean z10, String str) {
        l(c1Var, z10, str, null, null);
    }

    @Override // d5.c
    public final boolean w(View view, String[] strArr) {
        for (String str : strArr) {
            if (B(view, str) != null) {
                return true;
            }
        }
        return x3.v.c(strArr, "Tap", true) && i(view);
    }

    @Override // d5.c
    public final void x(c1 c1Var, boolean z10) {
        A(c1Var, z10, null, null);
    }

    @Override // d5.c
    public final boolean y(View view, String str) {
        return s(view, str, null, null);
    }

    @Override // d5.c
    public void z(String str, Object obj) {
        r3.b bVar = this.f26169e;
        if (bVar == null) {
            g0.f34465j.d(String.format("Trying to set '%s' and no Coordinator's data is set.", str));
        } else {
            bVar.b(str, obj);
        }
    }
}
