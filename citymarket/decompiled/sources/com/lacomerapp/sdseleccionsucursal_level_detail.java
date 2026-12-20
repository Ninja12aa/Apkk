package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdseleccionsucursal_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private String L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private String U;
    private String V;
    private String W;
    private String X;
    private String Y;
    private String Z;

    /* renamed from: a0, reason: collision with root package name */
    private String f22157a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f22158b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f22159c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f22160d0;

    /* renamed from: e0, reason: collision with root package name */
    private b2.h f22161e0;

    /* renamed from: f0, reason: collision with root package name */
    private b2.h f22162f0;

    /* renamed from: g0, reason: collision with root package name */
    private List f22163g0;

    /* renamed from: h0, reason: collision with root package name */
    private SdtsdSeleccionSucursal_Level_DetailSdt[] f22164h0;

    /* renamed from: i, reason: collision with root package name */
    private int f22165i;

    /* renamed from: i0, reason: collision with root package name */
    private b2.b f22166i0;

    /* renamed from: j, reason: collision with root package name */
    private int f22167j;

    /* renamed from: j0, reason: collision with root package name */
    private b0 f22168j0;

    /* renamed from: k, reason: collision with root package name */
    private int f22169k;

    /* renamed from: k0, reason: collision with root package name */
    private h2.p f22170k0;

    /* renamed from: l, reason: collision with root package name */
    private int f22171l;

    /* renamed from: l0, reason: collision with root package name */
    private h2.p f22172l0;

    /* renamed from: m, reason: collision with root package name */
    private long f22173m;

    /* renamed from: m0, reason: collision with root package name */
    private h2.p[] f22174m0;

    /* renamed from: n, reason: collision with root package name */
    private String f22175n;

    /* renamed from: n0, reason: collision with root package name */
    private h2.p f22176n0;

    /* renamed from: o, reason: collision with root package name */
    private String f22177o;

    /* renamed from: o0, reason: collision with root package name */
    private SdtsdSeleccionSucursal_Level_DetailSdt f22178o0;

    /* renamed from: p, reason: collision with root package name */
    private boolean f22179p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f22180q;

    /* renamed from: r, reason: collision with root package name */
    private String f22181r;

    /* renamed from: s, reason: collision with root package name */
    private String f22182s;

    /* renamed from: t, reason: collision with root package name */
    private String f22183t;

    /* renamed from: u, reason: collision with root package name */
    private String f22184u;

    /* renamed from: v, reason: collision with root package name */
    private String f22185v;

    /* renamed from: w, reason: collision with root package name */
    private String f22186w;

    /* renamed from: x, reason: collision with root package name */
    private String f22187x;

    /* renamed from: y, reason: collision with root package name */
    private String f22188y;

    /* renamed from: z, reason: collision with root package name */
    private String f22189z;

    public sdseleccionsucursal_level_detail(int i10) {
        super(i10, new u0(sdseleccionsucursal_level_detail.class), "");
    }

    private void l(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, int i11, long j10, String str9, String str10, String str11, int i12, SdtsdSeleccionSucursal_Level_DetailSdt[] sdtsdSeleccionSucursal_Level_DetailSdtArr) {
        this.f22181r = str;
        this.f22182s = str2;
        this.f22165i = i10;
        this.f22183t = str3;
        this.f22184u = str4;
        this.f22185v = str5;
        this.f22186w = str6;
        this.f22187x = str7;
        this.f22175n = str8;
        this.f22179p = z10;
        this.f22167j = i11;
        this.f22173m = j10;
        this.f22188y = str9;
        this.f22189z = str10;
        this.A = str11;
        this.f22169k = i12;
        this.f22164h0 = sdtsdSeleccionSucursal_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtsdSeleccionSucursal_Level_DetailSdt[] sdtsdSeleccionSucursal_Level_DetailSdtArr = {new SdtsdSeleccionSucursal_Level_DetailSdt()};
        k(hVar.k("PantallaOrigen"), hVar.k("Token"), (int) d0.lval(hVar.k("CercanaSucursalId")), hVar.k("AutBinW"), hVar.k("Clase_SucursalSeleccionada"), hVar.k("TipoSeleccion"), hVar.k("FormatoServicio"), hVar.k("Clase_Sucursal"), hVar.k("Geolocation"), d0.boolval(hVar.k("EsDireccion")), (int) d0.lval(hVar.k("SucursalId")), d0.lval(hVar.k("SucursalIdVirtual")), hVar.k("TokenRestric"), hVar.k("FormatoSeleccionado"), hVar.k("ImagenUrl"), (int) d0.lval(hVar.k("gxid")), sdtsdSeleccionSucursal_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "sdSeleccionSucursal_Level_Detail", null);
        SdtsdSeleccionSucursal_Level_DetailSdt sdtsdSeleccionSucursal_Level_DetailSdt = sdtsdSeleccionSucursal_Level_DetailSdtArr[0];
        if (sdtsdSeleccionSucursal_Level_DetailSdt != null) {
            sdtsdSeleccionSucursal_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x042a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i() {
        String str;
        b2.h c10;
        this.f22180q = false;
        if (d0.strcmp(this.f22185v, "LaComer") == 0) {
            this.X = this.f28599b.j().c("26e9d758-dce1-472a-8ccb-2f60b0006e1a", "", this.f28599b.j().g());
            this.D = h2.r.d(this.f28599b.j().c("26e9d758-dce1-472a-8ccb-2f60b0006e1a", "", this.f28599b.j().g()), this.f28599b.j());
            this.Y = this.f28599b.j().c("cb7ab41a-ce92-4f1b-bd99-5d1218247eff", "", this.f28599b.j().g());
            this.E = h2.r.d(this.f28599b.j().c("cb7ab41a-ce92-4f1b-bd99-5d1218247eff", "", this.f28599b.j().g()), this.f28599b.j());
            this.Z = this.f28599b.j().c("9a39cdda-263d-4311-b556-2a31f19ba9f6", "", this.f28599b.j().g());
            this.F = h2.r.d(this.f28599b.j().c("9a39cdda-263d-4311-b556-2a31f19ba9f6", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22157a0 = this.f28599b.j().c("2f3e01ba-c67c-4858-95c2-bb9a9c2d0fbb", "", this.f28599b.j().g());
            this.G = h2.r.d(this.f28599b.j().c("2f3e01ba-c67c-4858-95c2-bb9a9c2d0fbb", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22189z = "LC";
            str = "lacomer";
        } else if (d0.strcmp(this.f22185v, "Fresko") == 0) {
            this.X = this.f28599b.j().c("df0ba9f9-6beb-47be-a74b-684bcabd7e68", "", this.f28599b.j().g());
            this.D = h2.r.d(this.f28599b.j().c("df0ba9f9-6beb-47be-a74b-684bcabd7e68", "", this.f28599b.j().g()), this.f28599b.j());
            this.Y = this.f28599b.j().c("1c95066d-de6f-4665-8e5d-486be420a918", "", this.f28599b.j().g());
            this.E = h2.r.d(this.f28599b.j().c("1c95066d-de6f-4665-8e5d-486be420a918", "", this.f28599b.j().g()), this.f28599b.j());
            this.Z = this.f28599b.j().c("9a39cdda-263d-4311-b556-2a31f19ba9f6", "", this.f28599b.j().g());
            this.F = h2.r.d(this.f28599b.j().c("9a39cdda-263d-4311-b556-2a31f19ba9f6", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22157a0 = this.f28599b.j().c("2f3e01ba-c67c-4858-95c2-bb9a9c2d0fbb", "", this.f28599b.j().g());
            this.G = h2.r.d(this.f28599b.j().c("2f3e01ba-c67c-4858-95c2-bb9a9c2d0fbb", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22189z = "F";
            str = "fresko";
        } else {
            if (d0.strcmp(this.f22185v, "CityMarket") != 0) {
                if (d0.strcmp(this.f22185v, "Sumesa") == 0) {
                    this.X = this.f28599b.j().c("df0ba9f9-6beb-47be-a74b-684bcabd7e68", "", this.f28599b.j().g());
                    this.D = h2.r.d(this.f28599b.j().c("df0ba9f9-6beb-47be-a74b-684bcabd7e68", "", this.f28599b.j().g()), this.f28599b.j());
                    this.Y = this.f28599b.j().c("cb7ab41a-ce92-4f1b-bd99-5d1218247eff", "", this.f28599b.j().g());
                    this.E = h2.r.d(this.f28599b.j().c("cb7ab41a-ce92-4f1b-bd99-5d1218247eff", "", this.f28599b.j().g()), this.f28599b.j());
                    this.Z = this.f28599b.j().c("9a39cdda-263d-4311-b556-2a31f19ba9f6", "", this.f28599b.j().g());
                    this.F = h2.r.d(this.f28599b.j().c("9a39cdda-263d-4311-b556-2a31f19ba9f6", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22157a0 = this.f28599b.j().c("76414b09-0f29-47f4-b8b1-1545ad5f1918", "", this.f28599b.j().g());
                    this.G = h2.r.d(this.f28599b.j().c("76414b09-0f29-47f4-b8b1-1545ad5f1918", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22189z = "LC";
                    str = "sumesa";
                }
                this.f22172l0 = this.f22170k0;
                b2.h m10 = b2.a.f5233a.m();
                this.f22161e0 = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22183t));
                this.f22161e0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f22188y));
                this.f22161e0.b("2", d0.trim(this.f22186w));
                this.f22161e0.b("3", d0.trim(this.f22175n));
                this.f22161e0.b("4", d0.trim(""));
                this.f22161e0.b("5", d0.trim(d0.booltostr(true)));
                this.f22174m0[0] = this.f22172l0;
                c10 = b2.a.f5233a.c("obtenerformatosucursales", this.f22161e0);
                this.f22162f0 = c10;
                if (c10 != null) {
                    this.f22172l0 = new h2.p();
                    List<b2.d> list = (List) this.f22162f0.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    this.f22163g0 = list;
                    if (list != null) {
                        for (b2.d dVar : list) {
                            SdtSDTSucursales_SDTSucursalesItem sdtSDTSucursales_SDTSucursalesItem = new SdtSDTSucursales_SDTSucursalesItem();
                            sdtSDTSucursales_SDTSucursalesItem.entitytosdt(dVar);
                            this.f22172l0.add(sdtSDTSucursales_SDTSucursalesItem);
                        }
                    }
                }
                this.f22170k0 = this.f22172l0;
            }
            this.X = this.f28599b.j().c("df0ba9f9-6beb-47be-a74b-684bcabd7e68", "", this.f28599b.j().g());
            this.D = h2.r.d(this.f28599b.j().c("df0ba9f9-6beb-47be-a74b-684bcabd7e68", "", this.f28599b.j().g()), this.f28599b.j());
            this.Y = this.f28599b.j().c("cb7ab41a-ce92-4f1b-bd99-5d1218247eff", "", this.f28599b.j().g());
            this.E = h2.r.d(this.f28599b.j().c("cb7ab41a-ce92-4f1b-bd99-5d1218247eff", "", this.f28599b.j().g()), this.f28599b.j());
            this.Z = this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g());
            this.F = h2.r.d(this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22157a0 = this.f28599b.j().c("2f3e01ba-c67c-4858-95c2-bb9a9c2d0fbb", "", this.f28599b.j().g());
            this.G = h2.r.d(this.f28599b.j().c("2f3e01ba-c67c-4858-95c2-bb9a9c2d0fbb", "", this.f28599b.j().g()), this.f28599b.j());
            this.f22189z = "CM";
            str = "city";
        }
        this.f22186w = str;
        this.f22172l0 = this.f22170k0;
        b2.h m102 = b2.a.f5233a.m();
        this.f22161e0 = m102;
        m102.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22183t));
        this.f22161e0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f22188y));
        this.f22161e0.b("2", d0.trim(this.f22186w));
        this.f22161e0.b("3", d0.trim(this.f22175n));
        this.f22161e0.b("4", d0.trim(""));
        this.f22161e0.b("5", d0.trim(d0.booltostr(true)));
        this.f22174m0[0] = this.f22172l0;
        c10 = b2.a.f5233a.c("obtenerformatosucursales", this.f22161e0);
        this.f22162f0 = c10;
        if (c10 != null) {
        }
        this.f22170k0 = this.f22172l0;
    }

    protected void j() {
        this.f22164h0[0] = this.f22178o0;
        h();
        g();
    }

    public void k(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, boolean z10, int i11, long j10, String str9, String str10, String str11, int i12, SdtsdSeleccionSucursal_Level_DetailSdt[] sdtsdSeleccionSucursal_Level_DetailSdtArr) {
        l(str, str2, i10, str3, str4, str5, str6, str7, str8, z10, i11, j10, str9, str10, str11, i12, sdtsdSeleccionSucursal_Level_DetailSdtArr);
    }

    public void m() {
        this.f22178o0 = new SdtsdSeleccionSucursal_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22177o = "";
        this.f22166i0 = b2.a.f5233a.k();
        this.W = "";
        this.B = "";
        this.C = "";
        this.f22170k0 = new h2.p(SdtSDTSucursales_SDTSucursalesItem.class, "SDTSucursalesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.X = "";
        this.Y = "";
        this.Z = "";
        this.f22157a0 = "";
        this.H = "";
        this.f22168j0 = new b0(String.class, "internal", "");
        this.f22176n0 = new h2.p(SdtSDTSucursalesCP_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.f22158b0 = "";
        this.I = "";
        this.J = "";
        this.f22159c0 = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.f22160d0 = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.Q = "";
        this.R = "";
        this.S = "";
        this.T = "";
        this.U = "";
        this.V = "";
        this.f22172l0 = new h2.p(SdtSDTSucursales_SDTSucursalesItem.class, "SDTSucursalesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f22174m0 = new h2.p[1];
    }

    protected void n() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f22169k, 8, 0);
        this.f22177o = str2;
        if (d0.strcmp(this.f22166i0.b(str2), "") == 0) {
            String str3 = this.A;
            this.W = str3;
            this.B = h2.r.d(str3, this.f28599b.j());
            if (this.f22179p) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.C);
                sb3.append(d0.strcmp(this.C, "") == 0 ? "" : ", ");
                sb3.append("[\"Tablalistasucursales\",\"Visible\",\"True\"]");
                this.C = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.C);
                sb4.append(d0.strcmp(this.C, "") == 0 ? "" : ", ");
                sb4.append("[\"Tablasucursalinformacion\",\"Visible\",\"False\"]");
                this.C = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.C);
                sb5.append(d0.strcmp(this.C, "") == 0 ? "" : ", ");
                sb5.append("[\"Tablasucursaldetalle\",\"Visible\",\"False\"]");
                this.C = sb5.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.C);
                sb6.append(d0.strcmp(this.C, "") == 0 ? "" : ", ");
                sb6.append("[\"Tablabusquedacp\",\"Visible\",\"False\"]");
                this.C = sb6.toString();
                i();
                if (this.f22180q) {
                    this.f22180q = true;
                    j();
                }
            }
            this.f22166i0.setObject(this.f22177o + "gxvar_Listasucursales", this.f22170k0);
            this.f22166i0.c(this.f22177o + "gxvar_Imggps", this.B);
            this.f22166i0.c(this.f22177o + "gxvar_Logolacomer", this.D);
            this.f22166i0.c(this.f22177o + "gxvar_Logofresko", this.E);
            this.f22166i0.c(this.f22177o + "gxvar_Logocity", this.F);
            this.f22166i0.c(this.f22177o + "gxvar_Logosumesa", this.G);
            this.f22166i0.c(this.f22177o + "gxvar_Formatoseleccionado", this.f22189z);
            this.f22166i0.c(this.f22177o + "gxvar_Formatoservicio", this.f22186w);
            this.f22166i0.c(this.f22177o, "true");
        } else {
            this.B = this.f22166i0.b(this.f22177o + "gxvar_Imggps");
            this.W = "";
            this.D = this.f22166i0.b(this.f22177o + "gxvar_Logolacomer");
            this.X = "";
            this.E = this.f22166i0.b(this.f22177o + "gxvar_Logofresko");
            this.Y = "";
            this.F = this.f22166i0.b(this.f22177o + "gxvar_Logocity");
            this.Z = "";
            this.G = this.f22166i0.b(this.f22177o + "gxvar_Logosumesa");
            this.f22157a0 = "";
            this.f22189z = this.f22166i0.b(this.f22177o + "gxvar_Formatoseleccionado");
            this.f22186w = this.f22166i0.b(this.f22177o + "gxvar_Formatoservicio");
            this.f22170k0 = (h2.p) this.f22166i0.getObject(this.f22177o + "gxvar_Listasucursales");
        }
        this.f22171l = 1;
        while (this.f22171l <= this.f22170k0.size()) {
            h2.p pVar = this.f22170k0;
            pVar.D((SdtSDTSucursales_SDTSucursalesItem) pVar.elementAt(this.f22171l - 1));
            if (((SdtSDTSucursales_SDTSucursalesItem) this.f22170k0.E()).getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succid() == this.f22167j && ((SdtSDTSucursales_SDTSucursalesItem) this.f22170k0.E()).getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succidvirtual() == this.f22173m) {
                sb2 = new StringBuilder();
                sb2.append(this.H);
                sb2.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb2.append("[\"Ctlsucursal\",\"Class\",\"");
                str = this.f22184u;
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.H);
                sb2.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb2.append("[\"Ctlsucursal\",\"Class\",\"");
                str = this.f22187x;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.H = sb2.toString();
            String str4 = "[" + this.H + "]";
            this.H = str4;
            this.f22168j0.l(str4, 0);
            this.H = "";
            this.f22171l++;
        }
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Gxprops_listasucursales(this.f22168j0.Z(false));
        this.f22168j0.clear();
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Listasucursales(this.f22170k0);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Listasucursalescp(this.f22176n0);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imgcerrar(this.f22158b0);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imgcerrar_gxi(this.I);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Sucursalnombre(this.J);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imgpin(this.f22159c0);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imgpin_gxi(this.K);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Distancia(this.L);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Direccion(this.M);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imgdireccion(this.f22160d0);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imgdireccion_gxi(this.N);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imggps(this.W);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imggps_gxi(this.B);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Logolacomer(this.X);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Logolacomer_gxi(this.D);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Logofresko(this.Y);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Logofresko_gxi(this.E);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Logocity(this.Z);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Logocity_gxi(this.F);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Logosumesa(this.f22157a0);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Logosumesa_gxi(this.G);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Codigopostal(this.O);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Errormensaje(this.P);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Auxsucursaldescripcion(this.Q);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Sucursaldireccion(this.R);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Sucursaltelefono(this.S);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Sucursalhorario(this.T);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Sucursalnombre1(this.U);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Distancia1(this.V);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Pantallaorigen(this.f22181r);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Token(this.f22182s);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Formatoseleccionado(this.f22189z);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Tiposeleccion(this.f22185v);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Autbinw(this.f22183t);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Tokenrestric(this.f22188y);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Formatoservicio(this.f22186w);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Geolocation(this.f22175n);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Imagenurl(this.A);
        this.f22178o0.setgxTv_SdtsdSeleccionSucursal_Level_DetailSdt_Gxdynprop("[ " + this.C + " ]");
        this.C = "";
        j();
    }
}
