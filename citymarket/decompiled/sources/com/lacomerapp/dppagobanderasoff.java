package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.mobile.lpropiedadbool;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class dppagobanderasoff extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18019i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18020j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18021k;

    /* renamed from: l, reason: collision with root package name */
    private boolean[] f18022l;

    /* renamed from: m, reason: collision with root package name */
    private b2.h f18023m;

    /* renamed from: n, reason: collision with root package name */
    private b2.h f18024n;

    /* renamed from: o, reason: collision with root package name */
    private SdtPagoBanderasOff[] f18025o;

    /* renamed from: p, reason: collision with root package name */
    private SdtPagoBanderasOff f18026p;

    public dppagobanderasoff(int i10) {
        super(i10, new u0(dppagobanderasoff.class), "");
    }

    private void k(SdtPagoBanderasOff[] sdtPagoBanderasOffArr) {
        this.f18025o = sdtPagoBanderasOffArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtPagoBanderasOff[] sdtPagoBanderasOffArr = {new SdtPagoBanderasOff()};
        j(sdtPagoBanderasOffArr);
        b2.d j10 = b2.a.f5233a.j("", "PagoBanderasOff", null);
        SdtPagoBanderasOff sdtPagoBanderasOff = sdtPagoBanderasOffArr[0];
        if (sdtPagoBanderasOff != null) {
            sdtPagoBanderasOff.sdttoentity(j10);
        }
        hVar.b("ReturnValue", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18025o[0] = this.f18026p;
        h();
        g();
    }

    public void j(SdtPagoBanderasOff[] sdtPagoBanderasOffArr) {
        k(sdtPagoBanderasOffArr);
    }

    public void l() {
        this.f18026p = new SdtPagoBanderasOff(this.f28598a, this.f28599b);
        this.f18022l = new boolean[1];
        this.f18019i = "";
        this.f18020j = new String[1];
    }

    protected void m() {
        this.f18019i = "";
        b2.h m10 = b2.a.f5233a.m();
        this.f18023m = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("IMG_AYUDA_MONE"));
        this.f18020j[0] = this.f18019i;
        b2.h c10 = b2.a.f5233a.c("mobile.lpropiedad", this.f18023m);
        this.f18024n = c10;
        if (c10 != null) {
            this.f18019i = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18026p.setgxTv_SdtPagoBanderasOff_Mnayudaimgurl(this.f18019i);
        this.f18021k = false;
        this.f18022l[0] = false;
        new lpropiedadbool(this.f28598a, this.f28599b).j("OPCION_MONEDERO_NARANJA", this.f18022l);
        boolean z10 = this.f18022l[0];
        this.f18021k = z10;
        this.f18026p.setgxTv_SdtPagoBanderasOff_Mostrarmonedero(z10);
        this.f18019i = "";
        b2.h m11 = b2.a.f5233a.m();
        this.f18023m = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("VALID_VTA_ESP"));
        this.f18020j[0] = this.f18019i;
        b2.h c11 = b2.a.f5233a.c("mobile.lpropiedad", this.f18023m);
        this.f18024n = c11;
        if (c11 != null) {
            this.f18019i = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18026p.setgxTv_SdtPagoBanderasOff_Ventaespecial(this.f18019i);
        this.f18019i = "";
        b2.h m12 = b2.a.f5233a.m();
        this.f18023m = m12;
        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("OCULTA_CUPON_VESP"));
        this.f18020j[0] = this.f18019i;
        b2.h c12 = b2.a.f5233a.c("mobile.lpropiedad", this.f18023m);
        this.f18024n = c12;
        if (c12 != null) {
            this.f18019i = c12.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18026p.setgxTv_SdtPagoBanderasOff_Oculta_cupon_vesp(this.f18019i);
        this.f18019i = "";
        b2.h m13 = b2.a.f5233a.m();
        this.f18023m = m13;
        m13.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("MSG_BLOQ_CUPON"));
        this.f18020j[0] = this.f18019i;
        b2.h c13 = b2.a.f5233a.c("mobile.lpropiedad", this.f18023m);
        this.f18024n = c13;
        if (c13 != null) {
            this.f18019i = c13.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18026p.setgxTv_SdtPagoBanderasOff_Msg_bloq_cupon(this.f18019i);
        this.f18019i = "";
        b2.h m14 = b2.a.f5233a.m();
        this.f18023m = m14;
        m14.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("PAGOCOMBI_MSG1"));
        this.f18020j[0] = this.f18019i;
        b2.h c14 = b2.a.f5233a.c("mobile.lpropiedad", this.f18023m);
        this.f18024n = c14;
        if (c14 != null) {
            this.f18019i = c14.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18026p.setgxTv_SdtPagoBanderasOff_Pagocombi_msg1(this.f18019i);
        this.f18019i = "";
        b2.h m15 = b2.a.f5233a.m();
        this.f18023m = m15;
        m15.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("PAGOCOMBI_MSG2"));
        this.f18020j[0] = this.f18019i;
        b2.h c15 = b2.a.f5233a.c("mobile.lpropiedad", this.f18023m);
        this.f18024n = c15;
        if (c15 != null) {
            this.f18019i = c15.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18026p.setgxTv_SdtPagoBanderasOff_Pagocombi_msg2(this.f18019i);
        this.f18019i = "";
        b2.h m16 = b2.a.f5233a.m();
        this.f18023m = m16;
        m16.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("PAGOCOMBI_MSG3"));
        this.f18020j[0] = this.f18019i;
        b2.h c16 = b2.a.f5233a.c("mobile.lpropiedad", this.f18023m);
        this.f18024n = c16;
        if (c16 != null) {
            this.f18019i = c16.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18026p.setgxTv_SdtPagoBanderasOff_Pagocombi_msg3(this.f18019i);
        this.f18019i = "";
        b2.h m17 = b2.a.f5233a.m();
        this.f18023m = m17;
        m17.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("PAGOCOMBI_PAR1"));
        this.f18020j[0] = this.f18019i;
        b2.h c17 = b2.a.f5233a.c("mobile.lpropiedad", this.f18023m);
        this.f18024n = c17;
        if (c17 != null) {
            this.f18019i = c17.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18026p.setgxTv_SdtPagoBanderasOff_Pagocombi_par1(this.f18019i);
        i();
    }
}
