package com.lacomerapp;

import com.google.api.client.http.HttpMethods;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class servicioregistrodevice extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f22415i;

    /* renamed from: j, reason: collision with root package name */
    private byte f22416j;

    /* renamed from: k, reason: collision with root package name */
    private byte f22417k;

    /* renamed from: l, reason: collision with root package name */
    private byte f22418l;

    /* renamed from: m, reason: collision with root package name */
    private long f22419m;

    /* renamed from: n, reason: collision with root package name */
    private String f22420n;

    /* renamed from: o, reason: collision with root package name */
    private String f22421o;

    /* renamed from: p, reason: collision with root package name */
    private String f22422p;

    /* renamed from: q, reason: collision with root package name */
    private Date f22423q;

    /* renamed from: r, reason: collision with root package name */
    private String f22424r;

    /* renamed from: s, reason: collision with root package name */
    private String f22425s;

    /* renamed from: t, reason: collision with root package name */
    private s6.c f22426t;

    /* renamed from: u, reason: collision with root package name */
    private SdtEstructuraTockenNotificacion f22427u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDTService f22428v;

    /* renamed from: w, reason: collision with root package name */
    private SdtSDTService f22429w;

    /* renamed from: x, reason: collision with root package name */
    private SdtSDTService[] f22430x;

    public servicioregistrodevice(int i10) {
        super(i10, new u0(servicioregistrodevice.class), "");
    }

    private void k(byte b10, byte b11, String str, String str2, String str3, byte b12, long j10, byte b13) {
        this.f22415i = b10;
        this.f22416j = b11;
        this.f22425s = str;
        this.f22420n = str2;
        this.f22421o = str3;
        this.f22417k = b12;
        this.f22419m = j10;
        this.f22418l = b13;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j((byte) d0.lval(hVar.k("TipoOperacion")), (byte) d0.lval(hVar.k("DEVICETYPE")), hVar.k("DEVICEID"), hVar.k("DEVICETOKEN"), hVar.k("DEVICENAME"), (byte) d0.lval(hVar.k("DEVICESFORMATO")), d0.lval(hVar.k("CLIEID")), (byte) d0.lval(hVar.k("LOGIN")));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(byte b10, byte b11, String str, String str2, String str3, byte b12, long j10, byte b13) {
        k(b10, b11, str, str2, str3, b12, j10, b13);
    }

    public void l() {
        this.f22423q = d0.resetTime(d0.nullDate());
        this.f22428v = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22429w = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22430x = new SdtSDTService[1];
        this.f22426t = new s6.c();
        this.f22427u = new SdtEstructuraTockenNotificacion(this.f28598a, this.f28599b);
        this.f22422p = "";
        this.f22424r = "";
    }

    protected void m() {
        this.f22423q = d0.now();
        SdtSDTService sdtSDTService = this.f22428v;
        this.f22429w = sdtSDTService;
        this.f22430x[0] = sdtSDTService;
        new lservicio_001jsoncompatible(this.f28598a, this.f28599b).j("GuardarDispositivoPost", this.f22430x);
        SdtSDTService sdtSDTService2 = this.f22430x[0];
        this.f22429w = sdtSDTService2;
        this.f22428v = sdtSDTService2;
        this.f22426t.b("Content-type", "application/json");
        this.f22426t.q(this.f22428v.getgxTv_SdtSDTService_Serviciohost());
        this.f22426t.s(this.f22428v.getgxTv_SdtSDTService_Servicioport());
        this.f22426t.w(this.f22428v.getgxTv_SdtSDTService_Serviciotimeout());
        this.f22426t.v(this.f22428v.getgxTv_SdtSDTService_Serviciosecure());
        this.f22426t.p(this.f22428v.getgxTv_SdtSDTService_Serviciobaseurl());
        if (d0.strcmp("", this.f22420n) != 0 && d0.strcmp(d0.trim(this.f22420n), "{}") != 0) {
            this.f22427u.fromJSonString(d0.trim(this.f22420n), null);
            this.f22422p = d0.strReplace(this.f22420n, "\"", "\\\"");
        }
        this.f22424r = "";
        this.f22424r += "{";
        this.f22424r += "\"TIPOOPERACION\" : " + d0.trim(d0.str(this.f22415i, 1, 0)) + ",";
        this.f22424r += "\"DEVICETYPE\" : " + d0.trim(d0.str(this.f22416j, 1, 0)) + ",";
        this.f22424r += "\"DEVICEID\" : \"" + d0.trim(this.f22425s) + "\",";
        this.f22424r += "\"DEVICETOKEN\" : \"" + d0.trim(this.f22422p) + "\",";
        this.f22424r += "\"DEVICENAME\" : \"" + d0.trim(this.f22421o) + "\",";
        this.f22424r += "\"NOTIFICATIONPLATFORM\" : \"" + d0.trim(this.f22427u.getgxTv_SdtEstructuraTockenNotificacion_Notificationplatform()) + "\",";
        this.f22424r += "\"NOTIFICATIONPLATFORMID\" : \"" + d0.trim(this.f22427u.getgxTv_SdtEstructuraTockenNotificacion_Notificationplatformid()) + "\",";
        this.f22424r += "\"DISPOSITIVOSREGISTRO\" : \"" + this.f28600c.format(this.f22423q, "99/99/9999 99:99:99") + "\",";
        this.f22424r += "\"CLIEID\" : " + d0.trim(d0.str(this.f22419m, 10, 0)) + ",";
        this.f22424r += "\"DEVICESESTATUS\" : 1,";
        this.f22424r += "\"DEVICESFORMATO\" : " + d0.trim(d0.str(this.f22417k, 1, 0)) + ",";
        this.f22424r += "\"LOGIN\" : " + d0.trim(d0.str(this.f22418l, 1, 0));
        String str = this.f22424r + "}";
        this.f22424r = str;
        this.f22426t.d(str);
        this.f22426t.f(HttpMethods.POST, "GuardarDispositivoPost");
        i();
    }
}
