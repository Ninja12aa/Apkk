package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.medallia.digital.mobilesdk.o2;
import h2.b0;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdseguimiento_level_detail extends y implements b2.g {
    private String A;
    private b2.b A0;
    private String B;
    private b0 B0;
    private String C;
    private h2.p C0;
    private String D;
    private h2.p[] D0;
    private String E;
    private h2.p E0;
    private String[] F;
    private h2.p[] F0;
    private Date G;
    private h2.p G0;
    private boolean H;
    private h2.p[] H0;
    private boolean I;
    private h2.p I0;
    private boolean[] J;
    private SdtSDT_MisPedidos J0;
    private String K;
    private SdtSDTDetalleEstatusPedido K0;
    private String L;
    private SdtSDTDetalleEstatusPedido[] L0;
    private String M;
    private SdtSDSeguimiento_Level_DetailSdt M0;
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
    private String f22113a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f22114b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f22115c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f22116d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f22117e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f22118f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f22119g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f22120h0;

    /* renamed from: i, reason: collision with root package name */
    private byte f22121i;

    /* renamed from: i0, reason: collision with root package name */
    private String f22122i0;

    /* renamed from: j, reason: collision with root package name */
    private short f22123j;

    /* renamed from: j0, reason: collision with root package name */
    private String f22124j0;

    /* renamed from: k, reason: collision with root package name */
    private int f22125k;

    /* renamed from: k0, reason: collision with root package name */
    private String f22126k0;

    /* renamed from: l, reason: collision with root package name */
    private int f22127l;

    /* renamed from: l0, reason: collision with root package name */
    private String f22128l0;

    /* renamed from: m, reason: collision with root package name */
    private int f22129m;

    /* renamed from: m0, reason: collision with root package name */
    private String f22130m0;

    /* renamed from: n, reason: collision with root package name */
    private int f22131n;

    /* renamed from: n0, reason: collision with root package name */
    private String f22132n0;

    /* renamed from: o, reason: collision with root package name */
    private int f22133o;

    /* renamed from: o0, reason: collision with root package name */
    private String f22134o0;

    /* renamed from: p, reason: collision with root package name */
    private int f22135p;

    /* renamed from: p0, reason: collision with root package name */
    private String f22136p0;

    /* renamed from: q, reason: collision with root package name */
    private int f22137q;

    /* renamed from: q0, reason: collision with root package name */
    private String f22138q0;

    /* renamed from: r, reason: collision with root package name */
    private long f22139r;

    /* renamed from: r0, reason: collision with root package name */
    private String f22140r0;

    /* renamed from: s, reason: collision with root package name */
    private long f22141s;

    /* renamed from: s0, reason: collision with root package name */
    private String f22142s0;

    /* renamed from: t, reason: collision with root package name */
    private BigDecimal f22143t;

    /* renamed from: t0, reason: collision with root package name */
    private b2.h f22144t0;

    /* renamed from: u, reason: collision with root package name */
    private BigDecimal f22145u;

    /* renamed from: u0, reason: collision with root package name */
    private b2.h f22146u0;

    /* renamed from: v, reason: collision with root package name */
    private BigDecimal f22147v;

    /* renamed from: v0, reason: collision with root package name */
    private b2.d f22148v0;

    /* renamed from: w, reason: collision with root package name */
    private String f22149w;

    /* renamed from: w0, reason: collision with root package name */
    private List f22150w0;

    /* renamed from: x, reason: collision with root package name */
    private String[] f22151x;

    /* renamed from: x0, reason: collision with root package name */
    private List f22152x0;

    /* renamed from: y, reason: collision with root package name */
    private String f22153y;

    /* renamed from: y0, reason: collision with root package name */
    private List f22154y0;

    /* renamed from: z, reason: collision with root package name */
    private String f22155z;

    /* renamed from: z0, reason: collision with root package name */
    private SdtSDSeguimiento_Level_DetailSdt[] f22156z0;

    public sdseguimiento_level_detail(int i10) {
        super(i10, new u0(sdseguimiento_level_detail.class), "");
    }

    private void l(long j10, String str, long j11, int i10, String str2, int i11, int i12, SdtSDSeguimiento_Level_DetailSdt[] sdtSDSeguimiento_Level_DetailSdtArr) {
        this.f22139r = j10;
        this.K = str;
        this.f22141s = j11;
        this.f22125k = i10;
        this.L = str2;
        this.f22127l = i11;
        this.f22129m = i12;
        this.f22156z0 = sdtSDSeguimiento_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDSeguimiento_Level_DetailSdt[] sdtSDSeguimiento_Level_DetailSdtArr = {new SdtSDSeguimiento_Level_DetailSdt()};
        k(d0.lval(hVar.k("PedidoID")), hVar.k("AutBinW"), d0.lval(hVar.k("ClienteID")), (int) d0.lval(hVar.k("SucursalId")), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("TotalArticulos")), (int) d0.lval(hVar.k("gxid")), sdtSDSeguimiento_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDSeguimiento_Level_Detail", null);
        SdtSDSeguimiento_Level_DetailSdt sdtSDSeguimiento_Level_DetailSdt = sdtSDSeguimiento_Level_DetailSdtArr[0];
        if (sdtSDSeguimiento_Level_DetailSdt != null) {
            sdtSDSeguimiento_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        p0 j10;
        String g10;
        String str2;
        this.H = false;
        String str3 = this.V;
        this.E = str3;
        this.F[0] = str3;
        new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.F);
        String str4 = this.F[0];
        this.E = str4;
        this.V = str4;
        b2.h m10 = b2.a.f5233a.m();
        this.f22144t0 = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.K));
        this.f22144t0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.V));
        this.f22144t0.b("2", d0.trim(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
        this.f22144t0.b("3", d0.trim(this.L));
        this.f22144t0.b("4", d0.trim(d0.str(this.f22141s, 10, 0)));
        this.f22144t0.b("5", d0.trim(d0.str(0L, 8, 0)));
        this.f22144t0.b("6", d0.trim(d0.str(this.f22139r, 10, 0)));
        this.D0[0] = this.C0;
        this.f22144t0.b("8", d0.trim(d0.booltostr(false)));
        this.f22144t0.b("9", d0.trim(""));
        this.J[0] = this.I;
        this.F[0] = this.f22126k0;
        b2.h c10 = b2.a.f5233a.c("get_servicio_adminpedidosant", this.f22144t0);
        this.f22146u0 = c10;
        if (c10 != null) {
            this.C0 = new h2.p();
            List<b2.d> list = (List) this.f22146u0.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f22154y0 = list;
            if (list != null) {
                for (b2.d dVar : list) {
                    SdtSDT_MisPedidos sdtSDT_MisPedidos = new SdtSDT_MisPedidos();
                    sdtSDT_MisPedidos.entitytosdt(dVar);
                    this.C0.add(sdtSDT_MisPedidos);
                }
            }
            this.I = d0.boolval(this.f22146u0.k("2"));
            this.f22126k0 = this.f22146u0.k("3");
        }
        this.f22137q = 1;
        while (true) {
            if (this.f22137q > this.C0.size()) {
                break;
            }
            SdtSDT_MisPedidos sdtSDT_MisPedidos2 = (SdtSDT_MisPedidos) this.C0.elementAt(this.f22137q - 1);
            this.J0 = sdtSDT_MisPedidos2;
            if (sdtSDT_MisPedidos2.getgxTv_SdtSDT_MisPedidos_Pedidoid() == this.f22139r) {
                this.f22145u = this.J0.getgxTv_SdtSDT_MisPedidos_Importe();
                this.Z = d0.trim(this.J0.getgxTv_SdtSDT_MisPedidos_Tipoentrega());
                this.f22131n = (int) h2.k.b(this.J0.getgxTv_SdtSDT_MisPedidos_Totalarticulos());
                this.f22123j = (short) d0.lval(d0.trim(d0.str(this.J0.getgxTv_SdtSDT_MisPedidos_Idtipoentrega(), 10, 0)));
                this.X = d0.trim(this.J0.getgxTv_SdtSDT_MisPedidos_Sucursaldesc());
                if (d0.strcmp(d0.trim(d0.str(this.J0.getgxTv_SdtSDT_MisPedidos_Idtipoentrega(), 10, 0)), WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) != 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str2 = "2ff10b95-cc9f-4f1a-9469-b0d1b2e1550f";
                } else if (d0.strcmp(this.L, "LC") == 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str2 = "03721b05-5e1b-4562-9ed2-d43fb6d019ec";
                } else if (d0.strcmp(this.L, "CM") == 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str2 = "c774b566-01ac-4509-bf82-4c23ff87b9a4";
                } else if (d0.strcmp(this.L, "F") == 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str2 = "5fc88849-2629-4656-aaca-e65d0d408718";
                }
                this.f22134o0 = j10.c(str2, "", g10);
                this.Y = h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j());
            } else {
                this.f22137q++;
            }
        }
        if (this.f22127l > 4) {
            sb2 = new StringBuilder();
            sb2.append(this.M);
            sb2.append(d0.strcmp(this.M, "") != 0 ? ", " : "");
            str = "[\"Imgflecha\",\"Visible\",\"True\"]";
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.M);
            sb2.append(d0.strcmp(this.M, "") != 0 ? ", " : "");
            str = "[\"Imgflecha\",\"Visible\",\"False\"]";
        }
        sb2.append(str);
        this.M = sb2.toString();
    }

    protected void j() {
        this.f22156z0[0] = this.M0;
        h();
        g();
    }

    public void k(long j10, String str, long j11, int i10, String str2, int i11, int i12, SdtSDSeguimiento_Level_DetailSdt[] sdtSDSeguimiento_Level_DetailSdtArr) {
        l(j10, str, j11, i10, str2, i11, i12, sdtSDSeguimiento_Level_DetailSdtArr);
    }

    public void m() {
        this.M0 = new SdtSDSeguimiento_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f22149w = "";
        this.A0 = b2.a.f5233a.k();
        this.M = "";
        this.G0 = new h2.p(SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem.class, "SDTListaEstatusPedidoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.H0 = new h2.p[1];
        this.K0 = new SdtSDTDetalleEstatusPedido(this.f28598a, this.f28599b);
        this.L0 = new SdtSDTDetalleEstatusPedido[1];
        this.N = "";
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f22143t = bigDecimal;
        this.O = "";
        this.P = "";
        this.Q = "";
        this.G = d0.nullDate();
        this.R = "";
        this.S = "";
        this.T = "";
        this.U = "";
        this.f22128l0 = "";
        this.f22151x = new String[1];
        this.f22130m0 = "";
        this.E0 = new h2.p(SdtSDTImagenesArticulo_SDTImagenesArticuloItem.class, "SDTImagenesArticuloItem", "LaComerApp_PerfHorario", this.f28598a);
        this.V = "";
        this.F0 = new h2.p[1];
        this.f22132n0 = "";
        this.W = "";
        this.f22145u = bigDecimal;
        this.X = "";
        this.Y = "";
        this.Z = "";
        this.f22134o0 = "";
        this.f22113a0 = "";
        this.f22153y = "";
        this.f22155z = "";
        this.A = "";
        this.B = "";
        this.B0 = new b0(String.class, "internal", "");
        this.I0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.f22114b0 = "";
        this.f22136p0 = "";
        this.f22115c0 = "";
        this.f22147v = bigDecimal;
        this.f22116d0 = "";
        this.f22138q0 = "";
        this.f22117e0 = "";
        this.f22140r0 = "";
        this.f22118f0 = "";
        this.f22119g0 = "";
        this.f22142s0 = "";
        this.f22120h0 = "";
        this.f22122i0 = "";
        this.C = "";
        this.D = "";
        this.f22124j0 = "";
        this.E = "";
        this.C0 = new h2.p(SdtSDT_MisPedidos.class, "SDT_MisPedidos", "LaComerApp_PerfHorario", this.f28598a);
        this.D0 = new h2.p[1];
        this.J = new boolean[1];
        this.f22126k0 = "";
        this.F = new String[1];
        this.J0 = new SdtSDT_MisPedidos(this.f28598a, this.f28599b);
        this.D = "SDSeguimiento";
        this.C = d0.time();
        this.D = "SDSeguimiento";
        this.C = d0.time();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0843 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n() {
        StringBuilder sb2;
        String str;
        String str2 = "gxid_" + d0.str(this.f22129m, 8, 0);
        this.f22149w = str2;
        if (d0.strcmp(this.A0.b(str2), "") == 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.M);
            sb3.append(d0.strcmp(this.M, "") == 0 ? "" : ", ");
            sb3.append("[\"Busqueda\",\"Visible\",\"False\"]");
            this.M = sb3.toString();
            i();
            if (this.H) {
                this.H = true;
                j();
            }
            b2.h m10 = b2.a.f5233a.m();
            this.f22144t0 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str(this.f22139r, 10, 0)));
            this.f22144t0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.L));
            this.f22144t0.b("2", d0.trim(d0.str(this.f22123j, 4, 0)));
            this.H0[0] = this.G0;
            this.L0[0] = this.K0;
            this.f22151x[0] = this.N;
            b2.h c10 = b2.a.f5233a.c("pservicioconsultaestatuspedido", this.f22144t0);
            this.f22146u0 = c10;
            if (c10 != null) {
                this.G0 = new h2.p();
                List<b2.d> list = (List) this.f22146u0.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22150w0 = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem sdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem = new SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem();
                        sdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem.entitytosdt(dVar);
                        this.G0.add(sdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem);
                    }
                }
                b2.d dVar2 = (b2.d) this.f22146u0.a("2");
                this.f22148v0 = dVar2;
                if (dVar2 != null) {
                    if (this.K0 == null) {
                        this.K0 = new SdtSDTDetalleEstatusPedido(this.f28598a, this.f28599b);
                    }
                    this.K0.entitytosdt(this.f22148v0);
                }
                this.N = this.f22146u0.k("3");
            }
            this.f22143t = this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Pedicoenv();
            this.O = d0.substring(d0.str(this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchini(), 10, 5), 1, 2) + ":" + d0.substring(d0.str(this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchini(), 10, 5), 3, 2);
            this.P = d0.substring(d0.str(this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchfin(), 10, 5), 1, 2) + ":" + d0.substring(d0.str(this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horchfin(), 10, 5), 3, 2);
            String str3 = d0.substring(d0.str(this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horcfec(), 10, 5), 7, 2) + o2.f23978c + d0.substring(d0.str(this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horcfec(), 10, 5), 5, 2) + o2.f23978c + d0.substring(d0.str(this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Horcfec(), 10, 5), 1, 4);
            this.Q = str3;
            Date ctod = this.f28600c.ctod(str3, 3);
            this.G = ctod;
            this.R = this.f28600c.cdow(ctod, "spa");
            this.f22121i = (byte) d0.day(this.G);
            String cmonth = this.f28600c.cmonth(this.G, "spa");
            this.S = cmonth;
            this.T = d0.upper(d0.substring(cmonth, 1, 3));
            this.U = d0.trim(this.K0.getgxTv_SdtSDTDetalleEstatusPedido_Cabecero().getgxTv_SdtSDTDetalleEstatusPedido_cabecero_Formapago());
            this.f22151x[0] = this.f22128l0;
            this.F[0] = this.f22130m0;
            new logoformato(this.f28598a, this.f28599b).j(this.L, this.f22151x, this.F);
            this.f22128l0 = this.f22151x[0];
            this.f22130m0 = this.F[0];
            this.E0.clear();
            String str4 = this.V;
            this.E = str4;
            this.F[0] = str4;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.F);
            String str5 = this.F[0];
            this.E = str5;
            this.V = str5;
            b2.h m11 = b2.a.f5233a.m();
            this.f22144t0 = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.K));
            this.f22144t0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.V));
            this.f22144t0.b("2", d0.trim(this.L));
            this.f22144t0.b("3", d0.trim(d0.str(this.f22141s, 10, 0)));
            this.f22144t0.b("4", d0.trim(d0.str(this.f22125k, 8, 0)));
            this.f22144t0.b("5", d0.trim(d0.str(this.f22139r, 10, 0)));
            this.F0[0] = this.E0;
            b2.h c11 = b2.a.f5233a.c("pimgarticulospedido", this.f22144t0);
            this.f22146u0 = c11;
            if (c11 != null) {
                this.E0 = new h2.p();
                List<b2.d> list2 = (List) this.f22146u0.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.f22152x0 = list2;
                if (list2 != null) {
                    for (b2.d dVar3 : list2) {
                        SdtSDTImagenesArticulo_SDTImagenesArticuloItem sdtSDTImagenesArticulo_SDTImagenesArticuloItem = new SdtSDTImagenesArticulo_SDTImagenesArticuloItem();
                        sdtSDTImagenesArticulo_SDTImagenesArticuloItem.entitytosdt(dVar3);
                        this.E0.add(sdtSDTImagenesArticulo_SDTImagenesArticuloItem);
                    }
                }
            }
            this.f22132n0 = this.f28599b.j().c("9f603ad3-f30b-4d04-8090-91ed3bea00e6", "", this.f28599b.j().g());
            this.W = h2.r.d(this.f28599b.j().c("9f603ad3-f30b-4d04-8090-91ed3bea00e6", "", this.f28599b.j().g()), this.f28599b.j());
            this.A0.setObject(this.f22149w + "gxvar_Sdtlistaestatuspedido", this.G0);
            this.A0.setObject(this.f22149w + "gxvar_Sdtimagenesarticulos", this.E0);
            this.A0.c(this.f22149w + "gxvar_Imgsegtitulo", this.W);
            this.A0.c(this.f22149w + "gxvar_Total", d0.str(this.f22145u, 18, 2));
            this.A0.c(this.f22149w + "gxvar_Tiendaorden", this.X);
            this.A0.c(this.f22149w + "gxvar_Formapagodesc", this.U);
            this.A0.c(this.f22149w + "gxvar_Imgtipoentrega", this.Y);
            this.A0.c(this.f22149w + "gxvar_Tipoentrega", this.Z);
            this.A0.c(this.f22149w + "gxvar_Horaini", this.O);
            this.A0.c(this.f22149w + "gxvar_Horafin", this.P);
            this.A0.c(this.f22149w + "gxvar_Dialetra", this.R);
            this.A0.c(this.f22149w + "gxvar_Dia", d0.str(this.f22121i, 2, 0));
            this.A0.c(this.f22149w + "gxvar_Mesletra", this.S);
            this.A0.c(this.f22149w + "gxvar_Totarticulos", d0.str(this.f22131n, 8, 0));
            this.A0.c(this.f22149w, "true");
        } else {
            this.G0 = (h2.p) this.A0.getObject(this.f22149w + "gxvar_Sdtlistaestatuspedido");
            this.O = this.A0.b(this.f22149w + "gxvar_Horaini");
            this.P = this.A0.b(this.f22149w + "gxvar_Horafin");
            this.R = this.A0.b(this.f22149w + "gxvar_Dialetra");
            b2.b bVar = this.A0;
            this.f22121i = (byte) d0.lval(bVar.b(this.f22149w + "gxvar_Dia"));
            this.S = this.A0.b(this.f22149w + "gxvar_Mesletra");
            this.U = this.A0.b(this.f22149w + "gxvar_Formapagodesc");
            this.E0 = (h2.p) this.A0.getObject(this.f22149w + "gxvar_Sdtimagenesarticulos");
            this.W = this.A0.b(this.f22149w + "gxvar_Imgsegtitulo");
            this.f22132n0 = "";
            this.f22145u = h2.g.a0(this.A0.b(this.f22149w + "gxvar_Total"), ".");
            this.Z = this.A0.b(this.f22149w + "gxvar_Tipoentrega");
            this.f22131n = (int) d0.lval(this.A0.b(this.f22149w + "gxvar_Totarticulos"));
            this.X = this.A0.b(this.f22149w + "gxvar_Tiendaorden");
            this.Y = this.A0.b(this.f22149w + "gxvar_Imgtipoentrega");
            this.f22134o0 = "";
        }
        int i10 = 1;
        while (true) {
            this.f22133o = i10;
            if (this.f22133o > this.G0.size()) {
                break;
            }
            h2.p pVar = this.G0;
            pVar.D((SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem) pVar.elementAt(this.f22133o - 1));
            if (d0.strcmp(d0.trim(((SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem) this.G0.E()).getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusfecha()), "") == 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f22113a0);
                sb4.append(d0.strcmp(this.f22113a0, "") == 0 ? "" : ", ");
                sb4.append("[\"Ctlpedistatdes\",\"Visible\",\"False\"]");
                this.f22113a0 = sb4.toString();
                sb2 = new StringBuilder();
                sb2.append(this.f22113a0);
                sb2.append(d0.strcmp(this.f22113a0, "") == 0 ? "" : ", ");
                str = "[\"Ctlestatusfecha\",\"Visible\",\"False\"]";
            } else {
                this.f22153y = "Att_Bold";
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.f22113a0);
                sb5.append(d0.strcmp(this.f22113a0, "") == 0 ? "" : ", ");
                sb5.append("[\"Ctlpedistatnom\",\"Class\",\"");
                sb5.append(d0.encodeJSON(this.f22153y));
                sb5.append("\"]");
                this.f22113a0 = sb5.toString();
                this.f22155z = "I9";
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.f22113a0);
                sb6.append(d0.strcmp(this.f22113a0, "") == 0 ? "" : ", ");
                sb6.append("[\"Ctlpedistatdes\",\"Class\",\"");
                sb6.append(d0.encodeJSON(this.f22155z));
                sb6.append("\"]");
                this.f22113a0 = sb6.toString();
                this.A = "I9";
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.f22113a0);
                sb7.append(d0.strcmp(this.f22113a0, "") == 0 ? "" : ", ");
                sb7.append("[\"Ctlestatusfecha\",\"Class\",\"");
                sb7.append(d0.encodeJSON(this.A));
                sb7.append("\"]");
                this.f22113a0 = sb7.toString();
                if (d0.strcmp(d0.trim(((SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem) this.G0.E()).getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Pedistatdes()), "") != 0) {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(this.f22113a0);
                    sb8.append(d0.strcmp(this.f22113a0, "") == 0 ? "" : ", ");
                    sb8.append("[\"Ctlpedistatdes\",\"Visible\",\"True\"]");
                    this.f22113a0 = sb8.toString();
                }
                if (d0.strcmp(d0.trim(((SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem) this.G0.E()).getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusfecha()), "") != 0) {
                    sb2 = new StringBuilder();
                    sb2.append(this.f22113a0);
                    sb2.append(d0.strcmp(this.f22113a0, "") == 0 ? "" : ", ");
                    str = "[\"Ctlestatusfecha\",\"Visible\",\"True\"]";
                }
                if (d0.strcmp(d0.trim(((SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem) this.G0.E()).getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusdesc()), "") == 0) {
                    this.B = "Att_Bold_16";
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(this.f22113a0);
                    sb9.append(d0.strcmp(this.f22113a0, "") == 0 ? "" : ", ");
                    sb9.append("[\"Ctlpedistatnom\",\"Class\",\"");
                    sb9.append(d0.encodeJSON(this.B));
                    sb9.append("\"]");
                    this.f22113a0 = sb9.toString();
                }
                String str6 = "[" + this.f22113a0 + "]";
                this.f22113a0 = str6;
                this.B0.l(str6, 0);
                this.f22113a0 = "";
                i10 = this.f22133o + 1;
            }
            sb2.append(str);
            this.f22113a0 = sb2.toString();
            if (d0.strcmp(d0.trim(((SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem) this.G0.E()).getgxTv_SdtSDTListaEstatusPedido_SDTListaEstatusPedidoItem_Estatusdesc()), "") == 0) {
            }
            String str62 = "[" + this.f22113a0 + "]";
            this.f22113a0 = str62;
            this.B0.l(str62, 0);
            this.f22113a0 = "";
            i10 = this.f22133o + 1;
        }
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Gxprops_sdtlistaestatuspedido(this.B0.Z(false));
        this.B0.clear();
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Sdtlistaestatuspedido(this.G0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Sdtimagenesarticulos(this.E0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Sdtsugerenciabusqueda(this.I0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Totalarticulos(this.f22127l);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Sucursalnombre(this.f22114b0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Flechaseleccion(this.f22136p0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Flechaseleccion_gxi(this.f22115c0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Importetotal(this.f22147v);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Titulo(this.f22116d0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Imgsegtitulo(this.f22132n0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Imgsegtitulo_gxi(this.W);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Pedidoid(this.f22139r);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Total(this.f22145u);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Tiendaorden(this.X);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Formapagodesc(this.U);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Imgtipoentrega(this.f22134o0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Imgtipoentrega_gxi(this.Y);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Tipoentrega(this.Z);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Imgrelog(this.f22138q0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Imgrelog_gxi(this.f22117e0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Horaini(this.O);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Horafin(this.P);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Imgcalendario(this.f22140r0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Imgcalendario_gxi(this.f22118f0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Dialetra(this.R);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Dia(this.f22121i);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Mesletra(this.S);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Totarticulos(this.f22131n);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Campobusqueda(this.f22119g0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Alwayson(this.f22142s0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Alwayson_gxi(this.f22120h0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Timercarrito(this.f22135p);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Menuseccion(this.f22122i0);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Formatoseleccionado(this.L);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Time(this.C);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Clienteid(this.f22141s);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Pgmname(this.D);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Autbinw(this.K);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Sucursalid(this.f22125k);
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Gxdynprop("[ " + this.M + " ]");
        this.M = "";
        this.M0.setgxTv_SdtSDSeguimiento_Level_DetailSdt_Gxdyncall("[ " + this.f22124j0 + " ]");
        this.f22124j0 = "";
        j();
    }
}
