package com.genexus.android.core.controls;

import android.app.Activity;
import android.view.View;
import com.genexus.android.core.activities.ActivityHelper;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public class a implements b1, s4.m {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f6704a;

    public a(Activity activity) {
        this.f6704a = activity;
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    public View b() {
        return this.f6704a.findViewById(i2.t.f29118s);
    }

    @Override // com.genexus.android.core.controls.b1
    public String getCaption() {
        return null;
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        return "ApplicationBar";
    }

    @Override // com.genexus.android.core.controls.b1
    public p3.j getThemeClass() {
        return ActivityHelper.f(this.f6704a);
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
        return ActivityHelper.o(this.f6704a);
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
        ActivityHelper.J(this.f6704a, jVar);
    }

    @Override // com.genexus.android.core.controls.b1
    public void setVisible(boolean z10) {
        ActivityHelper.N(this.f6704a, z10);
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
