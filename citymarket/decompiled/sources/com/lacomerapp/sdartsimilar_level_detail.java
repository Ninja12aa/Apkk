package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdartsimilar_level_detail extends y implements b2.g {
    private boolean A;
    private boolean B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private b2.h K;
    private b2.h L;
    private List M;
    private SdtSDArtSimilar_Level_DetailSdt[] N;
    private b2.b O;
    private b0 P;
    private h2.p Q;
    private h2.p R;
    private h2.p[] S;
    private SdtSDArtSimilar_Level_DetailSdt T;

    /* renamed from: i, reason: collision with root package name */
    private short f20512i;

    /* renamed from: j, reason: collision with root package name */
    private short[] f20513j;

    /* renamed from: k, reason: collision with root package name */
    private int f20514k;

    /* renamed from: l, reason: collision with root package name */
    private int f20515l;

    /* renamed from: m, reason: collision with root package name */
    private int f20516m;

    /* renamed from: n, reason: collision with root package name */
    private long f20517n;

    /* renamed from: o, reason: collision with root package name */
    private long f20518o;

    /* renamed from: p, reason: collision with root package name */
    private long f20519p;

    /* renamed from: q, reason: collision with root package name */
    private String f20520q;

    /* renamed from: r, reason: collision with root package name */
    private String f20521r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f20522s;

    /* renamed from: t, reason: collision with root package name */
    private String f20523t;

    /* renamed from: u, reason: collision with root package name */
    private String f20524u;

    /* renamed from: v, reason: collision with root package name */
    private String f20525v;

    /* renamed from: w, reason: collision with root package name */
    private String f20526w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f20527x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f20528y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f20529z;

    public sdartsimilar_level_detail(int i10) {
        super(i10, new u0(sdartsimilar_level_detail.class), "");
    }

    private void k(long j10, int i10, long j11, long j12, String str, String str2, String str3, int i11, SdtSDArtSimilar_Level_DetailSdt[] sdtSDArtSimilar_Level_DetailSdtArr) {
        this.f20517n = j10;
        this.f20514k = i10;
        this.f20518o = j11;
        this.f20519p = j12;
        this.D = str;
        this.E = str2;
        this.F = str3;
        this.f20515l = i11;
        this.N = sdtSDArtSimilar_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDArtSimilar_Level_DetailSdt[] sdtSDArtSimilar_Level_DetailSdtArr = {new SdtSDArtSimilar_Level_DetailSdt()};
        j(d0.lval(hVar.k("ClienteId")), (int) d0.lval(hVar.k("SucursalId")), d0.lval(hVar.k("PedidoId")), d0.lval(hVar.k("CarritoId")), hVar.k("Artean"), hVar.k("Formato"), hVar.k("AutBinW"), (int) d0.lval(hVar.k("gxid")), sdtSDArtSimilar_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDArtSimilar_Level_Detail", null);
        SdtSDArtSimilar_Level_DetailSdt sdtSDArtSimilar_Level_DetailSdt = sdtSDArtSimilar_Level_DetailSdtArr[0];
        if (sdtSDArtSimilar_Level_DetailSdt != null) {
            sdtSDArtSimilar_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.N[0] = this.T;
        h();
        g();
    }

    public void j(long j10, int i10, long j11, long j12, String str, String str2, String str3, int i11, SdtSDArtSimilar_Level_DetailSdt[] sdtSDArtSimilar_Level_DetailSdtArr) {
        k(j10, i10, j11, j12, str, str2, str3, i11, sdtSDArtSimilar_Level_DetailSdtArr);
    }

    public void l() {
        this.T = new SdtSDArtSimilar_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20520q = "";
        this.O = b2.a.f5233a.k();
        this.Q = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.R = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.G = "";
        this.f20513j = new short[1];
        this.f20521r = "";
        this.f20522s = new String[1];
        this.S = new h2.p[1];
        this.H = "";
        this.f20523t = "";
        this.C = "";
        this.f20524u = "";
        this.f20525v = "";
        this.f20526w = "";
        this.P = new b0(String.class, "internal", "");
        this.J = "";
        this.I = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x04d6, code lost:
    
        r9 = ", ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0514, code lost:
    
        if (h2.d0.strcmp(r10.H, "") == 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0263, code lost:
    
        r8 = ", ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02da, code lost:
    
        if (h2.d0.strcmp(r10.H, "") == 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x025f, code lost:
    
        if (h2.d0.strcmp(r10.H, "") == 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0261, code lost:
    
        r8 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x04d2, code lost:
    
        if (h2.d0.strcmp(r10.H, "") == 0) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x04d4, code lost:
    
        r9 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05ff  */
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
        String str5 = "gxid_" + d0.str(this.f20515l, 8, 0);
        this.f20520q = str5;
        if (d0.strcmp(this.O.b(str5), "") == 0) {
            this.O.setObject(this.f20520q + "gxvar_Articulos", this.Q);
            this.O.c(this.f20520q, "true");
        } else {
            this.Q = (h2.p) this.O.getObject(this.f20520q + "gxvar_Articulos");
        }
        if (d0.strcmp("", this.D) != 0) {
            this.R = this.Q;
            b2.h m10 = b2.a.f5233a.m();
            this.K = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.F));
            this.K.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.G));
            this.K.b("2", d0.trim(d0.str(this.f20519p, 14, 0)));
            this.K.b("3", d0.trim(this.E));
            this.K.b("4", d0.trim(this.D));
            this.K.b("5", d0.trim(d0.str(this.f20514k, 10, 0)));
            this.f20513j[0] = this.f20512i;
            this.f20522s[0] = this.f20521r;
            this.S[0] = this.R;
            b2.h c10 = b2.a.f5233a.c("prarticulossimilares", this.K);
            this.L = c10;
            if (c10 != null) {
                this.f20512i = (short) d0.lval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                this.f20521r = this.L.k("2");
                this.R = new h2.p();
                List<b2.d> list = (List) this.L.a("3");
                this.M = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
                        sdtSDTProducto.entitytosdt(dVar);
                        this.R.add(sdtSDTProducto);
                    }
                }
            }
            this.Q = this.R;
        }
        this.f20516m = 1;
        while (this.f20516m <= this.Q.size()) {
            h2.p pVar = this.Q;
            pVar.D((SdtSDTProducto) pVar.elementAt(this.f20516m - 1));
            this.f20527x = !((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.H);
            sb6.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
            sb6.append("[\"Tablabotonagregar\",\"Visible\",\"");
            sb6.append(d0.encodeJSON(d0.booltostr(this.f20527x)));
            sb6.append("\"]");
            this.H = sb6.toString();
            this.f20528y = ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.H);
            sb7.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
            sb7.append("[\"Tablamasmenos\",\"Visible\",\"");
            sb7.append(d0.encodeJSON(d0.booltostr(this.f20528y)));
            sb7.append("\"]");
            this.H = sb7.toString();
            String str6 = "[\"Tablapromocion3\",\"Visible\",\"False\"]";
            if (d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Articulospromocion()) != 0 && d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Preciomostraranterior()) != 0) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.H);
                sb8.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb8.append("[\"Tablapromocion\",\"Visible\",\"True\"]");
                this.H = sb8.toString();
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.H);
                sb9.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb9.append("[\"Tablapromocion2\",\"Visible\",\"False\"]");
                this.H = sb9.toString();
                sb2 = new StringBuilder();
                sb2.append(this.H);
            } else if (d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Articulospromocion()) != 0) {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.H);
                sb10.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb10.append("[\"Tablapromocion\",\"Visible\",\"False\"]");
                this.H = sb10.toString();
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.H);
                sb11.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                sb11.append("[\"Tablapromocion2\",\"Visible\",\"True\"]");
                this.H = sb11.toString();
                sb2 = new StringBuilder();
                sb2.append(this.H);
            } else {
                if (d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Preciomostraranterior()) != 0) {
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(this.H);
                    sb12.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb12.append("[\"Tablapromocion\",\"Visible\",\"False\"]");
                    this.H = sb12.toString();
                    StringBuilder sb13 = new StringBuilder();
                    sb13.append(this.H);
                    sb13.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    sb13.append("[\"Tablapromocion2\",\"Visible\",\"False\"]");
                    this.H = sb13.toString();
                    sb2 = new StringBuilder();
                    sb2.append(this.H);
                    sb2.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                    str6 = "[\"Tablapromocion3\",\"Visible\",\"True\"]";
                    sb2.append(str6);
                    this.H = sb2.toString();
                }
                this.f20523t = d0.trim(((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Productodeslarga());
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.H);
                sb14.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                sb14.append("[\"Tablabotonagregar\",\"Class\",\"");
                sb14.append(d0.encodeJSON(this.f20523t));
                sb14.append("\"]");
                this.H = sb14.toString();
                this.C = ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Atributovalor();
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.H);
                sb15.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                sb15.append("[\"Ctlmuestracantidad\",\"Class\",\"");
                sb15.append(d0.encodeJSON(this.C));
                sb15.append("\"]");
                this.H = sb15.toString();
                this.f20529z = ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.H);
                sb16.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                sb16.append("[\"Tabladatosadicionales\",\"Visible\",\"");
                sb16.append(d0.encodeJSON(d0.booltostr(this.f20529z)));
                sb16.append("\"]");
                this.H = sb16.toString();
                this.A = d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Oferta()) == 0;
                StringBuilder sb17 = new StringBuilder();
                sb17.append(this.H);
                sb17.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                sb17.append("[\"Ctloferta\",\"Visible\",\"");
                sb17.append(d0.encodeJSON(d0.booltostr(this.A)));
                sb17.append("\"]");
                this.H = sb17.toString();
                this.B = d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Imgenvioexpres()) == 0;
                StringBuilder sb18 = new StringBuilder();
                sb18.append(this.H);
                sb18.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                sb18.append("[\"Ctlimgenvioexpres\",\"Visible\",\"");
                sb18.append(d0.encodeJSON(d0.booltostr(this.B)));
                sb18.append("\"]");
                this.H = sb18.toString();
                String str7 = "[\"Ctlobservaciones\",\"Visible\",\"True\"]";
                if (!((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranel() && d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Cantidadtxt()) != 0) {
                    sb3 = new StringBuilder();
                    sb3.append(this.H);
                } else if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Enableobservaciones() || d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Cantidadtxt()) == 0) {
                    sb3 = new StringBuilder();
                    sb3.append(this.H);
                    sb3.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
                    str7 = "[\"Ctlobservaciones\",\"Visible\",\"False\"]";
                    sb3.append(str7);
                    this.H = sb3.toString();
                    if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
                        StringBuilder sb19 = new StringBuilder();
                        sb19.append(this.H);
                        sb19.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        sb19.append("[\"Ctlcarritoartunidadimg\",\"Visible\",\"False\"]");
                        this.H = sb19.toString();
                        sb4 = new StringBuilder();
                        sb4.append(this.H);
                        sb4.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        str3 = "[\"Ctlcarritoartunidadimg\",\"Enabled\",\"False\"]";
                    } else {
                        StringBuilder sb20 = new StringBuilder();
                        sb20.append(this.H);
                        sb20.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        sb20.append("[\"Ctlcarritoartunidadimg\",\"Visible\",\"True\"]");
                        this.H = sb20.toString();
                        sb4 = new StringBuilder();
                        sb4.append(this.H);
                        sb4.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        str3 = "[\"Ctlcarritoartunidadimg\",\"Enabled\",\"True\"]";
                    }
                    sb4.append(str3);
                    this.H = sb4.toString();
                    if (d0.strcmp(this.E, "LC") == 0) {
                        this.f20524u = "TblCuponesNaranja";
                        sb5 = new StringBuilder();
                        sb5.append(this.H);
                        sb5.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        sb5.append("[\"Tablabotonagregar\",\"Class\",\"");
                        str4 = this.f20524u;
                    } else if (d0.strcmp(this.E, "F") == 0) {
                        this.f20525v = "TblCuponesVerde";
                        sb5 = new StringBuilder();
                        sb5.append(this.H);
                        sb5.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        sb5.append("[\"Tablabotonagregar\",\"Class\",\"");
                        str4 = this.f20525v;
                    } else if (d0.strcmp(this.E, "CM") == 0) {
                        this.f20526w = "TblCuponesVino";
                        sb5 = new StringBuilder();
                        sb5.append(this.H);
                        sb5.append(d0.strcmp(this.H, "") == 0 ? "" : ", ");
                        sb5.append("[\"Tablabotonagregar\",\"Class\",\"");
                        str4 = this.f20526w;
                    } else {
                        String str8 = "[" + this.H + "]";
                        this.H = str8;
                        this.P.l(str8, 0);
                        this.H = "";
                        this.f20516m++;
                    }
                    sb5.append(d0.encodeJSON(str4));
                    sb5.append("\"]");
                    this.H = sb5.toString();
                    String str82 = "[" + this.H + "]";
                    this.H = str82;
                    this.P.l(str82, 0);
                    this.H = "";
                    this.f20516m++;
                } else {
                    sb3 = new StringBuilder();
                    sb3.append(this.H);
                }
                sb3.append(str2);
                sb3.append(str7);
                this.H = sb3.toString();
                if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
                }
                sb4.append(str3);
                this.H = sb4.toString();
                if (d0.strcmp(this.E, "LC") == 0) {
                }
                sb5.append(d0.encodeJSON(str4));
                sb5.append("\"]");
                this.H = sb5.toString();
                String str822 = "[" + this.H + "]";
                this.H = str822;
                this.P.l(str822, 0);
                this.H = "";
                this.f20516m++;
            }
            sb2.append(str);
            sb2.append(str6);
            this.H = sb2.toString();
            this.f20523t = d0.trim(((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Productodeslarga());
            StringBuilder sb142 = new StringBuilder();
            sb142.append(this.H);
            sb142.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
            sb142.append("[\"Tablabotonagregar\",\"Class\",\"");
            sb142.append(d0.encodeJSON(this.f20523t));
            sb142.append("\"]");
            this.H = sb142.toString();
            this.C = ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Atributovalor();
            StringBuilder sb152 = new StringBuilder();
            sb152.append(this.H);
            sb152.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
            sb152.append("[\"Ctlmuestracantidad\",\"Class\",\"");
            sb152.append(d0.encodeJSON(this.C));
            sb152.append("\"]");
            this.H = sb152.toString();
            this.f20529z = ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Agregado();
            StringBuilder sb162 = new StringBuilder();
            sb162.append(this.H);
            sb162.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
            sb162.append("[\"Tabladatosadicionales\",\"Visible\",\"");
            sb162.append(d0.encodeJSON(d0.booltostr(this.f20529z)));
            sb162.append("\"]");
            this.H = sb162.toString();
            this.A = d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Oferta()) == 0;
            StringBuilder sb172 = new StringBuilder();
            sb172.append(this.H);
            sb172.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
            sb172.append("[\"Ctloferta\",\"Visible\",\"");
            sb172.append(d0.encodeJSON(d0.booltostr(this.A)));
            sb172.append("\"]");
            this.H = sb172.toString();
            this.B = d0.strcmp("", ((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Imgenvioexpres()) == 0;
            StringBuilder sb182 = new StringBuilder();
            sb182.append(this.H);
            sb182.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
            sb182.append("[\"Ctlimgenvioexpres\",\"Visible\",\"");
            sb182.append(d0.encodeJSON(d0.booltostr(this.B)));
            sb182.append("\"]");
            this.H = sb182.toString();
            String str72 = "[\"Ctlobservaciones\",\"Visible\",\"True\"]";
            if (!((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranel()) {
            }
            if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Enableobservaciones()) {
            }
            sb3 = new StringBuilder();
            sb3.append(this.H);
            sb3.append(d0.strcmp(this.H, "") != 0 ? "" : ", ");
            str72 = "[\"Ctlobservaciones\",\"Visible\",\"False\"]";
            sb3.append(str72);
            this.H = sb3.toString();
            if (((SdtSDTProducto) this.Q.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
            }
            sb4.append(str3);
            this.H = sb4.toString();
            if (d0.strcmp(this.E, "LC") == 0) {
            }
            sb5.append(d0.encodeJSON(str4));
            sb5.append("\"]");
            this.H = sb5.toString();
            String str8222 = "[" + this.H + "]";
            this.H = str8222;
            this.P.l(str8222, 0);
            this.H = "";
            this.f20516m++;
        }
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Gxprops_articulos(this.P.Z(false));
        this.P.clear();
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Articulos(this.Q);
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Iconocerrar(this.J);
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Iconocerrar_gxi(this.I);
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Carritoid(this.f20519p);
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Autbinw(this.F);
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Formato(this.E);
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Clienteid(this.f20517n);
        this.T.setgxTv_SdtSDArtSimilar_Level_DetailSdt_Sucursalid(this.f20514k);
        this.O.setObject(this.f20520q + "gxvar_Articulos", this.Q);
        i();
    }
}
