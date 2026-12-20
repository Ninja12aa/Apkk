package com.lacomerapp.mobile;

import b2.g;
import b2.h;
import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.SdtSDTXYZ;
import com.lacomerapp.SdtsdtTokenDevice;
import com.lacomerapp.lpem_001e;
import com.lacomerapp.tokendevicefromstring;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class lsecurebinw_003 extends y implements g {
    private boolean A;
    private boolean B;
    private boolean[] C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private String I;
    private String J;
    private String K;
    private String L;
    private String M;
    private String N;
    private String O;
    private String P;
    private String Q;
    private String R;
    private String S;
    private String T;
    private h U;
    private h V;
    private SdtSDTXYZ W;
    private boolean[] X;
    private String[] Y;
    private SdtsdtTokenDevice Z;

    /* renamed from: a0, reason: collision with root package name */
    private SdtsdtTokenDevice f19165a0;

    /* renamed from: b0, reason: collision with root package name */
    private SdtsdtTokenDevice[] f19166b0;

    /* renamed from: i, reason: collision with root package name */
    private short f19167i;

    /* renamed from: j, reason: collision with root package name */
    private short f19168j;

    /* renamed from: k, reason: collision with root package name */
    private short f19169k;

    /* renamed from: l, reason: collision with root package name */
    private long f19170l;

    /* renamed from: m, reason: collision with root package name */
    private long f19171m;

    /* renamed from: n, reason: collision with root package name */
    private long f19172n;

    /* renamed from: o, reason: collision with root package name */
    private long f19173o;

    /* renamed from: p, reason: collision with root package name */
    private long f19174p;

    /* renamed from: q, reason: collision with root package name */
    private long f19175q;

    /* renamed from: r, reason: collision with root package name */
    private String f19176r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f19177s;

    /* renamed from: t, reason: collision with root package name */
    private Date f19178t;

    /* renamed from: u, reason: collision with root package name */
    private Date f19179u;

    /* renamed from: v, reason: collision with root package name */
    private Date f19180v;

    /* renamed from: w, reason: collision with root package name */
    private Date f19181w;

    /* renamed from: x, reason: collision with root package name */
    private Date f19182x;

    /* renamed from: y, reason: collision with root package name */
    private Date f19183y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f19184z;

    public lsecurebinw_003(int i10) {
        super(i10, new u0(lsecurebinw_003.class), "");
    }

    private void k(String str, long j10, boolean z10, String str2, boolean[] zArr, String[] strArr) {
        this.D = str;
        this.f19170l = j10;
        this.f19184z = z10;
        this.E = str2;
        this.X = zArr;
        this.Y = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        boolean[] zArr = {false};
        String[] strArr = {""};
        j(hVar.k("AutBinW"), d0.lval(hVar.k("ClieId")), d0.boolval(hVar.k("ValidDeviceUser")), hVar.k("cPgmName"), zArr, strArr);
        hVar.b("isResponde", d0.trim(d0.booltostr(zArr[0])));
        hVar.b("DeviceId", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.X[0] = this.A;
        this.Y[0] = this.F;
        h();
        g();
    }

    public void j(String str, long j10, boolean z10, String str2, boolean[] zArr, String[] strArr) {
        k(str, j10, z10, str2, zArr, strArr);
    }

    public void l() {
        this.F = "";
        this.Z = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f19165a0 = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f19166b0 = new SdtsdtTokenDevice[1];
        this.G = "";
        this.H = "";
        this.I = "";
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = "";
        this.N = "";
        this.O = "";
        this.P = "";
        this.f19178t = d0.resetTime(d0.nullDate());
        this.f19180v = d0.nullDate();
        this.f19181w = d0.nullDate();
        this.f19182x = d0.nullDate();
        this.f19179u = d0.resetTime(d0.nullDate());
        this.f19183y = d0.nullDate();
        this.W = new SdtSDTXYZ(this.f28598a, this.f28599b);
        this.Q = "";
        this.f19176r = "";
        this.f19177s = new String[1];
        this.C = new boolean[1];
        this.R = "";
        this.S = "";
        this.T = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0350  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        String str;
        StringBuilder sb2;
        String str2;
        SdtsdtTokenDevice sdtsdtTokenDevice = this.Z;
        this.f19165a0 = sdtsdtTokenDevice;
        this.f19166b0[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.D, this.f19166b0);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.f19166b0[0];
        this.f19165a0 = sdtsdtTokenDevice2;
        this.Z = sdtsdtTokenDevice2;
        String ttoc = this.f28600c.ttoc(sdtsdtTokenDevice2.getgxTv_SdtsdtTokenDevice_Fechahora(), 10, 8, 0, 3, o2.f23978c, ":", " ");
        this.G = ttoc;
        if (d0.strcmp("", ttoc) != 0) {
            this.f19167i = (short) (this.f19167i + 1);
        }
        String str3 = this.Z.getgxTv_SdtsdtTokenDevice_Osname();
        this.H = str3;
        if (d0.strcmp("", str3) != 0) {
            this.f19167i = (short) (this.f19167i + 1);
        }
        String str4 = this.Z.getgxTv_SdtsdtTokenDevice_Versioncode();
        this.I = str4;
        if (d0.strcmp("", str4) != 0) {
            this.f19167i = (short) (this.f19167i + 1);
        }
        String str5 = this.Z.getgxTv_SdtsdtTokenDevice_Versionname();
        this.J = str5;
        if (d0.strcmp("", str5) != 0) {
            this.f19167i = (short) (this.f19167i + 1);
        }
        String trim = d0.trim(d0.str(this.Z.getgxTv_SdtsdtTokenDevice_Clienteid(), 10, 0));
        this.K = trim;
        if (d0.strcmp("", trim) != 0) {
            this.f19167i = (short) (this.f19167i + 1);
        }
        String str6 = this.Z.getgxTv_SdtsdtTokenDevice_Dispositivo();
        this.F = str6;
        if (d0.strcmp("", str6) != 0) {
            this.f19167i = (short) (this.f19167i + 1);
        }
        String str7 = this.Z.getgxTv_SdtsdtTokenDevice_Objeto();
        this.L = str7;
        if (d0.strcmp("", str7) != 0) {
            this.f19167i = (short) (this.f19167i + 1);
        }
        if (this.f19167i > 4) {
            if (d0.strcmp(d0.trim(this.H), "Android") == 0 || d0.strcmp(d0.trim(this.H), "iPhone") == 0 || d0.strcmp(d0.trim(this.H), "iPad") == 0 || d0.strcmp(d0.trim(this.H), "iPod") == 0 || d0.strcmp(d0.trim(this.H), "serverApp") == 0) {
                short strSearch = (short) d0.strSearch(this.I, ".", 1);
                this.f19168j = strSearch;
                String strReplace = d0.strReplace(d0.substring(this.I, 1, strSearch), ".", "");
                this.M = strReplace;
                this.f19171m = d0.lval(strReplace);
                short strSearch2 = (short) d0.strSearch(this.J, ".", 1);
                this.f19168j = strSearch2;
                String strReplace2 = d0.strReplace(d0.substring(this.J, 1, strSearch2), ".", "");
                this.N = strReplace2;
                this.f19172n = d0.lval(strReplace2);
                this.O = "15.40";
                short strSearch3 = (short) d0.strSearch("15.40", ".", 1);
                this.f19168j = strSearch3;
                String strReplace3 = d0.strReplace(d0.substring(this.O, 1, strSearch3), ".", "");
                this.O = strReplace3;
                this.f19173o = d0.lval(strReplace3);
                this.P = "15.4.0";
                short strSearch4 = (short) d0.strSearch("15.4.0", ".", 1);
                this.f19168j = strSearch4;
                String strReplace4 = d0.strReplace(d0.substring(this.P, 1, strSearch4), ".", "");
                this.P = strReplace4;
                long lval = d0.lval(strReplace4);
                this.f19174p = lval;
                long j10 = this.f19171m;
                long j11 = this.f19173o;
                if (j10 < j11 || this.f19172n < lval || j11 <= 0 || lval <= 0) {
                    this.f19169k = (short) 3;
                    sb2 = new StringBuilder();
                    sb2.append("DATACORE: 15.40 - 15.4.0 Vs");
                    sb2.append(d0.trim(d0.str(this.f19171m, 18, 0)));
                    sb2.append(" - ");
                    sb2.append(d0.trim(d0.str(this.f19172n, 18, 0)));
                    sb2.append(d0.newLine());
                    sb2.append("&nVCode: ");
                    sb2.append(d0.trim(d0.str(this.f19171m, 18, 0)));
                    sb2.append(" :: &nVName: ");
                    sb2.append(d0.trim(d0.str(this.f19172n, 18, 0)));
                    sb2.append(d0.newLine());
                    sb2.append("&nDataCoreAPP_VERSION_CODE: ");
                    sb2.append(d0.str(this.f19173o, 18, 0));
                    sb2.append(" :: &nDataCoreAPP_VERSION_NAME: ");
                    str2 = d0.str(this.f19174p, 18, 0);
                } else {
                    Date now = d0.now();
                    this.f19178t = now;
                    Date resetTime = d0.resetTime(now);
                    this.f19180v = resetTime;
                    this.f19181w = d0.dadd(resetTime, -1);
                    this.f19182x = d0.dadd(this.f19180v, 1);
                    Date ctot = this.f28600c.ctot(this.G, 3);
                    this.f19179u = ctot;
                    Date resetTime2 = d0.resetTime(ctot);
                    this.f19183y = resetTime2;
                    if ((d0.resetTime(resetTime2).after(d0.resetTime(this.f19181w)) || d0.dateCompare(d0.resetTime(this.f19183y), d0.resetTime(this.f19181w))) && (d0.resetTime(this.f19183y).before(d0.resetTime(this.f19182x)) || d0.dateCompare(d0.resetTime(this.f19183y), d0.resetTime(this.f19182x)))) {
                        if (this.f19170l > 0) {
                            long lval2 = d0.lval(this.K);
                            this.f19175q = lval2;
                            if (this.f19170l != lval2) {
                                this.f19169k = (short) 5;
                                str = "CLIENTE NO COINCIDE";
                            } else if (this.f19184z) {
                                this.W.setgxTv_SdtSDTXYZ_Deviceid(this.F);
                                this.W.setgxTv_SdtSDTXYZ_Clieid(this.f19170l);
                                String str8 = this.Q;
                                this.f19176r = str8;
                                this.f19177s[0] = str8;
                                new lpem_001e(this.f28598a, this.f28599b).j(this.W.toJSonString(false, true), this.f19177s);
                                String str9 = this.f19177s[0];
                                this.f19176r = str9;
                                this.Q = str9;
                                this.B = this.A;
                                h m10 = b2.a.f5233a.m();
                                this.U = m10;
                                m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.Q));
                                this.C[0] = this.B;
                                h c10 = b2.a.f5233a.c("matchxyz", this.U);
                                this.V = c10;
                                if (c10 != null) {
                                    this.B = d0.boolval(c10.k(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED));
                                }
                                boolean z10 = this.B;
                                this.A = z10;
                                if (!z10) {
                                    this.f19169k = (short) 6;
                                    str = "VALIDACION CLIENTE-DISPOSITIVO NO SUPERADA";
                                }
                                if (!this.A) {
                                    this.R = "############################################################################################################################" + d0.newLine() + "Verificacion V3 no superada:" + this.R + d0.newLine() + "&lAutBinW: " + this.S + d0.newLine() + "&Token1: " + this.G + d0.newLine() + "&Sistema: " + this.H + d0.newLine() + "&Token3: " + this.I + d0.newLine() + "&Token4: " + this.J + d0.newLine() + "&Token5: " + this.K + d0.newLine() + "&DeviceId: " + this.F + d0.newLine() + "&n: " + d0.str(this.f19167i, 4, 0) + d0.newLine() + "&j: " + d0.str(this.f19169k, 4, 0) + d0.newLine() + "&cObjeto: " + this.T + d0.newLine() + "&cObjetoName: " + this.L;
                                    h m11 = b2.a.f5233a.m();
                                    this.U = m11;
                                    m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.E));
                                    this.U.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.R));
                                    this.V = b2.a.f5233a.c("log_guarda_error", this.U);
                                }
                                i();
                            }
                        }
                        this.A = true;
                        if (!this.A) {
                        }
                        i();
                    }
                    this.f19169k = (short) 4;
                    str = "TOKEN INVALIDO FECHA";
                }
            } else {
                this.f19169k = (short) 2;
                sb2 = new StringBuilder();
                sb2.append("SISTEMA NO SOPORTADO: ");
                str2 = this.H;
            }
            sb2.append(str2);
            str = sb2.toString();
        } else {
            this.f19169k = (short) 1;
            str = "CADENA DE VALIDACION, INVALIDA";
        }
        this.R = str;
        if (!this.A) {
        }
        i();
    }

    public lsecurebinw_003(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
