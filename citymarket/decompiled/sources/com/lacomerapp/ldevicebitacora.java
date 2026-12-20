package com.lacomerapp;

import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import com.lacomerapp.mobile.ldevicehttp;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldevicebitacora extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private h2.p K;
    private SdtsdtTokenDevice L;
    private SdtsdtTokenDevice M;
    private SdtsdtTokenDevice[] N;
    private SdtsdtBitacora O;

    /* renamed from: i, reason: collision with root package name */
    private byte f18372i;

    /* renamed from: j, reason: collision with root package name */
    private byte[] f18373j;

    /* renamed from: k, reason: collision with root package name */
    private short f18374k;

    /* renamed from: l, reason: collision with root package name */
    private short f18375l;

    /* renamed from: m, reason: collision with root package name */
    private short[] f18376m;

    /* renamed from: n, reason: collision with root package name */
    private short f18377n;

    /* renamed from: o, reason: collision with root package name */
    private int f18378o;

    /* renamed from: p, reason: collision with root package name */
    private int[] f18379p;

    /* renamed from: q, reason: collision with root package name */
    private String f18380q;

    /* renamed from: r, reason: collision with root package name */
    private String f18381r;

    /* renamed from: s, reason: collision with root package name */
    private String f18382s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f18383t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f18384u;

    /* renamed from: v, reason: collision with root package name */
    private String[] f18385v;

    /* renamed from: w, reason: collision with root package name */
    private String[] f18386w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f18387x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f18388y;

    /* renamed from: z, reason: collision with root package name */
    private String f18389z;

    public ldevicebitacora(int i10) {
        super(i10, new u0(ldevicebitacora.class), "");
    }

    private void l(String str, String str2, String str3, String str4) {
        this.D = str;
        this.f18380q = str2;
        this.E = str3;
        this.f18389z = str4;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        k(hVar.k("AutBinW"), hVar.k("LogPanel"), hVar.k("Accion"), hVar.k("Comentario"));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f18388y = false;
        if (this.f18374k <= 1) {
            this.K.clear();
            this.K.l(new addheader(this.f28598a, this.f28599b).k(HttpHeaders.CONTENT_TYPE, "application/json"), 0);
            this.f18376m[0] = this.f18375l;
            this.f18383t[0] = this.H;
            this.f18379p[0] = this.f18377n;
            this.f18384u[0] = this.I;
            this.f18385v[0] = this.B;
            this.f18386w[0] = this.J;
            this.f18387x[0] = this.C;
            new ldevicehttp(this.f28598a, this.f28599b).j(this.D, this.f18382s, HttpMethods.POST, this.F, this.f18378o, this.f18372i, this.G, (short) 4, this.A, "rest/ServiceEncBitacora", this.K, this.f18376m, this.f18383t, this.f18379p, this.f18384u, this.f18385v, this.f18386w, this.f18387x);
            short s10 = this.f18376m[0];
            this.f18375l = s10;
            this.H = this.f18383t[0];
            short s11 = (short) this.f18379p[0];
            this.f18377n = s11;
            this.I = this.f18384u[0];
            this.B = this.f18385v[0];
            this.J = this.f18386w[0];
            this.C = this.f18387x[0];
            if (s10 == 0 && s11 == 200) {
                return;
            }
            this.f18374k = (short) (this.f18374k + 1);
            i();
        }
    }

    protected void j() {
        h();
        g();
    }

    public void k(String str, String str2, String str3, String str4) {
        l(str, str2, str3, str4);
    }

    public void m() {
        this.L = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.M = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.N = new SdtsdtTokenDevice[1];
        this.O = new SdtsdtBitacora(this.f28598a, this.f28599b);
        this.A = "";
        this.f18381r = "";
        this.f18373j = new byte[1];
        this.F = "";
        this.G = "";
        this.K = new h2.p(SdtsdtHeader_sdtHeaderItem.class, "sdtHeaderItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18376m = new short[1];
        this.H = "";
        this.f18383t = new String[1];
        this.f18379p = new int[1];
        this.I = "";
        this.f18384u = new String[1];
        this.B = "";
        this.f18385v = new String[1];
        this.J = "";
        this.f18386w = new String[1];
        this.C = "";
        this.f18387x = new String[1];
        this.f18382s = "lDeviceBitacora";
    }

    protected void n() {
        SdtsdtTokenDevice sdtsdtTokenDevice = this.L;
        this.M = sdtsdtTokenDevice;
        this.N[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.D, this.N);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.N[0];
        this.M = sdtsdtTokenDevice2;
        this.L = sdtsdtTokenDevice2;
        SdtsdtBitacora sdtsdtBitacora = new SdtsdtBitacora(this.f28598a, this.f28599b);
        this.O = sdtsdtBitacora;
        sdtsdtBitacora.setgxTv_SdtsdtBitacora_Accion(this.E);
        this.O.setgxTv_SdtsdtBitacora_Autbinw(this.D);
        this.O.setgxTv_SdtsdtBitacora_Comentario(this.f18389z);
        this.O.setgxTv_SdtsdtBitacora_Logpanel(this.f18380q);
        String jSonString = this.O.toJSonString(false, true);
        this.A = jSonString;
        this.f18381r = jSonString;
        this.f18384u[0] = jSonString;
        new lpem_001e(this.f28598a, this.f28599b).j(this.A, this.f18384u);
        String str = this.f18384u[0];
        this.f18381r = str;
        this.A = str;
        this.A = "{\"pem\":\"" + this.A + "\"}";
        this.f18373j[0] = this.f18372i;
        this.f18384u[0] = this.F;
        this.f18379p[0] = this.f18378o;
        this.f18383t[0] = this.G;
        new detailfromurl(this.f28598a, this.f28599b).j(this.D, this.f18373j, this.f18384u, this.f18379p, this.f18383t);
        this.f18372i = this.f18373j[0];
        this.F = this.f18384u[0];
        this.f18378o = this.f18379p[0];
        this.G = this.f18383t[0];
        i();
        j();
    }

    public ldevicebitacora(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
