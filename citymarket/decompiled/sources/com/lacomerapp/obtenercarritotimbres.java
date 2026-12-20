package com.lacomerapp;

import com.google.firebase.crashlytics.internal.common.IdManager;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class obtenercarritotimbres extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19230i;

    /* renamed from: j, reason: collision with root package name */
    private short f19231j;

    /* renamed from: k, reason: collision with root package name */
    private short f19232k;

    /* renamed from: l, reason: collision with root package name */
    private short[] f19233l;

    /* renamed from: m, reason: collision with root package name */
    private short f19234m;

    /* renamed from: n, reason: collision with root package name */
    private int f19235n;

    /* renamed from: o, reason: collision with root package name */
    private int f19236o;

    /* renamed from: p, reason: collision with root package name */
    private long f19237p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f19238q;

    /* renamed from: r, reason: collision with root package name */
    private String f19239r;

    /* renamed from: s, reason: collision with root package name */
    private String f19240s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p f19241t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f19242u;

    /* renamed from: v, reason: collision with root package name */
    private h2.p f19243v;

    /* renamed from: w, reason: collision with root package name */
    private h2.p[] f19244w;

    /* renamed from: x, reason: collision with root package name */
    private SdtSDTListaArticuloTimbres_Item f19245x;

    /* renamed from: y, reason: collision with root package name */
    private SdtTimbresPromocion_Item f19246y;

    public obtenercarritotimbres(int i10) {
        super(i10, new u0(obtenercarritotimbres.class), "");
    }

    private void m(long j10, String[] strArr) {
        this.f19237p = j10;
        this.f19242u = strArr;
        n();
        o();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        l(d0.lval(hVar.k("PedidoId")), strArr);
        hVar.b("Json", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f19238q = false;
        this.f19236o = 1;
        while (this.f19236o <= this.f19241t.size()) {
            SdtTimbresPromocion_Item sdtTimbresPromocion_Item = (SdtTimbresPromocion_Item) this.f19241t.elementAt(this.f19236o - 1);
            this.f19246y = sdtTimbresPromocion_Item;
            if (sdtTimbresPromocion_Item.getgxTv_SdtTimbresPromocion_Item_Promocion() == this.f19230i) {
                SdtTimbresPromocion_Item sdtTimbresPromocion_Item2 = this.f19246y;
                sdtTimbresPromocion_Item2.setgxTv_SdtTimbresPromocion_Item_Timbres((short) (sdtTimbresPromocion_Item2.getgxTv_SdtTimbresPromocion_Item_Timbres() + this.f19234m));
                return;
            }
            this.f19236o++;
        }
    }

    public void j() {
        this.f19238q = false;
        SdtTimbresPromocion_Item sdtTimbresPromocion_Item = new SdtTimbresPromocion_Item(this.f28598a, this.f28599b);
        this.f19246y = sdtTimbresPromocion_Item;
        sdtTimbresPromocion_Item.setgxTv_SdtTimbresPromocion_Item_Promocion((byte) this.f19230i);
        this.f19246y.setgxTv_SdtTimbresPromocion_Item_Timbres(this.f19234m);
        this.f19241t.l(this.f19246y, 0);
    }

    protected void k() {
        this.f19242u[0] = this.f19239r;
        h();
        g();
    }

    public void l(long j10, String[] strArr) {
        m(j10, strArr);
    }

    public void n() {
        this.f19239r = "";
        this.f19240s = "";
        this.f19243v = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.f19244w = new h2.p[1];
        this.f19233l = new short[1];
        this.f19245x = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
        this.f19241t = new h2.p(SdtTimbresPromocion_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.f19246y = new SdtTimbresPromocion_Item(this.f28598a, this.f28599b);
    }

    protected void o() {
        this.f19230i = (short) 0;
        this.f19231j = (short) 0;
        this.f19244w[0] = this.f19243v;
        this.f19233l[0] = this.f19232k;
        new servobtenerarticulotimbresdetalleoffline(this.f28598a, this.f28599b).k(this.f19237p, "", (short) 0, false, false, "LC", "Consulta", (short) 0, (short) 0, h2.k.f(IdManager.DEFAULT_VERSION_NAME), h2.k.f(IdManager.DEFAULT_VERSION_NAME), h2.k.f(IdManager.DEFAULT_VERSION_NAME), this.f19240s, this.f19244w, this.f19233l);
        h2.p pVar = this.f19244w[0];
        this.f19243v = pVar;
        this.f19232k = this.f19233l[0];
        pVar.U("Casilla");
        this.f19235n = 1;
        while (this.f19235n <= this.f19243v.size()) {
            SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item = (SdtSDTListaArticuloTimbres_Item) this.f19243v.elementAt(this.f19235n - 1);
            this.f19245x = sdtSDTListaArticuloTimbres_Item;
            this.f19231j = sdtSDTListaArticuloTimbres_Item.getgxTv_SdtSDTListaArticuloTimbres_Item_Casilla();
            this.f19234m = this.f19245x.getgxTv_SdtSDTListaArticuloTimbres_Item_Timbres();
            short s10 = this.f19231j;
            if (s10 != this.f19230i) {
                this.f19230i = s10;
                j();
                if (this.f19238q) {
                    this.f19238q = true;
                    break;
                }
                this.f19235n++;
            } else {
                i();
                if (this.f19238q) {
                    this.f19238q = true;
                    break;
                }
                this.f19235n++;
            }
        }
        this.f19239r = this.f19241t.Z(false);
        k();
    }
}
