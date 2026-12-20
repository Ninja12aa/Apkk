package com.genexus.android.core.usercontrols.image;

import k3.m;
import k3.w;
import u3.g0;

/* loaded from: classes.dex */
class f extends com.genexus.android.core.controls.b {

    /* renamed from: b, reason: collision with root package name */
    private boolean f7408b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7409c;

    /* renamed from: d, reason: collision with root package name */
    private String f7410d;

    /* renamed from: e, reason: collision with root package name */
    private float f7411e;

    public f(w wVar) {
        super(wVar);
        m W0 = wVar.W0();
        this.f7408b = W0.y0("@SDAdvancedImageEnableCopy", W0.R("@EnableCopy"));
        this.f7409c = W0.y0("@SDAdvancedImageZoomOutsideControl", W0.R("@ZoomOutsideControl"));
        this.f7410d = W0.A0("@SDAdvancedImageMaxZoomRel", W0.k("@MaxZoomRel"));
        Float j10 = g0.f34473r.j(W0.A0("@SDAdvancedImageMaxZoom", W0.k("@MaxZoom")));
        this.f7411e = j10 != null ? j10.floatValue() / 100.0f : -1.0f;
    }

    public boolean e() {
        return this.f7408b;
    }

    public float f() {
        return this.f7411e;
    }

    public boolean g() {
        return this.f7409c;
    }
}
