package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class precuperaclave extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19647i;

    /* renamed from: j, reason: collision with root package name */
    private String f19648j;

    /* renamed from: k, reason: collision with root package name */
    private String f19649k;

    /* renamed from: l, reason: collision with root package name */
    private b2.h f19650l;

    /* renamed from: m, reason: collision with root package name */
    private b2.h f19651m;

    /* renamed from: n, reason: collision with root package name */
    private b2.d f19652n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f19653o;

    /* renamed from: p, reason: collision with root package name */
    private s6.c f19654p;

    /* renamed from: q, reason: collision with root package name */
    private SdtSDTRecuperaClave f19655q;

    /* renamed from: r, reason: collision with root package name */
    private SdtSDTService f19656r;

    /* renamed from: s, reason: collision with root package name */
    private SdtSDTService[] f19657s;

    public precuperaclave(int i10) {
        super(i10, new u0(precuperaclave.class), "");
    }

    private void k(String str, String[] strArr) {
        this.f19647i = str;
        this.f19653o = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("usuario"), strArr);
        hVar.b("msgV", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19653o[0] = this.f19648j;
        h();
        g();
    }

    public void j(String str, String[] strArr) {
        k(str, strArr);
    }

    public void l() {
        this.f19648j = "";
        this.f19656r = new SdtSDTService(this.f28598a, this.f28599b);
        this.f19657s = new SdtSDTService[1];
        this.f19649k = "";
        this.f19654p = new s6.c();
        this.f19655q = new SdtSDTRecuperaClave(this.f28598a, this.f28599b);
    }

    protected void m() {
        String str;
        b2.h m10 = b2.a.f5233a.m();
        this.f19650l = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim("RecuperaClave_Offline"));
        this.f19650l.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(new lpem_001e(this.f28598a, this.f28599b).k("RecuperaClave_Offline")));
        this.f19657s[0] = this.f19656r;
        b2.h c10 = b2.a.f5233a.c("obtieneparametrosservicio", this.f19650l);
        this.f19651m = c10;
        if (c10 != null) {
            b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.f19652n = dVar;
            if (dVar != null) {
                if (this.f19656r == null) {
                    this.f19656r = new SdtSDTService(this.f28598a, this.f28599b);
                }
                this.f19656r.entitytosdt(this.f19652n);
            }
        }
        this.f19649k = this.f19656r.getgxTv_SdtSDTService_Servicioname() + "?EMail=" + d0.trim(this.f19647i);
        this.f19654p.b("Content-type", "application/json; charset=utf-8");
        this.f19654p.b(HttpHeaders.CACHE_CONTROL, "no-cache");
        this.f19654p.q(this.f19656r.getgxTv_SdtSDTService_Serviciohost());
        this.f19654p.s(this.f19656r.getgxTv_SdtSDTService_Servicioport());
        this.f19654p.p(this.f19656r.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f19654p.v(this.f19656r.getgxTv_SdtSDTService_Serviciosecure());
        this.f19654p.f(HttpMethods.GET, this.f19649k);
        if (this.f19654p.h() == 0) {
            this.f19655q.fromJSonString(this.f19654p.o(), null);
            str = this.f19655q.getgxTv_SdtSDTRecuperaClave_Estatus().doubleValue() == 0.0d ? "Hemos enviado instrucciones para recuperar tu contraseña a tu correo." : this.f19655q.getgxTv_SdtSDTRecuperaClave_Estatus().doubleValue() == -200.0d ? "Esta dirección de correo electrónico no está registrada, favor de verificarla." : this.f19655q.getgxTv_SdtSDTRecuperaClave_Mensaje();
        } else {
            str = "Ocurrio un error, intente nuevamente por favor";
        }
        this.f19648j = str;
        i();
    }
}
