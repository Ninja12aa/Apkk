package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class sdartsugeridos_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private b2.h C;
    private b2.h D;
    private List E;
    private SdtSDArtSugeridos_Level_DetailSdt[] F;
    private b2.b G;
    private b0 H;
    private h2.p I;
    private h2.p[] J;
    private SdtSDArtSugeridos_Level_DetailSdt K;

    /* renamed from: i, reason: collision with root package name */
    private int f20530i;

    /* renamed from: j, reason: collision with root package name */
    private int f20531j;

    /* renamed from: k, reason: collision with root package name */
    private int f20532k;

    /* renamed from: l, reason: collision with root package name */
    private long f20533l;

    /* renamed from: m, reason: collision with root package name */
    private long f20534m;

    /* renamed from: n, reason: collision with root package name */
    private long f20535n;

    /* renamed from: o, reason: collision with root package name */
    private String f20536o;

    /* renamed from: p, reason: collision with root package name */
    private String f20537p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f20538q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f20539r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f20540s;

    /* renamed from: t, reason: collision with root package name */
    private String f20541t;

    /* renamed from: u, reason: collision with root package name */
    private String f20542u;

    /* renamed from: v, reason: collision with root package name */
    private String f20543v;

    /* renamed from: w, reason: collision with root package name */
    private String f20544w;

    /* renamed from: x, reason: collision with root package name */
    private String f20545x;

    /* renamed from: y, reason: collision with root package name */
    private String f20546y;

    /* renamed from: z, reason: collision with root package name */
    private String f20547z;

    public sdartsugeridos_level_detail(int i10) {
        super(i10, new u0(sdartsugeridos_level_detail.class), "");
    }

    private void k(String str, long j10, int i10, long j11, long j12, String str2, String str3, int i11, SdtSDArtSugeridos_Level_DetailSdt[] sdtSDArtSugeridos_Level_DetailSdtArr) {
        this.f20542u = str;
        this.f20533l = j10;
        this.f20530i = i10;
        this.f20534m = j11;
        this.f20535n = j12;
        this.f20543v = str2;
        this.f20544w = str3;
        this.f20531j = i11;
        this.F = sdtSDArtSugeridos_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDArtSugeridos_Level_DetailSdt[] sdtSDArtSugeridos_Level_DetailSdtArr = {new SdtSDArtSugeridos_Level_DetailSdt()};
        j(hVar.k("SugeridosJson"), d0.lval(hVar.k("ClienteId")), (int) d0.lval(hVar.k("SucursalId")), d0.lval(hVar.k("PedidoId")), d0.lval(hVar.k("CarritoId")), hVar.k("TimbresJson"), hVar.k("Formato"), (int) d0.lval(hVar.k("gxid")), sdtSDArtSugeridos_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDArtSugeridos_Level_Detail", null);
        SdtSDArtSugeridos_Level_DetailSdt sdtSDArtSugeridos_Level_DetailSdt = sdtSDArtSugeridos_Level_DetailSdtArr[0];
        if (sdtSDArtSugeridos_Level_DetailSdt != null) {
            sdtSDArtSugeridos_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.F[0] = this.K;
        h();
        g();
    }

    public void j(String str, long j10, int i10, long j11, long j12, String str2, String str3, int i11, SdtSDArtSugeridos_Level_DetailSdt[] sdtSDArtSugeridos_Level_DetailSdtArr) {
        k(str, j10, i10, j11, j12, str2, str3, i11, sdtSDArtSugeridos_Level_DetailSdtArr);
    }

    public void l() {
        this.K = new SdtSDArtSugeridos_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f20536o = "";
        this.G = b2.a.f5233a.k();
        this.I = new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a);
        this.J = new h2.p[1];
        this.f20545x = "";
        this.f20537p = "";
        this.f20541t = "";
        this.H = new b0(String.class, "internal", "");
        this.A = "";
        this.f20546y = "";
        this.B = "";
        this.f20547z = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x02a1, code lost:
    
        if (h2.d0.strcmp(r10.f20545x, "") == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x02a3, code lost:
    
        r8 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02a5, code lost:
    
        r8 = ", ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x031c, code lost:
    
        if (h2.d0.strcmp(r10.f20545x, "") == 0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f20531j, 8, 0);
        this.f20536o = str3;
        if (d0.strcmp(this.G.b(str3), "") == 0) {
            this.G.setObject(this.f20536o + "gxvar_Articulos", this.I);
            this.G.c(this.f20536o, "true");
        } else {
            this.I = (h2.p) this.G.getObject(this.f20536o + "gxvar_Articulos");
        }
        b2.h m10 = b2.a.f5233a.m();
        this.C = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f20542u));
        this.C.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f20543v));
        this.C.b("2", d0.trim(this.f20544w));
        this.C.b("3", d0.trim(d0.str(this.f20533l, 10, 0)));
        this.C.b("4", d0.trim(d0.str(this.f20530i, 8, 0)));
        this.C.b("5", d0.trim(d0.str(this.f20534m, 10, 0)));
        this.C.b("6", d0.trim(d0.str(this.f20535n, 14, 0)));
        this.J[0] = this.I;
        b2.h c10 = b2.a.f5233a.c("articulossugeridos", this.C);
        this.D = c10;
        if (c10 != null) {
            this.I = new h2.p();
            List<b2.d> list = (List) this.D.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.E = list;
            if (list != null) {
                for (b2.d dVar : list) {
                    SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
                    sdtSDTProducto.entitytosdt(dVar);
                    this.I.add(sdtSDTProducto);
                }
            }
        }
        this.f20532k = 1;
        while (this.f20532k <= this.I.size()) {
            h2.p pVar = this.I;
            pVar.D((SdtSDTProducto) pVar.elementAt(this.f20532k - 1));
            this.f20538q = (d0.strcmp(((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Departamentodescripcion(), "") == 0 || d0.strcmp("", ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Departamentodescripcion()) == 0) ? false : true;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f20545x);
            sb4.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
            sb4.append("[\"Tbdptonombre\",\"Visible\",\"");
            sb4.append(d0.encodeJSON(d0.booltostr(this.f20538q)));
            sb4.append("\"]");
            this.f20545x = sb4.toString();
            this.f20539r = !((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Agregado();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.f20545x);
            sb5.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
            sb5.append("[\"Tablabotonagregar\",\"Visible\",\"");
            sb5.append(d0.encodeJSON(d0.booltostr(this.f20539r)));
            sb5.append("\"]");
            this.f20545x = sb5.toString();
            this.f20540s = ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Agregado();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f20545x);
            sb6.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
            sb6.append("[\"Tablamasmenos\",\"Visible\",\"");
            sb6.append(d0.encodeJSON(d0.booltostr(this.f20540s)));
            sb6.append("\"]");
            this.f20545x = sb6.toString();
            String str4 = "[\"Tablapromocion3\",\"Visible\",\"False\"]";
            if (d0.strcmp("", ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Articulospromocion()) != 0 && d0.strcmp("", ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Preciomostraranterior()) != 0) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(this.f20545x);
                sb7.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                sb7.append("[\"Tablapromocion\",\"Visible\",\"True\"]");
                this.f20545x = sb7.toString();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.f20545x);
                sb8.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                sb8.append("[\"Tablapromocion2\",\"Visible\",\"False\"]");
                this.f20545x = sb8.toString();
                sb2 = new StringBuilder();
                sb2.append(this.f20545x);
            } else if (d0.strcmp("", ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Articulospromocion()) != 0) {
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.f20545x);
                sb9.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                sb9.append("[\"Tablapromocion\",\"Visible\",\"False\"]");
                this.f20545x = sb9.toString();
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.f20545x);
                sb10.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                sb10.append("[\"Tablapromocion2\",\"Visible\",\"True\"]");
                this.f20545x = sb10.toString();
                sb2 = new StringBuilder();
                sb2.append(this.f20545x);
            } else {
                if (d0.strcmp("", ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Preciomostraranterior()) != 0) {
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append(this.f20545x);
                    sb11.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                    sb11.append("[\"Tablapromocion\",\"Visible\",\"False\"]");
                    this.f20545x = sb11.toString();
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(this.f20545x);
                    sb12.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                    sb12.append("[\"Tablapromocion2\",\"Visible\",\"False\"]");
                    this.f20545x = sb12.toString();
                    sb2 = new StringBuilder();
                    sb2.append(this.f20545x);
                    sb2.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                    str4 = "[\"Tablapromocion3\",\"Visible\",\"True\"]";
                    sb2.append(str4);
                    this.f20545x = sb2.toString();
                }
                this.f20537p = d0.trim(((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Productodeslarga());
                StringBuilder sb13 = new StringBuilder();
                sb13.append(this.f20545x);
                sb13.append(d0.strcmp(this.f20545x, "") != 0 ? "" : ", ");
                sb13.append("[\"Tablabotonagregar\",\"Class\",\"");
                sb13.append(d0.encodeJSON(this.f20537p));
                sb13.append("\"]");
                this.f20545x = sb13.toString();
                this.f20541t = ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Atributovalor();
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.f20545x);
                sb14.append(d0.strcmp(this.f20545x, "") != 0 ? "" : ", ");
                sb14.append("[\"Ctlmuestracantidad\",\"Class\",\"");
                sb14.append(d0.encodeJSON(this.f20541t));
                sb14.append("\"]");
                this.f20545x = sb14.toString();
                if (((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(this.f20545x);
                    sb15.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                    sb15.append("[\"Ctlcarritoartunidadimg\",\"Visible\",\"True\"]");
                    this.f20545x = sb15.toString();
                    sb3 = new StringBuilder();
                    sb3.append(this.f20545x);
                    sb3.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                    str2 = "[\"Ctlcarritoartunidadimg\",\"Enabled\",\"True\"]";
                } else {
                    StringBuilder sb16 = new StringBuilder();
                    sb16.append(this.f20545x);
                    sb16.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                    sb16.append("[\"Ctlcarritoartunidadimg\",\"Visible\",\"False\"]");
                    this.f20545x = sb16.toString();
                    sb3 = new StringBuilder();
                    sb3.append(this.f20545x);
                    sb3.append(d0.strcmp(this.f20545x, "") == 0 ? "" : ", ");
                    str2 = "[\"Ctlcarritoartunidadimg\",\"Enabled\",\"False\"]";
                }
                sb3.append(str2);
                this.f20545x = sb3.toString();
                String str5 = "[" + this.f20545x + "]";
                this.f20545x = str5;
                this.H.l(str5, 0);
                this.f20545x = "";
                this.f20532k++;
            }
            sb2.append(str);
            sb2.append(str4);
            this.f20545x = sb2.toString();
            this.f20537p = d0.trim(((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Productodeslarga());
            StringBuilder sb132 = new StringBuilder();
            sb132.append(this.f20545x);
            sb132.append(d0.strcmp(this.f20545x, "") != 0 ? "" : ", ");
            sb132.append("[\"Tablabotonagregar\",\"Class\",\"");
            sb132.append(d0.encodeJSON(this.f20537p));
            sb132.append("\"]");
            this.f20545x = sb132.toString();
            this.f20541t = ((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Atributovalor();
            StringBuilder sb142 = new StringBuilder();
            sb142.append(this.f20545x);
            sb142.append(d0.strcmp(this.f20545x, "") != 0 ? "" : ", ");
            sb142.append("[\"Ctlmuestracantidad\",\"Class\",\"");
            sb142.append(d0.encodeJSON(this.f20541t));
            sb142.append("\"]");
            this.f20545x = sb142.toString();
            if (((SdtSDTProducto) this.I.E()).getgxTv_SdtSDTProducto_Artgranelkg()) {
            }
            sb3.append(str2);
            this.f20545x = sb3.toString();
            String str52 = "[" + this.f20545x + "]";
            this.f20545x = str52;
            this.H.l(str52, 0);
            this.f20545x = "";
            this.f20532k++;
        }
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Gxprops_articulos(this.H.Z(false));
        this.H.clear();
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Articulos(this.I);
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Iconocerrar(this.A);
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Iconocerrar_gxi(this.f20546y);
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Volvermostrar(this.B);
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Volvermostrar_gxi(this.f20547z);
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Carritoid(this.f20535n);
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Formato(this.f20544w);
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Clienteid(this.f20533l);
        this.K.setgxTv_SdtSDArtSugeridos_Level_DetailSdt_Sucursalid(this.f20530i);
        this.G.setObject(this.f20536o + "gxvar_Articulos", this.I);
        i();
    }
}
