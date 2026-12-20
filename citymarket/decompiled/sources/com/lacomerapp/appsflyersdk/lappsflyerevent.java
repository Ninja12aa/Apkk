package com.lacomerapp.appsflyersdk;

import b2.a;
import b2.d;
import b2.g;
import b2.h;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lappsflyerevent extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private short f17165i;

    /* renamed from: j, reason: collision with root package name */
    private String f17166j;

    /* renamed from: k, reason: collision with root package name */
    private SdtEventParameter[] f17167k;

    /* renamed from: l, reason: collision with root package name */
    private SdtEventParameter f17168l;

    public lappsflyerevent(int i10) {
        super(i10, new u0(lappsflyerevent.class), "");
    }

    private void k(short s10, String str, SdtEventParameter[] sdtEventParameterArr) {
        this.f17165i = s10;
        this.f17166j = str;
        this.f17167k = sdtEventParameterArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        SdtEventParameter[] sdtEventParameterArr = {new SdtEventParameter()};
        j((short) d0.lval(hVar.k("AppsFlyerParameter")), hVar.k("parameterValue"), sdtEventParameterArr);
        d j10 = a.f5233a.j("appsflyersdk", "EventParameter", null);
        SdtEventParameter sdtEventParameter = sdtEventParameterArr[0];
        if (sdtEventParameter != null) {
            sdtEventParameter.sdttoentity(j10);
        }
        hVar.b("parametro", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17167k[0] = this.f17168l;
        h();
        g();
    }

    public void j(short s10, String str, SdtEventParameter[] sdtEventParameterArr) {
        k(s10, str, sdtEventParameterArr);
    }

    public void l() {
        this.f17168l = new SdtEventParameter(this.f28598a, this.f28599b);
    }

    protected void m() {
        SdtEventParameter sdtEventParameter = new SdtEventParameter(this.f28598a, this.f28599b);
        this.f17168l = sdtEventParameter;
        sdtEventParameter.setgxTv_SdtEventParameter_Parametername(this.f17165i);
        this.f17168l.setgxTv_SdtEventParameter_Parametervalue(this.f17166j);
        i();
    }
}
