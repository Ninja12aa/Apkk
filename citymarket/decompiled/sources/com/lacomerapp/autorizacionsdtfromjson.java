package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class autorizacionsdtfromjson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f17209i;

    /* renamed from: j, reason: collision with root package name */
    private String f17210j;

    /* renamed from: k, reason: collision with root package name */
    private Sdtsdt_response_authorize[] f17211k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p f17212l;

    /* renamed from: m, reason: collision with root package name */
    private Sdtsdt_response_authorize f17213m;

    public autorizacionsdtfromjson(int i10) {
        super(i10, new u0(autorizacionsdtfromjson.class), "");
    }

    private void k(String str, Sdtsdt_response_authorize[] sdtsdt_response_authorizeArr) {
        this.f17210j = str;
        this.f17211k = sdtsdt_response_authorizeArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        Sdtsdt_response_authorize[] sdtsdt_response_authorizeArr = {new Sdtsdt_response_authorize()};
        j(hVar.k("Json"), sdtsdt_response_authorizeArr);
        b2.d j10 = b2.a.f5233a.j("", "sdt_response_authorize", null);
        Sdtsdt_response_authorize sdtsdt_response_authorize = sdtsdt_response_authorizeArr[0];
        if (sdtsdt_response_authorize != null) {
            sdtsdt_response_authorize.sdttoentity(j10);
        }
        hVar.b("sdt_response_authorize", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17211k[0] = this.f17213m;
        h();
        g();
    }

    public void j(String str, Sdtsdt_response_authorize[] sdtsdt_response_authorizeArr) {
        k(str, sdtsdt_response_authorizeArr);
    }

    public void l() {
        this.f17213m = new Sdtsdt_response_authorize(this.f28598a, this.f28599b);
        this.f17212l = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
    }

    protected void m() {
        this.f17209i = this.f17213m.fromJSonString(this.f17210j, this.f17212l);
        i();
    }
}
