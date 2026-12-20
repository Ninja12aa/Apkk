package com.lacomerapp;

import com.fasterxml.jackson.core.JsonFactory;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_puentepagos extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19488i;

    /* renamed from: j, reason: collision with root package name */
    private h2.p[] f19489j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p f19490k;

    public prc_puentepagos(int i10) {
        super(i10, new u0(prc_puentepagos.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f19488i = str;
        this.f19489j = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.class, "sdt_GridPagosRecurrentesItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k(JsonFactory.FORMAT_NAME_JSON), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem = (Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdt_GridPagosRecurrentes.sdt_GridPagosRecurrentesItem", null, f10);
                sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdt_gridPagosRecurrentes", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19489j[0] = this.f19490k;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f19490k = new h2.p(Sdtsdt_GridPagosRecurrentes_sdt_GridPagosRecurrentesItem.class, "sdt_GridPagosRecurrentesItem", "LaComerApp_PerfHorario", this.f28598a);
    }

    protected void m() {
        this.f19490k.clear();
        this.f19490k.H(this.f19488i, null);
        i();
    }

    public prc_puentepagos(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
