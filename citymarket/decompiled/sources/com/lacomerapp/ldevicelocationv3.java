package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientInformation;
import com.genexuscore.genexus.common.SdtLocationInfo;
import com.genexuscore.genexus.common.SdtMaps;
import com.lacomerapp.mobile.propiedadofflinebool;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class ldevicelocationv3 extends y implements b2.g {
    private boolean A;
    private String B;
    private String C;
    private String D;
    private boolean[] E;
    private boolean[] F;
    private boolean[] G;
    private String[] H;
    private SdtLocationInfo I;

    /* renamed from: i, reason: collision with root package name */
    private byte f18408i;

    /* renamed from: j, reason: collision with root package name */
    private byte f18409j;

    /* renamed from: k, reason: collision with root package name */
    private short f18410k;

    /* renamed from: l, reason: collision with root package name */
    private short f18411l;

    /* renamed from: m, reason: collision with root package name */
    private String f18412m;

    /* renamed from: n, reason: collision with root package name */
    private String f18413n;

    /* renamed from: o, reason: collision with root package name */
    private String f18414o;

    /* renamed from: p, reason: collision with root package name */
    private String[] f18415p;

    /* renamed from: q, reason: collision with root package name */
    private String f18416q;

    /* renamed from: r, reason: collision with root package name */
    private Date f18417r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f18418s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f18419t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f18420u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f18421v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f18422w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f18423x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f18424y;

    /* renamed from: z, reason: collision with root package name */
    private boolean[] f18425z;

    public ldevicelocationv3(int i10) {
        super(i10, new u0(ldevicelocationv3.class), "");
    }

    private void k(String str, short s10, boolean z10, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, String[] strArr) {
        this.f18412m = str;
        this.f18410k = s10;
        this.f18418s = z10;
        this.E = zArr;
        this.F = zArr2;
        this.G = zArr3;
        this.H = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        boolean[] zArr2 = {false};
        boolean[] zArr3 = {false};
        String[] strArr = {""};
        j(hVar.k("LogPanel"), (short) d0.lval(hVar.k("Origen")), d0.boolval(hVar.k("IsForce")), zArr, zArr2, zArr3, strArr);
        hVar.b("ServicioHabilitado", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("LocalizacionHabilitada", d0.trim(d0.booltostr(zArr2[0])));
        hVar.b("PermiteLocalizacion", d0.trim(d0.booltostr(zArr3[0])));
        hVar.b("Geolocation", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.E[0] = this.f18419t;
        this.F[0] = this.f18420u;
        this.G[0] = this.f18421v;
        this.H[0] = this.C;
        h();
        g();
    }

    public void j(String str, short s10, boolean z10, boolean[] zArr, boolean[] zArr2, boolean[] zArr3, String[] strArr) {
        k(str, s10, z10, zArr, zArr2, zArr3, strArr);
    }

    public void l() {
        this.C = "";
        this.f18417r = d0.resetTime(d0.nullDate());
        this.f18413n = "";
        this.f18425z = new boolean[1];
        this.B = "";
        this.D = "";
        this.I = new SdtLocationInfo(this.f28598a, this.f28599b);
        this.f18414o = "";
        this.f18415p = new String[1];
        this.f18416q = "lDeviceLocationv3";
    }

    protected void m() {
        SdtClientInformation sdtClientInformation;
        SdtClientInformation sdtClientInformation2;
        boolean z10 = this.f18422w;
        this.f18423x = z10;
        this.f18425z[0] = z10;
        new propiedadofflinebool(this.f28598a, this.f28599b).j("B_GEOLOCATION", this.f18425z);
        boolean z11 = this.f18425z[0];
        this.f18423x = z11;
        this.f18422w = z11;
        if (z11) {
            this.f18417r = d0.nowms();
            this.f18413n = "DEVICE_LOCATION";
            this.f18425z[0] = this.f18424y;
            this.f18415p[0] = this.B;
            new ldevicestoreget(this.f28598a, this.f28599b).j("", 0L, this.f18413n, this.f18425z, this.f18415p);
            boolean z12 = this.f18425z[0];
            this.f18424y = z12;
            String str = this.f18415p[0];
            this.B = str;
            this.C = str;
            this.f18421v = true;
            this.f18420u = true;
            this.f18419t = true;
            if (!z12 || d0.strcmp(this.f18412m, "LG") == 0 || d0.strcmp(this.f18412m, "PG") == 0) {
                this.A = true;
            }
            if (this.A) {
                this.f18421v = false;
                this.f18420u = false;
                this.f18419t = false;
                byte b10 = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                this.f18408i = b10;
                if (b10 == 1) {
                    this.f18419t = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Serviceenabled();
                    sdtClientInformation = new SdtClientInformation(this.f28598a, this.f28599b);
                } else {
                    this.f18419t = true;
                    sdtClientInformation = new SdtClientInformation(this.f28598a, this.f28599b);
                }
                this.f18408i = sdtClientInformation.getgxTv_SdtClientInformation_Devicetype();
                this.f18420u = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Authorized();
                this.f18408i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                if (this.f18420u && this.f18419t) {
                    this.f18408i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                    this.f18409j = new SdtMaps(this.f28598a, this.f28599b).getgxTv_SdtMaps_Authorizationstatus();
                    byte b11 = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                    this.f18408i = b11;
                    byte b12 = this.f18409j;
                    if (b12 == 3 || (b12 == 4 && b11 == 1)) {
                        this.f18421v = true;
                        sdtClientInformation2 = new SdtClientInformation(this.f28598a, this.f28599b);
                    } else if (b11 == 0) {
                        this.f18421v = true;
                        sdtClientInformation2 = new SdtClientInformation(this.f28598a, this.f28599b);
                    } else {
                        this.f18421v = false;
                        sdtClientInformation2 = new SdtClientInformation(this.f28598a, this.f28599b);
                    }
                    this.f18408i = sdtClientInformation2.getgxTv_SdtClientInformation_Devicetype();
                    if (this.f18421v) {
                        this.f18408i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                        short s10 = this.f18410k;
                        this.D = WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
                        this.f18408i = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype();
                        this.f18411l = (short) d0.lval(this.D);
                        this.I = new SdtMaps(this.f28598a, this.f28599b).l(0, this.f18411l, false, true);
                        String str2 = this.C;
                        this.f18414o = str2;
                        this.f18415p[0] = str2;
                        new locationinfolocationtogeolocation(this.f28598a, this.f28599b).j(this.I, this.f18415p);
                        String str3 = this.f18415p[0];
                        this.f18414o = str3;
                        this.C = str3;
                        new ldevicestoreset(this.f28598a, this.f28599b).j("", 0L, this.f18413n, this.C, (short) 60);
                    }
                }
            }
            new lfirebasecrashv3(this.f28598a, this.f28599b).j("TR", (short) 10, this.f18416q, "Ubicacion:" + this.C);
        } else {
            this.f18415p[0] = this.C;
            new ldevicelocationv4(this.f28598a, this.f28599b).j(this.f18412m, this.f18418s, this.f18415p);
            String str4 = this.f18415p[0];
            this.C = str4;
            if (d0.strcmp("", str4) != 0) {
                this.f18421v = true;
                this.f18420u = true;
                this.f18419t = true;
            }
        }
        i();
    }

    public ldevicelocationv3(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
