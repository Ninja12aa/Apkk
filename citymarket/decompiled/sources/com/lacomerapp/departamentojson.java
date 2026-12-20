package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class departamentojson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f17955i;

    /* renamed from: j, reason: collision with root package name */
    private String f17956j;

    /* renamed from: k, reason: collision with root package name */
    private SdtSDTDepartamento f17957k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f17958l;

    /* renamed from: m, reason: collision with root package name */
    private SdtSDTDepartamento f17959m;

    public departamentojson(int i10) {
        super(i10, new u0(departamentojson.class), "");
    }

    private void l(SdtSDTDepartamento sdtSDTDepartamento, String[] strArr) {
        this.f17959m = sdtSDTDepartamento;
        this.f17958l = strArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
        String[] strArr = {""};
        b2.d dVar = (b2.d) hVar.a("SDTDepartamento");
        if (dVar != null) {
            sdtSDTDepartamento.entitytosdt(dVar);
        }
        k(sdtSDTDepartamento, strArr);
        hVar.b("DepartamentoVC", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f17955i = false;
        this.f17957k.setgxTv_SdtSDTDepartamento_Departamentoid(this.f17959m.getgxTv_SdtSDTDepartamento_Departamentoid());
        this.f17957k.setgxTv_SdtSDTDepartamento_Departamentonombre(this.f17959m.getgxTv_SdtSDTDepartamento_Departamentonombre());
        this.f17957k.setgxTv_SdtSDTDepartamento_Departamentoimagen(this.f17959m.getgxTv_SdtSDTDepartamento_Departamentoimagen());
        this.f17957k.setgxTv_SdtSDTDepartamento_Departamentoimagen_gxi(this.f17959m.getgxTv_SdtSDTDepartamento_Departamentoimagen_gxi());
        this.f17957k.setgxTv_SdtSDTDepartamento_Departamentoimagenp(this.f17959m.getgxTv_SdtSDTDepartamento_Departamentoimagenp());
        this.f17957k.setgxTv_SdtSDTDepartamento_Departamentoimagenp_gxi(this.f17959m.getgxTv_SdtSDTDepartamento_Departamentoimagenp_gxi());
        this.f17957k.setgxTv_SdtSDTDepartamento_Departamentotipo((byte) 0);
    }

    protected void j() {
        this.f17958l[0] = this.f17956j;
        h();
        g();
    }

    public void k(SdtSDTDepartamento sdtSDTDepartamento, String[] strArr) {
        l(sdtSDTDepartamento, strArr);
    }

    public void m() {
        this.f17956j = "";
        this.f17957k = new SdtSDTDepartamento(this.f28598a, this.f28599b);
    }

    protected void n() {
        SdtSDTDepartamento sdtSDTDepartamento;
        if (this.f17959m.getgxTv_SdtSDTDepartamento_Departamentotipo() == 4) {
            i();
            if (this.f17955i) {
                this.f17955i = true;
                j();
                return;
            }
            sdtSDTDepartamento = this.f17957k;
        } else {
            sdtSDTDepartamento = this.f17959m;
        }
        this.f17956j = sdtSDTDepartamento.toJSonString(false, true);
        j();
    }
}
