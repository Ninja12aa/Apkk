package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_codificapeticiondv extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19449i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f19450j;

    /* renamed from: k, reason: collision with root package name */
    private String f19451k;

    /* renamed from: l, reason: collision with root package name */
    private String f19452l;

    /* renamed from: m, reason: collision with root package name */
    private String f19453m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f19454n;

    /* renamed from: o, reason: collision with root package name */
    private SdtPeticionTokenDV f19455o;

    /* renamed from: p, reason: collision with root package name */
    private SdtPeticionTokenDV f19456p;

    public prc_codificapeticiondv(int i10) {
        super(i10, new u0(prc_codificapeticiondv.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f19451k = str;
        this.f19454n = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("CredencialesJSON"), strArr);
        hVar.b("UsuariosJSON", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19454n[0] = this.f19452l;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f19452l = "";
        this.f19453m = "";
        this.f19449i = "";
        this.f19450j = new String[1];
        this.f19455o = new SdtPeticionTokenDV(this.f28598a, this.f28599b);
        this.f19456p = new SdtPeticionTokenDV(this.f28598a, this.f28599b);
    }

    protected void m() {
        String str = this.f19453m;
        this.f19449i = str;
        this.f19450j[0] = str;
        new lpem_001(this.f28598a, this.f28599b).j(this.f19450j);
        String str2 = this.f19450j[0];
        this.f19449i = str2;
        this.f19453m = str2;
        this.f19455o = new SdtPeticionTokenDV(this.f28598a, this.f28599b);
        SdtPeticionTokenDV sdtPeticionTokenDV = new SdtPeticionTokenDV(this.f28598a, this.f28599b);
        this.f19456p = sdtPeticionTokenDV;
        sdtPeticionTokenDV.fromJSonString(this.f19451k, null);
        this.f19455o.setgxTv_SdtPeticionTokenDV_Usuario(this.f28602e.j(this.f19456p.getgxTv_SdtPeticionTokenDV_Usuario(), this.f19453m));
        this.f19455o.setgxTv_SdtPeticionTokenDV_Password(this.f28602e.j(this.f19456p.getgxTv_SdtPeticionTokenDV_Password(), this.f19453m));
        this.f19455o.setgxTv_SdtPeticionTokenDV_Iddispositivo(this.f28602e.j(this.f19456p.getgxTv_SdtPeticionTokenDV_Iddispositivo(), this.f19453m));
        this.f19455o.setgxTv_SdtPeticionTokenDV_Tipoauth(this.f19456p.getgxTv_SdtPeticionTokenDV_Tipoauth());
        this.f19452l = this.f19455o.toJSonString(false, true);
        i();
    }
}
