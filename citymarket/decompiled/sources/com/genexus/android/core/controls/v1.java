package com.genexus.android.core.controls;

import android.view.View;

/* loaded from: classes.dex */
public class v1 extends w1 implements d3.l {

    /* renamed from: h, reason: collision with root package name */
    private p3.r f7076h;

    public v1(View view) {
        super(view, null);
        this.f7076h = new p3.r();
    }

    @Override // d3.l
    public p3.r getThemeOverrideProperties() {
        return this.f7076h;
    }

    @Override // d3.l
    public void j(String str, String str2) {
        this.f7076h.d(str, str2);
        A(this.f7086c);
    }

    public v1(View view, k3.w wVar) {
        super(view, wVar);
        this.f7076h = new p3.r();
    }
}
