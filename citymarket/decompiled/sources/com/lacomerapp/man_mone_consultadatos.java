package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class man_mone_consultadatos extends y implements b2.g {
    private String A;
    private String B;
    private b2.h C;
    private b2.h D;
    private b2.d E;
    private SdtSDT_Mone_ConsultarDatos[] F;
    private String[] G;
    private boolean[] H;
    private SdtSDT_Mone_ConsultarDatos I;
    private SdtSDT_Mone_Response_ConsultaDatos J;
    private SdtSDT_Response_status K;
    private SdtSDTService L;
    private SdtSDTService[] M;
    private SdtSDTService_HeaderItem N;
    private SdtsdtStoreLCC O;

    /* renamed from: i, reason: collision with root package name */
    private long f18819i;

    /* renamed from: j, reason: collision with root package name */
    private String f18820j;

    /* renamed from: k, reason: collision with root package name */
    private String f18821k;

    /* renamed from: l, reason: collision with root package name */
    private String f18822l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18823m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18824n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18825o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18826p;

    /* renamed from: q, reason: collision with root package name */
    private boolean[] f18827q;

    /* renamed from: r, reason: collision with root package name */
    private String f18828r;

    /* renamed from: s, reason: collision with root package name */
    private String f18829s;

    /* renamed from: t, reason: collision with root package name */
    private String f18830t;

    /* renamed from: u, reason: collision with root package name */
    private String f18831u;

    /* renamed from: v, reason: collision with root package name */
    private String f18832v;

    /* renamed from: w, reason: collision with root package name */
    private String f18833w;

    /* renamed from: x, reason: collision with root package name */
    private String f18834x;

    /* renamed from: y, reason: collision with root package name */
    private String f18835y;

    /* renamed from: z, reason: collision with root package name */
    private String f18836z;

    public man_mone_consultadatos(int i10) {
        super(i10, new u0(man_mone_consultadatos.class), "");
    }

    private void k(String str, String str2, long j10, String str3, String str4, String str5, SdtSDT_Mone_ConsultarDatos[] sdtSDT_Mone_ConsultarDatosArr, String[] strArr, boolean[] zArr) {
        this.f18830t = str;
        this.f18831u = str2;
        this.f18819i = j10;
        this.f18820j = str3;
        this.f18832v = str4;
        this.f18833w = str5;
        this.I = sdtSDT_Mone_ConsultarDatosArr[0];
        this.F = sdtSDT_Mone_ConsultarDatosArr;
        this.G = strArr;
        this.H = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String str;
        char c10;
        SdtSDT_Mone_ConsultarDatos[] sdtSDT_Mone_ConsultarDatosArr = {new SdtSDT_Mone_ConsultarDatos()};
        String[] strArr = {""};
        boolean[] zArr = {false};
        String k10 = hVar.k("AutBinW");
        String k11 = hVar.k("TokenRestric");
        long lval = d0.lval(hVar.k("ClienteID"));
        String k12 = hVar.k("Modo");
        String k13 = hVar.k("CuentaMonedero");
        String k14 = hVar.k("CuentaEmail");
        b2.d dVar = (b2.d) hVar.a("SDT_Mone_ConsultarDatos");
        if (dVar != null) {
            if (sdtSDT_Mone_ConsultarDatosArr[0] == null) {
                str = "SDT_Mone_ConsultarDatos";
                c10 = 0;
                sdtSDT_Mone_ConsultarDatosArr[0] = new SdtSDT_Mone_ConsultarDatos(this.f28598a, this.f28599b);
            } else {
                str = "SDT_Mone_ConsultarDatos";
                c10 = 0;
            }
            sdtSDT_Mone_ConsultarDatosArr[c10].entitytosdt(dVar);
        } else {
            str = "SDT_Mone_ConsultarDatos";
        }
        String str2 = str;
        j(k10, k11, lval, k12, k13, k14, sdtSDT_Mone_ConsultarDatosArr, strArr, zArr);
        b2.d j10 = b2.a.f5233a.j("", str2, null);
        SdtSDT_Mone_ConsultarDatos sdtSDT_Mone_ConsultarDatos = sdtSDT_Mone_ConsultarDatosArr[0];
        if (sdtSDT_Mone_ConsultarDatos != null) {
            sdtSDT_Mone_ConsultarDatos.sdttoentity(j10);
        }
        hVar.b(str2, j10);
        hVar.b("Mensaje", d0.trim(strArr[0]));
        hVar.b("Error", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.F[0] = this.I;
        this.G[0] = this.f18834x;
        this.H[0] = this.f18824n;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, String str4, String str5, SdtSDT_Mone_ConsultarDatos[] sdtSDT_Mone_ConsultarDatosArr, String[] strArr, boolean[] zArr) {
        k(str, str2, j10, str3, str4, str5, sdtSDT_Mone_ConsultarDatosArr, strArr, zArr);
    }

    public void l() {
        this.f18834x = "";
        this.f18821k = "";
        this.f18835y = "";
        this.O = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
        this.f18828r = "";
        this.f18829s = "";
        this.L = new SdtSDTService(this.f28598a, this.f28599b);
        this.N = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
        this.f18836z = "";
        this.A = "";
        this.J = new SdtSDT_Mone_Response_ConsultaDatos(this.f28598a, this.f28599b);
        this.B = "";
        this.M = new SdtSDTService[1];
        this.f18827q = new boolean[1];
        this.f18822l = "";
        this.f18823m = new String[1];
        this.K = new SdtSDT_Response_status(this.f28598a, this.f28599b);
        this.f18821k = "Man_Mone_ConsultaDatos";
    }

    protected void m() {
        String str;
        this.f18827q[0] = this.f18825o;
        this.f18823m[0] = this.f18835y;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f18830t, this.f18819i, true, this.f18821k, this.f18827q, this.f18823m);
        boolean z10 = this.f18827q[0];
        this.f18825o = z10;
        this.f18835y = this.f18823m[0];
        if (z10) {
            SdtsdtStoreLCC sdtsdtStoreLCC = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
            this.O = sdtsdtStoreLCC;
            sdtsdtStoreLCC.setgxTv_SdtsdtStoreLCC_Obj(this.f18821k);
            this.O.setgxTv_SdtsdtStoreLCC_Clienteid(this.f18819i);
            this.O.setgxTv_SdtsdtStoreLCC_Monedero(this.f18832v);
            this.O.setgxTv_SdtsdtStoreLCC_Tipo((short) 7);
            String str2 = this.f18828r;
            this.f18822l = str2;
            this.f18823m[0] = str2;
            new lpem_001e(this.f28598a, this.f28599b).j(this.O.toJSonString(false, true), this.f18823m);
            this.f18828r = this.f18823m[0];
            this.f18822l = this.f18829s;
            b2.h m10 = b2.a.f5233a.m();
            this.C = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18828r));
            this.f18823m[0] = this.f18822l;
            b2.h c10 = b2.a.f5233a.c("pstorecomer", this.C);
            this.D = c10;
            if (c10 != null) {
                this.f18822l = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            this.f18829s = this.f18822l;
            SdtsdtStoreLCC sdtsdtStoreLCC2 = new SdtsdtStoreLCC(this.f28598a, this.f28599b);
            this.O = sdtsdtStoreLCC2;
            sdtsdtStoreLCC2.fromJSonString(new lpem_001d(this.f28598a, this.f28599b).k(this.f18829s), null);
            if (this.O.getgxTv_SdtsdtStoreLCC_Resp() > 0) {
                if (d0.strcmp(this.f18820j, "DSP") == 0) {
                    b2.h m11 = b2.a.f5233a.m();
                    this.C = m11;
                    m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("ConsultaMonederoMovilSecure"));
                    this.C.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("ConsultaMonederoMovilSecure")));
                    this.M[0] = this.L;
                    b2.h c11 = b2.a.f5233a.c("obtieneparametrosservicio", this.C);
                    this.D = c11;
                    if (c11 != null) {
                        b2.d dVar = (b2.d) c11.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                        this.E = dVar;
                        if (dVar != null) {
                            if (this.L == null) {
                                this.L = new SdtSDTService(this.f28598a, this.f28599b);
                            }
                            this.L.entitytosdt(this.E);
                        }
                    }
                    SdtSDTService_HeaderItem sdtSDTService_HeaderItem = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
                    this.N = sdtSDTService_HeaderItem;
                    sdtSDTService_HeaderItem.setgxTv_SdtSDTService_HeaderItem_Key("X-Authorization");
                    this.f18822l = "";
                    this.f18823m[0] = "";
                    new lpem_001d(this.f28598a, this.f28599b).j(this.f18831u, this.f18823m);
                    String str3 = this.f18823m[0];
                    this.f18822l = str3;
                    this.N.setgxTv_SdtSDTService_HeaderItem_Value(str3);
                    this.L.getgxTv_SdtSDTService_Headers().l(this.N, 0);
                    this.L.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.GET);
                    this.L.setgxTv_SdtSDTService_Serviciohabcache(false);
                    this.L.setgxTv_SdtSDTService_Serviciolog(this.f18821k);
                    this.L.setgxTv_SdtSDTService_Serviciourl(this.L.getgxTv_SdtSDTService_Servicioname() + "?tipoConsulta=3&clieTarjeta=" + this.f18832v + "&email=" + this.f18833w);
                    String jSonString = this.L.toJSonString(false, true);
                    this.f18836z = jSonString;
                    this.f18822l = jSonString;
                    this.f18823m[0] = jSonString;
                    new lpem_001e(this.f28598a, this.f28599b).j(this.f18836z, this.f18823m);
                    String str4 = this.f18823m[0];
                    this.f18822l = str4;
                    this.f18836z = str4;
                    b2.h m12 = b2.a.f5233a.m();
                    this.C = m12;
                    m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18836z));
                    this.f18823m[0] = this.A;
                    this.f18827q[0] = this.f18824n;
                    b2.h c12 = b2.a.f5233a.c("httpclientsecure_execute", this.C);
                    this.D = c12;
                    if (c12 != null) {
                        this.A = c12.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                        this.f18824n = d0.boolval(this.D.k("2"));
                    }
                    String str5 = this.A;
                    this.f18822l = str5;
                    this.f18823m[0] = str5;
                    new lpem_001d(this.f28598a, this.f28599b).j(this.A, this.f18823m);
                    String str6 = this.f18823m[0];
                    this.f18822l = str6;
                    this.A = str6;
                    this.f18826p = this.L.fromJSonString(str6, null);
                    if (!this.f18824n) {
                        this.J.fromJSonString(this.L.getgxTv_SdtSDTService_Servicioresponse(), null);
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Nombrec(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Nombre() + " " + this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Apellidopaterno() + " " + this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Apellidomaterno());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Nombre(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Nombre());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Appaterno(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Apellidopaterno());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Apmaterno(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Apellidomaterno());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Direccion(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Calle());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Numero(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Callenumero());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Codigopostal(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Codigopostal());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Correoelectronico(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Email());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Telefono(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Telefono());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Celular(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Telefonocel());
                        this.B = d0.trim(d0.str(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Fechanacimiento(), 10, 0));
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacanio((short) d0.lval(d0.substring(r1, 1, 4)));
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacmes((byte) d0.lval(d0.substring(this.B, 5, 2)));
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacdia((byte) d0.lval(d0.substring(this.B, 7, 2)));
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Sexo((byte) (d0.strcmp(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Sexo(), "M") != 0 ? 1 : 0));
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Nota1("Por razones de seguridad es necesario acudir a la sucursal para cambiar los datos del nombre con su tarjeta del monedero. Para completar la actualización de datos correctamente, debe proporcionar los datos de dirección (calle, número, código postal, colonia) o celular o correo electrónico");
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Nota2("Para mayor información, favor de comunicarte al centro de antención a clientes de La Comer 01 800 3777 333 o programa PlayBack al 01 800 8383 570");
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Coloniaid(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Coloniavo().getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Clave());
                        this.I.setgxTv_SdtSDT_Mone_ConsultarDatos_Colonia(this.J.getgxTv_SdtSDT_Mone_Response_ConsultaDatos_Coloniavo().getgxTv_SdtSDT_Mone_Response_ConsultaDatos_coloniaVO_Descripcion());
                    }
                } else if (d0.strcmp(this.f18820j, "UPD") == 0) {
                    b2.h m13 = b2.a.f5233a.m();
                    this.C = m13;
                    m13.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("ConsultaMonederoMovil"));
                    this.C.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("ConsultaMonederoMovil")));
                    this.M[0] = this.L;
                    b2.h c13 = b2.a.f5233a.c("obtieneparametrosservicio", this.C);
                    this.D = c13;
                    if (c13 != null) {
                        b2.d dVar2 = (b2.d) c13.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                        this.E = dVar2;
                        if (dVar2 != null) {
                            if (this.L == null) {
                                this.L = new SdtSDTService(this.f28598a, this.f28599b);
                            }
                            this.L.entitytosdt(this.E);
                        }
                    }
                    SdtSDTService_HeaderItem sdtSDTService_HeaderItem2 = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
                    this.N = sdtSDTService_HeaderItem2;
                    sdtSDTService_HeaderItem2.setgxTv_SdtSDTService_HeaderItem_Key("X-Authorization");
                    this.f18822l = "";
                    this.f18823m[0] = "";
                    new lpem_001d(this.f28598a, this.f28599b).j(this.f18831u, this.f18823m);
                    String str7 = this.f18823m[0];
                    this.f18822l = str7;
                    this.N.setgxTv_SdtSDTService_HeaderItem_Value(str7);
                    this.L.getgxTv_SdtSDTService_Headers().l(this.N, 0);
                    this.L.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.GET);
                    this.L.setgxTv_SdtSDTService_Serviciohabcache(false);
                    SdtSDTService sdtSDTService = this.L;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.L.getgxTv_SdtSDTService_Servicioname());
                    sb2.append("?tipoConsulta=6&clieTarjeta=");
                    sb2.append(this.f18832v);
                    sb2.append("&nombre=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Nombre());
                    sb2.append("&apPaterno=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Appaterno());
                    sb2.append("&apMaterno=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Apmaterno());
                    sb2.append("&calle=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Direccion());
                    sb2.append("&calleNumero=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Numero());
                    sb2.append("&cp=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Codigopostal());
                    sb2.append("&claveColonia=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Colonia());
                    sb2.append("&descColonia= &email=");
                    sb2.append(this.f18833w);
                    sb2.append("&tel=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Telefono());
                    sb2.append("&telCelular=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Celular());
                    sb2.append("&sexo=");
                    sb2.append(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Sexo() != 0 ? "F" : "M");
                    sb2.append("&fecha=");
                    sb2.append(d0.trim(d0.str(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacanio(), 4, 0)));
                    sb2.append(d0.padl(d0.trim(d0.str(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacmes(), 2, 0)), 2, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
                    sb2.append(d0.padl(d0.trim(d0.str(this.I.getgxTv_SdtSDT_Mone_ConsultarDatos_Fechanacdia(), 2, 0)), 2, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
                    sdtSDTService.setgxTv_SdtSDTService_Serviciourl(sb2.toString());
                    String jSonString2 = this.L.toJSonString(false, true);
                    this.f18836z = jSonString2;
                    this.f18822l = jSonString2;
                    this.f18823m[0] = jSonString2;
                    new lpem_001e(this.f28598a, this.f28599b).j(this.f18836z, this.f18823m);
                    String str8 = this.f18823m[0];
                    this.f18822l = str8;
                    this.f18836z = str8;
                    b2.h m14 = b2.a.f5233a.m();
                    this.C = m14;
                    String[] strArr = this.f18823m;
                    String str9 = this.f18836z;
                    strArr[0] = str9;
                    m14.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(str9));
                    this.f18827q[0] = this.f18824n;
                    b2.h c14 = b2.a.f5233a.c("httpclient_execute", this.C);
                    this.D = c14;
                    if (c14 != null) {
                        this.f18836z = c14.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                        this.f18824n = d0.boolval(this.D.k("2"));
                    }
                    String str10 = this.f18836z;
                    this.f18822l = str10;
                    this.f18823m[0] = str10;
                    new lpem_001d(this.f28598a, this.f28599b).j(this.f18836z, this.f18823m);
                    String str11 = this.f18823m[0];
                    this.f18822l = str11;
                    this.f18836z = str11;
                    this.f18826p = this.L.fromJSonString(str11, null);
                    if (!this.f18824n) {
                        this.K.fromJSonString(this.L.getgxTv_SdtSDTService_Servicioresponse(), null);
                        if (this.K.getgxTv_SdtSDT_Response_status_Status() == 0) {
                            str = "Datos actualizados correctamente.";
                        } else {
                            this.f18824n = true;
                            str = this.K.getgxTv_SdtSDT_Response_status_Mensaje();
                        }
                    }
                }
                i();
            }
            this.f18824n = true;
            str = "Error de validacion";
        } else {
            this.f18824n = true;
            str = "Error de comunicación";
        }
        this.f18834x = str;
        i();
    }
}
