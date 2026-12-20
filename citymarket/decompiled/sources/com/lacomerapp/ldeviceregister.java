package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldeviceregister extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f18444i;

    /* renamed from: j, reason: collision with root package name */
    private byte f18445j;

    /* renamed from: k, reason: collision with root package name */
    private short f18446k;

    /* renamed from: l, reason: collision with root package name */
    private short f18447l;

    /* renamed from: m, reason: collision with root package name */
    private long f18448m;

    /* renamed from: n, reason: collision with root package name */
    private String f18449n;

    /* renamed from: o, reason: collision with root package name */
    private String f18450o;

    /* renamed from: p, reason: collision with root package name */
    private String f18451p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f18452q;

    /* renamed from: r, reason: collision with root package name */
    private String f18453r;

    /* renamed from: s, reason: collision with root package name */
    private String f18454s;

    /* renamed from: t, reason: collision with root package name */
    private String f18455t;

    /* renamed from: u, reason: collision with root package name */
    private b2.h f18456u;

    /* renamed from: v, reason: collision with root package name */
    private b2.h f18457v;

    /* renamed from: w, reason: collision with root package name */
    private SdtsdtServicioRegistroDevices f18458w;

    public ldeviceregister(int i10) {
        super(i10, new u0(ldeviceregister.class), "");
    }

    private void k(String str, short s10, byte b10, String str2, String str3, String str4, byte b11, long j10, short s11) {
        this.f18454s = str;
        this.f18446k = s10;
        this.f18444i = b10;
        this.f18455t = str2;
        this.f18449n = str3;
        this.f18450o = str4;
        this.f18445j = b11;
        this.f18448m = j10;
        this.f18447l = s11;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("Autbinw"), (short) d0.lval(hVar.k("TipoOperacion")), (byte) d0.lval(hVar.k("DeviceType")), hVar.k("DeviceID"), hVar.k("DeviceToken"), hVar.k("DeviceName"), (byte) d0.lval(hVar.k("TipoAplicacion")), d0.lval(hVar.k("ClienteId")), (short) d0.lval(hVar.k("Login")));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, short s10, byte b10, String str2, String str3, String str4, byte b11, long j10, short s11) {
        k(str, s10, b10, str2, str3, str4, b11, j10, s11);
    }

    public void l() {
        this.f18458w = new SdtsdtServicioRegistroDevices(this.f28598a, this.f28599b);
        this.f18453r = "";
        this.f18451p = "";
        this.f18452q = new String[1];
    }

    protected void m() {
        SdtsdtServicioRegistroDevices sdtsdtServicioRegistroDevices = new SdtsdtServicioRegistroDevices(this.f28598a, this.f28599b);
        this.f18458w = sdtsdtServicioRegistroDevices;
        sdtsdtServicioRegistroDevices.setgxTv_SdtsdtServicioRegistroDevices_Tipooperacion((byte) this.f18446k);
        this.f18458w.setgxTv_SdtsdtServicioRegistroDevices_Devicetype(this.f18444i);
        this.f18458w.setgxTv_SdtsdtServicioRegistroDevices_Deviceid(this.f18455t);
        this.f18458w.setgxTv_SdtsdtServicioRegistroDevices_Devicetoken(this.f18449n);
        this.f18458w.setgxTv_SdtsdtServicioRegistroDevices_Devicename(this.f18450o);
        this.f18458w.setgxTv_SdtsdtServicioRegistroDevices_Devicesformato(this.f18445j);
        this.f18458w.setgxTv_SdtsdtServicioRegistroDevices_Clieid(this.f18448m);
        this.f18458w.setgxTv_SdtsdtServicioRegistroDevices_Login((byte) this.f18447l);
        String str = this.f18453r;
        this.f18451p = str;
        this.f18452q[0] = str;
        new lpem_001e(this.f28598a, this.f28599b).j(this.f18458w.toJSonString(false, true), this.f18452q);
        String str2 = this.f18452q[0];
        this.f18451p = str2;
        this.f18453r = str2;
        b2.h m10 = b2.a.f5233a.m();
        this.f18456u = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18454s));
        this.f18456u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18453r));
        this.f18457v = b2.a.f5233a.c("mobile.servicedeviceregister", this.f18456u);
        i();
    }
}
