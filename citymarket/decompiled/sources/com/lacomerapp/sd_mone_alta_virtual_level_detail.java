package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public final class sd_mone_alta_virtual_level_detail extends y implements b2.g {
    private String A;
    private Date B;
    private boolean C;
    private boolean D;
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
    private String f20026a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f20027b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f20028c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f20029d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f20030e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f20031f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f20032g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f20033h0;

    /* renamed from: i, reason: collision with root package name */
    private short f20034i;

    /* renamed from: i0, reason: collision with root package name */
    private String f20035i0;

    /* renamed from: j, reason: collision with root package name */
    private int f20036j;

    /* renamed from: j0, reason: collision with root package name */
    private String f20037j0;

    /* renamed from: k, reason: collision with root package name */
    private int f20038k;

    /* renamed from: k0, reason: collision with root package name */
    private String f20039k0;

    /* renamed from: l, reason: collision with root package name */
    private long f20040l;

    /* renamed from: l0, reason: collision with root package name */
    private b2.h f20041l0;

    /* renamed from: m, reason: collision with root package name */
    private long f20042m;

    /* renamed from: m0, reason: collision with root package name */
    private b2.h f20043m0;

    /* renamed from: n, reason: collision with root package name */
    private long f20044n;

    /* renamed from: n0, reason: collision with root package name */
    private b2.d f20045n0;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal f20046o;

    /* renamed from: o0, reason: collision with root package name */
    private List f20047o0;

    /* renamed from: p, reason: collision with root package name */
    private String f20048p;

    /* renamed from: p0, reason: collision with root package name */
    private SdtSDT_Mone_ConsultarDatos f20049p0;

    /* renamed from: q, reason: collision with root package name */
    private String f20050q;

    /* renamed from: q0, reason: collision with root package name */
    private SdtSD_Mone_Alta_Virtual_Level_DetailSdt[] f20051q0;

    /* renamed from: r, reason: collision with root package name */
    private String f20052r;

    /* renamed from: r0, reason: collision with root package name */
    private b2.b f20053r0;

    /* renamed from: s, reason: collision with root package name */
    private String[] f20054s;

    /* renamed from: s0, reason: collision with root package name */
    private h2.p f20055s0;

    /* renamed from: t, reason: collision with root package name */
    private String f20056t;

    /* renamed from: t0, reason: collision with root package name */
    private h2.p[] f20057t0;

    /* renamed from: u, reason: collision with root package name */
    private String f20058u;

    /* renamed from: u0, reason: collision with root package name */
    private h2.p f20059u0;

    /* renamed from: v, reason: collision with root package name */
    private String f20060v;

    /* renamed from: v0, reason: collision with root package name */
    private SdtSdtConsultaCliDos f20061v0;

    /* renamed from: w, reason: collision with root package name */
    private String f20062w;

    /* renamed from: w0, reason: collision with root package name */
    private SdtSdtConsultaCliDos[] f20063w0;

    /* renamed from: x, reason: collision with root package name */
    private String f20064x;

    /* renamed from: x0, reason: collision with root package name */
    private SdtSD_Mone_Alta_Virtual_Level_DetailSdt f20065x0;

    /* renamed from: y, reason: collision with root package name */
    private String f20066y;

    /* renamed from: z, reason: collision with root package name */
    private String f20067z;

    public sd_mone_alta_virtual_level_detail(int i10) {
        super(i10, new u0(sd_mone_alta_virtual_level_detail.class), "");
    }

    private void l(String str, long j10, String str2, int i10, SdtSD_Mone_Alta_Virtual_Level_DetailSdt[] sdtSD_Mone_Alta_Virtual_Level_DetailSdtArr) {
        this.E = str;
        this.f20040l = j10;
        this.F = str2;
        this.f20036j = i10;
        this.f20051q0 = sdtSD_Mone_Alta_Virtual_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSD_Mone_Alta_Virtual_Level_DetailSdt[] sdtSD_Mone_Alta_Virtual_Level_DetailSdtArr = {new SdtSD_Mone_Alta_Virtual_Level_DetailSdt()};
        k(hVar.k("AutBinW"), d0.lval(hVar.k("ClienteID")), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtSD_Mone_Alta_Virtual_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SD_Mone_Alta_Virtual_Level_Detail", null);
        SdtSD_Mone_Alta_Virtual_Level_DetailSdt sdtSD_Mone_Alta_Virtual_Level_DetailSdt = sdtSD_Mone_Alta_Virtual_Level_DetailSdtArr[0];
        if (sdtSD_Mone_Alta_Virtual_Level_DetailSdt != null) {
            sdtSD_Mone_Alta_Virtual_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        this.D = false;
        if (d0.strcmp(this.F, "LC") == 0) {
            if (this.f20049p0.getgxTv_SdtSDT_Mone_ConsultarDatos_Sexo() == 0) {
                this.f20060v = "TxtSwitchGenero_Mas_LC";
                sb2 = new StringBuilder();
                sb2.append(this.f20030e0);
                sb2.append(d0.strcmp(this.f20030e0, "") == 0 ? "" : ", ");
                sb2.append("[\"Txt_sexo\",\"Class\",\"");
                str = this.f20060v;
            } else {
                this.f20062w = "TxtSwitchGenero_Fem_LC";
                sb2 = new StringBuilder();
                sb2.append(this.f20030e0);
                sb2.append(d0.strcmp(this.f20030e0, "") == 0 ? "" : ", ");
                sb2.append("[\"Txt_sexo\",\"Class\",\"");
                str = this.f20062w;
            }
        } else if (d0.strcmp(this.F, "CM") == 0) {
            if (this.f20049p0.getgxTv_SdtSDT_Mone_ConsultarDatos_Sexo() == 0) {
                this.f20064x = "TxtSwitchGenero_Mas_CM";
                sb2 = new StringBuilder();
                sb2.append(this.f20030e0);
                sb2.append(d0.strcmp(this.f20030e0, "") == 0 ? "" : ", ");
                sb2.append("[\"Txt_sexo\",\"Class\",\"");
                str = this.f20064x;
            } else {
                this.f20066y = "TxtSwitchGenero_Fem_CM";
                sb2 = new StringBuilder();
                sb2.append(this.f20030e0);
                sb2.append(d0.strcmp(this.f20030e0, "") == 0 ? "" : ", ");
                sb2.append("[\"Txt_sexo\",\"Class\",\"");
                str = this.f20066y;
            }
        } else {
            if (d0.strcmp(this.F, "F") != 0) {
                return;
            }
            if (this.f20049p0.getgxTv_SdtSDT_Mone_ConsultarDatos_Sexo() == 0) {
                this.f20067z = "TxtSwitchGenero_Mas_FK";
                sb2 = new StringBuilder();
                sb2.append(this.f20030e0);
                sb2.append(d0.strcmp(this.f20030e0, "") == 0 ? "" : ", ");
                sb2.append("[\"Txt_sexo\",\"Class\",\"");
                str = this.f20067z;
            } else {
                this.A = "TxtSwitchGenero_Fem_FK";
                sb2 = new StringBuilder();
                sb2.append(this.f20030e0);
                sb2.append(d0.strcmp(this.f20030e0, "") == 0 ? "" : ", ");
                sb2.append("[\"Txt_sexo\",\"Class\",\"");
                str = this.A;
            }
        }
        sb2.append(d0.encodeJSON(str));
        sb2.append("\"]");
        this.f20030e0 = sb2.toString();
    }

    protected void j() {
        this.f20051q0[0] = this.f20065x0;
        h();
        g();
    }

    public void k(String str, long j10, String str2, int i10, SdtSD_Mone_Alta_Virtual_Level_DetailSdt[] sdtSD_Mone_Alta_Virtual_Level_DetailSdtArr) {
        l(str, j10, str2, i10, sdtSD_Mone_Alta_Virtual_Level_DetailSdtArr);
    }

    public void m() {
        this.f20065x0 = new SdtSD_Mone_Alta_Virtual_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20048p = "";
        this.f20053r0 = b2.a.f5233a.k();
        this.G = "";
        this.f20061v0 = new SdtSdtConsultaCliDos(this.f28598a, this.f28599b);
        this.f20063w0 = new SdtSdtConsultaCliDos[1];
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.f20049p0 = new SdtSDT_Mone_ConsultarDatos(this.f28598a, this.f28599b);
        this.f20055s0 = new h2.p(SdtsdtListaSeleccion_sdtListaSeleccionItem.class, "sdtListaSeleccionItem", "LaComerApp_PerfHorario", this.f28598a);
        this.N = "";
        this.f20050q = "";
        this.f20052r = "";
        this.f20057t0 = new h2.p[1];
        this.O = "";
        this.f20054s = new String[1];
        this.P = "";
        this.Q = "";
        this.f20059u0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.R = "";
        this.f20031f0 = "";
        this.S = "";
        this.f20046o = h2.k.f28513a;
        this.T = "";
        this.f20032g0 = "";
        this.U = "";
        this.V = "";
        this.B = d0.nullDate();
        this.W = "";
        this.f20033h0 = "";
        this.X = "";
        this.f20035i0 = "";
        this.Y = "";
        this.f20037j0 = "";
        this.Z = "";
        this.f20026a0 = "";
        this.f20027b0 = "";
        this.f20039k0 = "";
        this.f20028c0 = "";
        this.f20029d0 = "";
        this.f20056t = "";
        this.f20030e0 = "";
        this.f20060v = "";
        this.f20062w = "";
        this.f20064x = "";
        this.f20066y = "";
        this.f20067z = "";
        this.A = "";
        this.f20058u = "SD_Mone_Alta_Virtual";
        this.f20056t = d0.time();
        this.f20058u = "SD_Mone_Alta_Virtual";
        this.f20056t = d0.time();
    }

    protected void n() {
        String str;
        String str2 = "gxid_" + d0.str(this.f20036j, 8, 0);
        this.f20048p = str2;
        if (d0.strcmp(this.f20053r0.b(str2), "") == 0) {
            String str3 = this.G;
            this.f20052r = str3;
            this.f20054s[0] = str3;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f20054s);
            String str4 = this.f20054s[0];
            this.f20052r = str4;
            this.G = str4;
            b2.h m10 = b2.a.f5233a.m();
            this.f20041l0 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.E));
            this.f20041l0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.G));
            this.f20041l0.b("2", d0.trim(d0.str(this.f20040l, 10, 0)));
            this.f20063w0[0] = this.f20061v0;
            this.f20054s[0] = this.H;
            b2.h c10 = b2.a.f5233a.c("pconsultaclienteinfo", this.f20041l0);
            this.f20043m0 = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f20045n0 = dVar;
                if (dVar != null) {
                    if (this.f20061v0 == null) {
                        this.f20061v0 = new SdtSdtConsultaCliDos(this.f28598a, this.f28599b);
                    }
                    this.f20061v0.entitytosdt(this.f20045n0);
                }
                this.H = this.f20043m0.k("2");
            }
            this.I = this.f20061v0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Email();
            this.J = this.f20061v0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Email();
            this.K = this.f20061v0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nombre();
            this.L = this.f20061v0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Appaterno();
            this.M = this.f20061v0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Apmaterno();
            this.f20049p0.setgxTv_SdtSDT_Mone_ConsultarDatos_Celular(this.f20061v0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telcas());
            this.f20042m = d0.lval(this.f20061v0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Telcas());
            short s10 = (short) this.f20061v0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Sexo();
            this.f20034i = s10;
            this.f20049p0.setgxTv_SdtSDT_Mone_ConsultarDatos_Sexo((byte) s10);
            this.f20049p0.setgxTv_SdtSDT_Mone_ConsultarDatos_Nombre(this.K);
            this.f20049p0.setgxTv_SdtSDT_Mone_ConsultarDatos_Appaterno(this.L);
            this.f20049p0.setgxTv_SdtSDT_Mone_ConsultarDatos_Apmaterno(this.M);
            this.f20049p0.setgxTv_SdtSDT_Mone_ConsultarDatos_Correoelectronico(this.I);
            this.C = false;
            i();
            if (this.D) {
                this.D = true;
                j();
            }
            this.f20053r0.setObject(this.f20048p + "gxvar_Sdtlistaseleccion", this.f20055s0);
            this.f20053r0.c(this.f20048p + "gxvar_Telefono", d0.str(this.f20042m, 10, 0));
            this.f20053r0.c(this.f20048p + "gxvar_P_correo", this.I);
            this.f20053r0.setObject(this.f20048p + "gxvar_Sdt_mone_consultardatos", this.f20049p0);
            this.f20053r0.c(this.f20048p + "gxvar_Colonia", this.N);
            this.f20053r0.c(this.f20048p + "gxvar_P_correo_respaldo", this.J);
            this.f20053r0.c(this.f20048p, "true");
        } else {
            this.N = this.f20053r0.b(this.f20048p + "gxvar_Colonia");
            this.f20055s0 = (h2.p) this.f20053r0.getObject(this.f20048p + "gxvar_Sdtlistaseleccion");
            this.I = this.f20053r0.b(this.f20048p + "gxvar_P_correo");
            this.J = this.f20053r0.b(this.f20048p + "gxvar_P_correo_respaldo");
            this.f20049p0 = (SdtSDT_Mone_ConsultarDatos) this.f20053r0.getObject(this.f20048p + "gxvar_Sdt_mone_consultardatos");
            this.f20042m = d0.lval(this.f20053r0.b(this.f20048p + "gxvar_Telefono"));
        }
        if (d0.strcmp("", this.f20050q) != 0) {
            String str5 = this.G;
            this.f20052r = str5;
            this.f20054s[0] = str5;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f20054s);
            String str6 = this.f20054s[0];
            this.f20052r = str6;
            this.G = str6;
            b2.h m11 = b2.a.f5233a.m();
            this.f20041l0 = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.E));
            this.f20041l0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.G));
            this.f20041l0.b("2", d0.trim(this.f20050q));
            this.f20057t0[0] = this.f20055s0;
            this.f20054s[0] = this.O;
            b2.h c11 = b2.a.f5233a.c("plistacoloniasporcodigopostal", this.f20041l0);
            this.f20043m0 = c11;
            if (c11 != null) {
                this.f20055s0 = new h2.p();
                List<b2.d> list = (List) this.f20043m0.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f20047o0 = list;
                if (list != null) {
                    for (b2.d dVar2 : list) {
                        SdtsdtListaSeleccion_sdtListaSeleccionItem sdtsdtListaSeleccion_sdtListaSeleccionItem = new SdtsdtListaSeleccion_sdtListaSeleccionItem();
                        sdtsdtListaSeleccion_sdtListaSeleccionItem.entitytosdt(dVar2);
                        this.f20055s0.add(sdtsdtListaSeleccion_sdtListaSeleccionItem);
                    }
                }
                this.O = this.f20043m0.k("2");
            }
            if (this.f20055s0.size() == 0) {
                this.Q = "";
                str = "--Sin Opciones--";
            } else if (d0.strcmp("", this.P) != 0) {
                this.Q = this.P;
            } else {
                this.Q = "";
                str = "Seleccionar";
            }
            this.N = str;
        }
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20059u0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Sdtlistaseleccion(this.f20055s0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Totalarticulos(this.f20038k);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Sucursalnombre(this.R);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Flechaseleccion(this.f20031f0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Flechaseleccion_gxi(this.S);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Importetotal(this.f20046o);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Titulo(this.T);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Img_monedero(this.f20032g0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Img_monedero_gxi(this.U);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Fechanacimiento(this.V);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Date(this.B);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Telefono(this.f20042m);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_P_correo(this.I);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Sdt_mone_consultardatos(this.f20049p0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Cp(this.f20050q);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Colonia(this.N);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Telefonocasa(this.f20044n);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Campobusqueda(this.W);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Monederoayuimage(this.f20033h0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Monederoayuimage_gxi(this.X);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Titulologo(this.f20035i0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Titulologo_gxi(this.Y);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Logo(this.f20037j0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Logo_gxi(this.Z);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Monederocodigo(this.f20026a0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Descripcionmensaje(this.f20027b0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Alwayson(this.f20039k0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Alwayson_gxi(this.f20028c0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Menuseccion(this.f20029d0);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Formatoseleccionado(this.F);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Time(this.f20056t);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Clienteid(this.f20040l);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Pgmname(this.f20058u);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Autbinw(this.E);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_P_correo_respaldo(this.J);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Idcolonia(this.Q);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Mensaje(this.O);
        this.f20065x0.setgxTv_SdtSD_Mone_Alta_Virtual_Level_DetailSdt_Gxdynprop("[ " + this.f20030e0 + " ]");
        this.f20030e0 = "";
        this.f20053r0.c(this.f20048p + "gxvar_Colonia", this.N);
        this.f20053r0.setObject(this.f20048p + "gxvar_Sdtlistaseleccion", this.f20055s0);
        j();
    }
}
