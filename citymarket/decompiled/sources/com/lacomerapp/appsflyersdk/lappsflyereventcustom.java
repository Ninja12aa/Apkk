package com.lacomerapp.appsflyersdk;

import b2.a;
import b2.d;
import b2.g;
import b2.h;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lappsflyereventcustom extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private String f17169i;

    /* renamed from: j, reason: collision with root package name */
    private String f17170j;

    /* renamed from: k, reason: collision with root package name */
    private SdtEventParameterCustom[] f17171k;

    /* renamed from: l, reason: collision with root package name */
    private SdtEventParameterCustom f17172l;

    public lappsflyereventcustom(int i10) {
        super(i10, new u0(lappsflyereventcustom.class), "");
    }

    private void k(String str, String str2, SdtEventParameterCustom[] sdtEventParameterCustomArr) {
        this.f17169i = str;
        this.f17170j = str2;
        this.f17171k = sdtEventParameterCustomArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtEventParameterCustom[] sdtEventParameterCustomArr = {new SdtEventParameterCustom()};
        j(hVar.k("parameterName"), hVar.k("parameterValue"), sdtEventParameterCustomArr);
        d j10 = a.f5233a.j("appsflyersdk", "EventParameterCustom", null);
        SdtEventParameterCustom sdtEventParameterCustom = sdtEventParameterCustomArr[0];
        if (sdtEventParameterCustom != null) {
            sdtEventParameterCustom.sdttoentity(j10);
        }
        hVar.b("parametro", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17171k[0] = this.f17172l;
        h();
        g();
    }

    public void j(String str, String str2, SdtEventParameterCustom[] sdtEventParameterCustomArr) {
        k(str, str2, sdtEventParameterCustomArr);
    }

    public void l() {
        this.f17172l = new SdtEventParameterCustom(this.f28598a, this.f28599b);
    }

    protected void m() {
        SdtEventParameterCustom sdtEventParameterCustom = new SdtEventParameterCustom(this.f28598a, this.f28599b);
        this.f17172l = sdtEventParameterCustom;
        sdtEventParameterCustom.setgxTv_SdtEventParameterCustom_Parametername(this.f17169i);
        this.f17172l.setgxTv_SdtEventParameterCustom_Parametervalue(this.f17170j);
        i();
    }
}
