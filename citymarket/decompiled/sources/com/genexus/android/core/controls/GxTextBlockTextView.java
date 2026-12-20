package com.genexus.android.core.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class GxTextBlockTextView extends androidx.appcompat.widget.f0 implements g1, d3.l {

    /* renamed from: a, reason: collision with root package name */
    private k3.w f6682a;

    /* renamed from: b, reason: collision with root package name */
    private v1 f6683b;

    public GxTextBlockTextView(Context context) {
        super(context);
        this.f6683b = new v1(this);
    }

    private void r(p3.j jVar) {
        n5.t.N(this, jVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f6683b.A(jVar);
        r(jVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6683b.getThemeClass();
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        return this.f6683b.getThemeOverrideProperties();
    }

    @Override // d3.l
    public void j(String str, String str2) {
        this.f6683b.j(str, str2);
    }

    public void setCaption(String str) {
        g4.q.b(this, str, this.f6682a);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f6683b.b(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6683b.setThemeClass(jVar);
        r(jVar);
    }

    public GxTextBlockTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6683b = new v1(this);
    }

    public GxTextBlockTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f6683b = new v1(this);
    }

    public GxTextBlockTextView(Context context, k3.w wVar) {
        super(context);
        this.f6682a = wVar;
        this.f6683b = new v1(this, wVar);
        g4.q.a(this);
    }
}
