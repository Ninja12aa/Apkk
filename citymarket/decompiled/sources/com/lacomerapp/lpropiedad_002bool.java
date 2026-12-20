package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lpropiedad_002bool extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18717i;

    /* renamed from: j, reason: collision with root package name */
    private String f18718j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p[] f18719k;

    /* renamed from: l, reason: collision with root package name */
    private m6.n f18720l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18721m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18722n;

    /* renamed from: o, reason: collision with root package name */
    private b0 f18723o;

    /* renamed from: p, reason: collision with root package name */
    private h2.p f18724p;

    /* renamed from: q, reason: collision with root package name */
    private Sdtsdt_Propiedad_sdt_PropiedadItem f18725q;

    public lpropiedad_002bool(int i10) {
        super(i10, new u0(lpropiedad_002bool.class), "");
    }

    private void k(b0 b0Var, h2.p[] pVarArr) {
        this.f18723o = b0Var;
        this.f18719k = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        b0 b0Var = new b0(String.class, "internal", "");
        h2.p[] pVarArr = {new h2.p(Sdtsdt_Propiedad_sdt_PropiedadItem.class, "sdt_PropiedadItem", "LaComerApp_PerfHorario", this.f28598a)};
        b0Var.fromJSonString(hVar.k("c_ID_PROPIEDAD"));
        j(b0Var, pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                Sdtsdt_Propiedad_sdt_PropiedadItem sdtsdt_Propiedad_sdt_PropiedadItem = (Sdtsdt_Propiedad_sdt_PropiedadItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdt_Propiedad.sdt_PropiedadItem", null, f10);
                sdtsdt_Propiedad_sdt_PropiedadItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("ReturnValue", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18719k[0] = this.f18724p;
        h();
        g();
    }

    public void j(b0 b0Var, h2.p[] pVarArr) {
        k(b0Var, pVarArr);
    }

    public void l() {
        this.f18724p = new h2.p(Sdtsdt_Propiedad_sdt_PropiedadItem.class, "sdt_PropiedadItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18717i = "";
        this.f18721m = new String[]{""};
        this.f18722n = new String[]{""};
        this.f18718j = "";
        this.f18725q = new Sdtsdt_Propiedad_sdt_PropiedadItem(this.f28598a, this.f28599b);
        this.f18720l = new m6.f(this.f28599b, this.f28598a, new g(), new Object[]{new Object[]{this.f18721m, this.f18722n}});
    }

    protected void m() {
        this.f18720l.g(0, new Object[]{new Object[]{this.f18717i, this.f18723o}, new int[]{7}});
        this.f18720l.b(0);
        while (this.f18720l.a(0) != 101) {
            this.f18717i = this.f18721m[0];
            this.f18718j = this.f18722n[0];
            Sdtsdt_Propiedad_sdt_PropiedadItem sdtsdt_Propiedad_sdt_PropiedadItem = new Sdtsdt_Propiedad_sdt_PropiedadItem(this.f28598a, this.f28599b);
            this.f18725q = sdtsdt_Propiedad_sdt_PropiedadItem;
            this.f18724p.l(sdtsdt_Propiedad_sdt_PropiedadItem, 0);
            this.f18725q.setgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Id_propiedad(this.f18717i);
            this.f18725q.setgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Valor(this.f18718j);
            this.f18725q.setgxTv_Sdtsdt_Propiedad_sdt_PropiedadItem_Valorbool(d0.toBoolean((d0.strcmp(this.f18718j, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) == 0 || d0.strcmp(d0.upper(this.f18718j), "TRUE") == 0) ? 1 : 0));
            this.f18720l.e(0);
        }
        this.f18720l.c(0);
        i();
    }
}
