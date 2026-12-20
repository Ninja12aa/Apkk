package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class departamentosjson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f17963i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f17964j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p f17965k;

    public departamentosjson(int i10) {
        super(i10, new u0(departamentosjson.class), "");
    }

    private void k(h2.p pVar, String[] strArr) {
        this.f17965k = pVar;
        this.f17964j = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p pVar = new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a);
        String[] strArr = {""};
        List<b2.d> list = (List) hVar.a("SDTDepartamentos");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
                sdtSDTDepartamento.entitytosdt(dVar);
                pVar.add(sdtSDTDepartamento);
            }
        }
        j(pVar, strArr);
        hVar.b("DEpartamentosVC", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17964j[0] = this.f17963i;
        h();
        g();
    }

    public void j(h2.p pVar, String[] strArr) {
        k(pVar, strArr);
    }

    public void l() {
        this.f17963i = "";
    }

    protected void m() {
        this.f17963i = this.f17965k.Z(false);
        i();
    }
}
