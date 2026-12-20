package com.lacomerapp;

import com.google.api.client.http.HttpMethods;
import com.lacomerapp.mobile.ldevicehttp;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevice_ipv3 extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private h2.p D;
    private SdtsdtDeviceIP E;
    private SdtsdtTokenDevice F;
    private SdtsdtTokenDevice G;
    private SdtsdtTokenDevice[] H;

    /* renamed from: i, reason: collision with root package name */
    private short f18354i;

    /* renamed from: j, reason: collision with root package name */
    private short f18355j;

    /* renamed from: k, reason: collision with root package name */
    private short f18356k;

    /* renamed from: l, reason: collision with root package name */
    private short[] f18357l;

    /* renamed from: m, reason: collision with root package name */
    private short f18358m;

    /* renamed from: n, reason: collision with root package name */
    private int[] f18359n;

    /* renamed from: o, reason: collision with root package name */
    private String f18360o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f18361p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f18362q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f18363r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f18364s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f18365t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f18366u;

    /* renamed from: v, reason: collision with root package name */
    private String f18367v;

    /* renamed from: w, reason: collision with root package name */
    private String f18368w;

    /* renamed from: x, reason: collision with root package name */
    private String f18369x;

    /* renamed from: y, reason: collision with root package name */
    private String f18370y;

    /* renamed from: z, reason: collision with root package name */
    private String f18371z;

    public ldevice_ipv3(int i10) {
        super(i10, new u0(ldevice_ipv3.class), "");
    }

    private void l(String str, short s10, String str2, String str3) {
        this.f18369x = str;
        this.f18354i = s10;
        this.f18370y = str2;
        this.f18371z = str3;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        k(hVar.k("AutBinw"), (short) d0.lval(hVar.k("cStatusCode")), hVar.k("cReasonLine"), hVar.k("RayId"));
        return true;
    }

    protected void h() {
    }

    public void i() {
        SdtsdtDeviceIP sdtsdtDeviceIP;
        String str;
        this.f18366u = false;
        if (this.f18355j <= 1) {
            this.f18357l[0] = this.f18356k;
            this.f18361p[0] = this.A;
            this.f18359n[0] = this.f18358m;
            this.f18362q[0] = this.B;
            this.f18363r[0] = this.f18367v;
            this.f18364s[0] = this.C;
            this.f18365t[0] = this.f18368w;
            new ldevicehttp(this.f28598a, this.f28599b).j(this.f18369x, this.f18360o, HttpMethods.GET, "ifconfig.io", 443, (byte) 1, o2.f23978c, (short) 4, "", "all.json", this.D, this.f18357l, this.f18361p, this.f18359n, this.f18362q, this.f18363r, this.f18364s, this.f18365t);
            short s10 = this.f18357l[0];
            this.f18356k = s10;
            this.A = this.f18361p[0];
            short s11 = (short) this.f18359n[0];
            this.f18358m = s11;
            this.B = this.f18362q[0];
            this.f18367v = this.f18363r[0];
            this.C = this.f18364s[0];
            this.f18368w = this.f18365t[0];
            if (s10 != 0 || s11 != 200) {
                this.f18355j = (short) (this.f18355j + 1);
                i();
                return;
            }
            SdtsdtTokenDevice sdtsdtTokenDevice = this.F;
            this.G = sdtsdtTokenDevice;
            this.H[0] = sdtsdtTokenDevice;
            new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f18369x, this.H);
            SdtsdtTokenDevice sdtsdtTokenDevice2 = this.H[0];
            this.G = sdtsdtTokenDevice2;
            this.F = sdtsdtTokenDevice2;
            this.E.fromJSonString(this.f18367v, null);
            this.E.setgxTv_SdtsdtDeviceIP_Statuscode(this.f18354i);
            this.E.setgxTv_SdtsdtDeviceIP_Reasonline(this.f18370y);
            this.E.setgxTv_SdtsdtDeviceIP_Email(this.F.getgxTv_SdtsdtTokenDevice_Email());
            this.E.setgxTv_SdtsdtDeviceIP_Clieid(this.F.getgxTv_SdtsdtTokenDevice_Clienteid());
            this.E.setgxTv_SdtsdtDeviceIP_Dispid(this.F.getgxTv_SdtsdtTokenDevice_Dispositivo());
            this.E.setgxTv_SdtsdtDeviceIP_Geo(this.F.getgxTv_SdtsdtTokenDevice_Localizacion());
            this.E.setgxTv_SdtsdtDeviceIP_System(this.F.getgxTv_SdtsdtTokenDevice_Sys());
            if (d0.strcmp("", this.f18371z) != 0) {
                this.E.setgxTv_SdtsdtDeviceIP_Cloudflarerayid(this.f18371z);
            }
            if (this.F.getgxTv_SdtsdtTokenDevice_Networktype() == 3) {
                sdtsdtDeviceIP = this.E;
                str = "ROAMING";
            } else if (this.F.getgxTv_SdtsdtTokenDevice_Networktype() == 2) {
                sdtsdtDeviceIP = this.E;
                str = "WAN";
            } else if (this.F.getgxTv_SdtsdtTokenDevice_Networktype() == 1) {
                sdtsdtDeviceIP = this.E;
                str = "WIFI";
            } else {
                sdtsdtDeviceIP = this.E;
                str = "NONE";
            }
            sdtsdtDeviceIP.setgxTv_SdtsdtDeviceIP_Red(str);
            new ldevicebitacora(this.f28598a, this.f28599b).k(this.f18369x, "GR", "IP CONFIG", this.E.toJSonString(false, true));
        }
    }

    protected void j() {
        h();
        g();
    }

    public void k(String str, short s10, String str2, String str3) {
        l(str, s10, str2, str3);
    }

    public void m() {
        this.f18360o = "";
        this.D = new h2.p(SdtsdtHeader_sdtHeaderItem.class, "sdtHeaderItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18357l = new short[1];
        this.A = "";
        this.f18361p = new String[1];
        this.f18359n = new int[1];
        this.B = "";
        this.f18362q = new String[1];
        this.f18367v = "";
        this.f18363r = new String[1];
        this.C = "";
        this.f18364s = new String[1];
        this.f18368w = "";
        this.f18365t = new String[1];
        this.F = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.G = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.H = new SdtsdtTokenDevice[1];
        this.E = new SdtsdtDeviceIP(this.f28598a, this.f28599b);
        this.f18360o = "lDevice_IPv3";
    }

    protected void n() {
        i();
        j();
    }

    public ldevice_ipv3(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
