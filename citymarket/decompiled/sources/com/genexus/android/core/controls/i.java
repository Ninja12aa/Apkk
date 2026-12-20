package com.genexus.android.core.controls;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import com.google.common.net.HttpHeaders;
import d4.n;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public class i implements b1 {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f6812a;

    /* renamed from: b, reason: collision with root package name */
    private final s4.j f6813b;

    public i(Activity activity, s4.j jVar) {
        this.f6812a = activity;
        this.f6813b = jVar;
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    @Override // com.genexus.android.core.controls.b1
    public String getCaption() {
        return this.f6812a.getTitle().toString();
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        return "Form";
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
    public /* synthetic */ q.b r(String str) {
        return d3.c.b(this, str);
    }

    @Override // com.genexus.android.core.controls.b1
    public void requestLayout() {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setCaption(String str) {
        com.genexus.android.core.activities.x.a(this.f6812a, this.f6813b, u3.g0.f34473r.r(str));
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
    public q.b z(String str, List list) {
        if (!HttpHeaders.REFRESH.equalsIgnoreCase(str)) {
            return null;
        }
        ComponentCallbacks2 componentCallbacks2 = this.f6812a;
        if (!(componentCallbacks2 instanceof com.genexus.android.core.activities.z)) {
            return null;
        }
        ((com.genexus.android.core.activities.z) componentCallbacks2).o(new d4.n(n.a.MANUAL, false));
        return null;
    }
}
