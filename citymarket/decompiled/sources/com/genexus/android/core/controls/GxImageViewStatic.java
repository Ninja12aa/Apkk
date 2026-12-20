package com.genexus.android.core.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class GxImageViewStatic extends z implements g1 {

    /* renamed from: g, reason: collision with root package name */
    private w1 f6678g;

    public GxImageViewStatic(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6678g = new w1(this, null);
    }

    private void M(p3.j jVar) {
        setImagePropertiesFromThemeClass(jVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        if (jVar != null) {
            this.f6678g.A(jVar);
            M(jVar);
        }
    }

    @Override // com.genexus.android.core.controls.z, g4.k, com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6678g.getThemeClass();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f6678g.b(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6678g.setThemeClass(jVar);
        M(jVar);
    }

    public GxImageViewStatic(Context context, d5.c cVar, k3.w wVar) {
        super(context, cVar, wVar);
        this.f6678g = new w1(this, wVar);
    }
}
