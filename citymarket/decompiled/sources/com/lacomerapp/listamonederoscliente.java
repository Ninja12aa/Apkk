package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class listamonederoscliente extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f18617i;

    /* renamed from: j, reason: collision with root package name */
    private String f18618j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p[] f18619k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p f18620l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p f18621m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p[] f18622n;

    /* renamed from: o, reason: collision with root package name */
    private h2.p f18623o;

    /* renamed from: p, reason: collision with root package name */
    private SdtsdtWallets_sdtWalletsItem f18624p;

    /* renamed from: q, reason: collision with root package name */
    private SdtsdtListaSeleccion_sdtListaSeleccionItem f18625q;

    public listamonederoscliente(int i10) {
        super(i10, new u0(listamonederoscliente.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f18618j = str;
        this.f18619k = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("WallestJSON"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = (SdtsdtListaSeleccion_sdtListaSeleccionItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtListaSeleccion.sdtListaSeleccionItem", null, f10);
                sdtsdtListaSeleccion_sdtListaSeleccionItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("ReturnValue", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18619k[0] = this.f18623o;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f18623o = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18620l = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18621m = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18622n = new h2.p[1];
        this.f18624p = new SdtsdtWallets_sdtWalletsItem(this.f28598a, this.f28599b);
        this.f18625q = new SdtsdtListaSeleccion_sdtListaSeleccionItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f18617i = 1;
        h2.p pVar = this.f18620l;
        this.f18621m = pVar;
        this.f18622n[0] = pVar;
        new pobtienemonederoslista(this.f28598a, this.f28599b).j(this.f18618j, this.f18622n);
        h2.p pVar2 = this.f18622n[0];
        this.f18621m = pVar2;
        this.f18620l = pVar2;
        while (this.f18617i <= this.f18620l.size()) {
            this.f18624p = (SdtsdtWallets_sdtWalletsItem) this.f18620l.elementAt(this.f18617i - 1);
            SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = new SdtsdtListaSeleccion_sdtListaSeleccionItem(this.f28598a, this.f28599b);
            this.f18625q = sdtsdtListaSeleccion_sdtListaSeleccionItem;
            this.f18623o.l(sdtsdtListaSeleccion_sdtListaSeleccionItem, 0);
            this.f18625q.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador(this.f18624p.getgxTv_SdtsdtWallets_sdtWalletsItem_Number());
            this.f18625q.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Descripcion(this.f18624p.getgxTv_SdtsdtWallets_sdtWalletsItem_Number());
            this.f18625q.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar1(this.f18624p.getgxTv_SdtsdtWallets_sdtWalletsItem_State());
            this.f18625q.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar2(this.f28600c.format(h2.k.d(this.f18624p.getgxTv_SdtsdtWallets_sdtWalletsItem_Favorite()), "9"));
            this.f18617i++;
        }
        i();
    }

    public listamonederoscliente(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
