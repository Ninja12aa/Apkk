package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.lacomerapp.mobile.propiedadofflinebool;
import h2.d0;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class actualizacarritototal extends y implements b2.g {
    private String A;
    private b2.h B;
    private b2.h C;
    private short[] D;
    private BigDecimal[] E;
    private boolean[] F;
    private SdtSDTCarritoTotal G;
    private SdtsdtTokenDevice H;
    private SdtsdtTokenDevice I;
    private SdtsdtTokenDevice[] J;

    /* renamed from: i, reason: collision with root package name */
    private short f17065i;

    /* renamed from: j, reason: collision with root package name */
    private short[] f17066j;

    /* renamed from: k, reason: collision with root package name */
    private short f17067k;

    /* renamed from: l, reason: collision with root package name */
    private short[] f17068l;

    /* renamed from: m, reason: collision with root package name */
    private int f17069m;

    /* renamed from: n, reason: collision with root package name */
    private long f17070n;

    /* renamed from: o, reason: collision with root package name */
    private BigDecimal f17071o;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal[] f17072p;

    /* renamed from: q, reason: collision with root package name */
    private String f17073q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f17074r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f17075s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f17076t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f17077u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f17078v;

    /* renamed from: w, reason: collision with root package name */
    private boolean[] f17079w;

    /* renamed from: x, reason: collision with root package name */
    private String f17080x;

    /* renamed from: y, reason: collision with root package name */
    private String f17081y;

    /* renamed from: z, reason: collision with root package name */
    private String f17082z;

    public actualizacarritototal(int i10) {
        super(i10, new u0(actualizacarritototal.class), "");
    }

    private void k(String str, boolean z10, short[] sArr, BigDecimal[] bigDecimalArr, boolean[] zArr) {
        this.f17081y = str;
        this.f17075s = z10;
        this.D = sArr;
        this.E = bigDecimalArr;
        this.F = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        BigDecimal[] bigDecimalArr = {h2.k.f28513a};
        boolean[] zArr = {false};
        j(hVar.k("AutBinW"), d0.boolval(hVar.k("IsForce")), new short[]{0}, bigDecimalArr, zArr);
        hVar.b("TotalArticulos", d0.trim(d0.str(r7[0], 4, 0)));
        hVar.b("ImporteTotal", d0.trim(d0.str(bigDecimalArr[0], 16, 2)));
        hVar.b("isShow", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.D[0] = this.f17065i;
        this.E[0] = this.f17071o;
        this.F[0] = this.f17076t;
        h();
        g();
    }

    public void j(String str, boolean z10, short[] sArr, BigDecimal[] bigDecimalArr, boolean[] zArr) {
        k(str, z10, sArr, bigDecimalArr, zArr);
    }

    public void l() {
        this.f17071o = h2.k.f28513a;
        this.H = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.I = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.J = new SdtsdtTokenDevice[1];
        this.f17082z = "";
        this.f17073q = "";
        this.f17080x = "";
        this.f17074r = new String[1];
        this.G = new SdtSDTCarritoTotal(this.f28598a, this.f28599b);
        this.A = "";
        this.f17066j = new short[1];
        this.f17072p = new BigDecimal[1];
        this.f17079w = new boolean[1];
        this.f17068l = new short[1];
    }

    protected void m() {
        boolean boolval;
        int i10;
        SdtsdtTokenDevice sdtsdtTokenDevice = this.H;
        this.I = sdtsdtTokenDevice;
        this.J[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f17081y, this.J);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.J[0];
        this.I = sdtsdtTokenDevice2;
        this.H = sdtsdtTokenDevice2;
        this.f17082z = this.f17081y;
        this.f17073q = "CONSULTA_SALDO";
        if (!this.f17075s) {
            this.f17079w[0] = this.f17077u;
            this.f17074r[0] = this.f17080x;
            new ldevicestoreget(this.f28598a, this.f28599b).j(this.f17082z, this.H.getgxTv_SdtsdtTokenDevice_Sucursalid(), this.f17073q, this.f17079w, this.f17074r);
            boolean z10 = this.f17079w[0];
            this.f17077u = z10;
            String str = this.f17074r[0];
            this.f17080x = str;
            if (z10) {
                this.G.fromJSonString(str, null);
                this.f17070n = d0.lval(new SdtClientStorage(this.f28598a, this.f28599b).k("PedidoId"));
                this.f17069m = (int) d0.lval(new SdtClientStorage(this.f28598a, this.f28599b).k("succId"));
                long j10 = this.f17070n;
                if (0 == j10 || j10 != this.H.getgxTv_SdtsdtTokenDevice_Pedidoid() || this.f17070n != this.G.getgxTv_SdtSDTCarritoTotal_Pedidoid() || 0 == this.H.getgxTv_SdtsdtTokenDevice_Pedidoid() || 0 == this.G.getgxTv_SdtSDTCarritoTotal_Pedidoid() || (i10 = this.f17069m) == 0 || i10 != this.H.getgxTv_SdtsdtTokenDevice_Sucursalid() || this.H.getgxTv_SdtsdtTokenDevice_Sucursalid() == 0) {
                    this.f17077u = false;
                }
            }
        }
        if (!this.f17077u || this.f17075s) {
            b2.h m10 = b2.a.f5233a.m();
            this.B = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f17082z));
            this.f17066j[0] = this.f17065i;
            this.f17072p[0] = this.f17071o;
            this.f17079w[0] = this.f17076t;
            this.f17068l[0] = this.f17067k;
            b2.h c10 = b2.a.f5233a.c("servicecarritototalv2", this.B);
            this.C = c10;
            if (c10 != null) {
                this.f17065i = (short) d0.lval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                this.f17071o = h2.k.f(this.C.k("2"));
                this.f17076t = d0.boolval(this.C.k("3"));
                this.f17067k = (short) d0.lval(this.C.k("4"));
            }
            if (this.f17067k == 1) {
                SdtSDTCarritoTotal sdtSDTCarritoTotal = new SdtSDTCarritoTotal(this.f28598a, this.f28599b);
                this.G = sdtSDTCarritoTotal;
                sdtSDTCarritoTotal.setgxTv_SdtSDTCarritoTotal_Isshow(this.f17076t);
                this.G.setgxTv_SdtSDTCarritoTotal_Totalarticulos(this.f17065i);
                this.G.setgxTv_SdtSDTCarritoTotal_Totalcarrito(this.f17071o);
                this.G.setgxTv_SdtSDTCarritoTotal_Pedidoid(this.H.getgxTv_SdtsdtTokenDevice_Pedidoid());
                new ldevicestoreset(this.f28598a, this.f28599b).j(this.f17082z, this.H.getgxTv_SdtsdtTokenDevice_Sucursalid(), this.f17073q, this.G.toJSonString(false, true), (short) 10);
                new SdtClientStorage(this.f28598a, this.f28599b).m("CarritoImporte", d0.trim(d0.str(this.f17071o, 16, 2)));
                new SdtClientStorage(this.f28598a, this.f28599b).m("CarritoImporteTotal", d0.trim(d0.str(this.f17071o, 16, 2)));
                new SdtClientStorage(this.f28598a, this.f28599b).m("CarritoArticulos", d0.trim(d0.str(this.f17065i, 4, 0)));
                new SdtClientStorage(this.f28598a, this.f28599b).m("CarritoArticulosTotal", d0.trim(d0.str(this.f17065i, 4, 0)));
                new SdtClientStorage(this.f28598a, this.f28599b).m("CarritoIsShow", d0.booltostr(this.f17076t));
            }
        } else {
            this.f17071o = h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("CarritoImporte"), ".");
            this.f17065i = (short) d0.lval(new SdtClientStorage(this.f28598a, this.f28599b).k("CarritoArticulos"));
            String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("CarritoIsShow");
            this.A = k10;
            if (d0.strcmp("", k10) == 0) {
                boolean z11 = this.f17076t;
                this.f17078v = z11;
                this.f17079w[0] = z11;
                new propiedadofflinebool(this.f28598a, this.f28599b).j("B_VISUALIZA_TOTAL_ART_APP", this.f17079w);
                boolval = this.f17079w[0];
                this.f17078v = boolval;
            } else {
                boolval = d0.boolval(this.A);
            }
            this.f17076t = boolval;
        }
        i();
    }

    public actualizacarritototal(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
