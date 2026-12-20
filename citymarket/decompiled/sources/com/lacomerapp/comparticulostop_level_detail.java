package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class comparticulostop_level_detail extends y implements b2.g {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private b2.h K;
    private b2.h L;
    private List M;
    private SdtcompArticulosTop_Level_DetailSdt[] N;
    private b2.b O;
    private b0 P;
    private h2.p Q;
    private h2.p[] R;
    private SdtcompArticulosTop_Level_DetailSdt S;

    /* renamed from: i, reason: collision with root package name */
    private short f17820i;

    /* renamed from: j, reason: collision with root package name */
    private int f17821j;

    /* renamed from: k, reason: collision with root package name */
    private int f17822k;

    /* renamed from: l, reason: collision with root package name */
    private int f17823l;

    /* renamed from: m, reason: collision with root package name */
    private long f17824m;

    /* renamed from: n, reason: collision with root package name */
    private long f17825n;

    /* renamed from: o, reason: collision with root package name */
    private long f17826o;

    /* renamed from: p, reason: collision with root package name */
    private String f17827p;

    /* renamed from: q, reason: collision with root package name */
    private String f17828q;

    /* renamed from: r, reason: collision with root package name */
    private String f17829r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f17830s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f17831t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f17832u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f17833v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f17834w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f17835x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f17836y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f17837z;

    public comparticulostop_level_detail(int i10) {
        super(i10, new u0(comparticulostop_level_detail.class), "");
    }

    private void k(long j10, long j11, long j12, int i10, boolean z10, boolean z11, String str, boolean z12, boolean z13, short s10, String str2, String str3, int i11, SdtcompArticulosTop_Level_DetailSdt[] sdtcompArticulosTop_Level_DetailSdtArr) {
        this.f17824m = j10;
        this.f17825n = j11;
        this.f17826o = j12;
        this.f17821j = i10;
        this.f17830s = z10;
        this.f17831t = z11;
        this.E = str;
        this.f17832u = z12;
        this.f17833v = z13;
        this.f17820i = s10;
        this.F = str2;
        this.G = str3;
        this.f17822k = i11;
        this.N = sdtcompArticulosTop_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtcompArticulosTop_Level_DetailSdt[] sdtcompArticulosTop_Level_DetailSdtArr = {new SdtcompArticulosTop_Level_DetailSdt()};
        j(d0.lval(hVar.k("CarritoId")), d0.lval(hVar.k("PedidoId")), d0.lval(hVar.k("ClienteId")), (int) d0.lval(hVar.k("SucursalId")), d0.boolval(hVar.k("auxExisteMonedero")), d0.boolval(hVar.k("IsVtaControlada")), hVar.k("Titulo_ArtTop"), d0.boolval(hVar.k("EnvioExpres")), d0.boolval(hVar.k("EsCarritoVacio")), (short) d0.lval(hVar.k("TotalArticulosExpres")), hVar.k("Formato"), hVar.k("JsonArtTop"), (int) d0.lval(hVar.k("gxid")), sdtcompArticulosTop_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "compArticulosTop_Level_Detail", null);
        SdtcompArticulosTop_Level_DetailSdt sdtcompArticulosTop_Level_DetailSdt = sdtcompArticulosTop_Level_DetailSdtArr[0];
        if (sdtcompArticulosTop_Level_DetailSdt != null) {
            sdtcompArticulosTop_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.N[0] = this.S;
        h();
        g();
    }

    public void j(long j10, long j11, long j12, int i10, boolean z10, boolean z11, String str, boolean z12, boolean z13, short s10, String str2, String str3, int i11, SdtcompArticulosTop_Level_DetailSdt[] sdtcompArticulosTop_Level_DetailSdtArr) {
        k(j10, j11, j12, i10, z10, z11, str, z12, z13, s10, str2, str3, i11, sdtcompArticulosTop_Level_DetailSdtArr);
    }

    public void l() {
        this.S = new SdtcompArticulosTop_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17827p = "";
        this.O = b2.a.f5233a.k();
        this.Q = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.R = new h2.p[1];
        this.H = "";
        this.f17828q = "";
        this.P = new b0(String.class, "internal", "");
        this.J = "";
        this.I = "";
        this.f17829r = "compArticulosTop";
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0709, code lost:
    
        r6 = ", ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0747, code lost:
    
        if (h2.d0.strcmp(r14.H, "") == 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0514, code lost:
    
        r6 = ", ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x058b, code lost:
    
        if (h2.d0.strcmp(r14.H, "") == 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0231, code lost:
    
        r6 = ", ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0365, code lost:
    
        if (h2.d0.strcmp(r14.H, "") == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x022d, code lost:
    
        if (h2.d0.strcmp(r14.H, "") == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x022f, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0510, code lost:
    
        if (h2.d0.strcmp(r14.H, "") == 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0512, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0705, code lost:
    
        if (h2.d0.strcmp(r14.H, "") == 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0707, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x07b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        StringBuilder sb4;
        String str3;
        StringBuilder sb5;
        String str4;
        String str5 = "gxid_" + d0.str(this.f17822k, 8, 0);
        this.f17827p = str5;
        if (d0.strcmp(this.O.b(str5), "") == 0) {
            this.O.setObject(this.f17827p + "gxvar_Articulos", this.Q);
            this.O.c(this.f17827p, "true");
        } else {
            this.Q = (h2.p) this.O.getObject(this.f17827p + "gxvar_Articulos");
        }
        b2.h m10 = b2.a.f5233a.m();
        this.K = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.G));
        this.K.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(this.f17824m, 14, 0)));
        this.K.b("2", d0.trim(this.F));
        this.R[0] = this.Q;
        b2.h c10 = b2.a.f5233a.c("servicioconsultaarticulotop", this.K);
        this.L = c10;
        if (c10 != null) {
            this.Q = new h2.p();
            List<b2.d> list = (List) this.L.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.M = list;
            if (list != null) {
                for (b2.d dVar : list) {
                    SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
                    sdtSDTProducto.entitytosdt(dVar);
                    this.Q.add(sdtSDTProducto);
                }
            }
        }
        this.f17823l = 1;
        while (this.f17823l <= this.Q.size()) {
            h2.p pVar = this.Q;
            pVar.D((SdtSDTProducto) pVar.elementAt(this.f17823l - 1));
            String str6 = "[\"Ctlmuestracantidadvino\",\"Visible\",\"False\"]";
            if (d0.strcmp(this.F, "LC") == 0) {
                this.f17834w = !((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.H);
                sb6.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb6.append("[\"Tablabotonagregar\",\"Visible\",\"");
                sb6.append(d0.encodeJSON(d0.booltostr(this.f17834w)));
                sb6.append("\"]");
                this.H = sb6.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.H);
                sb7.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb7.append("[\"Tablabotonagregar2\",\"Visible\",\"False\"]");
                this.H = sb7.toString();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.H);
                sb8.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb8.append("[\"Tablabotonagregar3\",\"Visible\",\"False\"]");
                this.H = sb8.toString();
                this.f17835x = ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.H);
                sb9.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb9.append("[\"Tablamasmenos\",\"Visible\",\"");
                sb9.append(d0.encodeJSON(d0.booltostr(this.f17835x)));
                sb9.append("\"]");
                this.H = sb9.toString();
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.H);
                sb10.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb10.append("[\"Ctlmuestracantidad\",\"Visible\",\"True\"]");
                this.H = sb10.toString();
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.H);
                sb11.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb11.append("[\"Ctlmuestracantidadverde\",\"Visible\",\"False\"]");
                this.H = sb11.toString();
                sb2 = new StringBuilder();
                sb2.append(this.H);
            } else if (d0.strcmp(this.F, "F") == 0) {
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.H);
                sb12.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb12.append("[\"Tablabotonagregar\",\"Visible\",\"False\"]");
                this.H = sb12.toString();
                this.f17836y = !((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
                StringBuilder sb13 = new StringBuilder();
                sb13.append(this.H);
                sb13.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb13.append("[\"Tablabotonagregar2\",\"Visible\",\"");
                sb13.append(d0.encodeJSON(d0.booltostr(this.f17836y)));
                sb13.append("\"]");
                this.H = sb13.toString();
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.H);
                sb14.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb14.append("[\"Tablabotonagregar3\",\"Visible\",\"False\"]");
                this.H = sb14.toString();
                this.f17837z = ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.H);
                sb15.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb15.append("[\"Tablamasmenos\",\"Visible\",\"");
                sb15.append(d0.encodeJSON(d0.booltostr(this.f17837z)));
                sb15.append("\"]");
                this.H = sb15.toString();
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.H);
                sb16.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb16.append("[\"Ctlmuestracantidad\",\"Visible\",\"False\"]");
                this.H = sb16.toString();
                StringBuilder sb17 = new StringBuilder();
                sb17.append(this.H);
                sb17.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb17.append("[\"Ctlmuestracantidadverde\",\"Visible\",\"True\"]");
                this.H = sb17.toString();
                sb2 = new StringBuilder();
                sb2.append(this.H);
            } else {
                if (d0.strcmp(this.F, "CM") == 0) {
                    StringBuilder sb18 = new StringBuilder();
                    sb18.append(this.H);
                    sb18.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb18.append("[\"Tablabotonagregar\",\"Visible\",\"False\"]");
                    this.H = sb18.toString();
                    StringBuilder sb19 = new StringBuilder();
                    sb19.append(this.H);
                    sb19.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb19.append("[\"Tablabotonagregar2\",\"Visible\",\"False\"]");
                    this.H = sb19.toString();
                    this.A = !((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
                    StringBuilder sb20 = new StringBuilder();
                    sb20.append(this.H);
                    sb20.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb20.append("[\"Tablabotonagregar3\",\"Visible\",\"");
                    sb20.append(d0.encodeJSON(d0.booltostr(this.A)));
                    sb20.append("\"]");
                    this.H = sb20.toString();
                    this.B = ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
                    StringBuilder sb21 = new StringBuilder();
                    sb21.append(this.H);
                    sb21.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb21.append("[\"Tablamasmenos\",\"Visible\",\"");
                    sb21.append(d0.encodeJSON(d0.booltostr(this.B)));
                    sb21.append("\"]");
                    this.H = sb21.toString();
                    StringBuilder sb22 = new StringBuilder();
                    sb22.append(this.H);
                    sb22.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb22.append("[\"Ctlmuestracantidad\",\"Visible\",\"False\"]");
                    this.H = sb22.toString();
                    StringBuilder sb23 = new StringBuilder();
                    sb23.append(this.H);
                    sb23.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb23.append("[\"Ctlmuestracantidadverde\",\"Visible\",\"False\"]");
                    this.H = sb23.toString();
                    sb2 = new StringBuilder();
                    sb2.append(this.H);
                    sb2.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    str6 = "[\"Ctlmuestracantidadvino\",\"Visible\",\"True\"]";
                    sb2.append(str6);
                    this.H = sb2.toString();
                }
                String str7 = "[\"Tablapromocion3\",\"Visible\",\"False\"]";
                if (d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Articulospromocion()) == 0 && d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Preciomostraranterior()) != 0) {
                    StringBuilder sb24 = new StringBuilder();
                    sb24.append(this.H);
                    sb24.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb24.append("[\"Tablapromocion\",\"Visible\",\"True\"]");
                    this.H = sb24.toString();
                    StringBuilder sb25 = new StringBuilder();
                    sb25.append(this.H);
                    sb25.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb25.append("[\"Tablapromocion2\",\"Visible\",\"False\"]");
                    this.H = sb25.toString();
                    sb3 = new StringBuilder();
                    sb3.append(this.H);
                } else if (d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Articulospromocion()) == 0) {
                    StringBuilder sb26 = new StringBuilder();
                    sb26.append(this.H);
                    sb26.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb26.append("[\"Tablapromocion\",\"Visible\",\"False\"]");
                    this.H = sb26.toString();
                    StringBuilder sb27 = new StringBuilder();
                    sb27.append(this.H);
                    sb27.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb27.append("[\"Tablapromocion2\",\"Visible\",\"True\"]");
                    this.H = sb27.toString();
                    sb3 = new StringBuilder();
                    sb3.append(this.H);
                } else {
                    if (d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Preciomostraranterior()) != 0) {
                        StringBuilder sb28 = new StringBuilder();
                        sb28.append(this.H);
                        sb28.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        sb28.append("[\"Tablapromocion\",\"Visible\",\"False\"]");
                        this.H = sb28.toString();
                        StringBuilder sb29 = new StringBuilder();
                        sb29.append(this.H);
                        sb29.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        sb29.append("[\"Tablapromocion2\",\"Visible\",\"False\"]");
                        this.H = sb29.toString();
                        sb3 = new StringBuilder();
                        sb3.append(this.H);
                        sb3.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        str7 = "[\"Tablapromocion3\",\"Visible\",\"True\"]";
                        sb3.append(str7);
                        this.H = sb3.toString();
                    }
                    this.f17828q = d0.trim(((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Productodeslarga());
                    StringBuilder sb30 = new StringBuilder();
                    sb30.append(this.H);
                    sb30.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                    sb30.append("[\"Tablabotonagregar\",\"Class\",\"");
                    sb30.append(d0.encodeJSON(this.f17828q));
                    sb30.append("\"]");
                    this.H = sb30.toString();
                    this.C = d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Imgenvioexpres()) == 0;
                    StringBuilder sb31 = new StringBuilder();
                    sb31.append(this.H);
                    sb31.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                    sb31.append("[\"Ctlimgenvioexpres\",\"Visible\",\"");
                    sb31.append(d0.encodeJSON(d0.booltostr(this.C)));
                    sb31.append("\"]");
                    this.H = sb31.toString();
                    this.D = !this.f17831t && ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Ismedicamentocontrolado();
                    StringBuilder sb32 = new StringBuilder();
                    sb32.append(this.H);
                    sb32.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                    sb32.append("[\"Ctlimgmedcontrol\",\"Visible\",\"");
                    sb32.append(d0.encodeJSON(d0.booltostr(this.D)));
                    sb32.append("\"]");
                    this.H = sb32.toString();
                    String str8 = "[\"Ctlobservaciones\",\"Visible\",\"True\"]";
                    if (!((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranel() && d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Cantidadtxt()) != 0) {
                        sb4 = new StringBuilder();
                        sb4.append(this.H);
                    } else if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Enableobservaciones() || d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Cantidadtxt()) == 0) {
                        sb4 = new StringBuilder();
                        sb4.append(this.H);
                        sb4.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                        str8 = "[\"Ctlobservaciones\",\"Visible\",\"False\"]";
                        sb4.append(str8);
                        this.H = sb4.toString();
                        if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
                            StringBuilder sb33 = new StringBuilder();
                            sb33.append(this.H);
                            sb33.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                            sb33.append("[\"Ctlcarritoartunidadimg\",\"Visible\",\"False\"]");
                            this.H = sb33.toString();
                            sb5 = new StringBuilder();
                            sb5.append(this.H);
                            sb5.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                            str4 = "[\"Ctlcarritoartunidadimg\",\"Enabled\",\"False\"]";
                        } else {
                            StringBuilder sb34 = new StringBuilder();
                            sb34.append(this.H);
                            sb34.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                            sb34.append("[\"Ctlcarritoartunidadimg\",\"Visible\",\"True\"]");
                            this.H = sb34.toString();
                            sb5 = new StringBuilder();
                            sb5.append(this.H);
                            sb5.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                            str4 = "[\"Ctlcarritoartunidadimg\",\"Enabled\",\"True\"]";
                        }
                        sb5.append(str4);
                        this.H = sb5.toString();
                        String str9 = "[" + this.H + "]";
                        this.H = str9;
                        this.P.l(str9, 0);
                        this.H = "";
                        this.f17823l++;
                    } else {
                        sb4 = new StringBuilder();
                        sb4.append(this.H);
                    }
                    sb4.append(str3);
                    sb4.append(str8);
                    this.H = sb4.toString();
                    if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
                    }
                    sb5.append(str4);
                    this.H = sb5.toString();
                    String str92 = "[" + this.H + "]";
                    this.H = str92;
                    this.P.l(str92, 0);
                    this.H = "";
                    this.f17823l++;
                }
                sb3.append(str2);
                sb3.append(str7);
                this.H = sb3.toString();
                this.f17828q = d0.trim(((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Productodeslarga());
                StringBuilder sb302 = new StringBuilder();
                sb302.append(this.H);
                sb302.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                sb302.append("[\"Tablabotonagregar\",\"Class\",\"");
                sb302.append(d0.encodeJSON(this.f17828q));
                sb302.append("\"]");
                this.H = sb302.toString();
                this.C = d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Imgenvioexpres()) == 0;
                StringBuilder sb312 = new StringBuilder();
                sb312.append(this.H);
                sb312.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                sb312.append("[\"Ctlimgenvioexpres\",\"Visible\",\"");
                sb312.append(d0.encodeJSON(d0.booltostr(this.C)));
                sb312.append("\"]");
                this.H = sb312.toString();
                this.D = !this.f17831t && ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Ismedicamentocontrolado();
                StringBuilder sb322 = new StringBuilder();
                sb322.append(this.H);
                sb322.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                sb322.append("[\"Ctlimgmedcontrol\",\"Visible\",\"");
                sb322.append(d0.encodeJSON(d0.booltostr(this.D)));
                sb322.append("\"]");
                this.H = sb322.toString();
                String str82 = "[\"Ctlobservaciones\",\"Visible\",\"True\"]";
                if (!((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranel()) {
                }
                if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Enableobservaciones()) {
                }
                sb4 = new StringBuilder();
                sb4.append(this.H);
                sb4.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                str82 = "[\"Ctlobservaciones\",\"Visible\",\"False\"]";
                sb4.append(str82);
                this.H = sb4.toString();
                if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
                }
                sb5.append(str4);
                this.H = sb5.toString();
                String str922 = "[" + this.H + "]";
                this.H = str922;
                this.P.l(str922, 0);
                this.H = "";
                this.f17823l++;
            }
            sb2.append(str);
            sb2.append(str6);
            this.H = sb2.toString();
            String str72 = "[\"Tablapromocion3\",\"Visible\",\"False\"]";
            if (d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Articulospromocion()) == 0) {
            }
            if (d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Articulospromocion()) == 0) {
            }
        }
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Gxprops_articulos(this.P.Z(false));
        this.P.clear();
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Articulos(this.Q);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Icono(this.J);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Icono_gxi(this.I);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Carritoid(this.f17824m);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Totalarticulosexpres(this.f17820i);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Formato(this.F);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Clienteid(this.f17826o);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Sucursalid(this.f17821j);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Pedidoid(this.f17825n);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Escarritovacio(this.f17833v);
        this.S.setgxTv_SdtcompArticulosTop_Level_DetailSdt_Pgmname(this.f17829r);
        this.O.setObject(this.f17827p + "gxvar_Articulos", this.Q);
        i();
    }
}
