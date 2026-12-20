package com.genexus.android.core.controls;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class GxTextView extends androidx.appcompat.widget.f0 implements c1, g1, d3.g, d3.l {

    /* renamed from: a, reason: collision with root package name */
    protected k3.w f6684a;

    /* renamed from: b, reason: collision with root package name */
    private g4.o f6685b;

    /* renamed from: c, reason: collision with root package name */
    private p3.j f6686c;

    /* renamed from: d, reason: collision with root package name */
    private String f6687d;

    /* renamed from: e, reason: collision with root package name */
    private p3.j f6688e;

    /* renamed from: f, reason: collision with root package name */
    private p3.r f6689f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6690g;

    public GxTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6689f = new p3.r();
        this.f6690g = true;
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(p3.j jVar) {
        n5.t.N(this, jVar);
        n5.t.J(this, jVar, n5.a.b(this.f6684a));
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        n5.t.N(this, jVar);
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return (String) getTag();
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return this.f6687d;
    }

    @Override // com.genexus.android.core.controls.g1
    public p3.j getThemeClass() {
        return this.f6686c;
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        return this.f6689f;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // d3.l
    public void j(String str, String str2) {
        this.f6689f.d(str, str2);
        C(this.f6688e);
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        k3.w wVar = this.f6684a;
        if (wVar == null || wVar.w1() || !this.f6690g) {
            return;
        }
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        setMaxLines(Math.max(1, (int) Math.floor(i11 / ((fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading))));
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        this.f6687d = str;
        if (this.f6685b != null && !this.f6684a.z1()) {
            this.f6685b.c(this.f6687d);
        } else {
            g4.q.b(this, this.f6687d, this.f6684a);
            setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public void setSetMaxSize(boolean z10) {
        this.f6690g = z10;
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(p3.j jVar) {
        this.f6686c = jVar;
        A(jVar);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    public GxTextView(Context context, d5.c cVar, k3.w wVar) {
        this(context, cVar, wVar, null);
    }

    public GxTextView(Context context, d5.c cVar, k3.w wVar, u3.d0 d0Var) {
        super(context);
        this.f6689f = new p3.r();
        this.f6690g = true;
        this.f6684a = wVar;
        if (d0Var == null && wVar != null) {
            d0Var = (cVar == null || !g4.e.o(wVar)) ? y3.l0.f(wVar.b1()) : new g4.e(cVar, wVar).e();
        }
        this.f6685b = new g4.o(this, d0Var);
        g4.q.a(this);
    }

    public GxTextView(Context context, k3.w wVar) {
        this(context, null, wVar);
    }
}
