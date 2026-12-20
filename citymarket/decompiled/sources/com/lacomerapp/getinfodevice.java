package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.genexuscore.genexus.client.SdtClientInformation;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.genexuscore.genexus.sd.SdtNetwork;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class getinfodevice extends y implements b2.g {
    private SdtSDTInfoDispositivo A;

    /* renamed from: i, reason: collision with root package name */
    private long f18228i;

    /* renamed from: j, reason: collision with root package name */
    private String f18229j;

    /* renamed from: k, reason: collision with root package name */
    private String f18230k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f18231l;

    /* renamed from: m, reason: collision with root package name */
    private Date f18232m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18233n;

    /* renamed from: o, reason: collision with root package name */
    private boolean[] f18234o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18235p;

    /* renamed from: q, reason: collision with root package name */
    private boolean[] f18236q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f18237r;

    /* renamed from: s, reason: collision with root package name */
    private boolean[] f18238s;

    /* renamed from: t, reason: collision with root package name */
    private String f18239t;

    /* renamed from: u, reason: collision with root package name */
    private String f18240u;

    /* renamed from: v, reason: collision with root package name */
    private String f18241v;

    /* renamed from: w, reason: collision with root package name */
    private String f18242w;

    /* renamed from: x, reason: collision with root package name */
    private String f18243x;

    /* renamed from: y, reason: collision with root package name */
    private SdtSDTInfoDispositivo[] f18244y;

    /* renamed from: z, reason: collision with root package name */
    private String[] f18245z;

    public getinfodevice(int i10) {
        super(i10, new u0(getinfodevice.class), "");
    }

    private void k(String str, String str2, String str3, String str4, long j10, String str5, SdtSDTInfoDispositivo[] sdtSDTInfoDispositivoArr, String[] strArr) {
        this.f18229j = str;
        this.f18239t = str2;
        this.f18241v = str3;
        this.f18242w = str4;
        this.f18228i = j10;
        this.f18240u = str5;
        this.f18244y = sdtSDTInfoDispositivoArr;
        this.f18245z = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTInfoDispositivo[] sdtSDTInfoDispositivoArr = {new SdtSDTInfoDispositivo()};
        String[] strArr = {""};
        j(hVar.k("LogPanel"), hVar.k("Accion"), hVar.k("Token"), hVar.k("Email"), d0.lval(hVar.k("ClieId")), hVar.k("Comentario"), sdtSDTInfoDispositivoArr, strArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTInfoDispositivo", null);
        SdtSDTInfoDispositivo sdtSDTInfoDispositivo = sdtSDTInfoDispositivoArr[0];
        if (sdtSDTInfoDispositivo != null) {
            sdtSDTInfoDispositivo.sdttoentity(j10);
        }
        hVar.b("SDTInfoDispositivo", j10);
        hVar.b("ServicioJSON", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18244y[0] = this.A;
        this.f18245z[0] = this.f18243x;
        h();
        g();
    }

    public void j(String str, String str2, String str3, String str4, long j10, String str5, SdtSDTInfoDispositivo[] sdtSDTInfoDispositivoArr, String[] strArr) {
        k(str, str2, str3, str4, j10, str5, sdtSDTInfoDispositivoArr, strArr);
    }

    public void l() {
        this.A = new SdtSDTInfoDispositivo(this.f28598a, this.f28599b);
        this.f18243x = "";
        this.f18232m = d0.resetTime(d0.nullDate());
        this.f18230k = "";
        this.f18234o = new boolean[1];
        this.f18236q = new boolean[1];
        this.f18238s = new boolean[1];
        this.f18231l = new String[1];
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        SdtSDTInfoDispositivo sdtSDTInfoDispositivo;
        SdtSDTInfoDispositivo sdtSDTInfoDispositivo2;
        String str;
        Date now = d0.now();
        this.f18232m = now;
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionnow(this.f28600c.ttoc(now, 10, 8, 0, 3, o2.f23978c, ":", " "));
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionid(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Id());
        long j10 = this.f18228i;
        if (0 == j10) {
            this.A.setgxTv_SdtSDTInfoDispositivo_Sesioncliid((long) h2.k.b(h2.g.a0(new SdtClientStorage(this.f28598a, this.f28599b).k("clieId"), ".")));
            long j11 = this.A.getgxTv_SdtSDTInfoDispositivo_Sesioncliid();
            sdtSDTInfoDispositivo = this.A;
            if (j11 == 0) {
                sdtSDTInfoDispositivo.setgxTv_SdtSDTInfoDispositivo_Sesionloginestado((byte) 0);
                this.f18230k = "";
                this.f18234o[0] = this.f18233n;
                this.f18236q[0] = this.f18235p;
                this.f18238s[0] = this.f18237r;
                this.f18231l[0] = "";
                new ldevicelocation(this.f28598a, this.f28599b).k(this.f18229j, (short) 3, false, this.f18234o, this.f18236q, this.f18238s, this.f18231l);
                this.f18233n = this.f18234o[0];
                this.f18235p = this.f18236q[0];
                this.f18237r = this.f18238s[0];
                String str2 = this.f18231l[0];
                this.f18230k = str2;
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionubicacion(str2);
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionappid(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Applicationid());
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesiondevicetype(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype());
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionosversion(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Osversion());
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionlanguage(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Language());
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionappversioncode(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Appversioncode());
                if (d0.strcmp("", this.f18242w) != 0) {
                    sdtSDTInfoDispositivo2 = this.A;
                    str = d0.trim(new SdtClientStorage(this.f28598a, this.f28599b).k("clieEmail"));
                } else {
                    sdtSDTInfoDispositivo2 = this.A;
                    str = this.f18242w;
                }
                sdtSDTInfoDispositivo2.setgxTv_SdtSDTInfoDispositivo_Sesionemail(str);
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionfoliopedido(d0.trim(new SdtClientStorage(this.f28598a, this.f28599b).k("PedidoId")));
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesiondeviceformatoid(d0.trim(new SdtClientStorage(this.f28598a, this.f28599b).k("Formato")));
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionsucid(d0.trim(new SdtClientStorage(this.f28598a, this.f28599b).k("succId")));
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionpantalla(d0.rtrim(this.f28600c.format(this.f18229j, "")));
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionaccion(this.f18239t);
                if (d0.strcmp("", this.f18241v) != 0 || d0.strcmp(this.f18241v, WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED) == 0 || d0.strcmp(this.f18241v, " ") == 0 || d0.strcmp(this.f18241v, "") == 0) {
                    this.A.setgxTv_SdtSDTInfoDispositivo_Sesiontoken(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
                } else {
                    this.A.setgxTv_SdtSDTInfoDispositivo_Sesiontoken(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                }
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesionisservicegeo(this.f18233n);
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworktype(new SdtNetwork(this.f28598a, this.f28599b).k());
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworkurlservice(new SdtNetwork(this.f28598a, this.f28599b).getgxTv_SdtNetwork_Applicationserverurl());
                this.A.setgxTv_SdtSDTInfoDispositivo_Sesioncomen(this.f18240u);
                if (d0.strcmp(this.f18239t, "LOGIN REQUEST") == 0) {
                    this.A.setgxTv_SdtSDTInfoDispositivo_Sesionloginestado((byte) 2);
                }
                i();
            }
        } else {
            this.A.setgxTv_SdtSDTInfoDispositivo_Sesioncliid(j10);
            sdtSDTInfoDispositivo = this.A;
        }
        sdtSDTInfoDispositivo.setgxTv_SdtSDTInfoDispositivo_Sesionloginestado((byte) 1);
        this.f18230k = "";
        this.f18234o[0] = this.f18233n;
        this.f18236q[0] = this.f18235p;
        this.f18238s[0] = this.f18237r;
        this.f18231l[0] = "";
        new ldevicelocation(this.f28598a, this.f28599b).k(this.f18229j, (short) 3, false, this.f18234o, this.f18236q, this.f18238s, this.f18231l);
        this.f18233n = this.f18234o[0];
        this.f18235p = this.f18236q[0];
        this.f18237r = this.f18238s[0];
        String str22 = this.f18231l[0];
        this.f18230k = str22;
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionubicacion(str22);
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionappid(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Applicationid());
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesiondevicetype(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Devicetype());
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionosversion(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Osversion());
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionlanguage(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Language());
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionappversioncode(new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Appversioncode());
        if (d0.strcmp("", this.f18242w) != 0) {
        }
        sdtSDTInfoDispositivo2.setgxTv_SdtSDTInfoDispositivo_Sesionemail(str);
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionfoliopedido(d0.trim(new SdtClientStorage(this.f28598a, this.f28599b).k("PedidoId")));
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesiondeviceformatoid(d0.trim(new SdtClientStorage(this.f28598a, this.f28599b).k("Formato")));
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionsucid(d0.trim(new SdtClientStorage(this.f28598a, this.f28599b).k("succId")));
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionpantalla(d0.rtrim(this.f28600c.format(this.f18229j, "")));
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionaccion(this.f18239t);
        if (d0.strcmp("", this.f18241v) != 0) {
        }
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesiontoken(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesionisservicegeo(this.f18233n);
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworktype(new SdtNetwork(this.f28598a, this.f28599b).k());
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesiondevicenetworkurlservice(new SdtNetwork(this.f28598a, this.f28599b).getgxTv_SdtNetwork_Applicationserverurl());
        this.A.setgxTv_SdtSDTInfoDispositivo_Sesioncomen(this.f18240u);
        if (d0.strcmp(this.f18239t, "LOGIN REQUEST") == 0) {
        }
        i();
    }
}
