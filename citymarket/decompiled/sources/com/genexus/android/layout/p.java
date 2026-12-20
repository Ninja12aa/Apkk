package com.genexus.android.layout;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.genexus.android.core.controls.g1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import k3.c0;
import k3.g0;
import l4.a;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7712a;

    /* renamed from: b, reason: collision with root package name */
    private final d5.d f7713b;

    /* renamed from: c, reason: collision with root package name */
    private short f7714c;

    /* renamed from: d, reason: collision with root package name */
    private short f7715d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f7716e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f7717f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f7718g = new ArrayList();

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(k3.j jVar, k3.j jVar2) {
            return Integer.compare(jVar.W1(), jVar2.W1());
        }
    }

    public p(Context context, d5.d dVar, short s10, short s11) {
        this.f7712a = context;
        this.f7713b = dVar;
        this.f7714c = s10;
        this.f7715d = s11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(n nVar, k3.j jVar) {
        k3.w R1 = jVar.R1();
        if (R1 == 0) {
            return;
        }
        R1.F1(jVar.Q0(), jVar.S0(), jVar.T0());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            R1.I1(jVar.m1());
        }
        View f10 = r.f(this.f7712a, this.f7713b, R1, this.f7714c, this.f7715d);
        this.f7713b.d(f10, R1);
        nVar.u(jVar, R1, f10);
        if (i10 <= 28) {
            p3.j themeClass = R1.getThemeClass();
            if ((f10 instanceof g1) && themeClass != null && themeClass.E1() > 0) {
                m.c((g1) f10, themeClass, true);
            }
        }
        if (f10 instanceof s4.h) {
            s4.h hVar = (s4.h) f10;
            hVar.setAbsoluteSize(jVar.N1());
            this.f7717f.add(hVar);
        }
        if (f10 instanceof s4.b) {
            s4.b bVar = (s4.b) f10;
            bVar.setComponentSize(jVar.N1());
            this.f7718g.add(bVar);
        }
        if (!(R1 instanceof k3.q) || r.h(R1)) {
            nVar.q(f10);
            this.f7716e.add(f10);
        } else {
            k3.q qVar = (k3.q) R1;
            if (qVar.getContent().M1()) {
                ViewGroup.LayoutParams layoutParams = f10.getLayoutParams();
                z zVar = new z(this.f7712a);
                zVar.addView(f10);
                zVar.setLayoutParams(layoutParams);
                nVar.q(zVar);
                m.b(zVar, R1.getThemeClass());
            } else {
                nVar.q(f10);
            }
            if (f10 instanceof g1) {
                m.b((g1) f10, R1.getThemeClass());
            }
            if (!(f10 instanceof n)) {
                throw new IllegalStateException(String.format("Only GxLayout views should be processed here. Class found is %s", f10.getClass()));
            }
            b((n) f10, qVar);
        }
        if (f10 instanceof l4.a) {
            l4.a aVar = (l4.a) f10;
            for (a.d dVar : aVar.getTabItems()) {
                b(dVar.f30503d, dVar.f30500a.Q1());
                g0 content = dVar.f30500a.Q1().getContent();
                ViewGroup.LayoutParams layoutParams2 = dVar.f30503d.getLayoutParams();
                layoutParams2.width = content.S1();
                layoutParams2.height = content.R1();
                dVar.f30503d.setLayoutParams(layoutParams2);
            }
            if (R1.getThemeClass() != null) {
                m.b(aVar, R1.getThemeClass());
            } else {
                m.a(aVar, "Tab");
            }
        }
        nVar.h(jVar, R1, f10);
        n nVar2 = (n) n5.d.a(n.class, f10);
        if (nVar2 != null) {
            nVar2.w();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(n nVar, k3.q qVar) {
        g0 content = qVar.getContent();
        e(content, nVar);
        if (!(nVar instanceof com.genexus.android.core.controls.x)) {
            m.b(nVar, content.getThemeClass());
            n5.t.H(content, (ViewGroup) nVar, content.getThemeClass());
        }
        nVar.t();
    }

    private void d(g0 g0Var, n nVar, c0 c0Var) {
        ArrayList arrayList = new ArrayList(c0Var.C);
        if (g0Var.d2()) {
            Collections.sort(arrayList, new a());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a(nVar, (k3.j) it.next());
        }
    }

    private void e(g0 g0Var, n nVar) {
        Iterator it = g0Var.K.iterator();
        while (it.hasNext()) {
            d(g0Var, nVar, (c0) it.next());
        }
        nVar.E(new com.genexus.android.core.controls.y(this.f7712a, g0Var));
    }

    private void i() {
        this.f7716e.clear();
        this.f7717f.clear();
        this.f7718g.clear();
    }

    private void j(ViewGroup viewGroup) {
        TextView textView = new TextView(this.f7712a);
        textView.setText(i2.w.F);
        viewGroup.addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(n nVar, g0 g0Var) {
        ViewGroup viewGroup = (ViewGroup) nVar;
        if (g0Var == null) {
            j(viewGroup);
            return;
        }
        i();
        r.k(viewGroup, g0Var, true);
        this.f7713b.d(viewGroup, g0Var);
        if (g0Var.w1()) {
            viewGroup.setMinimumHeight(g0Var.e1());
        }
        b(nVar, g0Var);
    }

    public List f() {
        return this.f7716e;
    }

    public List g() {
        return this.f7718g;
    }

    public List h() {
        return this.f7717f;
    }
}
