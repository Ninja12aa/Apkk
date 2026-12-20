package com.genexus.android.core.controls;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes.dex */
public class w1 implements g1 {

    /* renamed from: a, reason: collision with root package name */
    private final View f7084a;

    /* renamed from: b, reason: collision with root package name */
    private k3.w f7085b;

    /* renamed from: c, reason: collision with root package name */
    protected p3.j f7086c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7087d = true;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7088e = true;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7089f = true;

    /* renamed from: g, reason: collision with root package name */
    private p3.f f7090g;

    public w1(View view, k3.w wVar) {
        this.f7084a = view;
        this.f7085b = wVar;
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        if (jVar == null) {
            return;
        }
        if (this.f7087d) {
            p3.f D1 = jVar.D1();
            ViewGroup.LayoutParams layoutParams = this.f7084a.getLayoutParams();
            if (layoutParams == null) {
                this.f7090g = D1;
            } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(D1.f32564a, D1.f32565b, D1.f32566c, D1.f32567d);
                k3.w wVar = this.f7085b;
                if (wVar != null && ((wVar.s1() instanceof k3.j) || (this.f7085b.s1() instanceof k3.o))) {
                    k3.w s12 = this.f7085b.s1() instanceof k3.j ? this.f7085b : this.f7085b.s1();
                    if (layoutParams.width > 0) {
                        layoutParams.width = s12.g1(jVar);
                    }
                    if (!s12.w1() && layoutParams.height > 0) {
                        layoutParams.height = s12.f1(jVar);
                    }
                }
                ViewParent parent = this.f7084a.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    viewGroup.updateViewLayout(this.f7084a, layoutParams);
                    viewGroup.requestLayout();
                    viewGroup.invalidate();
                }
            }
        }
        if (this.f7088e) {
            p3.f H1 = jVar.H1();
            this.f7084a.setPadding(H1.f32564a, H1.f32565b, H1.f32566c, H1.f32567d);
        }
        if (this.f7089f) {
            if (this.f7084a.getParent() == null || !(this.f7084a.getParent() instanceof com.genexus.android.layout.z)) {
                View view = this.f7084a;
                k3.w wVar2 = this.f7085b;
                n5.t.J(view, jVar, wVar2 == null ? n5.a.f31544d : n5.a.b(wVar2));
            }
        }
    }

    public void a(k3.w wVar) {
        this.f7085b = wVar;
    }

    public void b(ViewGroup.LayoutParams layoutParams) {
        p3.f fVar = this.f7090g;
        if (fVar == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(fVar.f32564a, fVar.f32565b, fVar.f32566c, fVar.f32567d);
        this.f7090g = null;
    }

    public void c(boolean z10, boolean z11, boolean z12) {
        this.f7087d = z10;
        this.f7088e = z11;
        this.f7089f = z12;
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f7086c;
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f7086c = jVar;
        A(jVar);
    }
}
