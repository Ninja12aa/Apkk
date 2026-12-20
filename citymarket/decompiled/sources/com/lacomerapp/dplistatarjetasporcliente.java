package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class dplistatarjetasporcliente extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f17997i;

    /* renamed from: j, reason: collision with root package name */
    private String f17998j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p[] f17999k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p f18000l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p f18001m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p[] f18002n;

    /* renamed from: o, reason: collision with root package name */
    private h2.p f18003o;

    /* renamed from: p, reason: collision with root package name */
    private SdtsdtListaTarjetas_sdtListaTarjetasItem f18004p;

    /* renamed from: q, reason: collision with root package name */
    private SdtSDTListadoTarjetas_SDTListadoTarjetasItem f18005q;

    public dplistatarjetasporcliente(int i10) {
        super(i10, new u0(dplistatarjetasporcliente.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f17998j = str;
        this.f17999k = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTListadoTarjetas_SDTListadoTarjetasItem.class, "SDTListadoTarjetasItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("TarjetasJSON"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTListadoTarjetas_SDTListadoTarjetasItem sdtSDTListadoTarjetas_SDTListadoTarjetasItem = (SdtSDTListadoTarjetas_SDTListadoTarjetasItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTListadoTarjetas.SDTListadoTarjetasItem", null, f10);
                sdtSDTListadoTarjetas_SDTListadoTarjetasItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("ReturnValue", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17999k[0] = this.f18003o;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f18003o = new h2.p(SdtSDTListadoTarjetas_SDTListadoTarjetasItem.class, "SDTListadoTarjetasItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18000l = new h2.p(SdtsdtListaTarjetas_sdtListaTarjetasItem.class, "sdtListaTarjetasItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18001m = new h2.p(SdtsdtListaTarjetas_sdtListaTarjetasItem.class, "sdtListaTarjetasItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18002n = new h2.p[1];
        this.f18004p = new SdtsdtListaTarjetas_sdtListaTarjetasItem(this.f28598a, this.f28599b);
        this.f18005q = new SdtSDTListadoTarjetas_SDTListadoTarjetasItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f17997i = 1;
        h2.p pVar = this.f18000l;
        this.f18001m = pVar;
        this.f18002n[0] = pVar;
        new pobtienetarjetaslista(this.f28598a, this.f28599b).j(this.f17998j, this.f18002n);
        h2.p pVar2 = this.f18002n[0];
        this.f18001m = pVar2;
        this.f18000l = pVar2;
        while (this.f17997i <= this.f18000l.size()) {
            this.f18004p = (SdtsdtListaTarjetas_sdtListaTarjetasItem) this.f18000l.elementAt(this.f17997i - 1);
            SdtSDTListadoTarjetas_SDTListadoTarjetasItem sdtSDTListadoTarjetas_SDTListadoTarjetasItem = new SdtSDTListadoTarjetas_SDTListadoTarjetasItem(this.f28598a, this.f28599b);
            this.f18005q = sdtSDTListadoTarjetas_SDTListadoTarjetasItem;
            this.f18003o.l(sdtSDTListadoTarjetas_SDTListadoTarjetasItem, 0);
            this.f18005q.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tarjetaid(this.f18004p.getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Tarjetaid());
            this.f18005q.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tokenid(this.f18004p.getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Token());
            this.f18005q.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Tipo(this.f18004p.getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Tipo());
            this.f18005q.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Titular(this.f18004p.getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Titular());
            this.f18005q.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Notarjeta(this.f18004p.getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Notarjeta());
            this.f18005q.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Idtipo(this.f18004p.getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Idtipo());
            this.f18005q.setgxTv_SdtSDTListadoTarjetas_SDTListadoTarjetasItem_Clieid(this.f18004p.getgxTv_SdtsdtListaTarjetas_sdtListaTarjetasItem_Clieid());
            this.f17997i++;
        }
        i();
    }

    public dplistatarjetasporcliente(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
