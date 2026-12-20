package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class dplistamonederoscliente extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f17988i;

    /* renamed from: j, reason: collision with root package name */
    private String f17989j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p[] f17990k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p f17991l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p f17992m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p[] f17993n;

    /* renamed from: o, reason: collision with root package name */
    private h2.p f17994o;

    /* renamed from: p, reason: collision with root package name */
    private SdtsdtWallets_sdtWalletsItem f17995p;

    /* renamed from: q, reason: collision with root package name */
    private SdtsdtListaSeleccion_sdtListaSeleccionItem f17996q;

    public dplistamonederoscliente(int i10) {
        super(i10, new u0(dplistamonederoscliente.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f17989j = str;
        this.f17990k = pVarArr;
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
        this.f17990k[0] = this.f17994o;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f17994o = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17991l = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17992m = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17993n = new h2.p[1];
        this.f17995p = new SdtsdtWallets_sdtWalletsItem(this.f28598a, this.f28599b);
        this.f17996q = new SdtsdtListaSeleccion_sdtListaSeleccionItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f17988i = 1;
        h2.p pVar = this.f17991l;
        this.f17992m = pVar;
        this.f17993n[0] = pVar;
        new pobtienemonederoslista(this.f28598a, this.f28599b).j(this.f17989j, this.f17993n);
        h2.p pVar2 = this.f17993n[0];
        this.f17992m = pVar2;
        this.f17991l = pVar2;
        while (this.f17988i <= this.f17991l.size()) {
            this.f17995p = (SdtsdtWallets_sdtWalletsItem) this.f17991l.elementAt(this.f17988i - 1);
            SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = new SdtsdtListaSeleccion_sdtListaSeleccionItem(this.f28598a, this.f28599b);
            this.f17996q = sdtsdtListaSeleccion_sdtListaSeleccionItem;
            this.f17994o.l(sdtsdtListaSeleccion_sdtListaSeleccionItem, 0);
            this.f17996q.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador(this.f17995p.getgxTv_SdtsdtWallets_sdtWalletsItem_Number());
            this.f17996q.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Descripcion(this.f17995p.getgxTv_SdtsdtWallets_sdtWalletsItem_Number());
            this.f17996q.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar1(this.f17995p.getgxTv_SdtsdtWallets_sdtWalletsItem_Name());
            this.f17996q.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar2(this.f17995p.getgxTv_SdtsdtWallets_sdtWalletsItem_State());
            this.f17988i++;
        }
        i();
    }

    public dplistamonederoscliente(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
