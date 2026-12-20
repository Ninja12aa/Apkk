package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdsaldoaddtarjeta_level_detail extends y implements b2.g {
    private b2.b A;
    private h2.p B;
    private SdtSDSaldoAddTarjeta_Level_DetailSdt C;

    /* renamed from: i, reason: collision with root package name */
    private int f22095i;

    /* renamed from: j, reason: collision with root package name */
    private int f22096j;

    /* renamed from: k, reason: collision with root package name */
    private String f22097k;

    /* renamed from: l, reason: collision with root package name */
    private String f22098l;

    /* renamed from: m, reason: collision with root package name */
    private String f22099m;

    /* renamed from: n, reason: collision with root package name */
    private String f22100n;

    /* renamed from: o, reason: collision with root package name */
    private String f22101o;

    /* renamed from: p, reason: collision with root package name */
    private String f22102p;

    /* renamed from: q, reason: collision with root package name */
    private String f22103q;

    /* renamed from: r, reason: collision with root package name */
    private String f22104r;

    /* renamed from: s, reason: collision with root package name */
    private String f22105s;

    /* renamed from: t, reason: collision with root package name */
    private String f22106t;

    /* renamed from: u, reason: collision with root package name */
    private String f22107u;

    /* renamed from: v, reason: collision with root package name */
    private String f22108v;

    /* renamed from: w, reason: collision with root package name */
    private String f22109w;

    /* renamed from: x, reason: collision with root package name */
    private b2.h f22110x;

    /* renamed from: y, reason: collision with root package name */
    private b2.h f22111y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDSaldoAddTarjeta_Level_DetailSdt[] f22112z;

    public sdsaldoaddtarjeta_level_detail(int i10) {
        super(i10, new u0(sdsaldoaddtarjeta_level_detail.class), "");
    }

    private void k(String str, String str2, String str3, int i10, SdtSDSaldoAddTarjeta_Level_DetailSdt[] sdtSDSaldoAddTarjeta_Level_DetailSdtArr) {
        this.f22100n = str;
        this.f22101o = str2;
        this.f22102p = str3;
        this.f22095i = i10;
        this.f22112z = sdtSDSaldoAddTarjeta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDSaldoAddTarjeta_Level_DetailSdt[] sdtSDSaldoAddTarjeta_Level_DetailSdtArr = {new SdtSDSaldoAddTarjeta_Level_DetailSdt()};
        j(hVar.k("AuxPagina"), hVar.k("CuentaMonedero"), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSDSaldoAddTarjeta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDSaldoAddTarjeta_Level_Detail", null);
        SdtSDSaldoAddTarjeta_Level_DetailSdt sdtSDSaldoAddTarjeta_Level_DetailSdt = sdtSDSaldoAddTarjeta_Level_DetailSdtArr[0];
        if (sdtSDSaldoAddTarjeta_Level_DetailSdt != null) {
            sdtSDSaldoAddTarjeta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22112z[0] = this.C;
        h();
        g();
    }

    public void j(String str, String str2, String str3, int i10, SdtSDSaldoAddTarjeta_Level_DetailSdt[] sdtSDSaldoAddTarjeta_Level_DetailSdtArr) {
        k(str, str2, str3, i10, sdtSDSaldoAddTarjeta_Level_DetailSdtArr);
    }

    public void l() {
        this.C = new SdtSDSaldoAddTarjeta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22097k = "";
        this.A = b2.a.f5233a.k();
        this.f22103q = "";
        this.f22108v = "";
        this.f22104r = "";
        this.f22109w = "";
        this.f22105s = "";
        this.f22106t = "";
        this.B = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f22107u = "";
        this.f22098l = "";
        this.f22099m = "SDSaldoAddTarjeta";
        this.f22098l = d0.time();
        this.f22099m = "SDSaldoAddTarjeta";
        this.f22098l = d0.time();
    }

    protected void m() {
        String c10;
        p0 j10;
        String g10;
        String str;
        String str2 = "gxid_" + d0.str(this.f22095i, 8, 0);
        this.f22097k = str2;
        if (d0.strcmp(this.A.b(str2), "") == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f22103q);
            sb2.append(d0.strcmp(this.f22103q, "") == 0 ? "" : ", ");
            sb2.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.f22103q = sb2.toString();
            if (d0.strcmp(this.f22102p, "LC") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "b16e2822-0ff5-4504-b139-d548c081c7b6";
            } else if (d0.strcmp(this.f22102p, "CM") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a";
            } else {
                if (d0.strcmp(this.f22102p, "F") == 0) {
                    this.f22108v = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                    this.f22104r = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22109w = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    c10 = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    this.f22105s = h2.r.d(c10, this.f28599b.j());
                }
                b2.h m10 = b2.a.f5233a.m();
                this.f22110x = m10;
                this.f22111y = b2.a.f5233a.c("cache_borra", m10);
                this.f22106t = this.f22100n;
                this.A.c(this.f22097k + "gxvar_Pagina", this.f22106t);
                this.A.c(this.f22097k, "true");
            }
            this.f22108v = j10.c(str, "", g10);
            this.f22104r = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
            this.f22109w = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            c10 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            this.f22105s = h2.r.d(c10, this.f28599b.j());
            b2.h m102 = b2.a.f5233a.m();
            this.f22110x = m102;
            this.f22111y = b2.a.f5233a.c("cache_borra", m102);
            this.f22106t = this.f22100n;
            this.A.c(this.f22097k + "gxvar_Pagina", this.f22106t);
            this.A.c(this.f22097k, "true");
        } else {
            this.f22106t = this.A.b(this.f22097k + "gxvar_Pagina");
        }
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda(this.B);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Totalarticulos(this.f22096j);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Pagina(this.f22106t);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Campobusqueda(this.f22107u);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Formatoseleccionado(this.f22102p);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Auxpagina(this.f22100n);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Cuentamonedero(this.f22101o);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Time(this.f22098l);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Pgmname(this.f22099m);
        this.C.setgxTv_SdtSDSaldoAddTarjeta_Level_DetailSdt_Gxdynprop("[ " + this.f22103q + " ]");
        this.f22103q = "";
        i();
    }
}
