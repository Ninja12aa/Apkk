package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class preliminauncupon extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19658i;

    /* renamed from: j, reason: collision with root package name */
    private int f19659j;

    /* renamed from: k, reason: collision with root package name */
    private String f19660k;

    /* renamed from: l, reason: collision with root package name */
    private String f19661l;

    /* renamed from: m, reason: collision with root package name */
    private String f19662m;

    /* renamed from: n, reason: collision with root package name */
    private b2.h f19663n;

    /* renamed from: o, reason: collision with root package name */
    private b2.h f19664o;

    /* renamed from: p, reason: collision with root package name */
    private h2.p[] f19665p;

    /* renamed from: q, reason: collision with root package name */
    private h2.p f19666q;

    /* renamed from: r, reason: collision with root package name */
    private SdtSDTCuponRequest_Cupon f19667r;

    public preliminauncupon(int i10) {
        super(i10, new u0(preliminauncupon.class), "");
    }

    private void k(String str, String str2, h2.p[] pVarArr) {
        this.f19660k = str;
        this.f19662m = str2;
        this.f19665p = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("jsoncupones"), hVar.k("upc"), pVarArr);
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
        this.f19665p[0] = this.f19666q;
        h();
        g();
    }

    public void j(String str, String str2, h2.p[] pVarArr) {
        k(str, str2, pVarArr);
    }

    public void l() {
        this.f19666q = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.f19667r = new SdtSDTCuponRequest_Cupon(this.f28598a, this.f28599b);
        this.f19661l = "";
    }

    protected void m() {
        this.f19666q.H(this.f19660k, null);
        this.f19658i = (short) 0;
        this.f19659j = 1;
        while (this.f19659j <= this.f19666q.size()) {
            SdtSDTCuponRequest_Cupon sdtSDTCuponRequest_Cupon = (SdtSDTCuponRequest_Cupon) this.f19666q.elementAt(this.f19659j - 1);
            this.f19667r = sdtSDTCuponRequest_Cupon;
            this.f19658i = (short) (this.f19658i + 1);
            if (d0.strcmp(d0.trim(sdtSDTCuponRequest_Cupon.getgxTv_SdtSDTCuponRequest_Cupon_Upc()), this.f19662m) == 0) {
                break;
            } else {
                this.f19659j++;
            }
        }
        h2.p pVar = this.f19666q;
        pVar.s(pVar.L((SdtSDTCuponRequest_Cupon) pVar.elementAt(this.f19658i - 1)));
        this.f19661l = this.f19666q.Z(false);
        b2.h m10 = b2.a.f5233a.m();
        this.f19663n = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("QueElimina"));
        this.f19663n.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19661l));
        this.f19664o = b2.a.f5233a.c("log_guarda_error", this.f19663n);
        i();
    }
}
