package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class dplistatipopromocion extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f18006i;

    /* renamed from: j, reason: collision with root package name */
    private long f18007j;

    /* renamed from: k, reason: collision with root package name */
    private String f18008k;

    /* renamed from: l, reason: collision with root package name */
    private String f18009l;

    /* renamed from: m, reason: collision with root package name */
    private String f18010m;

    /* renamed from: n, reason: collision with root package name */
    private String f18011n;

    /* renamed from: o, reason: collision with root package name */
    private h2.p[] f18012o;

    /* renamed from: p, reason: collision with root package name */
    private h2.p f18013p;

    /* renamed from: q, reason: collision with root package name */
    private h2.p f18014q;

    /* renamed from: r, reason: collision with root package name */
    private h2.p[] f18015r;

    /* renamed from: s, reason: collision with root package name */
    private h2.p f18016s;

    /* renamed from: t, reason: collision with root package name */
    private SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem f18017t;

    /* renamed from: u, reason: collision with root package name */
    private SdtsdtListaSeleccion_sdtListaSeleccionItem f18018u;

    public dplistatipopromocion(int i10) {
        super(i10, new u0(dplistatipopromocion.class), "");
    }

    private void k(String str, String str2, long j10, String str3, String str4, h2.p[] pVarArr) {
        this.f18008k = str;
        this.f18009l = str2;
        this.f18007j = j10;
        this.f18010m = str3;
        this.f18011n = str4;
        this.f18012o = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteID")), hVar.k("CuentaMonedero"), hVar.k("CuentaEmail"), pVarArr);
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
        this.f18012o[0] = this.f18016s;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, String str4, h2.p[] pVarArr) {
        k(str, str2, j10, str3, str4, pVarArr);
    }

    public void l() {
        this.f18016s = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18013p = new h2.p(SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem.class, "SDT_Mone_TipoPromocionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18014q = new h2.p(SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem.class, "SDT_Mone_TipoPromocionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18015r = new h2.p[1];
        this.f18017t = new SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem(this.f28598a, this.f28599b);
        this.f18018u = new SdtsdtListaSeleccion_sdtListaSeleccionItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f18006i = 1;
        h2.p pVar = this.f18013p;
        this.f18014q = pVar;
        this.f18015r[0] = pVar;
        new get_tipopromociones(this.f28598a, this.f28599b).j(this.f18008k, this.f18009l, this.f18007j, this.f18010m, this.f18011n, this.f18015r);
        h2.p pVar2 = this.f18015r[0];
        this.f18014q = pVar2;
        this.f18013p = pVar2;
        while (this.f18006i <= this.f18013p.size()) {
            this.f18017t = (SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem) this.f18013p.elementAt(this.f18006i - 1);
            SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = new SdtsdtListaSeleccion_sdtListaSeleccionItem(this.f28598a, this.f28599b);
            this.f18018u = sdtsdtListaSeleccion_sdtListaSeleccionItem;
            this.f18016s.l(sdtsdtListaSeleccion_sdtListaSeleccionItem, 0);
            this.f18018u.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Identificador(this.f18017t.getgxTv_SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem_Id());
            this.f18018u.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Descripcion(this.f18017t.getgxTv_SdtSDT_Mone_TipoPromocion_SDT_Mone_TipoPromocionItem_Nombre());
            this.f18018u.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar1("");
            this.f18018u.setgxTv_SdtsdtListaSeleccion_sdtListaSeleccionItem_Auxiliar2("");
            this.f18006i++;
        }
        i();
    }

    public dplistatipopromocion(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
