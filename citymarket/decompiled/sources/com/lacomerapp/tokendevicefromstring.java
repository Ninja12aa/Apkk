package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class tokendevicefromstring extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f22699i;

    /* renamed from: j, reason: collision with root package name */
    private SdtsdtTokenDevice[] f22700j;

    /* renamed from: k, reason: collision with root package name */
    private SdtsdtTokenDevice f22701k;

    public tokendevicefromstring(int i10) {
        super(i10, new u0(tokendevicefromstring.class), "");
    }

    private void k(String str, SdtsdtTokenDevice[] sdtsdtTokenDeviceArr) {
        this.f22699i = str;
        this.f22700j = sdtsdtTokenDeviceArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtsdtTokenDevice[] sdtsdtTokenDeviceArr = {new SdtsdtTokenDevice()};
        j(hVar.k("AutBinW"), sdtsdtTokenDeviceArr);
        b2.d j10 = b2.a.f5233a.j("", "sdtTokenDevice", null);
        SdtsdtTokenDevice sdtsdtTokenDevice = sdtsdtTokenDeviceArr[0];
        if (sdtsdtTokenDevice != null) {
            sdtsdtTokenDevice.sdttoentity(j10);
        }
        hVar.b("sdtTokenDevice", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22700j[0] = this.f22701k;
        h();
        g();
    }

    public void j(String str, SdtsdtTokenDevice[] sdtsdtTokenDeviceArr) {
        k(str, sdtsdtTokenDeviceArr);
    }

    public void l() {
        this.f22701k = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f22701k.fromJSonString(new lpem_001d(this.f28598a, this.f28599b).k(this.f22699i), null);
        i();
    }

    public tokendevicefromstring(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
