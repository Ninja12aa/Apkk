package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_operadepartamentos extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19477i;

    /* renamed from: j, reason: collision with root package name */
    private int f19478j;

    /* renamed from: k, reason: collision with root package name */
    private String f19479k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p[] f19480l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p f19481m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p f19482n;

    /* renamed from: o, reason: collision with root package name */
    private SdtSDTDepartamento_Columnas f19483o;

    /* renamed from: p, reason: collision with root package name */
    private SdtSDTDepartamento f19484p;

    public prc_operadepartamentos(int i10) {
        super(i10, new u0(prc_operadepartamentos.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f19479k = str;
        this.f19480l = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTDepartamento_Columnas.class, "SDTDepartamento_Columnas", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("DeptoJSON"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTDepartamento_Columnas sdtSDTDepartamento_Columnas = (SdtSDTDepartamento_Columnas) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTDepartamento_Columnas", null, f10);
                sdtSDTDepartamento_Columnas.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("Arr_SDTDepartamento_Columnas", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19480l[0] = this.f19481m;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f19481m = new h2.p(SdtSDTDepartamento_Columnas.class, "SDTDepartamento_Columnas", "LaComerApp_PerfHorario", this.f28598a);
        this.f19482n = new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        this.f19484p = new SdtSDTDepartamento(this.f28598a, this.f28599b);
        this.f19483o = new SdtSDTDepartamento_Columnas(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f19482n.H(this.f19479k, null);
        this.f19477i = (short) 0;
        this.f19478j = 1;
        while (this.f19478j <= this.f19482n.size()) {
            SdtSDTDepartamento sdtSDTDepartamento = (SdtSDTDepartamento) this.f19482n.elementAt(this.f19478j - 1);
            this.f19484p = sdtSDTDepartamento;
            if (this.f19477i == 0) {
                this.f19477i = (short) 1;
                SdtSDTDepartamento_Columnas sdtSDTDepartamento_Columnas = new SdtSDTDepartamento_Columnas(this.f28598a, this.f28599b);
                this.f19483o = sdtSDTDepartamento_Columnas;
                sdtSDTDepartamento_Columnas.setgxTv_SdtSDTDepartamento_Columnas_Departamentonombre_1(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentonombre());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_1(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentoimagen());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_1_gxi(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentoimagen_gxi());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoid_1((short) this.f19484p.getgxTv_SdtSDTDepartamento_Departamentoid());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentobusqueda_1(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentobusqueda());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentotipo_1(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentotipo());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentototalarticulos_1(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentototalarticulos());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoarticulostotal_1(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentoarticulostotal());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Isseleccion_1(this.f19484p.getgxTv_SdtSDTDepartamento_Isseleccion());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_2(this.f28602e.h(this.f28599b.j().c("13d28f37-c579-4dd9-a404-ba51ab71d1e3", "", this.f28599b.j().g())));
            } else {
                this.f19477i = (short) 0;
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentonombre_2(sdtSDTDepartamento.getgxTv_SdtSDTDepartamento_Departamentonombre());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_2(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentoimagen());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoimagen_2_gxi(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentoimagen_gxi());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoid_2((short) this.f19484p.getgxTv_SdtSDTDepartamento_Departamentoid());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentobusqueda_2(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentobusqueda());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentotipo_2(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentotipo());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentototalarticulos_2(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentototalarticulos());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Departamentoarticulostotal_2(this.f19484p.getgxTv_SdtSDTDepartamento_Departamentoarticulostotal());
                this.f19483o.setgxTv_SdtSDTDepartamento_Columnas_Isseleccion_2(this.f19484p.getgxTv_SdtSDTDepartamento_Isseleccion());
                this.f19481m.l(this.f19483o, 0);
            }
            this.f19478j++;
        }
        if (this.f19477i == 1) {
            this.f19481m.l(this.f19483o, 0);
        }
        i();
    }
}
