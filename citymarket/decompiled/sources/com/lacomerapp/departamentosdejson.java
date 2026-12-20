package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class departamentosdejson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f17960i;

    /* renamed from: j, reason: collision with root package name */
    private h2.p[] f17961j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p f17962k;

    public departamentosdejson(int i10) {
        super(i10, new u0(departamentosdejson.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f17960i = str;
        this.f17961j = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("Json"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTDepartamento sdtSDTDepartamento = (SdtSDTDepartamento) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTDepartamento", null, f10);
                sdtSDTDepartamento.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTDepartamentos", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17961j[0] = this.f17962k;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f17962k = new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
    }

    protected void m() {
        this.f17962k.H(d0.strcmp("", this.f17960i) == 0 ? "[]" : this.f17960i, null);
        i();
    }
}
