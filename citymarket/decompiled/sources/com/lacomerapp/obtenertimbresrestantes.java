package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class obtenertimbresrestantes extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19268i;

    /* renamed from: j, reason: collision with root package name */
    private short f19269j;

    /* renamed from: k, reason: collision with root package name */
    private short f19270k;

    /* renamed from: l, reason: collision with root package name */
    private int f19271l;

    /* renamed from: m, reason: collision with root package name */
    private int f19272m;

    /* renamed from: n, reason: collision with root package name */
    private int f19273n;

    /* renamed from: o, reason: collision with root package name */
    private String f19274o;

    /* renamed from: p, reason: collision with root package name */
    private String f19275p;

    /* renamed from: q, reason: collision with root package name */
    private String f19276q;

    /* renamed from: r, reason: collision with root package name */
    private short[] f19277r;

    /* renamed from: s, reason: collision with root package name */
    private h2.p f19278s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p f19279t;

    /* renamed from: u, reason: collision with root package name */
    private SdtClienteMonedero f19280u;

    /* renamed from: v, reason: collision with root package name */
    private SdtClienteMonedero_Promocion f19281v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDTArticuloTimbres_ArticuloItem f19282w;

    /* renamed from: x, reason: collision with root package name */
    private SdtTimbresPromocion_Item f19283x;

    public obtenertimbresrestantes(int i10) {
        super(i10, new u0(obtenertimbresrestantes.class), "");
    }

    private void k(String str, String str2, String str3, SdtClienteMonedero sdtClienteMonedero, short[] sArr) {
        this.f19274o = str;
        this.f19275p = str2;
        this.f19276q = str3;
        this.f19280u = sdtClienteMonedero;
        this.f19277r = sArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtClienteMonedero sdtClienteMonedero = new SdtClienteMonedero();
        short[] sArr = {0};
        String k10 = hVar.k("CodigoBarras");
        String k11 = hVar.k("ArticulosTimbresJson");
        String k12 = hVar.k("TimbresJson");
        b2.d dVar = (b2.d) hVar.a("ClienteMonedero");
        if (dVar != null) {
            sdtClienteMonedero.entitytosdt(dVar);
        }
        j(k10, k11, k12, sdtClienteMonedero, sArr);
        hVar.b("TimbresRestantes", d0.trim(d0.str(sArr[0], 4, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19277r[0] = this.f19268i;
        h();
        g();
    }

    public void j(String str, String str2, String str3, SdtClienteMonedero sdtClienteMonedero, short[] sArr) {
        k(str, str2, str3, sdtClienteMonedero, sArr);
    }

    public void l() {
        this.f19279t = new h2.p(SdtTimbresPromocion_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.f19278s = new h2.p(SdtSDTArticuloTimbres_ArticuloItem.class, "ArticuloItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19282w = new SdtSDTArticuloTimbres_ArticuloItem(this.f28598a, this.f28599b);
        this.f19283x = new SdtTimbresPromocion_Item(this.f28598a, this.f28599b);
        this.f19281v = new SdtClienteMonedero_Promocion(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f19279t.H(this.f19276q, null);
        this.f19278s.H(this.f19275p, null);
        this.f19271l = 1;
        while (true) {
            if (this.f19271l > this.f19278s.size()) {
                break;
            }
            SdtSDTArticuloTimbres_ArticuloItem sdtSDTArticuloTimbres_ArticuloItem = (SdtSDTArticuloTimbres_ArticuloItem) this.f19278s.elementAt(this.f19271l - 1);
            this.f19282w = sdtSDTArticuloTimbres_ArticuloItem;
            if (d0.strcmp(sdtSDTArticuloTimbres_ArticuloItem.getgxTv_SdtSDTArticuloTimbres_ArticuloItem_Codigobarras(), this.f19274o) == 0) {
                this.f19269j = this.f19282w.getgxTv_SdtSDTArticuloTimbres_ArticuloItem_Casilla();
                break;
            }
            this.f19271l++;
        }
        this.f19272m = 1;
        while (true) {
            if (this.f19272m > this.f19279t.size()) {
                break;
            }
            SdtTimbresPromocion_Item sdtTimbresPromocion_Item = (SdtTimbresPromocion_Item) this.f19279t.elementAt(this.f19272m - 1);
            this.f19283x = sdtTimbresPromocion_Item;
            if (sdtTimbresPromocion_Item.getgxTv_SdtTimbresPromocion_Item_Promocion() == this.f19269j) {
                this.f19270k = this.f19283x.getgxTv_SdtTimbresPromocion_Item_Timbres();
                break;
            }
            this.f19272m++;
        }
        this.f19273n = 1;
        while (true) {
            if (this.f19273n > this.f19280u.getgxTv_SdtClienteMonedero_Promociones().size()) {
                break;
            }
            SdtClienteMonedero_Promocion sdtClienteMonedero_Promocion = (SdtClienteMonedero_Promocion) this.f19280u.getgxTv_SdtClienteMonedero_Promociones().elementAt(this.f19273n - 1);
            this.f19281v = sdtClienteMonedero_Promocion;
            if (sdtClienteMonedero_Promocion.getgxTv_SdtClienteMonedero_Promocion_Promocionid() == this.f19269j) {
                this.f19268i = (short) (this.f19281v.getgxTv_SdtClienteMonedero_Promocion_Timbres() - this.f19270k);
                break;
            }
            this.f19273n++;
        }
        i();
    }
}
