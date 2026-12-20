package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientInformation;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.genexuscore.genexus.common.SdtLocationInfo;
import com.genexuscore.genexus.common.SdtMaps;
import com.lacomerapp.mobile.propiedadofflinebool;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class ldevicelocation extends y implements b2.g {
    private boolean A;
    private boolean B;
    private String C;
    private String D;
    private boolean[] E;
    private boolean[] F;
    private boolean[] G;
    private String[] H;
    private SdtLocationInfo I;

    /* renamed from: i, reason: collision with root package name */
    private byte f18390i;

    /* renamed from: j, reason: collision with root package name */
    private byte f18391j;

    /* renamed from: k, reason: collision with root package name */
    private short f18392k;

    /* renamed from: l, reason: collision with root package name */
    private short f18393l;

    /* renamed from: m, reason: collision with root package name */
    private short f18394m;

    /* renamed from: n, reason: collision with root package name */
    private String f18395n;

    /* renamed from: o, reason: collision with root package name */
    private String f18396o;

    /* renamed from: p, reason: collision with root package name */
    private String f18397p;

    /* renamed from: q, reason: collision with root package name */
    private String[] f18398q;

    /* renamed from: r, reason: collision with root package name */
    private Date f18399r;

    /* renamed from: s, reason: collision with root package name */
    private Date f18400s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f18401t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f18402u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f18403v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f18404w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f18405x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f18406y;

    /* renamed from: z, reason: collision with root package name */
    private boolean[] f18407z;

    public ldevicelocation(int i10) {
        super(i10, new u0(ldevicelocation.class), "");
    }

    private void l(String str, short s10, boolean z10, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, String[] strArr) {
        this.f18395n = str;
        this.f18392k = s10;
        this.f18401t = z10;
        this.E = zArr;
        this.F = zArr2;
        this.G = zArr3;
        this.H = strArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        boolean[] zArr2 = {false};
        boolean[] zArr3 = {false};
        String[] strArr = {""};
        k(hVar.k("LogPanel"), (short) d0.lval(hVar.k("Origen")), d0.boolval(hVar.k("IsForce")), zArr, zArr2, zArr3, strArr);
        hVar.b("ServicioHabilitado", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("LocalizacionHabilitada", d0.trim(d0.booltostr(zArr2[0])));
        hVar.b("PermiteLocalizacion", d0.trim(d0.booltostr(zArr3[0])));
        hVar.b("Geolocation", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.B = false;
        if (d0.dateCompare(d0.resetTime(d0.resetTime(this.f18399r)), d0.resetTime(d0.resetTime(this.f18400s)))) {
            this.f18394m = (short) -60;
            Date dtadd = d0.dtadd(this.f18400s, (-60) * 60);
            this.f18400s = dtadd;
            if (!this.f18399r.before(dtadd)) {
                this.f18404w = true;
                this.f18403v = true;
                this.f18402u = true;
                return;
            }
        }
        this.A = true;
    }

    protected void j() {
        this.E[0] = this.f18402u;
        this.F[0] = this.f18403v;
        this.G[0] = this.f18404w;
        this.H[0] = this.C;
        h();
        g();
    }

    public void k(String str, short s10, boolean z10, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, String[] strArr) {
        l(str, s10, z10, zArr, zArr2, zArr3, strArr);
    }

    public void m() {
        this.C = "";
        this.f18407z = new boolean[1];
        this.f18396o = "";
        this.f18399r = d0.resetTime(d0.nullDate());
        this.f18400s = d0.resetTime(d0.nullDate());
        this.D = "";
        this.I = new SdtLocationInfo(this.f28598a, this.f28599b);
        this.f18397p = "";
        this.f18398q = new String[1];
        this.f18396o = "lDeviceLocation";
    }

    protected void n() {
        SdtClientInformation sdtClientInformation;
        SdtClientInformation sdtClientInformation2;
        boolean z10 = this.f18405x;
        this.f18406y = z10;
        this.f18407z[0] = z10;
        new propiedadofflinebool(this.f28598a, this.f28599b).j("B_GEOLOCATION", this.f18407z);
        boolean z11 = this.f18407z[0];
        this.f18406y = z11;
        this.f18405x = z11;
        if (z11) {
            new lfirebasecrashv3(this.f28598a, this.f28599b).j("TR", (short) 5, this.f18396o, "********************************");
            this.C = new SdtClientStorage(this.f28598a, this.f28599b).k("@@@LOCATION_DEVICE");
            this.f18399r = this.f28600c.ctot(new SdtClientStorage(this.f28598a, this.f28599b).k("@@@LOCATION_DEVICE_TIME"), 3);
            this.f18400s = d0.nowms();
            if (d0.strcmp("", this.C) == 0 || d0.strcmp(this.f18395n, "LG") == 0 || d0.strcmp(this.f18395n, "PG") == 0) {
                this.A = true;
            } else {
                i();
                if (this.B) {
                    this.B = true;
                    j();
                    return;
                }
            }
            if (this.A) {
                byte b10 = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                this.f18390i = b10;
                if (b10 == 1) {
                    this.f18402u = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Serviceenabled();
                    sdtClientInformation = new SdtClientInformation(this.f28598a, this.f28599b);
                } else {
                    this.f18402u = true;
                    sdtClientInformation = new SdtClientInformation(this.f28598a, this.f28599b);
                }
                this.f18390i = sdtClientInformation.getgxTv_SdtClientInformation_Devicetype();
                this.f18403v = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Authorized();
                this.f18390i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                if (this.f18403v && this.f18402u) {
                    this.f18390i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                    this.f18391j = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Authorizationstatus();
                    byte b11 = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                    this.f18390i = b11;
                    byte b12 = this.f18391j;
                    if (b12 == 3 || (b12 == 4 && b11 == 1)) {
                        this.f18404w = true;
                        sdtClientInformation2 = new SdtClientInformation(this.f28598a, this.f28599b);
                    } else if (b11 == 0) {
                        this.f18404w = true;
                        sdtClientInformation2 = new SdtClientInformation(this.f28598a, this.f28599b);
                    } else {
                        this.f18404w = false;
                        sdtClientInformation2 = new SdtClientInformation(this.f28598a, this.f28599b);
                    }
                    this.f18390i = sdtClientInformation2.getgxTv_SdtClientInformation_Devicetype();
                    if (this.f18404w) {
                        this.f18390i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                        short s10 = this.f18392k;
                        this.D = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
                        this.f18390i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                        this.f18393l = (short) d0.lval(this.D);
                        this.I = new SdtMaps(this.f28598a, this.f28599b).l(0, this.f18393l, false, true);
                        String str = this.C;
                        this.f18397p = str;
                        this.f18398q[0] = str;
                        new locationinfolocationtogeolocation(this.f28598a, this.f28599b).j(this.I, this.f18398q);
                        String str2 = this.f18398q[0];
                        this.f18397p = str2;
                        this.C = str2;
                        this.f18400s = d0.nowms();
                        new SdtClientStorage(this.f28598a, this.f28599b).m("@@@LOCATION_DEVICE", d0.trim(this.C));
                        new SdtClientStorage(this.f28598a, this.f28599b).m("@@@LOCATION_DEVICE_TIME", d0.trim(this.f28600c.ttoc(this.f18400s, 10, 12, 0, 3, o2.f23978c, ":", " ")));
                    }
                }
            }
            new lfirebasecrashv3(this.f28598a, this.f28599b).j("TR", (short) 10, this.f18396o, "Ubicacion:" + this.C);
        } else {
            this.f18398q[0] = this.C;
            new ldevicelocationv4(this.f28598a, this.f28599b).j(this.f18395n, this.f18401t, this.f18398q);
            String str3 = this.f18398q[0];
            this.C = str3;
            if (d0.strcmp("", str3) != 0) {
                this.f18404w = true;
                this.f18403v = true;
                this.f18402u = true;
            }
        }
        j();
    }

    public ldevicelocation(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
