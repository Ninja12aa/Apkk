package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class cuponesfromjson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f17908i;

    /* renamed from: j, reason: collision with root package name */
    private String f17909j;

    /* renamed from: k, reason: collision with root package name */
    private b2.h f17910k;

    /* renamed from: l, reason: collision with root package name */
    private b2.h f17911l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p[] f17912m;

    /* renamed from: n, reason: collision with root package name */
    private h2.p f17913n;

    /* renamed from: o, reason: collision with root package name */
    private SdtSDTCupon_Cupon f17914o;

    public cuponesfromjson(int i10) {
        super(i10, new u0(cuponesfromjson.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f17909j = str;
        this.f17912m = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("jsoncupones"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTCupon_Cupon sdtSDTCupon_Cupon = (SdtSDTCupon_Cupon) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTCupon.Cupon", null, f10);
                sdtSDTCupon_Cupon.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTCupon", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17912m[0] = this.f17913n;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f17913n = new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.f17914o = new SdtSDTCupon_Cupon(this.f28598a, this.f28599b);
    }

    protected void m() {
        h2.p pVar = new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.f17913n = pVar;
        pVar.H(this.f17909j, null);
        b2.h m10 = b2.a.f5233a.m();
        this.f17910k = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("Lista"));
        this.f17910k.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17909j));
        this.f17911l = b2.a.f5233a.c("log_guarda", this.f17910k);
        this.f17908i = 1;
        while (this.f17908i <= this.f17913n.size()) {
            SdtSDTCupon_Cupon sdtSDTCupon_Cupon = (SdtSDTCupon_Cupon) this.f17913n.elementAt(this.f17908i - 1);
            this.f17914o = sdtSDTCupon_Cupon;
            sdtSDTCupon_Cupon.setgxTv_SdtSDTCupon_Cupon_Leyendacupon(d0.strReplace(sdtSDTCupon_Cupon.getgxTv_SdtSDTCupon_Cupon_Leyendacupon(), "@", " "));
            this.f17908i++;
        }
        i();
    }

    public cuponesfromjson(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
