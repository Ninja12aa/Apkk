package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class prultimolista extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19781i;

    /* renamed from: j, reason: collision with root package name */
    private short f19782j;

    /* renamed from: k, reason: collision with root package name */
    private short f19783k;

    /* renamed from: l, reason: collision with root package name */
    private int f19784l;

    /* renamed from: m, reason: collision with root package name */
    private int f19785m;

    /* renamed from: n, reason: collision with root package name */
    private String f19786n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f19787o;

    /* renamed from: p, reason: collision with root package name */
    private short[] f19788p;

    /* renamed from: q, reason: collision with root package name */
    private short[] f19789q;

    /* renamed from: r, reason: collision with root package name */
    private h2.p f19790r;

    /* renamed from: s, reason: collision with root package name */
    private SdtSDTLista f19791s;

    public prultimolista(int i10) {
        super(i10, new u0(prultimolista.class), "");
    }

    private void k(h2.p pVar, short s10, String[] strArr, short[] sArr, short[] sArr2) {
        this.f19790r = pVar;
        this.f19781i = s10;
        this.f19787o = strArr;
        this.f19788p = sArr;
        this.f19789q = sArr2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p pVar = new h2.p(SdtSDTLista.class, "SDTLista", "LaComerApp_PerfHorario", this.f28598a);
        String[] strArr = {""};
        short[] sArr = {0};
        short[] sArr2 = {0};
        List<b2.d> list = (List) hVar.a("SDTListas");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTLista sdtSDTLista = new SdtSDTLista();
                sdtSDTLista.entitytosdt(dVar);
                pVar.add(sdtSDTLista);
            }
        }
        j(pVar, (short) d0.lval(hVar.k("ActualListaId")), strArr, sArr, sArr2);
        hVar.b("Texto", d0.trim(strArr[0]));
        hVar.b("ListaId", d0.trim(d0.str(sArr[0], 4, 0)));
        hVar.b("Icono", d0.trim(d0.str(sArr2[0], 4, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19787o[0] = this.f19786n;
        this.f19788p[0] = this.f19782j;
        this.f19789q[0] = this.f19783k;
        h();
        g();
    }

    public void j(h2.p pVar, short s10, String[] strArr, short[] sArr, short[] sArr2) {
        k(pVar, s10, strArr, sArr, sArr2);
    }

    public void l() {
        this.f19786n = "";
        this.f19791s = new SdtSDTLista(this.f28598a, this.f28599b);
    }

    protected void m() {
        if (this.f19781i != 0) {
            this.f19785m = 1;
            while (true) {
                if (this.f19785m > this.f19790r.size()) {
                    break;
                }
                SdtSDTLista sdtSDTLista = (SdtSDTLista) this.f19790r.elementAt(this.f19785m - 1);
                this.f19791s = sdtSDTLista;
                if (sdtSDTLista.getgxTv_SdtSDTLista_Listaid() == this.f19781i) {
                    this.f19786n = this.f19791s.getgxTv_SdtSDTLista_Listadesc();
                    this.f19782j = this.f19791s.getgxTv_SdtSDTLista_Listaid();
                    this.f19783k = this.f19791s.getgxTv_SdtSDTLista_Icono();
                    break;
                }
                this.f19785m++;
            }
        } else {
            this.f19784l = 1;
            while (this.f19784l <= this.f19790r.size()) {
                SdtSDTLista sdtSDTLista2 = (SdtSDTLista) this.f19790r.elementAt(this.f19784l - 1);
                this.f19791s = sdtSDTLista2;
                this.f19786n = sdtSDTLista2.getgxTv_SdtSDTLista_Listadesc();
                this.f19782j = this.f19791s.getgxTv_SdtSDTLista_Listaid();
                this.f19783k = this.f19791s.getgxTv_SdtSDTLista_Icono();
                this.f19784l++;
            }
        }
        i();
    }
}
