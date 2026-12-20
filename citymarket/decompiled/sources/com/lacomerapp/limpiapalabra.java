package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class limpiapalabra extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18607i;

    /* renamed from: j, reason: collision with root package name */
    private int f18608j;

    /* renamed from: k, reason: collision with root package name */
    private String f18609k;

    /* renamed from: l, reason: collision with root package name */
    private String f18610l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f18611m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p f18612n;

    /* renamed from: o, reason: collision with root package name */
    private SdtSDTPalabraClave f18613o;

    public limpiapalabra(int i10) {
        super(i10, new u0(limpiapalabra.class), "");
    }

    private void k(String str, h2.p pVar, String[] strArr) {
        this.f18609k = str;
        this.f18612n = pVar;
        this.f18611m = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p pVar = new h2.p(SdtSDTPalabraClave.class, "SDTPalabraClave", "LaComerApp_PerfHorario", this.f28598a);
        String[] strArr = {""};
        String k10 = hVar.k("PalabraBorrar");
        List<b2.d> list = (List) hVar.a("SDTPalabrasClave");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTPalabraClave sdtSDTPalabraClave = new SdtSDTPalabraClave();
                sdtSDTPalabraClave.entitytosdt(dVar);
                pVar.add(sdtSDTPalabraClave);
            }
        }
        j(k10, pVar, strArr);
        hVar.b("campobusquedaResultado", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18611m[0] = this.f18610l;
        h();
        g();
    }

    public void j(String str, h2.p pVar, String[] strArr) {
        k(str, pVar, strArr);
    }

    public void l() {
        this.f18610l = "";
        this.f18613o = new SdtSDTPalabraClave(this.f28598a, this.f28599b);
    }

    protected void m() {
        String str;
        this.f18607i = (short) 0;
        this.f18608j = 1;
        while (this.f18608j <= this.f18612n.size()) {
            SdtSDTPalabraClave sdtSDTPalabraClave = (SdtSDTPalabraClave) this.f18612n.elementAt(this.f18608j - 1);
            this.f18613o = sdtSDTPalabraClave;
            if (d0.strcmp(sdtSDTPalabraClave.getgxTv_SdtSDTPalabraClave_Palabraclave(), this.f18609k) != 0) {
                if (this.f18607i == 0) {
                    str = d0.trim(this.f18613o.getgxTv_SdtSDTPalabraClave_Palabraclave());
                } else {
                    str = this.f18610l + ", " + d0.trim(this.f18613o.getgxTv_SdtSDTPalabraClave_Palabraclave());
                }
                this.f18610l = str;
                this.f18607i = (short) (this.f18607i + 1);
            }
            this.f18608j++;
        }
        i();
    }
}
