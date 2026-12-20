package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;
import java.util.List;

/* loaded from: classes3.dex */
public final class obtenersucursalcercana extends y implements b2.g {
    private boolean[] A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private b2.h G;
    private b2.h H;
    private List I;
    private int[] J;
    private long[] K;
    private h2.p L;
    private h2.p[] M;
    private h2.p N;
    private SdtSDTSucursales_SDTSucursalesItem O;
    private SdtSDTSucursales_SDTSucursalesItem P;

    /* renamed from: i, reason: collision with root package name */
    private short f19250i;

    /* renamed from: j, reason: collision with root package name */
    private short f19251j;

    /* renamed from: k, reason: collision with root package name */
    private int f19252k;

    /* renamed from: l, reason: collision with root package name */
    private int f19253l;

    /* renamed from: m, reason: collision with root package name */
    private long f19254m;

    /* renamed from: n, reason: collision with root package name */
    private BigDecimal f19255n;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal f19256o;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal[] f19257p;

    /* renamed from: q, reason: collision with root package name */
    private BigDecimal f19258q;

    /* renamed from: r, reason: collision with root package name */
    private String f19259r;

    /* renamed from: s, reason: collision with root package name */
    private String f19260s;

    /* renamed from: t, reason: collision with root package name */
    private String f19261t;

    /* renamed from: u, reason: collision with root package name */
    private String f19262u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f19263v;

    /* renamed from: w, reason: collision with root package name */
    private String f19264w;

    /* renamed from: x, reason: collision with root package name */
    private String f19265x;

    /* renamed from: y, reason: collision with root package name */
    private String f19266y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f19267z;

    public obtenersucursalcercana(int i10) {
        super(i10, new u0(obtenersucursalcercana.class), "");
    }

    private void k(String str, String str2, String str3, int[] iArr, long[] jArr) {
        this.B = str;
        this.C = str2;
        this.f19259r = str3;
        this.J = iArr;
        this.K = jArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        long[] jArr = {0};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), hVar.k("Localizacion"), new int[]{0}, jArr);
        hVar.b("SucursalId", d0.trim(d0.str(r7[0], 8, 0)));
        hVar.b("SucursalIdVirtual", d0.trim(d0.str(jArr[0], 10, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.J[0] = this.f19252k;
        this.K[0] = this.f19254m;
        h();
        g();
    }

    public void j(String str, String str2, String str3, int[] iArr, long[] jArr) {
        k(str, str2, str3, iArr, jArr);
    }

    public void l() {
        this.f19260s = "";
        this.A = new boolean[1];
        this.D = "";
        this.L = new h2.p(SdtSDTSucursales_SDTSucursalesItem.class, "SDTSucursalesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.M = new h2.p[1];
        BigDecimal bigDecimal = h2.k.f28513a;
        this.f19255n = bigDecimal;
        this.N = new h2.p(SdtSDTSucursales_SDTSucursalesItem.class, "SDTSucursalesItem", "LaComerApp_PerfHorario", this.f28598a);
        this.O = new SdtSDTSucursales_SDTSucursalesItem(this.f28598a, this.f28599b);
        this.E = "";
        this.f19261t = "";
        this.f19262u = "";
        this.f19256o = bigDecimal;
        this.f19257p = new BigDecimal[1];
        this.F = "";
        this.f19263v = new String[1];
        this.P = new SdtSDTSucursales_SDTSucursalesItem(this.f28598a, this.f28599b);
        this.f19258q = bigDecimal;
        this.f19264w = "";
        this.f19265x = "";
        this.f19266y = "";
        this.f19260s = "ObtenerSucursalCercana";
    }

    protected void m() {
        this.A[0] = this.f19267z;
        this.f19263v[0] = this.D;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.B, 0L, false, this.f19260s, this.A, this.f19263v);
        boolean z10 = this.A[0];
        this.f19267z = z10;
        this.D = this.f19263v[0];
        if (z10) {
            b2.h m10 = b2.a.f5233a.m();
            this.G = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.B));
            this.G.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.C));
            this.G.b("2", d0.trim(d0.str(0L, 8, 0)));
            this.G.b("3", d0.trim(""));
            this.G.b("4", d0.trim(d0.str(0L, 1, 0)));
            this.M[0] = this.L;
            b2.h c10 = b2.a.f5233a.c("servobtenersucursales", this.G);
            this.H = c10;
            if (c10 != null) {
                this.L = new h2.p();
                List<b2.d> list = (List) this.H.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.I = list;
                if (list != null) {
                    for (b2.d dVar : list) {
                        SdtSDTSucursales_SDTSucursalesItem sdtSDTSucursales_SDTSucursalesItem = new SdtSDTSucursales_SDTSucursalesItem();
                        sdtSDTSucursales_SDTSucursalesItem.entitytosdt(dVar);
                        this.L.add(sdtSDTSucursales_SDTSucursalesItem);
                    }
                }
            }
            this.f19252k = 0;
            this.f19254m = 0L;
            this.f19255n = h2.k.d(0L);
            this.N.clear();
            this.f19253l = 1;
            while (this.f19253l <= this.L.size()) {
                SdtSDTSucursales_SDTSucursalesItem sdtSDTSucursales_SDTSucursalesItem2 = (SdtSDTSucursales_SDTSucursalesItem) this.L.elementAt(this.f19253l - 1);
                this.O = sdtSDTSucursales_SDTSucursalesItem2;
                if (sdtSDTSucursales_SDTSucursalesItem2.getgxTv_SdtSDTSucursales_SDTSucursalesItem_Serviciolacomer() == 1) {
                    String trim = d0.trim(this.O.getgxTv_SdtSDTSucursales_SDTSucursalesItem_Sucursal());
                    this.E = trim;
                    this.f19250i = (short) d0.len(trim);
                    short strSearch = (short) (d0.strSearch(this.E, ")", 1) + 1);
                    this.f19251j = strSearch;
                    this.f19261t = d0.substring(this.E, strSearch, this.f19250i);
                    this.O.setgxTv_SdtSDTSucursales_SDTSucursalesItem_Sucursal(this.E);
                    this.f19262u = this.f28600c.format(this.O.getgxTv_SdtSDTSucursales_SDTSucursalesItem_Latitud(), "ZZ9.99999999") + "," + this.f28600c.format(this.O.getgxTv_SdtSDTSucursales_SDTSucursalesItem_Longitud(), "ZZ9.99999999");
                    this.f19257p[0] = this.f19256o;
                    this.f19263v[0] = this.F;
                    new locationdistance(this.f28598a, this.f28599b).j(this.f19259r, this.f19262u, this.f19257p, this.f19263v);
                    this.f19256o = this.f19257p[0];
                    this.F = this.f19263v[0];
                    SdtSDTSucursales_SDTSucursalesItem sdtSDTSucursales_SDTSucursalesItem3 = new SdtSDTSucursales_SDTSucursalesItem(this.f28598a, this.f28599b);
                    this.P = sdtSDTSucursales_SDTSucursalesItem3;
                    sdtSDTSucursales_SDTSucursalesItem3.setgxTv_SdtSDTSucursales_SDTSucursalesItem_Succid(this.O.getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succid());
                    this.P.setgxTv_SdtSDTSucursales_SDTSucursalesItem_Succidvirtual(this.O.getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succidvirtual());
                    this.P.setgxTv_SdtSDTSucursales_SDTSucursalesItem_Sucursal(this.E);
                    this.P.setgxTv_SdtSDTSucursales_SDTSucursalesItem_Distancia(this.f19256o);
                    this.N.l(this.P, 0);
                    if (h2.k.a(h2.k.f28513a, this.f19258q) == 0 || h2.k.a(this.f19256o, this.f19258q) < 0) {
                        this.f19252k = (int) this.O.getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succid();
                        this.f19254m = this.O.getgxTv_SdtSDTSucursales_SDTSucursalesItem_Succidvirtual();
                        this.f19258q = this.f19256o;
                    }
                }
                this.f19253l++;
            }
        }
        i();
    }
}
