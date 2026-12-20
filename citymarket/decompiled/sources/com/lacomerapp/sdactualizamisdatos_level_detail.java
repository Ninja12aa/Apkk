package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class sdactualizamisdatos_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String[] D;
    private String E;
    private String F;
    private boolean G;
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
    private String f20402a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f20403b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f20404c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f20405d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f20406e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f20407f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f20408g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f20409h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f20410i;

    /* renamed from: i0, reason: collision with root package name */
    private String f20411i0;

    /* renamed from: j, reason: collision with root package name */
    private byte f20412j;

    /* renamed from: j0, reason: collision with root package name */
    private String f20413j0;

    /* renamed from: k, reason: collision with root package name */
    private byte f20414k;

    /* renamed from: k0, reason: collision with root package name */
    private String f20415k0;

    /* renamed from: l, reason: collision with root package name */
    private int f20416l;

    /* renamed from: l0, reason: collision with root package name */
    private String f20417l0;

    /* renamed from: m, reason: collision with root package name */
    private int f20418m;

    /* renamed from: m0, reason: collision with root package name */
    private String f20419m0;

    /* renamed from: n, reason: collision with root package name */
    private int f20420n;

    /* renamed from: n0, reason: collision with root package name */
    private String f20421n0;

    /* renamed from: o, reason: collision with root package name */
    private long f20422o;

    /* renamed from: o0, reason: collision with root package name */
    private String f20423o0;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal f20424p;

    /* renamed from: p0, reason: collision with root package name */
    private b2.h f20425p0;

    /* renamed from: q, reason: collision with root package name */
    private String f20426q;

    /* renamed from: q0, reason: collision with root package name */
    private b2.h f20427q0;

    /* renamed from: r, reason: collision with root package name */
    private String f20428r;

    /* renamed from: r0, reason: collision with root package name */
    private SdtSdtConsultaCliDos f20429r0;

    /* renamed from: s, reason: collision with root package name */
    private String f20430s;

    /* renamed from: s0, reason: collision with root package name */
    private SdtSDActualizaMisDatos_Level_DetailSdt[] f20431s0;

    /* renamed from: t, reason: collision with root package name */
    private String f20432t;

    /* renamed from: t0, reason: collision with root package name */
    private b2.b f20433t0;

    /* renamed from: u, reason: collision with root package name */
    private String f20434u;

    /* renamed from: u0, reason: collision with root package name */
    private h2.p f20435u0;

    /* renamed from: v, reason: collision with root package name */
    private String f20436v;

    /* renamed from: v0, reason: collision with root package name */
    private SdtSDTInfoDispositivo f20437v0;

    /* renamed from: w, reason: collision with root package name */
    private String f20438w;

    /* renamed from: w0, reason: collision with root package name */
    private SdtSDActualizaMisDatos_Level_DetailSdt f20439w0;

    /* renamed from: x, reason: collision with root package name */
    private String f20440x;

    /* renamed from: y, reason: collision with root package name */
    private String f20441y;

    /* renamed from: z, reason: collision with root package name */
    private String f20442z;

    public sdactualizamisdatos_level_detail(int i10) {
        super(i10, new u0(sdactualizamisdatos_level_detail.class), "");
    }

    private void k(boolean z10, String str, String str2, String str3, String str4, byte b10, int i10, SdtSDActualizaMisDatos_Level_DetailSdt[] sdtSDActualizaMisDatos_Level_DetailSdtArr) {
        this.G = z10;
        this.H = str;
        this.I = str2;
        this.J = str3;
        this.K = str4;
        this.f20410i = b10;
        this.f20416l = i10;
        this.f20431s0 = sdtSDActualizaMisDatos_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDActualizaMisDatos_Level_DetailSdt[] sdtSDActualizaMisDatos_Level_DetailSdtArr = {new SdtSDActualizaMisDatos_Level_DetailSdt()};
        j(d0.boolval(hVar.k("IsPanel")), hVar.k("ServJson"), hVar.k("FormatoSel"), hVar.k("ServInfoDispositivoJson"), hVar.k("Correo"), (byte) d0.lval(hVar.k("sexo")), (int) d0.lval(hVar.k("gxid")), sdtSDActualizaMisDatos_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDActualizaMisDatos_Level_Detail", null);
        SdtSDActualizaMisDatos_Level_DetailSdt sdtSDActualizaMisDatos_Level_DetailSdt = sdtSDActualizaMisDatos_Level_DetailSdtArr[0];
        if (sdtSDActualizaMisDatos_Level_DetailSdt != null) {
            sdtSDActualizaMisDatos_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f20431s0[0] = this.f20439w0;
        h();
        g();
    }

    public void j(boolean z10, String str, String str2, String str3, String str4, byte b10, int i10, SdtSDActualizaMisDatos_Level_DetailSdt[] sdtSDActualizaMisDatos_Level_DetailSdtArr) {
        k(z10, str, str2, str3, str4, b10, i10, sdtSDActualizaMisDatos_Level_DetailSdtArr);
    }

    public void l() {
        this.f20439w0 = new SdtSDActualizaMisDatos_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20426q = "";
        this.f20433t0 = b2.a.f5233a.k();
        this.f20437v0 = new SdtSDTInfoDispositivo(this.f28598a, this.f28599b);
        this.f20429r0 = new SdtSdtConsultaCliDos(this.f28598a, this.f28599b);
        this.L = "";
        this.f20428r = "";
        this.M = "";
        this.f20430s = "";
        this.f20432t = "";
        this.f20434u = "";
        this.f20436v = "";
        this.f20438w = "";
        this.f20440x = "";
        this.f20441y = "";
        this.f20442z = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.N = "";
        this.D = new String[1];
        this.f20413j0 = "";
        this.O = "";
        this.f20435u0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.P = "";
        this.f20415k0 = "";
        this.Q = "";
        this.f20424p = h2.k.f28513a;
        this.R = "";
        this.S = "";
        this.T = "";
        this.U = "";
        this.V = "";
        this.E = "";
        this.f20417l0 = "";
        this.W = "";
        this.X = "";
        this.Y = "";
        this.f20419m0 = "";
        this.Z = "";
        this.f20402a0 = "";
        this.f20403b0 = "";
        this.f20404c0 = "";
        this.f20421n0 = "";
        this.f20405d0 = "";
        this.f20406e0 = "";
        this.f20423o0 = "";
        this.f20407f0 = "";
        this.f20408g0 = "";
        this.f20409h0 = "";
        this.f20411i0 = "";
        this.F = "SDActualizaMisDatos";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        b2.h c10;
        String str3 = "gxid_" + d0.str(this.f20416l, 8, 0);
        this.f20426q = str3;
        if (d0.strcmp(this.f20433t0.b(str3), "") == 0) {
            if (this.G) {
                this.f20437v0.fromJSonString(this.J, null);
                this.f20437v0.setgxTv_SdtSDTInfoDispositivo_Sesionemail(this.K);
                this.f20437v0.setgxTv_SdtSDTInfoDispositivo_Sesioncomen(this.f20429r0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().toJSonString(false, true));
                b2.h m10 = b2.a.f5233a.m();
                this.f20425p0 = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(1L, 4, 0)));
                this.f20425p0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.H));
                this.f20425p0.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f20437v0.toJSonString(false, true)));
                this.f20425p0.b("2", d0.trim(new lpem_001e(this.f28598a, this.f28599b).k(this.f20437v0.toJSonString(false, true))));
                this.f20427q0 = b2.a.f5233a.c("serviceasinc", this.f20425p0);
            }
            String str4 = this.I;
            this.L = str4;
            if (d0.strcmp(str4, "LC") == 0) {
                if (this.f20410i == 0) {
                    this.f20428r = "TxtSwitchGenero_Mas_LC";
                    sb2 = new StringBuilder();
                    sb2.append(this.M);
                    sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb2.append("[\"Txtgenero\",\"Class\",\"");
                    str = this.f20428r;
                } else {
                    this.f20430s = "TxtSwitchGenero_Fem_LC";
                    sb2 = new StringBuilder();
                    sb2.append(this.M);
                    sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb2.append("[\"Txtgenero\",\"Class\",\"");
                    str = this.f20430s;
                }
            } else if (d0.strcmp(this.L, "CM") != 0) {
                if (d0.strcmp(this.L, "F") == 0) {
                    if (this.f20410i == 0) {
                        this.f20436v = "TxtSwitchGenero_Mas_FK";
                        sb2 = new StringBuilder();
                        sb2.append(this.M);
                        sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                        sb2.append("[\"Txtgenero\",\"Class\",\"");
                        str = this.f20436v;
                    } else {
                        this.f20438w = "TxtSwitchGenero_Fem_FK";
                        sb2 = new StringBuilder();
                        sb2.append(this.M);
                        sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                        sb2.append("[\"Txtgenero\",\"Class\",\"");
                        str = this.f20438w;
                    }
                }
                if (d0.strcmp(this.L, "LC") != 0) {
                    if (this.f20429r0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infopromo() == 0) {
                        this.f20440x = "TxtSwitch";
                        sb3 = new StringBuilder();
                        sb3.append(this.M);
                        sb3.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                        sb3.append("[\"Txtswitchinfpromo\",\"Class\",\"");
                        str2 = this.f20440x;
                    } else {
                        this.f20441y = "TxtSwitch_LC";
                        sb3 = new StringBuilder();
                        sb3.append(this.M);
                        sb3.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                        sb3.append("[\"Txtswitchinfpromo\",\"Class\",\"");
                        str2 = this.f20441y;
                    }
                } else if (d0.strcmp(this.L, "CM") != 0) {
                    if (d0.strcmp(this.L, "F") == 0) {
                        if (this.f20429r0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infopromo() == 0) {
                            this.B = "TxtSwitch";
                            sb3 = new StringBuilder();
                            sb3.append(this.M);
                            sb3.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                            sb3.append("[\"Txtswitchinfpromo\",\"Class\",\"");
                            str2 = this.B;
                        } else {
                            this.C = "TxtSwitch_FK";
                            sb3 = new StringBuilder();
                            sb3.append(this.M);
                            sb3.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                            sb3.append("[\"Txtswitchinfpromo\",\"Class\",\"");
                            str2 = this.C;
                        }
                    }
                    b2.h m11 = b2.a.f5233a.m();
                    this.f20425p0 = m11;
                    m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("IMG_AYUDA_MONE"));
                    this.f20425p0.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("IMG_AYUDA_MONE")));
                    this.D[0] = this.N;
                    c10 = b2.a.f5233a.c("get_propiedad", this.f20425p0);
                    this.f20427q0 = c10;
                    if (c10 != null) {
                        this.N = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                    }
                    String str5 = this.N;
                    this.f20413j0 = str5;
                    this.O = h2.r.d(str5, this.f28599b.j());
                    this.f20433t0.c(this.f20426q + "gxvar_Monederoayuimage", this.O);
                    this.f20433t0.c(this.f20426q + "gxvar_Formatoseleccionado", this.L);
                    this.f20433t0.c(this.f20426q, "true");
                } else if (this.f20429r0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Infopromo() == 0) {
                    this.f20442z = "TxtSwitch";
                    sb3 = new StringBuilder();
                    sb3.append(this.M);
                    sb3.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb3.append("[\"Txtswitchinfpromo\",\"Class\",\"");
                    str2 = this.f20442z;
                } else {
                    this.A = "TxtSwitch_CM";
                    sb3 = new StringBuilder();
                    sb3.append(this.M);
                    sb3.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                    sb3.append("[\"Txtswitchinfpromo\",\"Class\",\"");
                    str2 = this.A;
                }
                sb3.append(d0.encodeJSON(str2));
                sb3.append("\"]");
                this.M = sb3.toString();
                b2.h m112 = b2.a.f5233a.m();
                this.f20425p0 = m112;
                m112.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("IMG_AYUDA_MONE"));
                this.f20425p0.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("IMG_AYUDA_MONE")));
                this.D[0] = this.N;
                c10 = b2.a.f5233a.c("get_propiedad", this.f20425p0);
                this.f20427q0 = c10;
                if (c10 != null) {
                }
                String str52 = this.N;
                this.f20413j0 = str52;
                this.O = h2.r.d(str52, this.f28599b.j());
                this.f20433t0.c(this.f20426q + "gxvar_Monederoayuimage", this.O);
                this.f20433t0.c(this.f20426q + "gxvar_Formatoseleccionado", this.L);
                this.f20433t0.c(this.f20426q, "true");
            } else if (this.f20410i == 0) {
                this.f20432t = "TxtSwitchGenero_Mas_CM";
                sb2 = new StringBuilder();
                sb2.append(this.M);
                sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                sb2.append("[\"Txtgenero\",\"Class\",\"");
                str = this.f20432t;
            } else {
                this.f20434u = "TxtSwitchGenero_Fem_CM";
                sb2 = new StringBuilder();
                sb2.append(this.M);
                sb2.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
                sb2.append("[\"Txtgenero\",\"Class\",\"");
                str = this.f20434u;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.M = sb2.toString();
            if (d0.strcmp(this.L, "LC") != 0) {
            }
            sb3.append(d0.encodeJSON(str2));
            sb3.append("\"]");
            this.M = sb3.toString();
            b2.h m1122 = b2.a.f5233a.m();
            this.f20425p0 = m1122;
            m1122.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("IMG_AYUDA_MONE"));
            this.f20425p0.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("IMG_AYUDA_MONE")));
            this.D[0] = this.N;
            c10 = b2.a.f5233a.c("get_propiedad", this.f20425p0);
            this.f20427q0 = c10;
            if (c10 != null) {
            }
            String str522 = this.N;
            this.f20413j0 = str522;
            this.O = h2.r.d(str522, this.f28599b.j());
            this.f20433t0.c(this.f20426q + "gxvar_Monederoayuimage", this.O);
            this.f20433t0.c(this.f20426q + "gxvar_Formatoseleccionado", this.L);
            this.f20433t0.c(this.f20426q, "true");
        } else {
            this.L = this.f20433t0.b(this.f20426q + "gxvar_Formatoseleccionado");
            this.O = this.f20433t0.b(this.f20426q + "gxvar_Monederoayuimage");
            this.f20413j0 = "";
        }
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Sdtsugerenciabusqueda(this.f20435u0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Totalarticulos(this.f20418m);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Sucursalnombre(this.P);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Flechaseleccion(this.f20415k0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Flechaseleccion_gxi(this.Q);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Importetotal(this.f20424p);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Titulo(this.R);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Nombre(this.S);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Apepat(this.T);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Apemat(this.U);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Correo(this.K);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Monederotexto(this.V);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Credencialinapam(this.E);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Infopromo(this.f20412j);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Infoart(this.f20414k);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Telefono(this.f20422o);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Addboni(this.f20417l0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Addboni_gxi(this.W);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Campobusqueda(this.X);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Monederoayuimage(this.f20413j0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Monederoayuimage_gxi(this.O);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Descripcionmensaje(this.Y);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Logo(this.f20419m0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Logo_gxi(this.Z);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Monederocodigo(this.f20402a0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Nip(this.f20403b0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Numerotarjeta(this.f20404c0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Editboni(this.f20421n0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Editboni_gxi(this.f20405d0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Contratarjeta(this.f20406e0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Alwayson(this.f20423o0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Alwayson_gxi(this.f20407f0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Timercarrito(this.f20420n);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Menuseccion(this.f20408g0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Formatoseleccionado(this.L);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Origenotp(this.f20409h0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Tokenorigen(this.f20411i0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Sdtconsultaclidos(this.f20429r0);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Sexo(this.f20410i);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Ispanel(this.G);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Servjson(this.H);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Pgmname(this.F);
        this.f20439w0.setgxTv_SdtSDActualizaMisDatos_Level_DetailSdt_Gxdynprop("[ " + this.M + " ]");
        this.M = "";
        i();
    }
}
