package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdproductoimagenesv2_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f21770i;

    /* renamed from: j, reason: collision with root package name */
    private int f21771j;

    /* renamed from: k, reason: collision with root package name */
    private String f21772k;

    /* renamed from: l, reason: collision with root package name */
    private String f21773l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f21774m;

    /* renamed from: n, reason: collision with root package name */
    private String f21775n;

    /* renamed from: o, reason: collision with root package name */
    private String f21776o;

    /* renamed from: p, reason: collision with root package name */
    private String f21777p;

    /* renamed from: q, reason: collision with root package name */
    private String f21778q;

    /* renamed from: r, reason: collision with root package name */
    private SdtSDProductoImagenesV2_Level_DetailSdt[] f21779r;

    /* renamed from: s, reason: collision with root package name */
    private b2.b f21780s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p f21781t;

    /* renamed from: u, reason: collision with root package name */
    private h2.p[] f21782u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDTProducto f21783v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDTProducto[] f21784w;

    /* renamed from: x, reason: collision with root package name */
    private SdtSDProductoImagenesV2_Level_DetailSdt f21785x;

    public sdproductoimagenesv2_level_detail(int i10) {
        super(i10, new u0(sdproductoimagenesv2_level_detail.class), "");
    }

    private void k(byte b10, String str, String str2, String str3, int i10, SdtSDProductoImagenesV2_Level_DetailSdt[] sdtSDProductoImagenesV2_Level_DetailSdtArr) {
        this.f21770i = b10;
        this.f21775n = str;
        this.f21776o = str2;
        this.f21777p = str3;
        this.f21771j = i10;
        this.f21779r = sdtSDProductoImagenesV2_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDProductoImagenesV2_Level_DetailSdt[] sdtSDProductoImagenesV2_Level_DetailSdtArr = {new SdtSDProductoImagenesV2_Level_DetailSdt()};
        j((byte) d0.lval(hVar.k("isDiferido")), hVar.k("AutBinw"), hVar.k("ProductosVC"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDProductoImagenesV2_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDProductoImagenesV2_Level_Detail", null);
        SdtSDProductoImagenesV2_Level_DetailSdt sdtSDProductoImagenesV2_Level_DetailSdt = sdtSDProductoImagenesV2_Level_DetailSdtArr[0];
        if (sdtSDProductoImagenesV2_Level_DetailSdt != null) {
            sdtSDProductoImagenesV2_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f21779r[0] = this.f21785x;
        h();
        g();
    }

    public void j(byte b10, String str, String str2, String str3, int i10, SdtSDProductoImagenesV2_Level_DetailSdt[] sdtSDProductoImagenesV2_Level_DetailSdtArr) {
        k(b10, str, str2, str3, i10, sdtSDProductoImagenesV2_Level_DetailSdtArr);
    }

    public void l() {
        this.f21785x = new SdtSDProductoImagenesV2_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21772k = "";
        this.f21780s = b2.a.f5233a.k();
        this.f21781t = new h2.p(SdtSDT_Producto_Imagen.class, "SDT_Producto_Imagen", "LaComerApp_PerfHorario", this.f28598a);
        this.f21783v = new SdtSDTProducto(this.f28598a, this.f28599b);
        this.f21784w = new SdtSDTProducto[1];
        this.f21778q = "";
        this.f21773l = "";
        this.f21774m = new String[1];
        this.f21782u = new h2.p[1];
    }

    protected void m() {
        String str = "gxid_" + d0.str(this.f21771j, 8, 0);
        this.f21772k = str;
        if (d0.strcmp(this.f21780s.b(str), "") == 0) {
            this.f21780s.setObject(this.f21772k + "gxvar_Arr_sdt_producto_imagen", this.f21781t);
            this.f21780s.c(this.f21772k, "true");
        } else {
            this.f21781t = (h2.p) this.f21780s.getObject(this.f21772k + "gxvar_Arr_sdt_producto_imagen");
        }
        if (this.f21770i == 1) {
            this.f21784w[0] = this.f21783v;
            new jsonproducto(this.f28598a, this.f28599b).j(this.f21776o, this.f21784w);
            this.f21783v = this.f21784w[0];
            String str2 = this.f21778q;
            this.f21773l = str2;
            this.f21774m[0] = str2;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f21774m);
            String str3 = this.f21774m[0];
            this.f21773l = str3;
            this.f21778q = str3;
            this.f21782u[0] = this.f21781t;
            new get_producto_imagenes(this.f28598a, this.f28599b).j(this.f21775n, this.f21778q, this.f21777p, this.f21783v, this.f21782u);
            this.f21781t = this.f21782u[0];
        }
        this.f21785x.setgxTv_SdtSDProductoImagenesV2_Level_DetailSdt_Arr_sdt_producto_imagen(this.f21781t);
        this.f21780s.setObject(this.f21772k + "gxvar_Arr_sdt_producto_imagen", this.f21781t);
        i();
    }
}
