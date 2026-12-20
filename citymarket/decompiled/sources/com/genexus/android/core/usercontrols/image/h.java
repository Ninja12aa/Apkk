package com.genexus.android.core.usercontrols.image;

import k3.w;

/* loaded from: classes.dex */
class h extends com.genexus.android.core.controls.b {

    /* renamed from: b, reason: collision with root package name */
    private int f7436b;

    /* renamed from: c, reason: collision with root package name */
    private String f7437c;

    h(w wVar) {
        super(wVar);
        this.f7436b = wVar.W0().y("@SDImageAnnotationsTraceThickness");
        this.f7437c = wVar.W0().k("@SDImageAnnotationsTraceColor");
    }

    String e() {
        return this.f7437c;
    }

    int f() {
        return this.f7436b;
    }

    void g(String str) {
        this.f7437c = str;
    }

    void h(int i10) {
        this.f7436b = i10;
    }
}
