package com.genexus.android.layout;

import android.view.View;
import com.genexus.android.core.controls.g1;
import u3.g0;

/* loaded from: classes.dex */
public abstract class m {
    public static void a(g1 g1Var, String str) {
        b(g1Var, g0.f34475t.i(str));
    }

    public static void b(g1 g1Var, p3.j jVar) {
        c(g1Var, jVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(g1 g1Var, p3.j jVar, boolean z10) {
        if (z10 || g1Var.getThemeClass() != jVar) {
            g1Var.setThemeClass(jVar);
            m2.b.a((View) n5.d.a(View.class, g1Var), jVar);
            if (g1Var instanceof View) {
                ((View) g1Var).setTag(s.f7721b, jVar);
            }
        }
    }
}
