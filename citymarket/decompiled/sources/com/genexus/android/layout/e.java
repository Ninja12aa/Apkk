package com.genexus.android.layout;

import g3.q;
import java.util.Map;
import k3.g0;

/* loaded from: classes.dex */
public class e extends d {

    /* renamed from: c, reason: collision with root package name */
    private final g0 f7699c;

    public e(g0 g0Var) {
        this.f7699c = g0Var;
    }

    private boolean j(k3.w wVar) {
        if (wVar.W0() == null) {
            return false;
        }
        return wVar.W0().R("@" + wVar.W0().N0() + "SDGxReuseView");
    }

    private boolean k(k3.w wVar) {
        if (wVar instanceof k3.n) {
            return ((k3.n) wVar).i2();
        }
        return false;
    }

    private boolean m(k3.w wVar, Map map) {
        String name;
        String name2;
        q.b G;
        boolean y12;
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            String str = "Class";
            if ("Class".equalsIgnoreCase((String) entry.getKey())) {
                p3.j themeClass = wVar.getThemeClass();
                name = wVar.getName();
                name2 = themeClass != null ? themeClass.getName() : "";
            } else {
                str = "Enabled";
                if ("Enabled".equalsIgnoreCase((String) entry.getKey())) {
                    y12 = wVar.y1();
                } else {
                    str = "Caption";
                    if ("Caption".equalsIgnoreCase((String) entry.getKey())) {
                        name2 = wVar.getCaption();
                        name = wVar.getName();
                    } else {
                        str = "Visible";
                        if ("Visible".equalsIgnoreCase((String) entry.getKey())) {
                            y12 = wVar.A1();
                        } else if (!"ItemLayout".equalsIgnoreCase((String) entry.getKey()) && !"ItemSelectedLayout".equalsIgnoreCase((String) entry.getKey()) && (!"CurrentPage".equalsIgnoreCase((String) entry.getKey()) || !k(wVar))) {
                            z10 = false;
                        }
                    }
                }
                name = wVar.getName();
                G = q.b.t(y12);
                h(name, str, G);
            }
            G = q.b.G(name2);
            h(name, str, G);
        }
        return z10;
    }

    public boolean l(d dVar) {
        boolean z10 = true;
        for (Map.Entry entry : dVar.c()) {
            k3.w V1 = this.f7699c.V1((String) entry.getKey());
            if (V1 == null) {
                u3.g0.f34465j.b("Control " + ((String) entry.getKey()) + " not found in table " + this.f7699c.getName());
            } else if (!m(V1, (Map) entry.getValue()) && !j(V1)) {
                z10 = false;
            }
        }
        return z10;
    }
}
