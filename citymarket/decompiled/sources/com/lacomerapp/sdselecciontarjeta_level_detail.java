package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdselecciontarjeta_level_detail extends y implements b2.g {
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
    private String f22190a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f22191b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f22192c0;

    /* renamed from: d0, reason: collision with root package name */
    private b2.h f22193d0;

    /* renamed from: e0, reason: collision with root package name */
    private b2.h f22194e0;

    /* renamed from: f0, reason: collision with root package name */
    private b2.d f22195f0;

    /* renamed from: g0, reason: collision with root package name */
    private List f22196g0;

    /* renamed from: h0, reason: collision with root package name */
    private SdtSDSeleccionTarjeta_Level_DetailSdt[] f22197h0;

    /* renamed from: i, reason: collision with root package name */
    private short f22198i;

    /* renamed from: i0, reason: collision with root package name */
    private b2.b f22199i0;

    /* renamed from: j, reason: collision with root package name */
    private short f22200j;

    /* renamed from: j0, reason: collision with root package name */
    private h2.p f22201j0;

    /* renamed from: k, reason: collision with root package name */
    private short[] f22202k;

    /* renamed from: k0, reason: collision with root package name */
    private h2.p f22203k0;

    /* renamed from: l, reason: collision with root package name */
    private short f22204l;

    /* renamed from: l0, reason: collision with root package name */
    private h2.p[] f22205l0;

    /* renamed from: m, reason: collision with root package name */
    private short f22206m;

    /* renamed from: m0, reason: collision with root package name */
    private SdtSdtConsultaCliDos f22207m0;

    /* renamed from: n, reason: collision with root package name */
    private int f22208n;

    /* renamed from: n0, reason: collision with root package name */
    private SdtSdtConsultaCliDos[] f22209n0;

    /* renamed from: o, reason: collision with root package name */
    private int f22210o;

    /* renamed from: o0, reason: collision with root package name */
    private SdtSDTTarjeta f22211o0;

    /* renamed from: p, reason: collision with root package name */
    private int f22212p;

    /* renamed from: p0, reason: collision with root package name */
    private SdtSDTInfoDispositivo f22213p0;

    /* renamed from: q, reason: collision with root package name */
    private long f22214q;

    /* renamed from: q0, reason: collision with root package name */
    private SdtSDSeleccionTarjeta_Level_DetailSdt f22215q0;

    /* renamed from: r, reason: collision with root package name */
    private BigDecimal f22216r;

    /* renamed from: s, reason: collision with root package name */
    private String f22217s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f22218t;

    /* renamed from: u, reason: collision with root package name */
    private String f22219u;

    /* renamed from: v, reason: collision with root package name */
    private String f22220v;

    /* renamed from: w, reason: collision with root package name */
    private String[] f22221w;

    /* renamed from: x, reason: collision with root package name */
    private String f22222x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f22223y;

    /* renamed from: z, reason: collision with root package name */
    private String f22224z;

    public sdselecciontarjeta_level_detail(int i10) {
        super(i10, new u0(sdselecciontarjeta_level_detail.class), "");
    }

    private void k(String str, boolean z10, String str2, short s10, String str3, long j10, String str4, String str5, String str6, String str7, int i10, SdtSDSeleccionTarjeta_Level_DetailSdt[] sdtSDSeleccionTarjeta_Level_DetailSdtArr) {
        this.A = str;
        this.f22223y = z10;
        this.B = str2;
        this.f22198i = s10;
        this.C = str3;
        this.f22214q = j10;
        this.D = str4;
        this.E = str5;
        this.f22224z = str6;
        this.F = str7;
        this.f22208n = i10;
        this.f22197h0 = sdtSDSeleccionTarjeta_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDSeleccionTarjeta_Level_DetailSdt[] sdtSDSeleccionTarjeta_Level_DetailSdtArr = {new SdtSDSeleccionTarjeta_Level_DetailSdt()};
        j(hVar.k("AutBinW"), d0.boolval(hVar.k("IsPanel")), hVar.k("ServJson"), (short) d0.lval(hVar.k("TipoFormatoTarjeta")), hVar.k("strClieId"), d0.lval(hVar.k("clieId")), hVar.k("ServicioJSON"), hVar.k("FormatoSeleccionado"), hVar.k("Pem"), hVar.k("ServInfoDispositivoJson"), (int) d0.lval(hVar.k("gxid")), sdtSDSeleccionTarjeta_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDSeleccionTarjeta_Level_Detail", null);
        SdtSDSeleccionTarjeta_Level_DetailSdt sdtSDSeleccionTarjeta_Level_DetailSdt = sdtSDSeleccionTarjeta_Level_DetailSdtArr[0];
        if (sdtSDSeleccionTarjeta_Level_DetailSdt != null) {
            sdtSDSeleccionTarjeta_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22197h0[0] = this.f22215q0;
        h();
        g();
    }

    public void j(String str, boolean z10, String str2, short s10, String str3, long j10, String str4, String str5, String str6, String str7, int i10, SdtSDSeleccionTarjeta_Level_DetailSdt[] sdtSDSeleccionTarjeta_Level_DetailSdtArr) {
        k(str, z10, str2, s10, str3, j10, str4, str5, str6, str7, i10, sdtSDSeleccionTarjeta_Level_DetailSdtArr);
    }

    public void l() {
        this.f22215q0 = new SdtSDSeleccionTarjeta_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22217s = "";
        this.f22199i0 = b2.a.f5233a.k();
        this.G = "";
        this.f22207m0 = new SdtSdtConsultaCliDos(this.f28598a, this.f28599b);
        this.f22209n0 = new SdtSdtConsultaCliDos[1];
        this.H = "";
        this.I = "";
        this.Y = "";
        this.J = "";
        this.Z = "";
        this.K = "";
        this.f22203k0 = new h2.p(SdtSDTTarjetaP.class, "SDTTarjetaP", "LaComerApp_PerfHorario", this.f28598a);
        this.L = "";
        this.f22213p0 = new SdtSDTInfoDispositivo(this.f28598a, this.f28599b);
        this.M = "";
        this.f22218t = new String[1];
        this.f22205l0 = new h2.p[1];
        this.f22202k = new short[1];
        this.f22211o0 = new SdtSDTTarjeta(this.f28598a, this.f28599b);
        this.f22219u = "";
        this.f22220v = "";
        this.f22221w = new String[1];
        this.f22201j0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.N = "";
        this.f22190a0 = "";
        this.O = "";
        this.f22216r = h2.k.f28513a;
        this.P = "";
        this.Q = "";
        this.R = "";
        this.f22191b0 = "";
        this.S = "";
        this.T = "";
        this.f22192c0 = "";
        this.U = "";
        this.V = "";
        this.W = "";
        this.X = "";
        this.f22222x = "";
        this.f22222x = d0.time();
        this.f22219u = "SDSeleccionTarjeta";
        this.f22222x = d0.time();
        this.f22219u = "SDSeleccionTarjeta";
    }

    protected void m() {
        String str;
        StringBuilder sb2;
        String trim;
        int i10;
        String str2;
        b2.h hVar;
        StringBuilder sb3;
        String str3;
        String str4;
        String c10;
        p0 j10;
        String g10;
        String str5;
        String str6 = "gxid_" + d0.str(this.f22208n, 8, 0);
        this.f22217s = str6;
        if (d0.strcmp(this.f22199i0.b(str6), "") == 0) {
            String str7 = this.G;
            this.f22220v = str7;
            this.f22218t[0] = str7;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f22218t);
            String str8 = this.f22218t[0];
            this.f22220v = str8;
            this.G = str8;
            b2.h m10 = b2.a.f5233a.m();
            this.f22193d0 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.A));
            this.f22193d0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.G));
            this.f22193d0.b("2", d0.trim(d0.str(this.f22214q, 10, 0)));
            this.f22209n0[0] = this.f22207m0;
            this.f22218t[0] = this.H;
            b2.h c11 = b2.a.f5233a.c("pconsultaclienteinfo", this.f22193d0);
            this.f22194e0 = c11;
            if (c11 != null) {
                b2.d dVar = (b2.d) c11.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22195f0 = dVar;
                if (dVar != null) {
                    if (this.f22207m0 == null) {
                        this.f22207m0 = new SdtSdtConsultaCliDos(this.f28598a, this.f28599b);
                    }
                    this.f22207m0.entitytosdt(this.f22195f0);
                }
                this.H = this.f22194e0.k("2");
            }
            this.I = this.f22207m0.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Email();
            if (d0.strcmp(this.E, "LC") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str5 = "b16e2822-0ff5-4504-b139-d548c081c7b6";
            } else if (d0.strcmp(this.E, "CM") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str5 = "22cf2f09-d2f6-4c08-a5bc-c9b9b4c6b73a";
            } else {
                if (d0.strcmp(this.E, "F") == 0) {
                    this.Y = this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g());
                    this.J = h2.r.d(this.f28599b.j().c("8a42481f-5e43-4794-b30a-33fd8d22bdb8", "", this.f28599b.j().g()), this.f28599b.j());
                    this.Z = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    c10 = this.f28599b.j().c("6d320dac-4243-452e-9618-e2f52b4c0496", "", this.f28599b.j().g());
                    this.K = h2.r.d(c10, this.f28599b.j());
                }
                this.f22199i0.setObject(this.f22217s + "gxvar_Sdttarjetae", this.f22203k0);
                this.f22199i0.c(this.f22217s + "gxvar_Correoelectronico", this.I);
                this.f22199i0.c(this.f22217s + "gxvar_Notarjeta", this.L);
                this.f22199i0.setObject(this.f22217s + "gxvar_Sdtinfodispositivo", this.f22213p0);
                this.f22199i0.c(this.f22217s, "true");
            }
            this.Y = j10.c(str5, "", g10);
            this.J = h2.r.d(this.f28599b.j().c(str5, "", this.f28599b.j().g()), this.f28599b.j());
            this.Z = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            c10 = this.f28599b.j().c("41ea820e-94a5-48b6-9fad-b2eeec4868fc", "", this.f28599b.j().g());
            this.K = h2.r.d(c10, this.f28599b.j());
            this.f22199i0.setObject(this.f22217s + "gxvar_Sdttarjetae", this.f22203k0);
            this.f22199i0.c(this.f22217s + "gxvar_Correoelectronico", this.I);
            this.f22199i0.c(this.f22217s + "gxvar_Notarjeta", this.L);
            this.f22199i0.setObject(this.f22217s + "gxvar_Sdtinfodispositivo", this.f22213p0);
            this.f22199i0.c(this.f22217s, "true");
        } else {
            this.L = this.f22199i0.b(this.f22217s + "gxvar_Notarjeta");
            this.I = this.f22199i0.b(this.f22217s + "gxvar_Correoelectronico");
            this.f22213p0 = (SdtSDTInfoDispositivo) this.f22199i0.getObject(this.f22217s + "gxvar_Sdtinfodispositivo");
            this.f22203k0 = (h2.p) this.f22199i0.getObject(this.f22217s + "gxvar_Sdttarjetae");
        }
        if (this.f22223y) {
            this.f22213p0.fromJSonString(this.F, null);
        }
        String str9 = this.G;
        this.f22220v = str9;
        this.f22218t[0] = str9;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f22218t);
        String str10 = this.f22218t[0];
        this.f22220v = str10;
        this.G = str10;
        b2.h m11 = b2.a.f5233a.m();
        this.f22193d0 = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.A));
        this.f22193d0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.G));
        this.f22193d0.b("2", d0.trim(this.D));
        this.f22193d0.b("3", d0.trim(this.C));
        this.f22218t[0] = this.M;
        this.f22205l0[0] = this.f22203k0;
        this.f22202k[0] = this.f22200j;
        this.f22221w[0] = this.H;
        b2.h c12 = b2.a.f5233a.c("prconsultatarj", this.f22193d0);
        this.f22194e0 = c12;
        if (c12 != null) {
            this.M = c12.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f22203k0 = new h2.p();
            List<b2.d> list = (List) this.f22194e0.a("2");
            this.f22196g0 = list;
            if (list != null) {
                for (b2.d dVar2 : list) {
                    SdtSDTTarjetaP sdtSDTTarjetaP = new SdtSDTTarjetaP();
                    sdtSDTTarjetaP.entitytosdt(dVar2);
                    this.f22203k0.add(sdtSDTTarjetaP);
                }
            }
            this.f22200j = (short) d0.lval(this.f22194e0.k("3"));
            this.H = this.f22194e0.k("4");
        }
        this.f22211o0.fromJSonString(this.M, null);
        short size = (short) this.f22203k0.size();
        this.f22204l = size;
        if (size > 0) {
            this.f22206m = (short) 1;
            while (true) {
                short s10 = this.f22206m;
                if (s10 > this.f22204l) {
                    break;
                }
                if (d0.strcmp(((SdtSDTTarjetaP) this.f22203k0.elementAt(s10 - 1)).getgxTv_SdtSDTTarjetaP_Tipo(), "VISA") == 0 || d0.strcmp(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Tipo(), "MASTERCARD") == 0 || d0.strcmp(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Tipo(), "AMEX") == 0) {
                    if (d0.strcmp(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Tipo(), "AMEX") == 0) {
                        short s11 = this.f22198i;
                        if (s11 == 0) {
                            str4 = "XXXXXXXXXXX";
                        } else if (s11 == 1) {
                            str4 = "XXXX-XXXXXX-X";
                        } else {
                            if (s11 == 2) {
                                str4 = "XXXX XXXXXX X ";
                            }
                            sb2 = new StringBuilder();
                            sb2.append(this.L);
                            trim = d0.trim(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Notarjeta());
                            i10 = 12;
                        }
                        this.L = str4;
                        sb2 = new StringBuilder();
                        sb2.append(this.L);
                        trim = d0.trim(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Notarjeta());
                        i10 = 12;
                    } else if (d0.strcmp(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Tipo(), "VISA") == 0 || d0.strcmp(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Tipo(), "MASTERCARD") == 0) {
                        short s12 = this.f22198i;
                        if (s12 == 0) {
                            str = "XXXXXXXXXXXX";
                        } else if (s12 == 1) {
                            str = "XXXX-XXXX-XXXX-";
                        } else {
                            if (s12 == 2) {
                                str = "XXXX XXXX XXXX ";
                            }
                            sb2 = new StringBuilder();
                            sb2.append(this.L);
                            trim = d0.trim(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Notarjeta());
                            i10 = 13;
                        }
                        this.L = str;
                        sb2 = new StringBuilder();
                        sb2.append(this.L);
                        trim = d0.trim(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Notarjeta());
                        i10 = 13;
                    } else {
                        str2 = ((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Notarjeta();
                        this.L = str2;
                        ((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).setgxTv_SdtSDTTarjetaP_Notarjetaformato(this.L);
                        b2.h m12 = b2.a.f5233a.m();
                        this.f22193d0 = m12;
                        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22219u));
                        hVar = this.f22193d0;
                        sb3 = new StringBuilder();
                        str3 = "noTarjetaFormato:";
                    }
                    sb2.append(d0.substring(trim, i10, 4));
                    str2 = sb2.toString();
                    this.L = str2;
                    ((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).setgxTv_SdtSDTTarjetaP_Notarjetaformato(this.L);
                    b2.h m122 = b2.a.f5233a.m();
                    this.f22193d0 = m122;
                    m122.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22219u));
                    hVar = this.f22193d0;
                    sb3 = new StringBuilder();
                    str3 = "noTarjetaFormato:";
                } else {
                    ((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).setgxTv_SdtSDTTarjetaP_Notarjetaformato(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Notarjeta());
                    b2.h m13 = b2.a.f5233a.m();
                    this.f22193d0 = m13;
                    m13.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22219u));
                    hVar = this.f22193d0;
                    sb3 = new StringBuilder();
                    str3 = "2noTarjetaFormato:";
                }
                sb3.append(str3);
                sb3.append(((SdtSDTTarjetaP) this.f22203k0.elementAt(this.f22206m - 1)).getgxTv_SdtSDTTarjetaP_Notarjetaformato());
                hVar.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(sb3.toString()));
                this.f22194e0 = b2.a.f5233a.c("log_guarda_error", this.f22193d0);
                this.f22206m = (short) (this.f22206m + 1);
            }
        }
        if (this.f22223y) {
            this.f22213p0.setgxTv_SdtSDTInfoDispositivo_Sesionemail(this.I);
            this.f22213p0.setgxTv_SdtSDTInfoDispositivo_Sesionaccion("CONSULTA");
            this.f22213p0.setgxTv_SdtSDTInfoDispositivo_Sesiontoken(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
            this.f22213p0.setgxTv_SdtSDTInfoDispositivo_Sesioncomen(this.f22203k0.Z(false));
            String str11 = this.f22224z;
            this.f22220v = str11;
            this.f22221w[0] = str11;
            new lpem_001e(this.f28598a, this.f28599b).j(this.f22213p0.toJSonString(false, true), this.f22221w);
            String str12 = this.f22221w[0];
            this.f22220v = str12;
            this.f22224z = str12;
            b2.h m14 = b2.a.f5233a.m();
            this.f22193d0 = m14;
            m14.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(1L, 4, 0)));
            this.f22193d0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.B));
            this.f22193d0.b("2", d0.trim(this.f22224z));
            this.f22194e0 = b2.a.f5233a.c("serviceasinc", this.f22193d0);
        }
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdttarjetae(this.f22203k0);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtsugerenciabusqueda(this.f22201j0);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Totalarticulos(this.f22210o);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sucursalnombre(this.N);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Flechaseleccion(this.f22190a0);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Flechaseleccion_gxi(this.O);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Importetotal(this.f22216r);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Titulo(this.P);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Campobusqueda(this.Q);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Descripcionmensaje(this.R);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Logo(this.f22191b0);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Logo_gxi(this.S);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Codigovermn(this.T);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Alwayson(this.f22192c0);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Alwayson_gxi(this.U);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Timercarrito(this.f22212p);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Menuseccion(this.V);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Formatoseleccionado(this.E);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Origenotp(this.W);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Tokenorigen(this.X);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Clieid(this.f22214q);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Pgmname(this.f22219u);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Ispanel(this.f22223y);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Correoelectronico(this.I);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Strclieid(this.C);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Time(this.f22222x);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Sdtinfodispositivo(this.f22213p0);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Autbinw(this.A);
        this.f22215q0.setgxTv_SdtSDSeleccionTarjeta_Level_DetailSdt_Servjson(this.B);
        this.f22199i0.c(this.f22217s + "gxvar_Notarjeta", this.L);
        this.f22199i0.setObject(this.f22217s + "gxvar_Sdtinfodispositivo", this.f22213p0);
        this.f22199i0.setObject(this.f22217s + "gxvar_Sdttarjetae", this.f22203k0);
        i();
    }
}
