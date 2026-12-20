package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class servobtenerarticulotimbresdetalleoffline extends y implements b2.g {
    private boolean A;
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
    private b2.h S;
    private b2.h T;
    private SdtSDTPeticionConsultaTimbres U;
    private SdtSDTService V;
    private h2.p[] W;
    private short[] X;
    private s6.c Y;
    private h2.p Z;

    /* renamed from: a0, reason: collision with root package name */
    private SdtSDTListaArticuloTimbres_Item f22449a0;

    /* renamed from: b0, reason: collision with root package name */
    private SdtSDTRespuestaAdminTimbres f22450b0;

    /* renamed from: c0, reason: collision with root package name */
    private SdtSDTRespuestaAdminTimbres_articuloTimbreItem f22451c0;

    /* renamed from: i, reason: collision with root package name */
    private short f22452i;

    /* renamed from: j, reason: collision with root package name */
    private short f22453j;

    /* renamed from: k, reason: collision with root package name */
    private short f22454k;

    /* renamed from: l, reason: collision with root package name */
    private short f22455l;

    /* renamed from: m, reason: collision with root package name */
    private short f22456m;

    /* renamed from: n, reason: collision with root package name */
    private int f22457n;

    /* renamed from: o, reason: collision with root package name */
    private int f22458o;

    /* renamed from: p, reason: collision with root package name */
    private int f22459p;

    /* renamed from: q, reason: collision with root package name */
    private long f22460q;

    /* renamed from: r, reason: collision with root package name */
    private BigDecimal f22461r;

    /* renamed from: s, reason: collision with root package name */
    private BigDecimal f22462s;

    /* renamed from: t, reason: collision with root package name */
    private BigDecimal f22463t;

    /* renamed from: u, reason: collision with root package name */
    private String f22464u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f22465v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f22466w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f22467x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f22468y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f22469z;

    public servobtenerarticulotimbresdetalleoffline(int i10) {
        super(i10, new u0(servobtenerarticulotimbresdetalleoffline.class), "");
    }

    private void l(long j10, String str, short s10, boolean z10, boolean z11, String str2, String str3, short s11, short s12, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, String str4, h2.p[] pVarArr, short[] sArr) {
        this.f22460q = j10;
        this.B = str;
        this.f22452i = s10;
        this.f22466w = z10;
        this.f22467x = z11;
        this.C = str2;
        this.D = str3;
        this.f22453j = s11;
        this.f22454k = s12;
        this.f22461r = bigDecimal;
        this.f22462s = bigDecimal2;
        this.f22463t = bigDecimal3;
        this.O = str4;
        this.W = pVarArr;
        this.X = sArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal bigDecimal = h2.k.f28513a;
        h2.p[] pVarArr = {new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a)};
        k(d0.lval(hVar.k("PedidoId")), hVar.k("CodigoBarras"), (short) d0.lval(hVar.k("TimbresConsulta")), d0.boolval(hVar.k("ExisteMonedero")), d0.boolval(hVar.k("MonederoValido")), hVar.k("Formato"), hVar.k("TipoCarga"), (short) d0.lval(hVar.k("Cantidad")), (short) d0.lval(hVar.k("Casilla")), h2.k.f(hVar.k("Precio")), h2.k.f(hVar.k("Precio15")), h2.k.f(hVar.k("Precio30")), hVar.k("Imagen"), pVarArr, new short[]{0});
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item = (SdtSDTListaArticuloTimbres_Item) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTListaArticuloTimbres.Item", null, f10);
                sdtSDTListaArticuloTimbres_Item.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTListaArticuloTimbres", f10);
        hVar.b("TimbresCanjeados", d0.trim(d0.str(r11[0], 4, 0)));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f22469z = false;
        this.f22465v[0] = this.M;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("Timbres_ConsultaArticulos_Offline", this.f22465v);
        String str = this.f22465v[0];
        this.M = str;
        this.V.fromJSonString(str, null);
        String trim = d0.trim(this.V.getgxTv_SdtSDTService_Servicioname());
        this.N = trim;
        this.V.setgxTv_SdtSDTService_Serviciourl(trim);
        this.V.setgxTv_SdtSDTService_Serviciometodo(HttpMethods.POST);
        this.U.setgxTv_SdtSDTPeticionConsultaTimbres_Pedido(this.f22460q);
        this.U.setgxTv_SdtSDTPeticionConsultaTimbres_Artean(this.B);
        this.Y.b("Content-type", "application/json; charset=utf-8");
        this.Y.b(HttpHeaders.CACHE_CONTROL, "no-cache");
        this.Y.q(this.V.getgxTv_SdtSDTService_Serviciohost());
        if (d0.strcmp("", this.V.getgxTv_SdtSDTService_Serviciobaseurl()) != 0) {
            this.Y.p(this.V.getgxTv_SdtSDTService_Serviciobaseurl());
        }
        if (this.V.getgxTv_SdtSDTService_Servicioport() != 0) {
            this.Y.s(this.V.getgxTv_SdtSDTService_Servicioport());
        }
        if (this.V.getgxTv_SdtSDTService_Serviciotimeout() != 0) {
            this.Y.w(this.V.getgxTv_SdtSDTService_Serviciotimeout());
        }
        this.Y.v(this.V.getgxTv_SdtSDTService_Serviciosecure());
        this.Y.d(this.U.toJSonString(false, true));
        this.A = false;
        this.Y.f(this.V.getgxTv_SdtSDTService_Serviciometodo(), this.V.getgxTv_SdtSDTService_Serviciourl());
        this.V.setgxTv_SdtSDTService_Servicioerrcode(this.Y.h());
        this.V.setgxTv_SdtSDTService_Serviciostatuscode((short) d0.Int(this.Y.n()));
        if (this.V.getgxTv_SdtSDTService_Serviciostatuscode() == 200 || this.V.getgxTv_SdtSDTService_Serviciostatuscode() == 201 || this.V.getgxTv_SdtSDTService_Serviciostatuscode() == 202 || this.V.getgxTv_SdtSDTService_Serviciostatuscode() == 204) {
            this.V.setgxTv_SdtSDTService_Servicioerrdescription(this.Y.i());
            this.V.setgxTv_SdtSDTService_Servicioresponse(this.Y.o());
            if (d0.strcmp("", this.V.getgxTv_SdtSDTService_Servicioresponse()) == 0) {
                this.A = true;
                this.V.setgxTv_SdtSDTService_Servicioerrcode((short) 1);
                this.V.setgxTv_SdtSDTService_Servicioerrdescription("Sin respuesta del servicio");
                this.V.setgxTv_SdtSDTService_Serviciostatuscode((short) 500);
                return;
            }
            return;
        }
        this.A = true;
        this.V.setgxTv_SdtSDTService_Servicioerrcode((short) 1);
        this.V.setgxTv_SdtSDTService_Servicioerrdescription("StatusCode(" + d0.trim(d0.str(this.V.getgxTv_SdtSDTService_Serviciostatuscode(), 4, 0)) + ") ErrDescription(" + this.Y.i() + ") ToString(" + this.Y.o() + ")");
    }

    protected void j() {
        this.W[0] = this.Z;
        this.X[0] = this.f22455l;
        h();
        g();
    }

    public void k(long j10, String str, short s10, boolean z10, boolean z11, String str2, String str3, short s11, short s12, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, String str4, h2.p[] pVarArr, short[] sArr) {
        l(j10, str, s10, z10, z11, str2, str3, s11, s12, bigDecimal, bigDecimal2, bigDecimal3, str4, pVarArr, sArr);
    }

    public void m() {
        this.Z = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.P = "";
        this.E = "";
        this.Q = "";
        this.F = "";
        this.R = "";
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.f22449a0 = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
        this.K = "";
        this.L = "";
        this.V = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22450b0 = new SdtSDTRespuestaAdminTimbres(this.f28598a, this.f28599b);
        this.f22451c0 = new SdtSDTRespuestaAdminTimbres_articuloTimbreItem(this.f28598a, this.f28599b);
        this.f22464u = "";
        this.M = "";
        this.f22465v = new String[1];
        this.N = "";
        this.U = new SdtSDTPeticionConsultaTimbres(this.f28598a, this.f28599b);
        this.Y = new s6.c();
        this.f22464u = "servObtenerArticuloTimbresDetalleOffline";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x046f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n() {
        p0 j10;
        String g10;
        String str;
        b2.h hVar;
        StringBuilder sb2;
        SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item;
        String str2;
        SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item2;
        String str3;
        if (d0.strcmp(this.C, "LC") == 0) {
            this.P = this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g());
            this.E = h2.r.d(this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "d05ecbf1-7e4b-4875-95d8-7aab0d4add9b";
        } else {
            if (d0.strcmp(this.C, "F") != 0) {
                if (d0.strcmp(this.C, "CM") == 0) {
                    this.P = this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g());
                    this.E = h2.r.d(this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g()), this.f28599b.j());
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "db2c5caf-2aa0-4fcd-875f-b710612316fb";
                }
                this.R = this.f28599b.j().c("3e82cf40-ca27-4dba-b299-eda071d1aaaf", "", this.f28599b.j().g());
                this.G = h2.r.d(this.f28599b.j().c("3e82cf40-ca27-4dba-b299-eda071d1aaaf", "", this.f28599b.j().g()), this.f28599b.j());
                this.f22468y = true;
                if (this.f22466w || !this.f22467x) {
                    this.Q = this.f28599b.j().c("bc3864f9-82c0-4d69-bc46-9104bb34bf82", "", this.f28599b.j().g());
                    this.F = h2.r.d(this.f28599b.j().c("bc3864f9-82c0-4d69-bc46-9104bb34bf82", "", this.f28599b.j().g()), this.f28599b.j());
                    this.f22468y = false;
                }
                this.H = "Sin timbres";
                this.I = "Con 15 timbres";
                this.J = "Con 30 timbres";
                if (d0.strcmp(this.D, "Carrito") == 0) {
                    if (d0.strcmp(this.D, "Tabla") == 0) {
                        this.f22455l = (short) 0;
                        i();
                        if (!this.f22469z) {
                            if (this.A) {
                                b2.h m10 = b2.a.f5233a.m();
                                this.S = m10;
                                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22464u));
                                hVar = this.S;
                                sb2 = new StringBuilder();
                                sb2.append("Error : ");
                                sb2.append(d0.trim(d0.str(this.V.getgxTv_SdtSDTService_Servicioerrcode(), 4, 0)));
                                sb2.append(" ");
                                sb2.append(d0.trim(this.V.getgxTv_SdtSDTService_Servicioerrdescription()));
                                hVar.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(sb2.toString()));
                                this.T = b2.a.f5233a.c("log_guarda_error", this.S);
                            } else {
                                String str4 = this.V.getgxTv_SdtSDTService_Servicioresponse();
                                this.L = str4;
                                this.f22450b0.fromJSonString(str4, null);
                                this.f22457n = 1;
                                while (this.f22457n <= this.f22450b0.getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre().size()) {
                                    this.f22451c0 = (SdtSDTRespuestaAdminTimbres_articuloTimbreItem) this.f22450b0.getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre().elementAt(this.f22457n - 1);
                                    SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item3 = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
                                    this.f22449a0 = sdtSDTListaArticuloTimbres_Item3;
                                    sdtSDTListaArticuloTimbres_Item3.setgxTv_SdtSDTListaArticuloTimbres_Item_Id(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Idtimart());
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen(this.O);
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen_gxi(this.K);
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precio(this.f28600c.format(this.f22461r, "$Z,ZZZ,ZZ9.99"));
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquince(this.f28600c.format(this.f22462s, "$Z,ZZZ,ZZ9.99"));
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreinta(this.f28600c.format(this.f22463t, "$Z,ZZZ,ZZ9.99"));
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres());
                                    this.f22455l = (short) (this.f22455l + this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres());
                                    if (this.f22449a0.getgxTv_SdtSDTListaArticuloTimbres_Item_Timbres() == 0) {
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.P);
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.E);
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.Q);
                                        sdtSDTListaArticuloTimbres_Item2 = this.f22449a0;
                                        str3 = this.F;
                                    } else if (this.f22449a0.getgxTv_SdtSDTListaArticuloTimbres_Item_Timbres() == 15) {
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.Q);
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.F);
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.P);
                                        sdtSDTListaArticuloTimbres_Item2 = this.f22449a0;
                                        str3 = this.E;
                                    } else {
                                        if (this.f22449a0.getgxTv_SdtSDTListaArticuloTimbres_Item_Timbres() == 30) {
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.Q);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.F);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.Q);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(this.F);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(this.P);
                                            sdtSDTListaArticuloTimbres_Item = this.f22449a0;
                                            str2 = this.E;
                                            sdtSDTListaArticuloTimbres_Item.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(str2);
                                        }
                                        if (d0.strcmp(this.C, "LC") != 0) {
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde(this.H);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquinceverde(this.I);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintaverde(this.J);
                                        } else if (d0.strcmp(this.C, "F") == 0) {
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja(this.H);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincenaranja(this.I);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintanaranja(this.J);
                                        } else if (d0.strcmp(this.C, "CM") == 0) {
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textovino(this.H);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincevino(this.I);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintavino(this.J);
                                        }
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Casilla(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Promocion());
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Editable(this.f22468y);
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar(this.f28599b.j().c("3e82cf40-ca27-4dba-b299-eda071d1aaaf", "", this.f28599b.j().g()));
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar_gxi(h2.r.d(this.f28599b.j().c("3e82cf40-ca27-4dba-b299-eda071d1aaaf", "", this.f28599b.j().g()), this.f28599b.j()));
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Elimina(true);
                                        this.Z.l(this.f22449a0, 0);
                                        this.f22457n++;
                                    }
                                    sdtSDTListaArticuloTimbres_Item2.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(str3);
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(this.Q);
                                    sdtSDTListaArticuloTimbres_Item = this.f22449a0;
                                    str2 = this.F;
                                    sdtSDTListaArticuloTimbres_Item.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(str2);
                                    if (d0.strcmp(this.C, "LC") != 0) {
                                    }
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Casilla(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Promocion());
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Editable(this.f22468y);
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar(this.f28599b.j().c("3e82cf40-ca27-4dba-b299-eda071d1aaaf", "", this.f28599b.j().g()));
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar_gxi(h2.r.d(this.f28599b.j().c("3e82cf40-ca27-4dba-b299-eda071d1aaaf", "", this.f28599b.j().g()), this.f28599b.j()));
                                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Elimina(true);
                                    this.Z.l(this.f22449a0, 0);
                                    this.f22457n++;
                                }
                            }
                        }
                        this.f22469z = true;
                        j();
                        return;
                    }
                    if (d0.strcmp(this.D, "Lista") != 0) {
                        if (d0.strcmp(this.D, "Consulta") == 0) {
                            i();
                            if (!this.f22469z) {
                                if (this.A) {
                                    b2.h m11 = b2.a.f5233a.m();
                                    this.S = m11;
                                    m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22464u));
                                    hVar = this.S;
                                    sb2 = new StringBuilder();
                                    sb2.append("Error : ");
                                    sb2.append(d0.trim(d0.str(this.V.getgxTv_SdtSDTService_Servicioerrcode(), 4, 0)));
                                    sb2.append(" ");
                                    sb2.append(d0.trim(this.V.getgxTv_SdtSDTService_Servicioerrdescription()));
                                    hVar.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(sb2.toString()));
                                    this.T = b2.a.f5233a.c("log_guarda_error", this.S);
                                } else {
                                    String str5 = this.V.getgxTv_SdtSDTService_Servicioresponse();
                                    this.L = str5;
                                    this.f22450b0.fromJSonString(str5, null);
                                    this.f22458o = 1;
                                    while (this.f22458o <= this.f22450b0.getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre().size()) {
                                        this.f22451c0 = (SdtSDTRespuestaAdminTimbres_articuloTimbreItem) this.f22450b0.getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre().elementAt(this.f22458o - 1);
                                        SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item4 = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
                                        this.f22449a0 = sdtSDTListaArticuloTimbres_Item4;
                                        sdtSDTListaArticuloTimbres_Item4.setgxTv_SdtSDTListaArticuloTimbres_Item_Id(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Idtimart());
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Codigobarras(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Artean());
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres());
                                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Casilla(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Promocion());
                                        this.Z.l(this.f22449a0, 0);
                                        this.f22458o++;
                                    }
                                }
                            }
                        } else if (d0.strcmp(this.D, "Temporal") == 0) {
                            this.f22455l = (short) 0;
                            i();
                            if (!this.f22469z) {
                                if (!this.A) {
                                    String str6 = this.V.getgxTv_SdtSDTService_Servicioresponse();
                                    this.L = str6;
                                    this.f22450b0.fromJSonString(str6, null);
                                    this.f22450b0.getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre().U("cantTimbres");
                                    this.f22459p = 1;
                                    while (this.f22459p <= this.f22450b0.getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre().size()) {
                                        SdtSDTRespuestaAdminTimbres_articuloTimbreItem sdtSDTRespuestaAdminTimbres_articuloTimbreItem = (SdtSDTRespuestaAdminTimbres_articuloTimbreItem) this.f22450b0.getgxTv_SdtSDTRespuestaAdminTimbres_Articulotimbre().elementAt(this.f22459p - 1);
                                        this.f22451c0 = sdtSDTRespuestaAdminTimbres_articuloTimbreItem;
                                        if (sdtSDTRespuestaAdminTimbres_articuloTimbreItem.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres() == this.f22452i) {
                                            SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item5 = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
                                            this.f22449a0 = sdtSDTListaArticuloTimbres_Item5;
                                            sdtSDTListaArticuloTimbres_Item5.setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen(this.O);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen_gxi(this.K);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.Q);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.F);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.Q);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(this.F);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(this.Q);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(this.F);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Id(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Idtimart());
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Codigobarras(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Artean());
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres());
                                            this.f22455l = (short) (this.f22455l + this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres());
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Casilla(this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Promocion());
                                            if (this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres() == 0) {
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.P);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.E);
                                            } else if (this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres() == 15) {
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.P);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(this.E);
                                            } else if (this.f22451c0.getgxTv_SdtSDTRespuestaAdminTimbres_articuloTimbreItem_Canttimbres() == 30) {
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(this.P);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(this.E);
                                            }
                                            if (d0.strcmp(this.C, "LC") == 0) {
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde(this.H);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquinceverde(this.I);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintaverde(this.J);
                                            } else if (d0.strcmp(this.C, "F") == 0) {
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja(this.H);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincenaranja(this.I);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintanaranja(this.J);
                                            } else if (d0.strcmp(this.C, "CM") == 0) {
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textovino(this.H);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincevino(this.I);
                                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintavino(this.J);
                                            }
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precio(this.f28600c.format(this.f22461r, "$Z,ZZZ,ZZ9.99"));
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquince(this.f28600c.format(this.f22462s, "$Z,ZZZ,ZZ9.99"));
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreinta(this.f28600c.format(this.f22463t, "$Z,ZZZ,ZZ9.99"));
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Editable(true);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Elimina(true);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar(this.R);
                                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icoeliminar_gxi(this.G);
                                            this.Z.l(this.f22449a0, 0);
                                        }
                                        this.f22459p++;
                                    }
                                }
                            }
                        }
                        this.f22469z = true;
                        j();
                        return;
                    }
                    this.f22456m = (short) 1;
                    while (this.f22456m <= this.f22453j) {
                        SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item6 = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
                        this.f22449a0 = sdtSDTListaArticuloTimbres_Item6;
                        sdtSDTListaArticuloTimbres_Item6.setgxTv_SdtSDTListaArticuloTimbres_Item_Id(d0.trim(d0.str(this.f22456m, 4, 0)));
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen(this.O);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen_gxi(this.K);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.P);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.E);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.Q);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(this.F);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(this.Q);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(this.F);
                        if (this.f22468y) {
                            if (d0.strcmp(this.C, "LC") == 0) {
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde(this.H);
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquinceverde(this.I);
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintaverde(this.J);
                            } else if (d0.strcmp(this.C, "F") == 0) {
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja(this.H);
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincenaranja(this.I);
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintanaranja(this.J);
                            } else if (d0.strcmp(this.C, "CM") == 0) {
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textovino(this.H);
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincevino(this.I);
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintavino(this.J);
                            }
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precio(this.f28600c.format(this.f22461r, "$Z,ZZZ,ZZ9.99"));
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquince(this.f28600c.format(this.f22462s, "$Z,ZZZ,ZZ9.99"));
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreinta(this.f28600c.format(this.f22463t, "$Z,ZZZ,ZZ9.99"));
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres((short) 0);
                        } else {
                            if (d0.strcmp(this.C, "LC") == 0) {
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde(this.H);
                            } else if (d0.strcmp(this.C, "F") == 0) {
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja(this.H);
                            } else if (d0.strcmp(this.C, "CM") == 0) {
                                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textovino(this.H);
                            }
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquince(this.I);
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreinta(this.J);
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres((short) 0);
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Preciogris(this.f28600c.format(this.f22461r, "$Z,ZZZ,ZZ9.99"));
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquincegris(this.f28600c.format(this.f22462s, "$Z,ZZZ,ZZ9.99"));
                            this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreintagris(this.f28600c.format(this.f22463t, "$Z,ZZZ,ZZ9.99"));
                        }
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Casilla(this.f22454k);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Editable(this.f22468y);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Elimina(false);
                        this.Z.l(this.f22449a0, 0);
                        this.f22456m = (short) (this.f22456m + 1);
                    }
                    j();
                }
                SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item7 = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
                this.f22449a0 = sdtSDTListaArticuloTimbres_Item7;
                sdtSDTListaArticuloTimbres_Item7.setgxTv_SdtSDTListaArticuloTimbres_Item_Id(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen(this.O);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Imagen_gxi(this.K);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.P);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.E);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.Q);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(this.F);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(this.Q);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(this.F);
                if (this.f22468y) {
                    if (d0.strcmp(this.C, "LC") == 0) {
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde(this.H);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquinceverde(this.I);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintaverde(this.J);
                    } else if (d0.strcmp(this.C, "F") == 0) {
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja(this.H);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincenaranja(this.I);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintanaranja(this.J);
                    } else if (d0.strcmp(this.C, "CM") == 0) {
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textovino(this.H);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquincevino(this.I);
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreintavino(this.J);
                    }
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precio(this.f28600c.format(this.f22461r, "$Z,ZZZ,ZZ9.99"));
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquince(this.f28600c.format(this.f22462s, "$Z,ZZZ,ZZ9.99"));
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreinta(this.f28600c.format(this.f22463t, "$Z,ZZZ,ZZ9.99"));
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres((short) 0);
                } else {
                    if (d0.strcmp(this.C, "LC") == 0) {
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoverde(this.H);
                    } else if (d0.strcmp(this.C, "F") == 0) {
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textonaranja(this.H);
                    } else if (d0.strcmp(this.C, "CM") == 0) {
                        this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textovino(this.H);
                    }
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textoquince(this.I);
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Textotreinta(this.J);
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres((short) 0);
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Preciogris(this.f28600c.format(this.f22461r, "$Z,ZZZ,ZZ9.99"));
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Precioquincegris(this.f28600c.format(this.f22462s, "$Z,ZZZ,ZZ9.99"));
                    this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Preciotreintagris(this.f28600c.format(this.f22463t, "$Z,ZZZ,ZZ9.99"));
                }
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Casilla(this.f22454k);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Editable(this.f22468y);
                this.f22449a0.setgxTv_SdtSDTListaArticuloTimbres_Item_Elimina(false);
                this.Z.l(this.f22449a0, 0);
                this.f22455l = (short) 0;
                j();
            }
            this.P = this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g());
            this.E = h2.r.d(this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "b4e604bc-ff1c-4a5d-a4cf-a25a434707c8";
        }
        this.Q = j10.c(str, "", g10);
        this.F = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
        this.R = this.f28599b.j().c("3e82cf40-ca27-4dba-b299-eda071d1aaaf", "", this.f28599b.j().g());
        this.G = h2.r.d(this.f28599b.j().c("3e82cf40-ca27-4dba-b299-eda071d1aaaf", "", this.f28599b.j().g()), this.f28599b.j());
        this.f22468y = true;
        if (this.f22466w) {
        }
        this.Q = this.f28599b.j().c("bc3864f9-82c0-4d69-bc46-9104bb34bf82", "", this.f28599b.j().g());
        this.F = h2.r.d(this.f28599b.j().c("bc3864f9-82c0-4d69-bc46-9104bb34bf82", "", this.f28599b.j().g()), this.f28599b.j());
        this.f22468y = false;
        this.H = "Sin timbres";
        this.I = "Con 15 timbres";
        this.J = "Con 30 timbres";
        if (d0.strcmp(this.D, "Carrito") == 0) {
        }
        this.f22455l = (short) 0;
        j();
    }

    public servobtenerarticulotimbresdetalleoffline(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
