package com.genexus.android.core.controls;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
public class k extends androidx.appcompat.widget.h implements c1, CompoundButton.OnCheckedChangeListener, d3.i {

    /* renamed from: a, reason: collision with root package name */
    private d5.c f6825a;

    /* renamed from: b, reason: collision with root package name */
    private String f6826b;

    /* renamed from: c, reason: collision with root package name */
    private String f6827c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f6828d;

    /* renamed from: e, reason: collision with root package name */
    private d3.h f6829e;

    public k(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        d(cVar, wVar);
    }

    private void setProperties(k3.m mVar) {
        setTitle(mVar.k("@ControlTitle"));
        setCheckedValue(mVar.k("@ControlCheckValue"));
        setUncheckedValue(mVar.k("@ControlUnCheckValue"));
    }

    protected void d(d5.c cVar, k3.w wVar) {
        this.f6825a = cVar;
        this.f6828d = true;
        setOnCheckedChangeListener(this);
        if (wVar == null || wVar.W0() == null) {
            return;
        }
        setProperties(wVar.W0());
    }

    public String getCheckedValue() {
        return this.f6826b;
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
        return isChecked() ? getCheckedValue() : getUncheckedValue();
    }

    public CharSequence getTitle() {
        return super.getText();
    }

    public String getUncheckedValue() {
        return this.f6827c;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        setEnabled(false);
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        d5.c cVar = this.f6825a;
        if (cVar != null) {
            cVar.x(this, this.f6828d);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        d3.h hVar = this.f6829e;
        if (hVar != null) {
            hVar.k(z10);
        }
    }

    public void setCheckedValue(String str) {
        this.f6826b = str;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        boolean z11 = super.isEnabled() != z10;
        super.setEnabled(z10);
        if (z11) {
            super.setFocusable(z10);
            super.setFocusableInTouchMode(z10);
            super.setClickable(z10);
        }
    }

    @Override // d3.i
    public void setGxEditThemeableStateChangeListener(d3.h hVar) {
        this.f6829e = hVar;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean isChecked = isChecked();
        boolean equalsIgnoreCase = str.equalsIgnoreCase(getCheckedValue());
        if (equalsIgnoreCase != isChecked) {
            this.f6828d = false;
            setChecked(equalsIgnoreCase);
            this.f6828d = true;
        }
    }

    public void setTitle(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setUncheckedValue(String str) {
        this.f6827c = str;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }
}
