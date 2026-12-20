package com.genexus.android.core.controls;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.genexus.android.layout.GxLayout;

/* loaded from: classes.dex */
public final class x extends LinearLayout implements com.genexus.android.layout.n {

    /* renamed from: a, reason: collision with root package name */
    private final GxTextView f7091a;

    /* renamed from: b, reason: collision with root package name */
    private final GxLayout f7092b;

    /* renamed from: c, reason: collision with root package name */
    private final v1 f7093c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, d5.c cVar, k3.o oVar) {
        super(context);
        aa.k.f(context, "context");
        aa.k.f(cVar, "coordinator");
        aa.k.f(oVar, "definition");
        setOrientation(1);
        GxTextView gxTextView = new GxTextView(context, cVar, oVar);
        this.f7091a = gxTextView;
        gxTextView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        gxTextView.setBackground(new ColorDrawable(Color.rgb(221, 221, 221)));
        gxTextView.setGxValue(oVar.getCaption());
        GxLayout gxLayout = new GxLayout(context, oVar.getContent(), cVar);
        this.f7092b = gxLayout;
        gxLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        addView(gxTextView);
        addView(gxLayout);
        this.f7093c = new v1(this, oVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        this.f7091a.A(jVar != null ? jVar.j2() : null);
        if ((jVar != null ? jVar.b2() : null) != null) {
            n5.t.N(this.f7091a, jVar.b2());
        }
    }

    @Override // com.genexus.android.layout.n
    public void E(y yVar) {
        this.f7092b.E(yVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f7093c.getThemeClass();
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        return this.f7093c.getThemeOverrideProperties();
    }

    @Override // com.genexus.android.layout.n
    public void h(k3.j jVar, k3.w wVar, View view) {
        this.f7092b.h(jVar, wVar, view);
    }

    @Override // d3.l
    public void j(String str, String str2) {
        this.f7092b.j(str, str2);
    }

    @Override // com.genexus.android.layout.n
    public void q(View view) {
        aa.k.f(view, "view");
        this.f7092b.q(view);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f7093c.b(layoutParams);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f7093c.setThemeClass(jVar);
        A(jVar);
    }

    @Override // com.genexus.android.layout.n
    public void t() {
        this.f7092b.t();
    }

    @Override // com.genexus.android.layout.n
    public void u(k3.j jVar, k3.w wVar, View view) {
        this.f7092b.u(jVar, wVar, view);
    }

    @Override // com.genexus.android.layout.n
    public void w() {
        this.f7092b.w();
    }
}
