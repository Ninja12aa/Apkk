package com.genexus.android.core.controls;

import android.content.Context;
import android.content.Intent;
import com.google.android.material.textfield.TextInputLayout;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public class t0 extends TextInputLayout implements c1, d3.d, d3.g {

    /* renamed from: a, reason: collision with root package name */
    private final q f7014a;

    public t0(Context context, q qVar) {
        super(context);
        this.f7014a = qVar;
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        if ("IsPassword".equalsIgnoreCase(str)) {
            this.f7014a.B(str, bVar);
        }
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        this.f7014a.C(jVar);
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
        return this.f7014a.getGxValue();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // d3.d
    public q.b r(String str) {
        if ("IsPassword".equalsIgnoreCase(str)) {
            return this.f7014a.r(str);
        }
        return null;
    }

    public void setCaption(String str) {
        setHint(str);
    }

    @Override // com.google.android.material.textfield.TextInputLayout, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int i10) {
        this.f7014a.setGravity(i10);
        super.setGravity(i10);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        this.f7014a.setGxValue(str);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f7014a.setTag(i10, obj);
        super.setTag(i10, obj);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // d3.d
    public /* synthetic */ q.b z(String str, List list) {
        return d3.c.a(this, str, list);
    }
}
