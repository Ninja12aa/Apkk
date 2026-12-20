package com.genexus.android.core.controls;

import android.view.View;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public abstract class l implements b1 {

    /* renamed from: a, reason: collision with root package name */
    private p3.j f6838a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f6839b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6840c = true;

    /* renamed from: d, reason: collision with root package name */
    private String f6841d = "";

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    @Override // com.genexus.android.core.controls.b1
    public String getCaption() {
        return this.f6841d;
    }

    @Override // com.genexus.android.core.controls.b1
    public p3.j getThemeClass() {
        return this.f6838a;
    }

    @Override // com.genexus.android.core.controls.b1
    public View getView() {
        return null;
    }

    @Override // com.genexus.android.core.controls.b1
    public boolean isEnabled() {
        return this.f6840c;
    }

    @Override // com.genexus.android.core.controls.b1
    public boolean isVisible() {
        return this.f6839b;
    }

    @Override // d3.d
    public /* synthetic */ q.b r(String str) {
        return d3.c.b(this, str);
    }

    @Override // com.genexus.android.core.controls.b1
    public void requestLayout() {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setCaption(String str) {
        this.f6841d = str;
    }

    @Override // com.genexus.android.core.controls.b1
    public void setEnabled(boolean z10) {
        this.f6840c = z10;
    }

    @Override // d3.e
    public void setExecutionContext(y3.a0 a0Var) {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setFocus(boolean z10) {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setThemeClass(p3.j jVar) {
        this.f6838a = jVar;
    }

    @Override // com.genexus.android.core.controls.b1
    public void setVisible(boolean z10) {
        this.f6839b = z10;
    }

    @Override // com.genexus.android.core.controls.b1
    public Object y(Class cls) {
        return n5.d.a(cls, this);
    }

    @Override // d3.d
    public /* synthetic */ q.b z(String str, List list) {
        return d3.c.a(this, str, list);
    }
}
