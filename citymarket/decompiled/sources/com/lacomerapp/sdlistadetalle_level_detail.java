package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdlistadetalle_level_detail extends y implements b2.g {
    private String A;
    private String A0;
    private String B;
    private String B0;
    private String C;
    private String C0;
    private String D;
    private String D0;
    private String E;
    private String E0;
    private String F;
    private String F0;
    private String G;
    private b2.h G0;
    private String H;
    private b2.h H0;
    private boolean I;
    private List I0;
    private boolean J;
    private SdtSDListaDetalle_Level_DetailSdt[] J0;
    private boolean K;
    private b2.b K0;
    private boolean L;
    private b0 L0;
    private boolean M;
    private h2.p M0;
    private boolean[] N;
    private h2.p N0;
    private boolean O;
    private h2.p[] O0;
    private boolean[] P;
    private h2.p P0;
    private boolean Q;
    private SdtSDTLista Q0;
    private boolean R;
    private SdtSDListaDetalle_Level_DetailSdt R0;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private boolean W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    private String f21152a0;

    /* renamed from: b0, reason: collision with root package name */
    private String f21153b0;

    /* renamed from: c0, reason: collision with root package name */
    private String f21154c0;

    /* renamed from: d0, reason: collision with root package name */
    private String f21155d0;

    /* renamed from: e0, reason: collision with root package name */
    private String f21156e0;

    /* renamed from: f0, reason: collision with root package name */
    private String f21157f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f21158g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f21159h0;

    /* renamed from: i, reason: collision with root package name */
    private short f21160i;

    /* renamed from: i0, reason: collision with root package name */
    private String f21161i0;

    /* renamed from: j, reason: collision with root package name */
    private short f21162j;

    /* renamed from: j0, reason: collision with root package name */
    private String f21163j0;

    /* renamed from: k, reason: collision with root package name */
    private short[] f21164k;

    /* renamed from: k0, reason: collision with root package name */
    private String f21165k0;

    /* renamed from: l, reason: collision with root package name */
    private short f21166l;

    /* renamed from: l0, reason: collision with root package name */
    private String f21167l0;

    /* renamed from: m, reason: collision with root package name */
    private short f21168m;

    /* renamed from: m0, reason: collision with root package name */
    private String f21169m0;

    /* renamed from: n, reason: collision with root package name */
    private int f21170n;

    /* renamed from: n0, reason: collision with root package name */
    private String f21171n0;

    /* renamed from: o, reason: collision with root package name */
    private int f21172o;

    /* renamed from: o0, reason: collision with root package name */
    private String f21173o0;

    /* renamed from: p, reason: collision with root package name */
    private int f21174p;

    /* renamed from: p0, reason: collision with root package name */
    private String f21175p0;

    /* renamed from: q, reason: collision with root package name */
    private int f21176q;

    /* renamed from: q0, reason: collision with root package name */
    private String f21177q0;

    /* renamed from: r, reason: collision with root package name */
    private int f21178r;

    /* renamed from: r0, reason: collision with root package name */
    private String f21179r0;

    /* renamed from: s, reason: collision with root package name */
    private int f21180s;

    /* renamed from: s0, reason: collision with root package name */
    private String f21181s0;

    /* renamed from: t, reason: collision with root package name */
    private long f21182t;

    /* renamed from: t0, reason: collision with root package name */
    private String f21183t0;

    /* renamed from: u, reason: collision with root package name */
    private long f21184u;

    /* renamed from: u0, reason: collision with root package name */
    private String f21185u0;

    /* renamed from: v, reason: collision with root package name */
    private long[] f21186v;

    /* renamed from: v0, reason: collision with root package name */
    private String f21187v0;

    /* renamed from: w, reason: collision with root package name */
    private BigDecimal f21188w;

    /* renamed from: w0, reason: collision with root package name */
    private String f21189w0;

    /* renamed from: x, reason: collision with root package name */
    private String f21190x;

    /* renamed from: x0, reason: collision with root package name */
    private String f21191x0;

    /* renamed from: y, reason: collision with root package name */
    private String f21192y;

    /* renamed from: y0, reason: collision with root package name */
    private String f21193y0;

    /* renamed from: z, reason: collision with root package name */
    private String[] f21194z;

    /* renamed from: z0, reason: collision with root package name */
    private String f21195z0;

    public sdlistadetalle_level_detail(int i10) {
        super(i10, new u0(sdlistadetalle_level_detail.class), "");
    }

    private void l(String str, boolean z10, boolean z11, long j10, String str2, String str3, String str4, int i10, String str5, String str6, String str7, boolean z12, boolean z13, int i11, SdtSDListaDetalle_Level_DetailSdt[] sdtSDListaDetalle_Level_DetailSdtArr) {
        this.f21153b0 = str;
        this.I = z10;
        this.J = z11;
        this.f21182t = j10;
        this.f21154c0 = str2;
        this.f21155d0 = str3;
        this.f21156e0 = str4;
        this.f21170n = i10;
        this.f21157f0 = str5;
        this.f21158g0 = str6;
        this.f21159h0 = str7;
        this.K = z12;
        this.L = z13;
        this.f21172o = i11;
        this.J0 = sdtSDListaDetalle_Level_DetailSdtArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDListaDetalle_Level_DetailSdt[] sdtSDListaDetalle_Level_DetailSdtArr = {new SdtSDListaDetalle_Level_DetailSdt()};
        k(hVar.k("AutBinW"), d0.boolval(hVar.k("IsVtaControlada")), d0.boolval(hVar.k("IsArtResurtido")), d0.lval(hVar.k("CarritoId")), hVar.k("MenuSeccionSel"), hVar.k("ListaVC"), hVar.k("StringclieId"), (int) d0.lval(hVar.k("SucursalId")), hVar.k("FormatoSeleccionado"), hVar.k("ClasePromocionTimbres"), hVar.k("ClaseArtResurtido"), d0.boolval(hVar.k("PedidoEditado")), d0.boolval(hVar.k("ExisteMonedero")), (int) d0.lval(hVar.k("gxid")), sdtSDListaDetalle_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDListaDetalle_Level_Detail", null);
        SdtSDListaDetalle_Level_DetailSdt sdtSDListaDetalle_Level_DetailSdt = sdtSDListaDetalle_Level_DetailSdtArr[0];
        if (sdtSDListaDetalle_Level_DetailSdt != null) {
            sdtSDListaDetalle_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.Q = false;
        this.R = false;
        if (this.L && this.O) {
            this.R = true;
        }
    }

    protected void j() {
        this.J0[0] = this.R0;
        h();
        g();
    }

    public void k(String str, boolean z10, boolean z11, long j10, String str2, String str3, String str4, int i10, String str5, String str6, String str7, boolean z12, boolean z13, int i11, SdtSDListaDetalle_Level_DetailSdt[] sdtSDListaDetalle_Level_DetailSdtArr) {
        l(str, z10, z11, j10, str2, str3, str4, i10, str5, str6, str7, z12, z13, i11, sdtSDListaDetalle_Level_DetailSdtArr);
    }

    public void m() {
        this.R0 = new SdtSDListaDetalle_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21190x = "";
        this.K0 = b2.a.f5233a.k();
        this.f21161i0 = "";
        this.f21163j0 = "";
        this.f21165k0 = "";
        this.Q0 = new SdtSDTLista(this.f28598a, this.f28599b);
        this.f21167l0 = "";
        this.f21192y = "";
        this.f21186v = new long[1];
        this.f21164k = new short[1];
        this.f21169m0 = "";
        this.f21194z = new String[1];
        this.N0 = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.O0 = new h2.p[1];
        this.N = new boolean[1];
        this.P = new boolean[1];
        this.f21171n0 = "";
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.L0 = new b0(String.class, "internal", "");
        this.P0 = new h2.p(SdtSDTSugerenciaBusqueda.class, "SDTSugerenciaBusqueda", "LaComerApp_PerfHorario", this.f28598a);
        this.M0 = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.f21173o0 = "";
        this.C0 = "";
        this.f21175p0 = "";
        this.f21188w = h2.k.f28513a;
        this.f21177q0 = "";
        this.f21179r0 = "";
        this.f21181s0 = "";
        this.f21183t0 = "";
        this.f21185u0 = "";
        this.f21187v0 = "";
        this.f21189w0 = "";
        this.f21191x0 = "";
        this.D0 = "";
        this.f21193y0 = "";
        this.f21152a0 = "";
        this.E0 = "";
        this.f21195z0 = "";
        this.F0 = "";
        this.A0 = "";
        this.B0 = "";
        this.G = "";
        this.H = "";
        this.H = d0.time();
        this.G = "SDListaDetalle";
        this.H = d0.time();
        this.G = "SDListaDetalle";
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x07ce, code lost:
    
        if (h2.d0.strcmp(r18.f21171n0, "") == 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x07d0, code lost:
    
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x07d2, code lost:
    
        r4 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0801, code lost:
    
        if (h2.d0.strcmp(r18.f21171n0, "") == 0) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0853  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n() {
        String str;
        StringBuilder sb2;
        String str2;
        String str3;
        StringBuilder sb3;
        String str4;
        StringBuilder sb4;
        String str5;
        StringBuilder sb5;
        String str6;
        String str7 = "gxid_" + d0.str(this.f21172o, 8, 0);
        this.f21190x = str7;
        if (d0.strcmp(this.K0.b(str7), "") == 0) {
            b2.h m10 = b2.a.f5233a.m();
            this.G0 = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("N_MN_TIMEXESERV"));
            this.f21194z[0] = this.f21161i0;
            b2.h c10 = b2.a.f5233a.c("get_propiedad", this.G0);
            this.H0 = c10;
            if (c10 != null) {
                this.f21161i0 = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            this.f21184u = d0.lval(this.f21161i0);
            this.f21163j0 = this.f21154c0;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f21165k0);
            sb6.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : ", ");
            sb6.append("[\"Applicationbar\",\"Visible\",\"False\"]");
            this.f21165k0 = sb6.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.f21165k0);
            sb7.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : ", ");
            sb7.append("[\"Tbanimation\",\"Visible\",\"True\"]");
            this.f21165k0 = sb7.toString();
            this.Q0.fromJSonString(this.f21155d0, null);
            this.f21160i = this.Q0.getgxTv_SdtSDTLista_Listaid();
            String str8 = this.f21167l0;
            this.f21192y = str8;
            this.f21194z[0] = str8;
            new ldevice_001tokenrestric(this.f28598a, this.f28599b).j(this.f21194z);
            String str9 = this.f21194z[0];
            this.f21192y = str9;
            this.f21167l0 = str9;
            b2.h m11 = b2.a.f5233a.m();
            this.G0 = m11;
            m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f21153b0));
            this.G0.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f21167l0));
            this.G0.b("2", d0.trim(this.f21156e0));
            str = ", ";
            this.G0.b("3", d0.trim(d0.str(this.f21160i, 4, 0)));
            this.G0.b("4", d0.trim(d0.str(this.f21170n, 8, 0)));
            long[] jArr = this.f21186v;
            long j10 = this.f21182t;
            jArr[0] = j10;
            this.G0.b("5", d0.trim(d0.str(j10, 14, 0)));
            this.G0.b("6", d0.trim(this.f21157f0));
            this.f21164k[0] = this.f21162j;
            this.f21194z[0] = this.f21169m0;
            this.O0[0] = this.N0;
            this.N[0] = this.M;
            this.P[0] = this.O;
            b2.h c11 = b2.a.f5233a.c("prconsultadetallelista", this.G0);
            this.H0 = c11;
            if (c11 != null) {
                this.f21182t = d0.lval(c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                this.f21162j = (short) d0.lval(this.H0.k("2"));
                this.f21169m0 = this.H0.k("3");
                this.N0 = new h2.p();
                List<b2.d> list = (List) this.H0.a("4");
                this.I0 = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
                        sdtSDTProducto.entitytosdt(dVar);
                        this.N0.add(sdtSDTProducto);
                    }
                }
                this.M = d0.boolval(this.H0.k("5"));
                this.O = d0.boolval(this.H0.k("6"));
            }
            if (this.N0.size() == 0) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.f21165k0);
                sb8.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : str);
                sb8.append("[\"Tabletotal\",\"Visible\",\"False\"]");
                this.f21165k0 = sb8.toString();
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.f21165k0);
                sb9.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : str);
                sb9.append("[\"Ctllistadesc\",\"Visible\",\"False\"]");
                this.f21165k0 = sb9.toString();
                sb5 = new StringBuilder();
                sb5.append(this.f21165k0);
                sb5.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : str);
                str6 = "[\"Tableagregarcarrito\",\"Visible\",\"False\"]";
            } else {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.f21165k0);
                sb10.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : str);
                sb10.append("[\"Tabletotal\",\"Visible\",\"True\"]");
                this.f21165k0 = sb10.toString();
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.f21165k0);
                sb11.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : str);
                sb11.append("[\"Ctllistadesc\",\"Visible\",\"True\"]");
                this.f21165k0 = sb11.toString();
                sb5 = new StringBuilder();
                sb5.append(this.f21165k0);
                sb5.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : str);
                str6 = "[\"Tableagregarcarrito\",\"Visible\",\"True\"]";
            }
            sb5.append(str6);
            this.f21165k0 = sb5.toString();
            i();
            if (this.Q) {
                this.Q = true;
                j();
            }
            if (this.K) {
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.f21165k0);
                sb12.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : str);
                sb12.append("[\"Componentecronometro\",\"Object\",\"sd:compcronometro\"]");
                this.f21165k0 = sb12.toString();
            }
            StringBuilder sb13 = new StringBuilder();
            sb13.append(this.f21165k0);
            sb13.append(d0.strcmp(this.f21165k0, "") == 0 ? "" : str);
            sb13.append("[\"Tbanimation\",\"Visible\",\"False\"]");
            this.f21165k0 = sb13.toString();
            this.K0.setObject(this.f21190x + "gxvar_Sdtproductos", this.N0);
            this.K0.setObject(this.f21190x + "gxvar_Sdtlista", this.Q0);
            this.K0.c(this.f21190x + "gxvar_Menuseccion", this.f21163j0);
            this.K0.c(this.f21190x + "gxvar_Tiempoejecucion", d0.str(this.f21184u, 10, 0));
            this.K0.c(this.f21190x + "gxvar_Listaid", d0.str(this.f21160i, 4, 0));
            this.K0.c(this.f21190x + "gxvar_Listaenvioexpres", d0.booltostr(this.M));
            this.K0.c(this.f21190x + "gxvar_Msgv", this.f21169m0);
            this.K0.c(this.f21190x + "gxvar_Carritoid", d0.str(this.f21182t, 14, 0));
            this.K0.c(this.f21190x + "gxvar_Muestramensajetimbres", d0.booltostr(this.R));
            this.K0.c(this.f21190x, "true");
        } else {
            str = ", ";
            this.f21184u = d0.lval(this.K0.b(this.f21190x + "gxvar_Tiempoejecucion"));
            this.f21163j0 = this.K0.b(this.f21190x + "gxvar_Menuseccion");
            this.Q0 = (SdtSDTLista) this.K0.getObject(this.f21190x + "gxvar_Sdtlista");
            b2.b bVar = this.K0;
            this.f21160i = (short) d0.lval(bVar.b(this.f21190x + "gxvar_Listaid"));
            this.M = d0.boolval(this.K0.b(this.f21190x + "gxvar_Listaenvioexpres"));
            this.N0 = (h2.p) this.K0.getObject(this.f21190x + "gxvar_Sdtproductos");
            this.f21169m0 = this.K0.b(this.f21190x + "gxvar_Msgv");
            this.f21182t = d0.lval(this.K0.b(this.f21190x + "gxvar_Carritoid"));
            this.R = d0.boolval(this.K0.b(this.f21190x + "gxvar_Muestramensajetimbres"));
        }
        int i10 = 1;
        while (true) {
            this.f21174p = i10;
            if (this.f21174p > this.N0.size()) {
                break;
            }
            h2.p pVar = this.N0;
            pVar.D((SdtSDTProducto) pVar.elementAt(this.f21174p - 1));
            if (this.J) {
                this.S = ((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Isartresurtidoautomatico();
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.f21171n0);
                sb14.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                sb14.append("[\"Tbartnodisponible\",\"Visible\",\"");
                sb14.append(d0.encodeJSON(d0.booltostr(this.S)));
                sb14.append("\"]");
                this.f21171n0 = sb14.toString();
                this.T = !this.S;
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.f21171n0);
                sb15.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                sb15.append("[\"Ctlimagelistacarrito\",\"Visible\",\"");
                sb15.append(d0.encodeJSON(d0.booltostr(this.T)));
                sb15.append("\"]");
                this.f21171n0 = sb15.toString();
                this.U = !this.S;
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.f21171n0);
                sb16.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                sb16.append("[\"Tbspace1\",\"Visible\",\"");
                sb16.append(d0.encodeJSON(d0.booltostr(this.U)));
                sb16.append("\"]");
                this.f21171n0 = sb16.toString();
                this.V = !this.S;
                StringBuilder sb17 = new StringBuilder();
                sb17.append(this.f21171n0);
                sb17.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                sb17.append("[\"Tbartdetails\",\"Visible\",\"");
                sb17.append(d0.encodeJSON(d0.booltostr(this.V)));
                sb17.append("\"]");
                this.f21171n0 = sb17.toString();
                StringBuilder sb18 = new StringBuilder();
                sb18.append(this.f21171n0);
                sb18.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                sb18.append("[\"Ctlmsgarticuloresurtido\",\"Class\",\"");
                sb18.append(d0.encodeJSON(this.f21159h0));
                sb18.append("\"]");
                this.f21171n0 = sb18.toString();
            }
            this.W = (d0.strcmp("", ((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Imgenvioexpres()) == 0 || ((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Ismedicamentocontrolado()) ? false : true;
            StringBuilder sb19 = new StringBuilder();
            sb19.append(this.f21171n0);
            sb19.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
            sb19.append("[\"Ctlimgenvioexpres\",\"Visible\",\"");
            sb19.append(d0.encodeJSON(d0.booltostr(this.W)));
            sb19.append("\"]");
            this.f21171n0 = sb19.toString();
            this.X = d0.strcmp(((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Departamentodescripcion(), "") != 0;
            StringBuilder sb20 = new StringBuilder();
            sb20.append(this.f21171n0);
            sb20.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
            sb20.append("[\"Ctlproductodesc1\",\"Visible\",\"");
            sb20.append(d0.encodeJSON(d0.booltostr(this.X)));
            sb20.append("\"]");
            this.f21171n0 = sb20.toString();
            this.Y = d0.strcmp("", ((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Oferta()) != 0;
            StringBuilder sb21 = new StringBuilder();
            sb21.append(this.f21171n0);
            sb21.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
            sb21.append("[\"Ctloferta\",\"Visible\",\"");
            sb21.append(d0.encodeJSON(d0.booltostr(this.Y)));
            sb21.append("\"]");
            this.f21171n0 = sb21.toString();
            this.Z = this.I && ((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Ismedicamentocontrolado();
            StringBuilder sb22 = new StringBuilder();
            sb22.append(this.f21171n0);
            sb22.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
            sb22.append("[\"Ctlimgmedcontrol\",\"Visible\",\"");
            sb22.append(d0.encodeJSON(d0.booltostr(this.Z)));
            sb22.append("\"]");
            this.f21171n0 = sb22.toString();
            if (((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Artgranel()) {
                sb2 = new StringBuilder();
                sb2.append(this.f21171n0);
            } else if (((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Enableobservaciones()) {
                sb2 = new StringBuilder();
                sb2.append(this.f21171n0);
            } else {
                sb2 = new StringBuilder();
                sb2.append(this.f21171n0);
                sb2.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                str2 = "[\"Tableobsgral\",\"Visible\",\"False\"]";
                sb2.append(str2);
                this.f21171n0 = sb2.toString();
                if (((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
                    sb3 = new StringBuilder();
                    sb3.append(this.f21171n0);
                    sb3.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                    str4 = "[\"Tbl_cambiounidad\",\"Visible\",\"True\"]";
                } else {
                    sb3 = new StringBuilder();
                    sb3.append(this.f21171n0);
                    sb3.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                    str4 = "[\"Tbl_cambiounidad\",\"Visible\",\"False\"]";
                }
                sb3.append(str4);
                this.f21171n0 = sb3.toString();
                StringBuilder sb23 = new StringBuilder();
                sb23.append(this.f21171n0);
                sb23.append(d0.strcmp(this.f21171n0, "") != 0 ? "" : str);
                sb23.append("[\"Ctlpromociontimbres\",\"Class\",\"");
                sb23.append(d0.encodeJSON(this.f21158g0));
                sb23.append("\"]");
                this.f21171n0 = sb23.toString();
                if (d0.strcmp(this.f21157f0, "LC") != 0) {
                    this.A = "AttCantidadEngrid_LaComer";
                    StringBuilder sb24 = new StringBuilder();
                    sb24.append(this.f21171n0);
                    sb24.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                    sb24.append("[\"Ctlcantidadtxt\",\"Class\",\"");
                    sb24.append(d0.encodeJSON(this.A));
                    sb24.append("\"]");
                    this.f21171n0 = sb24.toString();
                    this.B = "AttCantidadEngrid_LaComer";
                    sb4 = new StringBuilder();
                    sb4.append(this.f21171n0);
                    sb4.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                    sb4.append("[\"Ctlunidadmostrar\",\"Class\",\"");
                    str5 = this.B;
                } else if (d0.strcmp(this.f21157f0, "F") == 0) {
                    this.C = "AttCantidadEngrid_Fresko";
                    StringBuilder sb25 = new StringBuilder();
                    sb25.append(this.f21171n0);
                    sb25.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                    sb25.append("[\"Ctlcantidadtxt\",\"Class\",\"");
                    sb25.append(d0.encodeJSON(this.C));
                    sb25.append("\"]");
                    this.f21171n0 = sb25.toString();
                    this.D = "AttCantidadEngrid_Fresko";
                    sb4 = new StringBuilder();
                    sb4.append(this.f21171n0);
                    sb4.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                    sb4.append("[\"Ctlunidadmostrar\",\"Class\",\"");
                    str5 = this.D;
                } else if (d0.strcmp(this.f21157f0, "CM") == 0) {
                    this.E = "AttCantidadEngrid_City";
                    StringBuilder sb26 = new StringBuilder();
                    sb26.append(this.f21171n0);
                    sb26.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                    sb26.append("[\"Ctlcantidadtxt\",\"Class\",\"");
                    sb26.append(d0.encodeJSON(this.E));
                    sb26.append("\"]");
                    this.f21171n0 = sb26.toString();
                    this.F = "AttCantidadEngrid_City";
                    sb4 = new StringBuilder();
                    sb4.append(this.f21171n0);
                    sb4.append(d0.strcmp(this.f21171n0, "") == 0 ? "" : str);
                    sb4.append("[\"Ctlunidadmostrar\",\"Class\",\"");
                    str5 = this.F;
                } else {
                    String str10 = "[" + this.f21171n0 + "]";
                    this.f21171n0 = str10;
                    this.L0.l(str10, 0);
                    this.f21171n0 = "";
                    i10 = this.f21174p + 1;
                }
                sb4.append(d0.encodeJSON(str5));
                sb4.append("\"]");
                this.f21171n0 = sb4.toString();
                String str102 = "[" + this.f21171n0 + "]";
                this.f21171n0 = str102;
                this.L0.l(str102, 0);
                this.f21171n0 = "";
                i10 = this.f21174p + 1;
            }
            sb2.append(str3);
            str2 = "[\"Tableobsgral\",\"Visible\",\"True\"]";
            sb2.append(str2);
            this.f21171n0 = sb2.toString();
            if (((SdtSDTProducto) this.N0.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
            }
            sb3.append(str4);
            this.f21171n0 = sb3.toString();
            StringBuilder sb232 = new StringBuilder();
            sb232.append(this.f21171n0);
            sb232.append(d0.strcmp(this.f21171n0, "") != 0 ? "" : str);
            sb232.append("[\"Ctlpromociontimbres\",\"Class\",\"");
            sb232.append(d0.encodeJSON(this.f21158g0));
            sb232.append("\"]");
            this.f21171n0 = sb232.toString();
            if (d0.strcmp(this.f21157f0, "LC") != 0) {
            }
            sb4.append(d0.encodeJSON(str5));
            sb4.append("\"]");
            this.f21171n0 = sb4.toString();
            String str1022 = "[" + this.f21171n0 + "]";
            this.f21171n0 = str1022;
            this.L0.l(str1022, 0);
            this.f21171n0 = "";
            i10 = this.f21174p + 1;
        }
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Gxprops_sdtproductos(this.L0.Z(false));
        this.L0.clear();
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Sdtproductos(this.N0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Sdtsugerenciabusqueda(this.P0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Sdtlistaarticulotimbres(this.M0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Totalarticulos(this.f21176q);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Sucursalnombre(this.f21173o0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Flechaseleccion(this.C0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Flechaseleccion_gxi(this.f21175p0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Importetotal(this.f21188w);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Titulo(this.f21177q0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Sdtlista(this.Q0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Timeragregado(this.f21178r);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Campobusqueda(this.f21179r0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Mensajetitulo(this.f21181s0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Mensajedescripcion(this.f21183t0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Monedero(this.f21185u0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Timbresrestantes(this.f21166l);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Timbrescanjeados(this.f21168m);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Articulodescripcion(this.f21187v0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Articulomarca(this.f21189w0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Descripcionmensaje(this.f21191x0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Logo(this.D0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Logo_gxi(this.f21193y0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Msgtexto(this.f21152a0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Iconocierraaviso(this.E0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Iconocierraaviso_gxi(this.f21195z0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Iconocancelacion(this.F0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Iconocancelacion_gxi(this.A0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Timercarrito(this.f21180s);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Carritoartobs(this.B0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Menuseccion(this.f21163j0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Formatoseleccionado(this.f21157f0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Pgmname(this.G);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Sucursalid(this.f21170n);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Stringclieid(this.f21156e0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Listaid(this.f21160i);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Autbinw(this.f21153b0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Carritoid(this.f21182t);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Existemonedero(this.L);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Tiempoejecucion(this.f21184u);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Msgv(this.f21169m0);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Listaenvioexpres(this.M);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Muestramensajetimbres(this.R);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Time(this.H);
        this.R0.setgxTv_SdtSDListaDetalle_Level_DetailSdt_Gxdynprop("[ " + this.f21165k0 + " ]");
        this.f21165k0 = "";
        j();
    }
}
