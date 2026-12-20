package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_codificapeticion extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19443i;

    /* renamed from: j, reason: collision with root package name */
    private String f19444j;

    /* renamed from: k, reason: collision with root package name */
    private String f19445k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f19446l;

    /* renamed from: m, reason: collision with root package name */
    private SdtPeticionToken f19447m;

    /* renamed from: n, reason: collision with root package name */
    private SdtPeticionToken f19448n;

    public prc_codificapeticion(int i10) {
        super(i10, new u0(prc_codificapeticion.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f19443i = str;
        this.f19446l = strArr;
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
        this.f19446l[0] = this.f19444j;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f19444j = "";
        this.f19445k = "";
        this.f19447m = new SdtPeticionToken(this.f28598a, this.f28599b);
        this.f19448n = new SdtPeticionToken(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f19445k = "41F3EA98D401B6BFF105BFC7C713BBB8";
        this.f19447m = new SdtPeticionToken(this.f28598a, this.f28599b);
        SdtPeticionToken sdtPeticionToken = new SdtPeticionToken(this.f28598a, this.f28599b);
        this.f19448n = sdtPeticionToken;
        sdtPeticionToken.fromJSonString(this.f19443i, null);
        this.f19447m.setgxTv_SdtPeticionToken_Username(this.f28602e.j(this.f19448n.getgxTv_SdtPeticionToken_Username(), this.f19445k));
        this.f19447m.setgxTv_SdtPeticionToken_Password(this.f28602e.j(this.f19448n.getgxTv_SdtPeticionToken_Password(), this.f19445k));
        this.f19444j = this.f19447m.toJSonString(false, true);
        i();
    }
}
