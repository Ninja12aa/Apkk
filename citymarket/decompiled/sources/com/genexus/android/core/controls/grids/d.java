package com.genexus.android.core.controls.grids;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.g1;
import e3.b0;
import e3.m0;
import e3.n0;
import java.util.Iterator;
import java.util.List;
import k3.n;
import n5.t;
import u3.g0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final View f6764a;

    /* renamed from: b, reason: collision with root package name */
    private final n f6765b;

    /* renamed from: c, reason: collision with root package name */
    private b0 f6766c;

    /* renamed from: d, reason: collision with root package name */
    private m0 f6767d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6768e;

    public d(View view, n nVar) {
        aa.k.f(view, "grid");
        aa.k.f(nVar, "definition");
        this.f6764a = view;
        this.f6765b = nVar;
    }

    private final void a(TextView textView) {
        KeyEvent.Callback callback = this.f6764a;
        g1 g1Var = callback instanceof g1 ? (g1) callback : null;
        p3.j themeClass = g1Var != null ? g1Var.getThemeClass() : this.f6765b.getThemeClass();
        if (themeClass == null) {
            return;
        }
        p3.j g22 = themeClass.g2();
        if (g22 == null) {
            g22 = new p3.j(themeClass.Z1(), themeClass.I1());
        }
        t.N(textView, g22);
        t.J(textView, g22, n5.a.b(this.f6765b));
        p3.f H1 = g22.H1();
        aa.k.e(H1, "groupHeaderClass.padding");
        if (H1.f()) {
            textView.setPadding(g0.f34458c.f(4), 0, 0, 0);
        } else {
            textView.setPadding(H1.f32564a, H1.f32565b, H1.f32566c, H1.f32567d);
        }
    }

    private final boolean d(r3.b bVar, r3.b bVar2) {
        n0 k10;
        if (bVar2 == null) {
            return false;
        }
        b0 b0Var = this.f6766c;
        List<e3.h> m10 = (b0Var == null || (k10 = b0Var.k()) == null) ? null : k10.m(this.f6767d);
        if (m10 == null) {
            return false;
        }
        for (e3.h hVar : m10) {
            Object a10 = bVar.a(hVar.getName());
            if (a10 != null && aa.k.a(a10, bVar2.a(hVar.getName()))) {
                return false;
            }
        }
        return true;
    }

    private final void f(GxTextView gxTextView) {
        if (gxTextView == null) {
            return;
        }
        gxTextView.setVisibility(8);
    }

    private final void i(GxTextView gxTextView, r3.b bVar) {
        if (bVar == null || gxTextView == null) {
            return;
        }
        gxTextView.setVisibility(0);
        gxTextView.setText(b(bVar));
        a(gxTextView);
    }

    public final CharSequence b(r3.b bVar) {
        n0 k10;
        StringBuilder sb2 = new StringBuilder();
        b0 b0Var = this.f6766c;
        List<e3.h> o10 = (b0Var == null || (k10 = b0Var.k()) == null) ? null : k10.o(this.f6767d);
        if (o10 != null) {
            int i10 = 0;
            for (e3.h hVar : o10) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb2.append(" - ");
                }
                sb2.append(y2.a.k(bVar, hVar.getName(), hVar));
                i10 = i11;
            }
        }
        String sb3 = sb2.toString();
        aa.k.e(sb3, "result.toString()");
        return sb3;
    }

    public final boolean c(r3.b bVar, r3.b bVar2) {
        b0 b0Var;
        h3.b filter;
        h3.d e10;
        n0 k10;
        n0 k11;
        aa.k.f(bVar, "item");
        b0 b0Var2 = this.f6766c;
        boolean z10 = false;
        if (b0Var2 != null && (k11 = b0Var2.k()) != null && !k11.t(this.f6767d)) {
            return false;
        }
        b0 b0Var3 = this.f6766c;
        List m10 = (b0Var3 == null || (k10 = b0Var3.k()) == null) ? null : k10.m(this.f6767d);
        if (m10 == null || m10.isEmpty()) {
            return false;
        }
        if (this.f6768e && this.f6765b.k2() && (b0Var = this.f6766c) != null && (filter = b0Var.getFilter()) != null && (e10 = filter.e()) != null && !e10.f()) {
            return false;
        }
        if (this.f6765b.l2()) {
            return d(bVar, bVar2);
        }
        if (bVar2 == null) {
            return true;
        }
        Iterator it = m10.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = true;
                break;
            }
            e3.h hVar = (e3.h) it.next();
            Object a10 = bVar.a(hVar.getName());
            if (a10 != null && !aa.k.a(a10, bVar2.a(hVar.getName()))) {
                break;
            }
        }
        return !z10;
    }

    public final void e(b0 b0Var, m0 m0Var, boolean z10) {
        this.f6766c = b0Var;
        this.f6767d = m0Var;
        this.f6768e = z10;
    }

    public final void g(h hVar, h hVar2, r3.b bVar, r3.b bVar2, boolean z10) {
        aa.k.f(bVar, "item");
        GxTextView h10 = hVar != null ? hVar.h() : null;
        if (hVar2 == null && h10 != null) {
            f(h10);
            return;
        }
        GxTextView h11 = hVar2 != null ? hVar2.h() : null;
        if (h11 != null && z10) {
            i(h10, bVar);
            if (d(bVar, bVar2) && h11.getVisibility() == 8) {
                i(h11, bVar2);
                return;
            }
            return;
        }
        if (h11 == null) {
            return;
        }
        if (!c(bVar, bVar2)) {
            f(h11);
        } else if (bVar2 != null) {
            i(h11, bVar2);
        }
    }

    public final void h(h hVar, r3.b bVar, r3.b bVar2) {
        aa.k.f(bVar, "item");
        GxTextView h10 = hVar != null ? hVar.h() : null;
        if (c(bVar, bVar2)) {
            i(h10, bVar);
        } else {
            f(h10);
        }
    }
}
