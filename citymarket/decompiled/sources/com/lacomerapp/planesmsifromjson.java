package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class planesmsifromjson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f19383i;

    /* renamed from: j, reason: collision with root package name */
    private String f19384j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p[] f19385k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p f19386l;

    public planesmsifromjson(int i10) {
        super(i10, new u0(planesmsifromjson.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f19384j = str;
        this.f19385k = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem.class, "sdtPlanesMSIItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("json"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtPlanesMSI_sdtPlanesMSIItem sdtsdtPlanesMSI_sdtPlanesMSIItem = (SdtsdtPlanesMSI_sdtPlanesMSIItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPlanesMSI.sdtPlanesMSIItem", null, f10);
                sdtsdtPlanesMSI_sdtPlanesMSIItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdtPlanesMsi", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19385k[0] = this.f19386l;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f19386l = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem.class, "sdtPlanesMSIItem", "LaComerApp_PerfHorario", this.f28598a);
    }

    protected void m() {
        if (d0.strcmp("", this.f19384j) != 0 && d0.strcmp(d0.trim(this.f19384j), "[]") != 0) {
            this.f19383i = this.f19386l.H(this.f19384j, null);
        }
        i();
    }

    public planesmsifromjson(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
