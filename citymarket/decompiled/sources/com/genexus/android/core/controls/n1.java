package com.genexus.android.core.controls;

import android.app.Activity;
import android.view.View;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public class n1 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    private final i5.d f6885a;

    /* JADX WARN: Multi-variable type inference failed */
    public n1(Activity activity) {
        this.f6885a = activity instanceof e5.g ? (i5.d) n5.d.a(i5.d.class, ((e5.g) activity).s()) : null;
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        i5.d dVar = this.f6885a;
        if (dVar != null) {
            dVar.Q(bVar.h() - 1);
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public String getCaption() {
        return null;
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        return "Menu";
    }

    @Override // com.genexus.android.core.controls.b1
    public p3.j getThemeClass() {
        return null;
    }

    @Override // com.genexus.android.core.controls.b1
    public View getView() {
        return null;
    }

    @Override // com.genexus.android.core.controls.b1
    public boolean isEnabled() {
        return true;
    }

    @Override // com.genexus.android.core.controls.b1
    public boolean isVisible() {
        return true;
    }

    @Override // d3.d
    public q.b r(String str) {
        if (this.f6885a != null) {
            return q.b.E(r3.J() + 1);
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.b1
    public void requestLayout() {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setCaption(String str) {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setEnabled(boolean z10) {
    }

    @Override // d3.e
    public void setExecutionContext(y3.a0 a0Var) {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setFocus(boolean z10) {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setThemeClass(p3.j jVar) {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setVisible(boolean z10) {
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
