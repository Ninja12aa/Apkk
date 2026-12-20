package com.genexus.android.core.controls;

import android.app.Activity;
import android.view.View;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public class o1 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f6910a;

    /* renamed from: b, reason: collision with root package name */
    private final e5.i f6911b;

    /* renamed from: c, reason: collision with root package name */
    private final e3.f f6912c;

    public o1(Activity activity, e5.i iVar, e3.f fVar) {
        this.f6910a = activity;
        this.f6911b = iVar;
        this.f6912c = fVar;
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    @Override // com.genexus.android.core.controls.b1
    public String getCaption() {
        return this.f6912c.T0();
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        return "NavigationControl";
    }

    @Override // com.genexus.android.core.controls.b1
    public p3.j getThemeClass() {
        if (x3.v.d(this.f6912c.S0())) {
            return u3.g0.f34475t.i(this.f6912c.S0());
        }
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
        int Q0 = this.f6912c.Q0() + 1;
        return this.f6911b.g("tab[" + String.valueOf(Q0) + "]");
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
        this.f6912c.b1(str);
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
        this.f6912c.a1(jVar.getName());
    }

    @Override // com.genexus.android.core.controls.b1
    public void setVisible(boolean z10) {
        int Q0 = this.f6912c.Q0() + 1;
        if (z10) {
            this.f6911b.b("tab[" + String.valueOf(Q0) + "]");
            return;
        }
        this.f6911b.n("tab[" + String.valueOf(Q0) + "]");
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
