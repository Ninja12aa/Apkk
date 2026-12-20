package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_obtsuscripciones extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f19462i;

    /* renamed from: j, reason: collision with root package name */
    private String f19463j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f19464k;

    /* renamed from: l, reason: collision with root package name */
    private String f19465l;

    /* renamed from: m, reason: collision with root package name */
    private String f19466m;

    /* renamed from: n, reason: collision with root package name */
    private String f19467n;

    /* renamed from: o, reason: collision with root package name */
    private String f19468o;

    /* renamed from: p, reason: collision with root package name */
    private String f19469p;

    /* renamed from: q, reason: collision with root package name */
    private b2.h f19470q;

    /* renamed from: r, reason: collision with root package name */
    private b2.h f19471r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f19472s;

    /* renamed from: t, reason: collision with root package name */
    private s6.c f19473t;

    /* renamed from: u, reason: collision with root package name */
    private h2.p f19474u;

    /* renamed from: v, reason: collision with root package name */
    private Sdtsdt_Suscripciones f19475v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDTService f19476w;

    public prc_obtsuscripciones(int i10) {
        super(i10, new u0(prc_obtsuscripciones.class), "");
    }

    private void l(String str, int i10, String[] strArr) {
        this.f19465l = str;
        this.f19462i = i10;
        this.f19472s = strArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        k(hVar.k("ServicioJSON"), (int) d0.lval(hVar.k("sucursalId")), strArr);
        hVar.b("JsonMembresias", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f19464k = false;
        String strReplace = d0.strReplace(this.f19466m, "Ã¤", "ä");
        this.f19466m = strReplace;
        String strReplace2 = d0.strReplace(strReplace, "Ã«", "ë");
        this.f19466m = strReplace2;
        String strReplace3 = d0.strReplace(strReplace2, "Ã¯", "ï");
        this.f19466m = strReplace3;
        String strReplace4 = d0.strReplace(strReplace3, "Ã¼", "ü");
        this.f19466m = strReplace4;
        String strReplace5 = d0.strReplace(strReplace4, "Ã¡", "á");
        this.f19466m = strReplace5;
        String strReplace6 = d0.strReplace(strReplace5, "Ã©", "é");
        this.f19466m = strReplace6;
        String strReplace7 = d0.strReplace(strReplace6, "Ã\u00ad", "í");
        this.f19466m = strReplace7;
        String strReplace8 = d0.strReplace(strReplace7, "Ã³", "ó");
        this.f19466m = strReplace8;
        String strReplace9 = d0.strReplace(strReplace8, "Ãº", "ú");
        this.f19466m = strReplace9;
        this.f19466m = d0.strReplace(strReplace9, "Ã±", "ñ");
    }

    protected void j() {
        this.f19472s[0] = this.f19466m;
        h();
        g();
    }

    public void k(String str, int i10, String[] strArr) {
        l(str, i10, strArr);
    }

    public void m() {
        this.f19466m = "";
        this.f19476w = new SdtSDTService(this.f28598a, this.f28599b);
        this.f19473t = new s6.c();
        this.f19467n = "";
        this.f19468o = "";
        this.f19475v = new Sdtsdt_Suscripciones(this.f28598a, this.f28599b);
        this.f19474u = new h2.p(SdtcSuscripciones.class, "cSuscripciones", "LaComerApp_PerfHorario", this.f28598a);
        this.f19469p = "";
        this.f19463j = "prc_ObtSuscripciones";
    }

    protected void n() {
        StringBuilder sb2;
        int h10;
        this.f19476w.fromJSonString(this.f19465l, null);
        this.f19473t.b("Content-type", "application/json; charset=utf-8");
        this.f19473t.q(this.f19476w.getgxTv_SdtSDTService_Serviciohost());
        this.f19473t.s(this.f19476w.getgxTv_SdtSDTService_Servicioport());
        this.f19473t.p(this.f19476w.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f19473t.v(this.f19476w.getgxTv_SdtSDTService_Serviciosecure());
        this.f19473t.r(false);
        this.f19467n = d0.trim(this.f19476w.getgxTv_SdtSDTService_Servicioname()) + "?succId=" + d0.trim(d0.str(this.f19462i, 8, 0));
        this.f19468o = "Petición:" + d0.trim(this.f19476w.getgxTv_SdtSDTService_Serviciohost()) + ":" + d0.trim(d0.str(d0.Int(this.f19476w.getgxTv_SdtSDTService_Servicioport()), 10, 0)) + this.f19476w.getgxTv_SdtSDTService_Serviciobaseurl() + this.f19467n;
        this.f19473t.f(HttpMethods.GET, this.f19467n);
        if (this.f19473t.h() != 0) {
            this.f19468o += "ErrorEjecución:" + d0.str(this.f19473t.h(), 10, 2) + "-" + d0.trim(this.f19473t.i());
            sb2 = new StringBuilder();
            sb2.append("Problema con la ejecución del servicio");
            h10 = this.f19473t.h();
        } else {
            if (this.f19473t.n() == 200) {
                this.f19468o += "Respuesta:" + this.f19473t.o();
                this.f19475v.fromJSonString(this.f19473t.o(), null);
                this.f19474u.H(this.f19475v.getgxTv_Sdtsdt_Suscripciones_Suscripciones().Z(false), null);
                this.f19466m = this.f19474u.Z(false);
                i();
                if (this.f19464k) {
                    this.f19464k = true;
                    j();
                    return;
                }
                this.f19468o += d0.newLine() + "SDT2:" + this.f19466m;
                b2.h m10 = b2.a.f5233a.m();
                this.f19470q = m10;
                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19463j));
                this.f19470q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19468o));
                this.f19471r = b2.a.f5233a.c("log_guarda", this.f19470q);
                j();
            }
            this.f19468o += "ErrorEstatus:" + d0.str(this.f19473t.h(), 10, 2) + "-" + d0.trim(this.f19473t.i());
            sb2 = new StringBuilder();
            h10 = this.f19473t.n();
        }
        sb2.append(d0.str(h10, 10, 2));
        sb2.append("-");
        sb2.append(d0.trim(this.f19473t.i()));
        this.f19469p = sb2.toString();
        b2.h m11 = b2.a.f5233a.m();
        this.f19470q = m11;
        m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19463j));
        this.f19470q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19469p));
        this.f19471r = b2.a.f5233a.c("log_guarda_error", this.f19470q);
        b2.h m102 = b2.a.f5233a.m();
        this.f19470q = m102;
        m102.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19463j));
        this.f19470q.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19468o));
        this.f19471r = b2.a.f5233a.c("log_guarda", this.f19470q);
        j();
    }
}
