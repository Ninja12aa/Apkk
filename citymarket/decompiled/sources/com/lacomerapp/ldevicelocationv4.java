package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientInformation;
import com.genexuscore.genexus.common.SdtLocationInfo;
import com.genexuscore.genexus.common.SdtMaps;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class ldevicelocationv4 extends y implements b2.g {
    private String A;
    private String B;
    private String[] C;
    private SdtLocationInfo D;

    /* renamed from: i, reason: collision with root package name */
    private byte f18426i;

    /* renamed from: j, reason: collision with root package name */
    private byte f18427j;

    /* renamed from: k, reason: collision with root package name */
    private short f18428k;

    /* renamed from: l, reason: collision with root package name */
    private short f18429l;

    /* renamed from: m, reason: collision with root package name */
    private String f18430m;

    /* renamed from: n, reason: collision with root package name */
    private String f18431n;

    /* renamed from: o, reason: collision with root package name */
    private String f18432o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f18433p;

    /* renamed from: q, reason: collision with root package name */
    private String f18434q;

    /* renamed from: r, reason: collision with root package name */
    private Date f18435r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f18436s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f18437t;

    /* renamed from: u, reason: collision with root package name */
    private boolean[] f18438u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f18439v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f18440w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f18441x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f18442y;

    /* renamed from: z, reason: collision with root package name */
    private String f18443z;

    public ldevicelocationv4(int i10) {
        super(i10, new u0(ldevicelocationv4.class), "");
    }

    private void k(String str, boolean z10, String[] strArr) {
        this.f18430m = str;
        this.f18436s = z10;
        this.C = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("LogPanel"), d0.boolval(hVar.k("IsForce")), strArr);
        hVar.b("Geolocation", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.C[0] = this.A;
        h();
        g();
    }

    public void j(String str, boolean z10, String[] strArr) {
        k(str, z10, strArr);
    }

    public void l() {
        this.A = "";
        this.f18431n = "";
        this.f18438u = new boolean[1];
        this.f18443z = "";
        this.f18435r = d0.resetTime(d0.nullDate());
        this.B = "";
        this.D = new SdtLocationInfo(this.f28598a, this.f28599b);
        this.f18432o = "";
        this.f18433p = new String[1];
        this.f18434q = "lDeviceLocationV4";
    }

    protected void m() {
        this.f18431n = "DEVICE_LOCATION";
        this.f18438u[0] = this.f18437t;
        this.f18433p[0] = this.f18443z;
        new ldevicestoreget(this.f28598a, this.f28599b).j("", 0L, this.f18431n, this.f18438u, this.f18433p);
        boolean z10 = this.f18438u[0];
        this.f18437t = z10;
        String str = this.f18433p[0];
        this.f18443z = str;
        this.A = str;
        if (!z10 || d0.strcmp(this.f18430m, "LG") == 0 || d0.strcmp(this.f18430m, "PG") == 0) {
            this.f18439v = true;
        }
        if (this.f18439v) {
            this.f18435r = d0.nowms();
            this.f18426i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
            this.f18440w = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Serviceenabled();
            boolean z11 = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Authorized();
            this.f18441x = z11;
            if (z11 && this.f18440w) {
                byte b10 = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Authorizationstatus();
                this.f18427j = b10;
                if (b10 == 3 || b10 == 4) {
                    this.f18442y = true;
                }
                if (this.f18442y) {
                    short s10 = this.f18428k;
                    this.B = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
                    this.f18429l = (short) d0.lval(this.B);
                    this.D = new SdtMaps(this.f28598a, this.f28599b).l(0, this.f18429l, false, true);
                    String str2 = this.A;
                    this.f18432o = str2;
                    this.f18433p[0] = str2;
                    new locationinfolocationtogeolocation(this.f28598a, this.f28599b).j(this.D, this.f18433p);
                    String str3 = this.f18433p[0];
                    this.f18432o = str3;
                    this.A = str3;
                    if (d0.strcmp("", str3) != 0) {
                        new ldevicestoreset(this.f28598a, this.f28599b).j("", 0L, this.f18431n, this.A, (short) 30);
                    }
                }
            }
        }
        new lfirebasecrashv3(this.f28598a, this.f28599b).j("TR", (short) 10, this.f18434q, "Ubicacion:" + this.A);
        i();
    }

    public ldevicelocationv4(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
