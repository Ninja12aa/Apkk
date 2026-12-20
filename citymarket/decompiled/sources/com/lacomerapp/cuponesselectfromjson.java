package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class cuponesselectfromjson extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f17933i;

    /* renamed from: j, reason: collision with root package name */
    private b2.h f17934j;

    /* renamed from: k, reason: collision with root package name */
    private b2.h f17935k;

    /* renamed from: l, reason: collision with root package name */
    private h2.p[] f17936l;

    /* renamed from: m, reason: collision with root package name */
    private h2.p f17937m;

    public cuponesselectfromjson(int i10) {
        super(i10, new u0(cuponesselectfromjson.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f17933i = str;
        this.f17936l = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("jsoncupones"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTCuponRequest_Cupon sdtSDTCuponRequest_Cupon = (SdtSDTCuponRequest_Cupon) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTCuponRequest.Cupon", null, f10);
                sdtSDTCuponRequest_Cupon.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTCuponRequest", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17936l[0] = this.f17937m;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f17937m = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
    }

    protected void m() {
        h2.p pVar = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.f17937m = pVar;
        pVar.H(this.f17933i, null);
        b2.h m10 = b2.a.f5233a.m();
        this.f17934j = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("Seleccionados"));
        this.f17934j.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f17937m.Z(false)));
        this.f17935k = b2.a.f5233a.c("log_guarda", this.f17934j);
        i();
    }

    public cuponesselectfromjson(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
