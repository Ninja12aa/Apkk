package com.genexus.android.core.controls;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class s0 extends LinearLayout implements g1 {

    /* renamed from: a, reason: collision with root package name */
    private p3.f f6989a;

    /* renamed from: b, reason: collision with root package name */
    private p3.j f6990b;

    public s0(Context context) {
        super(context);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        p3.f D1 = jVar == null ? p3.f.f32563e : jVar.D1();
        if (D1 != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) n5.d.a(ViewGroup.MarginLayoutParams.class, layoutParams);
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMargins(D1.f32564a, D1.f32565b, D1.f32566c, D1.f32567d);
                    setLayoutParams(layoutParams);
                }
            } else {
                this.f6989a = D1;
            }
        }
        if (getChildCount() == 1 && (getChildAt(0) instanceof g1)) {
            ((g1) getChildAt(0)).setThemeClass(jVar);
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6990b;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (this.f6989a != null && n5.d.a(ViewGroup.MarginLayoutParams.class, layoutParams) != null) {
            p3.f fVar = this.f6989a;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(fVar.f32564a, fVar.f32565b, fVar.f32566c, fVar.f32567d);
        }
        super.setLayoutParams(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6990b = jVar;
        A(jVar);
    }
}
