package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdproductoimagenes_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f21755i;

    /* renamed from: j, reason: collision with root package name */
    private String f21756j;

    /* renamed from: k, reason: collision with root package name */
    private String f21757k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f21758l;

    /* renamed from: m, reason: collision with root package name */
    private String f21759m;

    /* renamed from: n, reason: collision with root package name */
    private String f21760n;

    /* renamed from: o, reason: collision with root package name */
    private String f21761o;

    /* renamed from: p, reason: collision with root package name */
    private String f21762p;

    /* renamed from: q, reason: collision with root package name */
    private SdtSDProductoImagenes_Level_DetailSdt[] f21763q;

    /* renamed from: r, reason: collision with root package name */
    private b2.b f21764r;

    /* renamed from: s, reason: collision with root package name */
    private h2.p f21765s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p[] f21766t;

    /* renamed from: u, reason: collision with root package name */
    private SdtSDTProducto f21767u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDTProducto[] f21768v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDProductoImagenes_Level_DetailSdt f21769w;

    public sdproductoimagenes_level_detail(int i10) {
        super(i10, new u0(sdproductoimagenes_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, int i10, SdtSDProductoImagenes_Level_DetailSdt[] sdtSDProductoImagenes_Level_DetailSdtArr) {
        this.f21759m = str;
        this.f21760n = str2;
        this.f21761o = str3;
        this.f21755i = i10;
        this.f21763q = sdtSDProductoImagenes_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDProductoImagenes_Level_DetailSdt[] sdtSDProductoImagenes_Level_DetailSdtArr = {new SdtSDProductoImagenes_Level_DetailSdt()};
        j(hVar.k("AutBinw"), hVar.k("ProductosVC"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDProductoImagenes_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDProductoImagenes_Level_Detail", null);
        SdtSDProductoImagenes_Level_DetailSdt sdtSDProductoImagenes_Level_DetailSdt = sdtSDProductoImagenes_Level_DetailSdtArr[0];
        if (sdtSDProductoImagenes_Level_DetailSdt != null) {
            sdtSDProductoImagenes_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21763q[0] = this.f21769w;
        h();
        g();
    }

    public void j(String str, String str2, String str3, int i10, SdtSDProductoImagenes_Level_DetailSdt[] sdtSDProductoImagenes_Level_DetailSdtArr) {
        k(str, str2, str3, i10, sdtSDProductoImagenes_Level_DetailSdtArr);
    }

    public void l() {
        this.f21769w = new SdtSDProductoImagenes_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21756j = "";
        this.f21764r = b2.a.f5233a.k();
        this.f21767u = new SdtSDTProducto(this.f28598a, this.f28599b);
        this.f21768v = new SdtSDTProducto[1];
        this.f21762p = "";
        this.f21757k = "";
        this.f21758l = new String[1];
        this.f21765s = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.f28598a);
        this.f21766t = new h2.p[1];
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f21755i, 8, 0);
        this.f21756j = str;
        if (d0.strcmp(this.f21764r.b(str), "") == 0) {
            this.f21768v[0] = this.f21767u;
            new jsonproducto(this.f28598a, this.f28599b).j(this.f21760n, this.f21768v);
            this.f21767u = this.f21768v[0];
            String str2 = this.f21762p;
            this.f21757k = str2;
            this.f21758l[0] = str2;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f21758l);
            String str3 = this.f21758l[0];
            this.f21757k = str3;
            this.f21762p = str3;
            this.f21766t[0] = this.f21765s;
            new get_producto_imagenes(this.f28598a, this.f28599b).j(this.f21759m, this.f21762p, this.f21761o, this.f21767u, this.f21766t);
            this.f21765s = this.f21766t[0];
            this.f21764r.setObject(this.f21756j + "gxvar_Arr_sdt_producto_imagen", this.f21765s);
            this.f21764r.c(this.f21756j, "true");
        } else {
            this.f21765s = (h2.p) this.f21764r.getObject(this.f21756j + "gxvar_Arr_sdt_producto_imagen");
        }
        this.f21769w.setgxTv_SdtSDProductoImagenes_Level_DetailSdt_Arr_sdt_producto_imagen(this.f21765s);
        i();
    }
}
