package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class productosjson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19709i;

    /* renamed from: j, reason: collision with root package name */
    private String f19710j;

    /* renamed from: k, reason: collision with root package name */
    private String f19711k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p[] f19712l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p f19713m;

    public productosjson(int i10) {
        super(i10, new u0(productosjson.class), "");
    }

    private void k(String str, String str2, String str3, h2.p[] pVarArr) {
        this.f19709i = str;
        this.f19710j = str2;
        this.f19711k = str3;
        this.f19712l = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), hVar.k("Json"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", null, f10);
                sdtSDTProducto.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Productos", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19712l[0] = this.f19713m;
        h();
        g();
    }

    public void j(String str, String str2, String str3, h2.p[] pVarArr) {
        k(str, str2, str3, pVarArr);
    }

    public void l() {
        this.f19713m = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
    }

    protected void m() {
        this.f19713m.H(this.f19711k, null);
        i();
    }
}
