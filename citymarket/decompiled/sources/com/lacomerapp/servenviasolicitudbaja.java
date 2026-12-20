package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class servenviasolicitudbaja extends y implements b2.g {
    private SdtSDTService A;

    /* renamed from: i, reason: collision with root package name */
    private short f22361i;

    /* renamed from: j, reason: collision with root package name */
    private long f22362j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f22363k;

    /* renamed from: l, reason: collision with root package name */
    private String f22364l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f22365m;

    /* renamed from: n, reason: collision with root package name */
    private String f22366n;

    /* renamed from: o, reason: collision with root package name */
    private String f22367o;

    /* renamed from: p, reason: collision with root package name */
    private String f22368p;

    /* renamed from: q, reason: collision with root package name */
    private String f22369q;

    /* renamed from: r, reason: collision with root package name */
    private String f22370r;

    /* renamed from: s, reason: collision with root package name */
    private String f22371s;

    /* renamed from: t, reason: collision with root package name */
    private b2.h f22372t;

    /* renamed from: u, reason: collision with root package name */
    private b2.h f22373u;

    /* renamed from: v, reason: collision with root package name */
    private s6.c f22374v;

    /* renamed from: w, reason: collision with root package name */
    private SdtRequest_SolicitudBaja f22375w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f22376x;

    /* renamed from: y, reason: collision with root package name */
    private boolean[] f22377y;

    /* renamed from: z, reason: collision with root package name */
    private SdtSDT_Response_status f22378z;

    public servenviasolicitudbaja(int i10) {
        super(i10, new u0(servenviasolicitudbaja.class), "");
    }

    private void k(long j10, String str, String str2, String[] strArr, boolean[] zArr) {
        this.f22362j = j10;
        this.f22366n = str;
        this.f22367o = str2;
        this.f22376x = strArr;
        this.f22377y = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        boolean[] zArr = {false};
        j(d0.lval(hVar.k("idCliente")), hVar.k("CorreoElectronico"), hVar.k("motivoBaja"), strArr, zArr);
        hVar.b("Mensaje", d0.trim(strArr[0]));
        hVar.b("Error", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22376x[0] = this.f22368p;
        this.f22377y[0] = this.f22365m;
        h();
        g();
    }

    public void j(long j10, String str, String str2, String[] strArr, boolean[] zArr) {
        k(j10, str, str2, strArr, zArr);
    }

    public void l() {
        this.f22368p = "";
        this.f22369q = "";
        this.f22363k = new String[1];
        this.A = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22370r = "";
        this.f22374v = new s6.c();
        this.f22375w = new SdtRequest_SolicitudBaja(this.f28598a, this.f28599b);
        this.f22371s = "";
        this.f22378z = new SdtSDT_Response_status(this.f28598a, this.f28599b);
        this.f22364l = "servEnviaSolicitudBaja";
    }

    protected void m() {
        this.f22363k[0] = this.f22369q;
        new prc_servicioslocal(this.f28598a, this.f28599b).j("SolicitudBaja", this.f22363k);
        String str = this.f22363k[0];
        this.f22369q = str;
        this.A.fromJSonString(str, null);
        this.f22370r = this.A.getgxTv_SdtSDTService_Servicioname();
        this.f22374v.q(this.A.getgxTv_SdtSDTService_Serviciohost());
        this.f22374v.s(this.A.getgxTv_SdtSDTService_Servicioport());
        this.f22374v.v(this.A.getgxTv_SdtSDTService_Serviciosecure());
        this.f22374v.p(this.A.getgxTv_SdtSDTService_Serviciobaseurl());
        this.f22375w.setgxTv_SdtRequest_SolicitudBaja_Correo(this.f22366n);
        this.f22375w.setgxTv_SdtRequest_SolicitudBaja_Idcliente(this.f22362j);
        this.f22375w.setgxTv_SdtRequest_SolicitudBaja_Motivo(this.f22367o);
        String jSonString = this.f22375w.toJSonString(false, true);
        this.f22371s = jSonString;
        this.f22374v.d(jSonString);
        this.f22374v.f(HttpMethods.POST, this.f22370r);
        this.f22371s = this.f22374v.o();
        if (this.f22374v.h() == 0) {
            String o10 = this.f22374v.o();
            this.f22371s = o10;
            this.f22378z.fromJSonString(o10, null);
            this.f22361i = (short) this.f22378z.getgxTv_SdtSDT_Response_status_Status();
            this.f22368p = this.f22378z.getgxTv_SdtSDT_Response_status_Mensaje();
            this.f22365m = false;
        } else {
            this.f22368p = "Ocurrió un error al enviar la solicitud de eliminación de cuenta, favor de intentar más tarde.";
            this.f22365m = true;
            b2.h m10 = b2.a.f5233a.m();
            this.f22372t = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f22364l));
            this.f22372t.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f22371s + " " + d0.str(this.f22374v.h(), 10, 2) + " " + this.f22374v.i()));
            this.f22373u = b2.a.f5233a.c("log_guarda_error", this.f22372t);
        }
        i();
    }
}
