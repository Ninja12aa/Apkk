package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class dppagobanderasoffv2 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18027i;

    /* renamed from: j, reason: collision with root package name */
    private String[] f18028j;

    /* renamed from: k, reason: collision with root package name */
    private b2.h f18029k;

    /* renamed from: l, reason: collision with root package name */
    private b2.h f18030l;

    /* renamed from: m, reason: collision with root package name */
    private SdtPagoBanderasOffV2[] f18031m;

    /* renamed from: n, reason: collision with root package name */
    private SdtPagoBanderasOffV2 f18032n;

    public dppagobanderasoffv2(int i10) {
        super(i10, new u0(dppagobanderasoffv2.class), "");
    }

    private void k(SdtPagoBanderasOffV2[] sdtPagoBanderasOffV2Arr) {
        this.f18031m = sdtPagoBanderasOffV2Arr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtPagoBanderasOffV2[] sdtPagoBanderasOffV2Arr = {new SdtPagoBanderasOffV2()};
        j(sdtPagoBanderasOffV2Arr);
        b2.d j10 = b2.a.f5233a.j("", "PagoBanderasOffV2", null);
        SdtPagoBanderasOffV2 sdtPagoBanderasOffV2 = sdtPagoBanderasOffV2Arr[0];
        if (sdtPagoBanderasOffV2 != null) {
            sdtPagoBanderasOffV2.sdttoentity(j10);
        }
        hVar.b("ReturnValue", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18031m[0] = this.f18032n;
        h();
        g();
    }

    public void j(SdtPagoBanderasOffV2[] sdtPagoBanderasOffV2Arr) {
        k(sdtPagoBanderasOffV2Arr);
    }

    public void l() {
        this.f18032n = new SdtPagoBanderasOffV2(this.f28598a, this.f28599b);
        this.f18027i = "";
        this.f18028j = new String[1];
    }

    protected void m() {
        this.f18027i = "";
        b2.h m10 = b2.a.f5233a.m();
        this.f18029k = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("FP_MSG_AGREGARTARJETA"));
        this.f18028j[0] = this.f18027i;
        b2.h c10 = b2.a.f5233a.c("mobile.lpropiedad", this.f18029k);
        this.f18030l = c10;
        if (c10 != null) {
            this.f18027i = c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18032n.setgxTv_SdtPagoBanderasOffV2_Agregartarjetatexto(this.f18027i);
        this.f18027i = "";
        b2.h m11 = b2.a.f5233a.m();
        this.f18029k = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("MSG_SALIRFP_ELIMINA_CUPON"));
        this.f18028j[0] = this.f18027i;
        b2.h c11 = b2.a.f5233a.c("mobile.lpropiedad", this.f18029k);
        this.f18030l = c11;
        if (c11 != null) {
            this.f18027i = c11.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18032n.setgxTv_SdtPagoBanderasOffV2_Msg_salirfp_elimina_cupon(this.f18027i);
        this.f18027i = "";
        b2.h m12 = b2.a.f5233a.m();
        this.f18029k = m12;
        m12.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("ACT_MSG_ELIMCUPON_SALIR"));
        this.f18028j[0] = this.f18027i;
        b2.h c12 = b2.a.f5233a.c("mobile.lpropiedad", this.f18029k);
        this.f18030l = c12;
        if (c12 != null) {
            this.f18027i = c12.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18032n.setgxTv_SdtPagoBanderasOffV2_Act_msg_elimcupon_salir(this.f18027i);
        this.f18027i = "";
        b2.h m13 = b2.a.f5233a.m();
        this.f18029k = m13;
        m13.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("MSG_ALTA_BBVA"));
        this.f18028j[0] = this.f18027i;
        b2.h c13 = b2.a.f5233a.c("mobile.lpropiedad", this.f18029k);
        this.f18030l = c13;
        if (c13 != null) {
            this.f18027i = c13.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18032n.setgxTv_SdtPagoBanderasOffV2_Altabbvamensaje(this.f18027i);
        this.f18027i = "";
        b2.h m14 = b2.a.f5233a.m();
        this.f18029k = m14;
        m14.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("MSG_PAGAR_BBVA"));
        this.f18028j[0] = this.f18027i;
        b2.h c14 = b2.a.f5233a.c("mobile.lpropiedad", this.f18029k);
        this.f18030l = c14;
        if (c14 != null) {
            this.f18027i = c14.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18032n.setgxTv_SdtPagoBanderasOffV2_Pagobbvamensaje(this.f18027i);
        this.f18027i = "";
        b2.h m15 = b2.a.f5233a.m();
        this.f18029k = m15;
        m15.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("PREFIJO_MONEDERO"));
        this.f18028j[0] = this.f18027i;
        b2.h c15 = b2.a.f5233a.c("mobile.lpropiedad", this.f18029k);
        this.f18030l = c15;
        if (c15 != null) {
            this.f18027i = c15.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18032n.setgxTv_SdtPagoBanderasOffV2_Mnprefijovalor(this.f18027i);
        this.f18027i = "";
        b2.h m16 = b2.a.f5233a.m();
        this.f18029k = m16;
        m16.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("MSG_CAMBIA_FORMAPAG_CUPON"));
        this.f18028j[0] = this.f18027i;
        b2.h c16 = b2.a.f5233a.c("mobile.lpropiedad", this.f18029k);
        this.f18030l = c16;
        if (c16 != null) {
            this.f18027i = c16.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        }
        this.f18032n.setgxTv_SdtPagoBanderasOffV2_Msg_cambia_formapag_cupon(this.f18027i);
        i();
    }
}
