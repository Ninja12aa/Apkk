package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class prselecciontarjetaandro extends y implements b2.g {
    private SdtSDTTarjetaPrincipal[] A;
    private h2.p B;
    private SdtSDTTarjetaP C;
    private SdtSDTTarjetaPrincipal D;

    /* renamed from: i, reason: collision with root package name */
    private byte f19763i;

    /* renamed from: j, reason: collision with root package name */
    private short f19764j;

    /* renamed from: k, reason: collision with root package name */
    private int f19765k;

    /* renamed from: l, reason: collision with root package name */
    private long f19766l;

    /* renamed from: m, reason: collision with root package name */
    private String f19767m;

    /* renamed from: n, reason: collision with root package name */
    private String f19768n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f19769o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f19770p;

    /* renamed from: q, reason: collision with root package name */
    private boolean[] f19771q;

    /* renamed from: r, reason: collision with root package name */
    private String f19772r;

    /* renamed from: s, reason: collision with root package name */
    private String f19773s;

    /* renamed from: t, reason: collision with root package name */
    private String f19774t;

    /* renamed from: u, reason: collision with root package name */
    private String f19775u;

    /* renamed from: v, reason: collision with root package name */
    private String f19776v;

    /* renamed from: w, reason: collision with root package name */
    private String f19777w;

    /* renamed from: x, reason: collision with root package name */
    private String f19778x;

    /* renamed from: y, reason: collision with root package name */
    private b2.h f19779y;

    /* renamed from: z, reason: collision with root package name */
    private b2.h f19780z;

    public prselecciontarjetaandro(int i10) {
        super(i10, new u0(prselecciontarjetaandro.class), "");
    }

    private void k(String str, String str2, long j10, String str3, String str4, byte b10, h2.p pVar, SdtSDTTarjetaPrincipal[] sdtSDTTarjetaPrincipalArr) {
        this.f19772r = str;
        this.f19773s = str2;
        this.f19766l = j10;
        this.f19774t = str3;
        this.f19775u = str4;
        this.f19763i = b10;
        this.B = pVar;
        this.A = sdtSDTTarjetaPrincipalArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p pVar = new h2.p(SdtSDTTarjetaP.class, "SDTTarjetaP", "LaComerApp_PerfHorario", this.f28598a);
        SdtSDTTarjetaPrincipal[] sdtSDTTarjetaPrincipalArr = {new SdtSDTTarjetaPrincipal()};
        String k10 = hVar.k("AutBinW");
        String k11 = hVar.k("TokenRestric");
        long lval = d0.lval(hVar.k("ClienteId"));
        String k12 = hVar.k("Token");
        String k13 = hVar.k("FormatoSeleccionado");
        byte lval2 = (byte) d0.lval(hVar.k("Accion"));
        List<b2.d> list = (List) hVar.a("SDTTarjetaE");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTTarjetaP sdtSDTTarjetaP = new SdtSDTTarjetaP();
                sdtSDTTarjetaP.entitytosdt(dVar);
                pVar.add(sdtSDTTarjetaP);
            }
        }
        j(k10, k11, lval, k12, k13, lval2, pVar, sdtSDTTarjetaPrincipalArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTTarjetaPrincipal", null);
        SdtSDTTarjetaPrincipal sdtSDTTarjetaPrincipal = sdtSDTTarjetaPrincipalArr[0];
        if (sdtSDTTarjetaPrincipal != null) {
            sdtSDTTarjetaPrincipal.sdttoentity(j10);
        }
        hVar.b("SDTTarjetaPrincipal", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.A[0] = this.D;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, String str4, byte b10, h2.p pVar, SdtSDTTarjetaPrincipal[] sdtSDTTarjetaPrincipalArr) {
        k(str, str2, j10, str3, str4, b10, pVar, sdtSDTTarjetaPrincipalArr);
    }

    public void l() {
        this.D = new SdtSDTTarjetaPrincipal(this.f28598a, this.f28599b);
        this.f19776v = "";
        this.f19767m = "";
        this.f19768n = "";
        this.f19771q = new boolean[1];
        this.f19777w = "";
        this.f19769o = new String[1];
        this.C = new SdtSDTTarjetaP(this.f28598a, this.f28599b);
        this.f19778x = "";
        this.f19768n = "PRSeleccionTarjetaAndro";
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0281  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        String str;
        StringBuilder sb2;
        String trim;
        int i10;
        String trim2;
        SdtSDTTarjetaP sdtSDTTarjetaP;
        p0 j10;
        String g10;
        String str2;
        b2.h hVar;
        String str3;
        String str4;
        this.f19767m = this.f19776v;
        b2.h m10 = b2.a.f5233a.m();
        this.f19779y = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("FORMATO_NO_TARJETA"));
        this.f19769o[0] = this.f19767m;
        b2.h c10 = b2.a.f5233a.c("mobile.lpropiedad", this.f19779y);
        this.f19780z = c10;
        if (c10 != null) {
            this.f19767m = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f19776v = this.f19767m;
        this.f19764j = (short) d0.lval(r0);
        this.f19771q[0] = this.f19770p;
        this.f19769o[0] = this.f19777w;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f19772r, this.f19766l, false, this.f19768n, this.f19771q, this.f19769o);
        boolean z10 = this.f19771q[0];
        this.f19770p = z10;
        this.f19777w = this.f19769o[0];
        if (z10) {
            b2.h m11 = b2.a.f5233a.m();
            this.f19779y = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
            this.f19779y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.B.Z(false)));
            this.f19780z = b2.a.f5233a.c("log_guarda", this.f19779y);
            byte b10 = this.f19763i;
            if (b10 == 1) {
                this.D = new SdtSDTTarjetaPrincipal(this.f28598a, this.f28599b);
            } else if (b10 == 2) {
                this.f19765k = 1;
                while (true) {
                    if (this.f19765k > this.B.size()) {
                        break;
                    }
                    SdtSDTTarjetaP sdtSDTTarjetaP2 = (SdtSDTTarjetaP) this.B.elementAt(this.f19765k - 1);
                    this.C = sdtSDTTarjetaP2;
                    if (d0.strcmp(sdtSDTTarjetaP2.getgxTv_SdtSDTTarjetaP_Tokenid(), d0.trim(this.f19774t)) == 0) {
                        b2.h m12 = b2.a.f5233a.m();
                        this.f19779y = m12;
                        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
                        this.f19779y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("<SDTTarjeta.tokenId>" + this.C.getgxTv_SdtSDTTarjetaP_Tokenid() + "</SDTTarjeta.tokenId><Token>" + this.f19774t + "</Token>"));
                        this.f19780z = b2.a.f5233a.c("log_guarda", this.f19779y);
                        if (this.C.getgxTv_SdtSDTTarjetaP_Agregado()) {
                            this.C.setgxTv_SdtSDTTarjetaP_Check(this.f28599b.j().c("e7bed5be-5e2d-49c3-b3c9-36830d6ef839", "", this.f28599b.j().g()));
                            this.C.setgxTv_SdtSDTTarjetaP_Check_gxi(h2.r.d(this.f28599b.j().c("e7bed5be-5e2d-49c3-b3c9-36830d6ef839", "", this.f28599b.j().g()), this.f28599b.j()));
                            this.C.setgxTv_SdtSDTTarjetaP_Agregado(false);
                            b2.h m13 = b2.a.f5233a.m();
                            this.f19779y = m13;
                            m13.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
                            hVar = this.f19779y;
                            str3 = "Entre a if agregado true";
                        } else {
                            if (d0.strcmp(this.C.getgxTv_SdtSDTTarjetaP_Tipo(), "AMEX") == 0) {
                                short s10 = this.f19764j;
                                if (s10 == 0) {
                                    str4 = "XXXXXXXXXXX";
                                } else if (s10 == 1) {
                                    str4 = "XXXX-XXXXXX-X";
                                } else {
                                    if (s10 == 2) {
                                        str4 = "XXXX XXXXXX X";
                                    }
                                    sb2 = new StringBuilder();
                                    sb2.append(this.f19778x);
                                    trim = d0.trim(this.C.getgxTv_SdtSDTTarjetaP_Notarjeta());
                                    i10 = 12;
                                }
                                this.f19778x = str4;
                                sb2 = new StringBuilder();
                                sb2.append(this.f19778x);
                                trim = d0.trim(this.C.getgxTv_SdtSDTTarjetaP_Notarjeta());
                                i10 = 12;
                            } else if (d0.strcmp(this.C.getgxTv_SdtSDTTarjetaP_Tipo(), "VISA") == 0 || d0.strcmp(this.C.getgxTv_SdtSDTTarjetaP_Tipo(), "MASTERCARD") == 0) {
                                short s11 = this.f19764j;
                                if (s11 == 0) {
                                    str = "XXXXXXXXXXXX";
                                } else if (s11 == 1) {
                                    str = "XXXX-XXXX-XXXX-";
                                } else {
                                    if (s11 == 2) {
                                        str = "XXXX XXXX XXXX ";
                                    }
                                    sb2 = new StringBuilder();
                                    sb2.append(this.f19778x);
                                    trim = d0.trim(this.C.getgxTv_SdtSDTTarjetaP_Notarjeta());
                                    i10 = 13;
                                }
                                this.f19778x = str;
                                sb2 = new StringBuilder();
                                sb2.append(this.f19778x);
                                trim = d0.trim(this.C.getgxTv_SdtSDTTarjetaP_Notarjeta());
                                i10 = 13;
                            } else {
                                trim2 = d0.trim(this.C.getgxTv_SdtSDTTarjetaP_Notarjeta());
                                this.f19778x = trim2;
                                if (d0.strcmp(this.f19775u, "LC") != 0) {
                                    sdtSDTTarjetaP = this.C;
                                    j10 = this.f28599b.j();
                                    g10 = this.f28599b.j().g();
                                    str2 = "0296edac-a670-470d-911e-2569f5bddd9d";
                                } else if (d0.strcmp(this.f19775u, "CM") == 0) {
                                    sdtSDTTarjetaP = this.C;
                                    j10 = this.f28599b.j();
                                    g10 = this.f28599b.j().g();
                                    str2 = "ff60a36f-beaf-49ea-81b1-66e3b0d7664f";
                                } else {
                                    if (d0.strcmp(this.f19775u, "F") == 0) {
                                        sdtSDTTarjetaP = this.C;
                                        j10 = this.f28599b.j();
                                        g10 = this.f28599b.j().g();
                                        str2 = "0d079cb2-4d8d-4073-a368-f6ab3174c5e8";
                                    }
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Tarjetaid(this.C.getgxTv_SdtSDTTarjetaP_Tarjetaid());
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Logo(this.C.getgxTv_SdtSDTTarjetaP_Logo());
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Logo_gxi(this.C.getgxTv_SdtSDTTarjetaP_Logo_gxi());
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Notarjeta(this.C.getgxTv_SdtSDTTarjetaP_Notarjeta());
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Notarjetaformato(this.f19778x);
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Tipo(this.C.getgxTv_SdtSDTTarjetaP_Tipo());
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Titular(this.C.getgxTv_SdtSDTTarjetaP_Titular());
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Tokenid(this.C.getgxTv_SdtSDTTarjetaP_Tokenid());
                                    this.D.setgxTv_SdtSDTTarjetaPrincipal_Idtipo(this.C.getgxTv_SdtSDTTarjetaP_Idtipo());
                                    b2.h m14 = b2.a.f5233a.m();
                                    this.f19779y = m14;
                                    m14.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
                                    hVar = this.f19779y;
                                    str3 = "SDTTarjetaPrincipal: " + this.D.toJSonString(false, true);
                                }
                                sdtSDTTarjetaP.setgxTv_SdtSDTTarjetaP_Check(j10.c(str2, "", g10));
                                this.C.setgxTv_SdtSDTTarjetaP_Check_gxi(h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j()));
                                this.C.setgxTv_SdtSDTTarjetaP_Agregado(true);
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Tarjetaid(this.C.getgxTv_SdtSDTTarjetaP_Tarjetaid());
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Logo(this.C.getgxTv_SdtSDTTarjetaP_Logo());
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Logo_gxi(this.C.getgxTv_SdtSDTTarjetaP_Logo_gxi());
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Notarjeta(this.C.getgxTv_SdtSDTTarjetaP_Notarjeta());
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Notarjetaformato(this.f19778x);
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Tipo(this.C.getgxTv_SdtSDTTarjetaP_Tipo());
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Titular(this.C.getgxTv_SdtSDTTarjetaP_Titular());
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Tokenid(this.C.getgxTv_SdtSDTTarjetaP_Tokenid());
                                this.D.setgxTv_SdtSDTTarjetaPrincipal_Idtipo(this.C.getgxTv_SdtSDTTarjetaP_Idtipo());
                                b2.h m142 = b2.a.f5233a.m();
                                this.f19779y = m142;
                                m142.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
                                hVar = this.f19779y;
                                str3 = "SDTTarjetaPrincipal: " + this.D.toJSonString(false, true);
                            }
                            sb2.append(d0.substring(trim, i10, 4));
                            trim2 = sb2.toString();
                            this.f19778x = trim2;
                            if (d0.strcmp(this.f19775u, "LC") != 0) {
                            }
                            sdtSDTTarjetaP.setgxTv_SdtSDTTarjetaP_Check(j10.c(str2, "", g10));
                            this.C.setgxTv_SdtSDTTarjetaP_Check_gxi(h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j()));
                            this.C.setgxTv_SdtSDTTarjetaP_Agregado(true);
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Tarjetaid(this.C.getgxTv_SdtSDTTarjetaP_Tarjetaid());
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Logo(this.C.getgxTv_SdtSDTTarjetaP_Logo());
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Logo_gxi(this.C.getgxTv_SdtSDTTarjetaP_Logo_gxi());
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Notarjeta(this.C.getgxTv_SdtSDTTarjetaP_Notarjeta());
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Notarjetaformato(this.f19778x);
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Tipo(this.C.getgxTv_SdtSDTTarjetaP_Tipo());
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Titular(this.C.getgxTv_SdtSDTTarjetaP_Titular());
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Tokenid(this.C.getgxTv_SdtSDTTarjetaP_Tokenid());
                            this.D.setgxTv_SdtSDTTarjetaPrincipal_Idtipo(this.C.getgxTv_SdtSDTTarjetaP_Idtipo());
                            b2.h m1422 = b2.a.f5233a.m();
                            this.f19779y = m1422;
                            m1422.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
                            hVar = this.f19779y;
                            str3 = "SDTTarjetaPrincipal: " + this.D.toJSonString(false, true);
                        }
                        hVar.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(str3));
                        this.f19780z = b2.a.f5233a.c("log_guarda", this.f19779y);
                    } else {
                        this.C.setgxTv_SdtSDTTarjetaP_Check(this.f28599b.j().c("e7bed5be-5e2d-49c3-b3c9-36830d6ef839", "", this.f28599b.j().g()));
                        this.C.setgxTv_SdtSDTTarjetaP_Check_gxi(h2.r.d(this.f28599b.j().c("e7bed5be-5e2d-49c3-b3c9-36830d6ef839", "", this.f28599b.j().g()), this.f28599b.j()));
                        this.C.setgxTv_SdtSDTTarjetaP_Agregado(false);
                        b2.h m15 = b2.a.f5233a.m();
                        this.f19779y = m15;
                        m15.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
                        this.f19779y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("Entre a el token id"));
                        this.f19780z = b2.a.f5233a.c("log_guarda", this.f19779y);
                        this.f19765k++;
                    }
                }
            }
            b2.h m16 = b2.a.f5233a.m();
            this.f19779y = m16;
            m16.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
            this.f19779y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.B.Z(false)));
            this.f19780z = b2.a.f5233a.c("log_guarda", this.f19779y);
            b2.h m17 = b2.a.f5233a.m();
            this.f19779y = m17;
            m17.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19768n));
            this.f19779y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.C.toJSonString(false, true)));
            this.f19780z = b2.a.f5233a.c("log_guarda", this.f19779y);
        }
        i();
    }
}
