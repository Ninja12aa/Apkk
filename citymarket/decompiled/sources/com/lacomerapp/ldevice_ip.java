package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.mobile.servicehttp;
import com.medallia.digital.mobilesdk.o2;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevice_ip extends y implements b2.g {
    private b2.h A;
    private v6.n B;
    private v6.n[] C;
    private b0 D;
    private SdtSDTService E;
    private SdtSDTService F;
    private SdtSDTService[] G;
    private SdtsdtDeviceIP H;
    private SdtsdtTokenDevice I;
    private SdtsdtTokenDevice J;
    private SdtsdtTokenDevice[] K;

    /* renamed from: i, reason: collision with root package name */
    private short f18336i;

    /* renamed from: j, reason: collision with root package name */
    private short f18337j;

    /* renamed from: k, reason: collision with root package name */
    private short[] f18338k;

    /* renamed from: l, reason: collision with root package name */
    private short f18339l;

    /* renamed from: m, reason: collision with root package name */
    private int[] f18340m;

    /* renamed from: n, reason: collision with root package name */
    private String f18341n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f18342o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f18343p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f18344q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f18345r;

    /* renamed from: s, reason: collision with root package name */
    private String f18346s;

    /* renamed from: t, reason: collision with root package name */
    private String f18347t;

    /* renamed from: u, reason: collision with root package name */
    private String f18348u;

    /* renamed from: v, reason: collision with root package name */
    private String f18349v;

    /* renamed from: w, reason: collision with root package name */
    private String f18350w;

    /* renamed from: x, reason: collision with root package name */
    private String f18351x;

    /* renamed from: y, reason: collision with root package name */
    private String f18352y;

    /* renamed from: z, reason: collision with root package name */
    private b2.h f18353z;

    public ldevice_ip(int i10) {
        super(i10, new u0(ldevice_ip.class), "");
    }

    private void k(String str, String str2, String str3) {
        this.f18348u = str;
        this.f18349v = str2;
        this.f18350w = str3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("AutBinw"), hVar.k("Comentario"), hVar.k("RayId"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2, String str3) {
        k(str, str2, str3);
    }

    public void l() {
        this.E = new SdtSDTService(this.f28598a, this.f28599b);
        this.F = new SdtSDTService(this.f28598a, this.f28599b);
        this.f18341n = "";
        this.G = new SdtSDTService[1];
        this.D = new b0(String.class, "internal", "");
        this.f18338k = new short[1];
        this.f18351x = "";
        this.f18342o = new String[1];
        this.f18340m = new int[1];
        this.f18352y = "";
        this.f18343p = new String[1];
        this.f18346s = "";
        this.f18344q = new String[1];
        this.B = new v6.n();
        this.C = new v6.n[1];
        this.f18347t = "";
        this.f18345r = new String[1];
        this.I = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.J = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.K = new SdtsdtTokenDevice[1];
        this.H = new SdtsdtDeviceIP(this.f28598a, this.f28599b);
        this.f18341n = "lDevice_IP";
    }

    protected void m() {
        SdtsdtDeviceIP sdtsdtDeviceIP;
        String str;
        SdtSDTService sdtSDTService = this.E;
        this.F = sdtSDTService;
        this.G[0] = sdtSDTService;
        new dpservicev2(this.f28598a, this.f28599b).j("", "IFCONFIG", false, this.f18336i, this.f18341n, (short) 0, this.G);
        SdtSDTService sdtSDTService2 = this.G[0];
        this.F = sdtSDTService2;
        this.E = sdtSDTService2;
        if (d0.strcmp("", sdtSDTService2.getgxTv_SdtSDTService_Servicioid()) == 0) {
            this.E.setgxTv_SdtSDTService_Serviciohost("ifconfig.io");
            this.E.setgxTv_SdtSDTService_Serviciobaseurl(o2.f23978c);
            this.E.setgxTv_SdtSDTService_Servicioid("IFCONFIG");
            this.E.setgxTv_SdtSDTService_Serviciolog(this.f18341n);
            this.E.setgxTv_SdtSDTService_Serviciologlevel((short) 0);
            this.E.setgxTv_SdtSDTService_Servicioname("");
            this.E.setgxTv_SdtSDTService_Servicioport(443);
            this.E.setgxTv_SdtSDTService_Serviciosecure((byte) 1);
            this.E.setgxTv_SdtSDTService_Serviciotimeout((short) 5);
        }
        this.E.setgxTv_SdtSDTService_Servicioautbinw(this.f18348u);
        this.E.setgxTv_SdtSDTService_Isoff(true);
        this.E.setgxTv_SdtSDTService_Serviciourl("all.json");
        this.f18338k[0] = this.f18337j;
        this.f18342o[0] = this.f18351x;
        this.f18340m[0] = this.f18339l;
        this.f18343p[0] = this.f18352y;
        this.f18344q[0] = this.f18346s;
        this.C[0] = this.B;
        this.f18345r[0] = this.f18347t;
        new servicehttp(this.f28598a, this.f28599b).j(this.E, false, false, this.D, this.f18338k, this.f18342o, this.f18340m, this.f18343p, this.f18344q, this.C, this.f18345r);
        short s10 = this.f18338k[0];
        this.f18337j = s10;
        this.f18351x = this.f18342o[0];
        short s11 = (short) this.f18340m[0];
        this.f18339l = s11;
        this.f18352y = this.f18343p[0];
        this.f18346s = this.f18344q[0];
        this.B = this.C[0];
        this.f18347t = this.f18345r[0];
        if (s10 == 0 && s11 == 200) {
            SdtsdtTokenDevice sdtsdtTokenDevice = this.I;
            this.J = sdtsdtTokenDevice;
            this.K[0] = sdtsdtTokenDevice;
            new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f18348u, this.K);
            SdtsdtTokenDevice sdtsdtTokenDevice2 = this.K[0];
            this.J = sdtsdtTokenDevice2;
            this.I = sdtsdtTokenDevice2;
            this.H.fromJSonString(this.f18346s, null);
            this.H.setgxTv_SdtsdtDeviceIP_Email(this.I.getgxTv_SdtsdtTokenDevice_Email());
            this.H.setgxTv_SdtsdtDeviceIP_Clieid(this.I.getgxTv_SdtsdtTokenDevice_Clienteid());
            this.H.setgxTv_SdtsdtDeviceIP_Dispid(this.I.getgxTv_SdtsdtTokenDevice_Dispositivo());
            this.H.setgxTv_SdtsdtDeviceIP_Geo(this.I.getgxTv_SdtsdtTokenDevice_Localizacion());
            if (d0.strcmp("", this.f18350w) != 0) {
                this.H.setgxTv_SdtsdtDeviceIP_Cloudflarerayid(this.f18350w);
            }
            if (this.I.getgxTv_SdtsdtTokenDevice_Networktype() == 3) {
                sdtsdtDeviceIP = this.H;
                str = "ROAMING";
            } else if (this.I.getgxTv_SdtsdtTokenDevice_Networktype() == 2) {
                sdtsdtDeviceIP = this.H;
                str = "WAN";
            } else if (this.I.getgxTv_SdtsdtTokenDevice_Networktype() == 1) {
                sdtsdtDeviceIP = this.H;
                str = "WIFI";
            } else {
                sdtsdtDeviceIP = this.H;
                str = "NONE";
            }
            sdtsdtDeviceIP.setgxTv_SdtsdtDeviceIP_Red(str);
            b2.h m10 = b2.a.f5233a.m();
            this.f18353z = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18348u));
            this.f18353z.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim("GR"));
            this.f18353z.b("2", d0.trim("IP CONFIG"));
            this.f18353z.b("3", d0.trim(d0.trim(this.f18349v) + " : " + this.H.toJSonString(false, true)));
            this.A = b2.a.f5233a.c("servicebitacorav3", this.f18353z);
        }
        i();
    }
}
