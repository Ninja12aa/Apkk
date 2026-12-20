package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class pobtienetarjetaslista extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f19404i;

    /* renamed from: j, reason: collision with root package name */
    private String f19405j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p[] f19406k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p f19407l;

    /* renamed from: m, reason: collision with root package name */
    private SdtsdtTarjetasPorCliente f19408m;

    /* renamed from: n, reason: collision with root package name */
    private SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem f19409n;

    /* renamed from: o, reason: collision with root package name */
    private SdtsdtListaTarjetas_sdtListaTarjetasItem f19410o;

    public pobtienetarjetaslista(int i10) {
        super(i10, new u0(pobtienetarjetaslista.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f19405j = str;
        this.f19406k = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdtListaTarjetas_sdtListaTarjetasItem.class, "sdtListaTarjetasItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("TarjetasJSON"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtListaTarjetas_sdtListaTarjetasItem sdtsdtListaTarjetas_sdtListaTarjetasItem = (SdtsdtListaTarjetas_sdtListaTarjetasItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtListaTarjetas.sdtListaTarjetasItem", null, f10);
                sdtsdtListaTarjetas_sdtListaTarjetasItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdtListaTarjetas", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19406k[0] = this.f19407l;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f19407l = new h2.p(SdtsdtListaTarjetas_sdtListaTarjetasItem.class, "sdtListaTarjetasItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19408m = new SdtsdtTarjetasPorCliente(this.f28598a, this.f28599b);
        this.f19409n = new SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem(this.f28598a, this.f28599b);
        this.f19410o = new SdtsdtListaTarjetas_sdtListaTarjetasItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f19408m.fromJSonString(this.f19405j, null);
        this.f19407l = new h2.p(SdtsdtListaTarjetas_sdtListaTarjetasItem.class, "sdtListaTarjetasItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19404i = 1;
        while (this.f19404i <= this.f19408m.getgxTv_SdtsdtTarjetasPorCliente_Listainfotarjetavo().size()) {
            SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem sdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem = (SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem) this.f19408m.getgxTv_SdtsdtTarjetasPorCliente_Listainfotarjetavo().elementAt(this.f19404i - 1);
            this.f19409n = sdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem;
            if (sdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem.getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Idtipo().doubleValue() != 6.0d) {
                SdtsdtListaTarjetas_sdtListaTarjetasItem sdtsdtListaTarjetas_sdtListaTarjetasItem = new SdtsdtListaTarjetas_sdtListaTarjetasItem(this.f28598a, this.f28599b);
                this.f19410o = sdtsdtListaTarjetas_sdtListaTarjetasItem;
                sdtsdtListaTarjetas_sdtListaTarjetasItem.setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Tarjetaid(this.f19409n.getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Tarjetaid());
                this.f19410o.setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Token(this.f19409n.getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Token());
                this.f19410o.setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Tipo(this.f19409n.getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Tipo());
                this.f19410o.setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Titular(this.f19409n.getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Titular());
                this.f19410o.setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Notarjeta(this.f19409n.getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Notarjeta());
                this.f19410o.setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Idtipo(this.f19409n.getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Idtipo());
                this.f19410o.setgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Clieid(this.f19409n.getgxTv_SdtsdtTarjetasPorCliente_listaInfoTarjetaVOItem_Clieid());
                this.f19407l.l(this.f19410o, 0);
            }
            this.f19404i++;
        }
        i();
    }

    public pobtienetarjetaslista(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
