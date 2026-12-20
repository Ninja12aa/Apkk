package com.genexus.android.layout;

import java.util.ArrayList;
import java.util.List;
import k3.g0;

/* loaded from: classes.dex */
public class b0 implements k3.s {

    /* renamed from: a, reason: collision with root package name */
    private List f7690a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private boolean f7691b = false;

    private b0() {
    }

    private boolean d() {
        return this.f7691b;
    }

    public static boolean e(k3.v vVar) {
        if (vVar == null) {
            return false;
        }
        b0 b0Var = new b0();
        vVar.r().L(b0Var);
        return b0Var.d();
    }

    @Override // k3.s
    public void a(k3.w wVar) {
    }

    @Override // k3.s
    public void b(k3.w wVar) {
    }

    @Override // k3.s
    public void c(k3.w wVar) {
        if (wVar.getType().equalsIgnoreCase("Table")) {
            g0 g0Var = (g0) wVar;
            this.f7690a.add(g0Var);
            if (g0Var.getName().equalsIgnoreCase("GoogleAdsControl")) {
                this.f7691b = true;
            }
        }
    }
}
