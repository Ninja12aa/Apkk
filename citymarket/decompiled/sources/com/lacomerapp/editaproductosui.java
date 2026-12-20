package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class editaproductosui extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18103i;

    /* renamed from: j, reason: collision with root package name */
    private int f18104j;

    /* renamed from: k, reason: collision with root package name */
    private String f18105k;

    /* renamed from: l, reason: collision with root package name */
    private String f18106l;

    /* renamed from: m, reason: collision with root package name */
    private String f18107m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p[] f18108n;

    /* renamed from: o, reason: collision with root package name */
    private h2.p f18109o;

    /* renamed from: p, reason: collision with root package name */
    private SdtSDTProducto f18110p;

    public editaproductosui(int i10) {
        super(i10, new u0(editaproductosui.class), "");
    }

    private void k(String str, String str2, h2.p[] pVarArr) {
        this.f18105k = str;
        this.f18106l = str2;
        this.f18109o = pVarArr[0];
        this.f18108n = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTProducto.class, "SDTProducto", "LaComerApp_PerfHorario", this.f28598a)};
        String k10 = hVar.k("Modo");
        String k11 = hVar.k("CodigoBarras");
        List<b2.d> list = (List) hVar.a("SDTProductos");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTProducto sdtSDTProducto = new SdtSDTProducto();
                sdtSDTProducto.entitytosdt(dVar);
                pVarArr[0].add(sdtSDTProducto);
            }
        }
        j(k10, k11, pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTProducto sdtSDTProducto2 = (SdtSDTProducto) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTProducto", null, f10);
                sdtSDTProducto2.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTProductos", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18108n[0] = this.f18109o;
        h();
        g();
    }

    public void j(String str, String str2, h2.p[] pVarArr) {
        k(str, str2, pVarArr);
    }

    public void l() {
        this.f18107m = "";
        this.f18110p = new SdtSDTProducto(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f18107m = d0.substring(this.f18105k, 14, 2);
        this.f18104j = 1;
        while (true) {
            if (this.f18104j > this.f18109o.size()) {
                break;
            }
            SdtSDTProducto sdtSDTProducto = (SdtSDTProducto) this.f18109o.elementAt(this.f18104j - 1);
            this.f18110p = sdtSDTProducto;
            if (d0.strcmp(sdtSDTProducto.getgxTv_SdtSDTProducto_Artean(), this.f18106l) != 0) {
                this.f18104j++;
            } else if (d0.strcmp(this.f18105k, "Resta") == 0) {
                short lval = (short) (((short) d0.lval(this.f18110p.getgxTv_SdtSDTProducto_Cantidadtxt())) - 1);
                this.f18103i = lval;
                this.f18110p.setgxTv_SdtSDTProducto_Cantidadtxt(d0.trim(d0.str(lval, 4, 0)));
            } else {
                this.f18110p.setgxTv_SdtSDTProducto_Cantidadtxt("");
                this.f18110p.setgxTv_SdtSDTProducto_Cantidadtxtverde("");
                this.f18110p.setgxTv_SdtSDTProducto_Cantidadtxtvino("");
                this.f18103i = (short) (((short) h2.k.b(this.f18110p.getgxTv_SdtSDTProducto_Carritoartcantidad())) - 1);
                if (d0.strcmp(this.f18107m, "LC") == 0) {
                    this.f18110p.setgxTv_SdtSDTProducto_Cantidadtxt(d0.trim(d0.str(this.f18103i, 4, 0)));
                } else if (d0.strcmp(this.f18107m, "F") == 0) {
                    this.f18110p.setgxTv_SdtSDTProducto_Cantidadtxtverde(d0.trim(d0.str(this.f18103i, 4, 0)));
                } else if (d0.strcmp(this.f18107m, "CM") == 0) {
                    this.f18110p.setgxTv_SdtSDTProducto_Cantidadtxtvino(d0.trim(d0.str(this.f18103i, 4, 0)));
                }
            }
        }
        i();
    }
}
