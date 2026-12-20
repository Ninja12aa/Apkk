package com.genexus.android.core.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class GxLinearLayout extends LinearLayout implements g1 {

    /* renamed from: a, reason: collision with root package name */
    protected w1 f6679a;

    public GxLinearLayout(Context context) {
        super(context);
        this.f6679a = new w1(this, null);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f6679a.A(jVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6679a.getThemeClass();
    }

    protected void setBackgroundBorderProperties(p3.j jVar) {
        n5.t.J(this, jVar, n5.a.f31544d);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.f6679a.b(layoutParams);
        super.setLayoutParams(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6679a.setThemeClass(jVar);
    }

    public GxLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6679a = new w1(this, null);
    }

    public GxLinearLayout(Context context, k3.w wVar) {
        super(context);
        this.f6679a = new w1(this, wVar);
    }
}
