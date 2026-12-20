package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class get_mone_ingreso extends y implements b2.g {
    private b2.h A;
    private b2.d B;
    private b2.b C;
    private String[] D;
    private String[] E;
    private boolean[] F;
    private h2.p G;
    private SdtSdtConsultaCliDos H;
    private SdtSdtConsultaCliDos[] I;
    private SdtsdtWallets_sdtWalletsItem J;

    /* renamed from: i, reason: collision with root package name */
    private byte f18147i;

    /* renamed from: j, reason: collision with root package name */
    private short f18148j;

    /* renamed from: k, reason: collision with root package name */
    private int f18149k;

    /* renamed from: l, reason: collision with root package name */
    private long f18150l;

    /* renamed from: m, reason: collision with root package name */
    private String f18151m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18152n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18153o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18154p;

    /* renamed from: q, reason: collision with root package name */
    private boolean[] f18155q;

    /* renamed from: r, reason: collision with root package name */
    private String f18156r;

    /* renamed from: s, reason: collision with root package name */
    private String f18157s;

    /* renamed from: t, reason: collision with root package name */
    private String f18158t;

    /* renamed from: u, reason: collision with root package name */
    private String f18159u;

    /* renamed from: v, reason: collision with root package name */
    private String f18160v;

    /* renamed from: w, reason: collision with root package name */
    private String f18161w;

    /* renamed from: x, reason: collision with root package name */
    private String f18162x;

    /* renamed from: y, reason: collision with root package name */
    private String f18163y;

    /* renamed from: z, reason: collision with root package name */
    private b2.h f18164z;

    public get_mone_ingreso(int i10) {
        super(i10, new u0(get_mone_ingreso.class), "");
    }

    private void k(String str, String str2, long j10, String str3, byte b10, String[] strArr, String[] strArr2, boolean[] zArr) {
        this.f18157s = str;
        this.f18158t = str2;
        this.f18150l = j10;
        this.f18156r = str3;
        this.f18147i = b10;
        this.D = strArr;
        this.E = strArr2;
        this.F = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        boolean[] zArr = {false};
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteID")), hVar.k("WalletJSON"), (byte) d0.lval(hVar.k("tipoTarjeta")), strArr, strArr2, zArr);
        hVar.b("Monedero", d0.trim(strArr[0]));
        hVar.b("Mensaje", d0.trim(strArr2[0]));
        hVar.b("Error", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.D[0] = this.f18159u;
        this.E[0] = this.f18160v;
        this.F[0] = this.f18153o;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, byte b10, String[] strArr, String[] strArr2, boolean[] zArr) {
        k(str, str2, j10, str3, b10, strArr, strArr2, zArr);
    }

    public void l() {
        this.f18159u = "";
        this.f18160v = "";
        this.f18151m = "";
        this.f18155q = new boolean[1];
        this.f18161w = "";
        this.G = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
        this.H = new SdtSdtConsultaCliDos(this.f28598a, this.f28599b);
        this.I = new SdtSdtConsultaCliDos[1];
        this.f18162x = "";
        this.f18152n = new String[1];
        this.J = new SdtsdtWallets_sdtWalletsItem(this.f28598a, this.f28599b);
        this.C = b2.a.f5233a.k();
        this.f18163y = "";
        this.f18151m = "Get_Mone_Ingreso";
    }

    protected void m() {
        this.f18155q[0] = this.f18154p;
        this.f18152n[0] = this.f18161w;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f18157s, this.f18150l, true, this.f18151m, this.f18155q, this.f18152n);
        boolean z10 = this.f18155q[0];
        this.f18154p = z10;
        this.f18161w = this.f18152n[0];
        if (z10) {
            this.G = new h2.p(SdtsdtWallets_sdtWalletsItem.class, "sdtWalletsItem", "LaComerApp_PerfHorario", this.f28598a);
            if (d0.strcmp("", this.f18156r) != 0) {
                this.G.H(this.f18156r, null);
            }
            b2.h m10 = b2.a.f5233a.m();
            this.f18164z = m10;
            m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18157s));
            this.f18164z.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18158t));
            this.f18164z.b("2", d0.trim(d0.str(this.f18150l, 10, 0)));
            this.I[0] = this.H;
            this.f18152n[0] = this.f18162x;
            b2.h c10 = b2.a.f5233a.c("pconsultaclienteinfo", this.f18164z);
            this.A = c10;
            if (c10 != null) {
                b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                this.B = dVar;
                if (dVar != null) {
                    if (this.H == null) {
                        this.H = new SdtSdtConsultaCliDos(this.f28598a, this.f28599b);
                    }
                    this.H.entitytosdt(this.B);
                }
                this.f18162x = this.A.k("2");
            }
            this.f18159u = this.H.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nleal();
            short size = (short) this.G.size();
            this.f18148j = size;
            if (size > 0) {
                this.f18149k = 1;
                while (true) {
                    if (this.f18149k > this.G.size()) {
                        break;
                    }
                    SdtsdtWallets_sdtWalletsItem sdtsdtWallets_sdtWalletsItem = (SdtsdtWallets_sdtWalletsItem) this.G.elementAt(this.f18149k - 1);
                    this.J = sdtsdtWallets_sdtWalletsItem;
                    if (d0.strcmp(d0.trim(sdtsdtWallets_sdtWalletsItem.getgxTv_SdtsdtWallets_sdtWalletsItem_Number()), this.H.getgxTv_SdtSdtConsultaCliDos_Datosclientedosvo().getgxTv_SdtSdtConsultaCliDos_datosClienteDosVO_Nleal()) == 0) {
                        this.f18159u = "";
                        break;
                    }
                    this.f18149k++;
                }
            }
            this.G.clear();
            if (d0.strcmp(this.C.b("debug"), "S") == 0) {
                this.f18163y = "&Monedero(" + this.f18159u + ")";
                b2.h m11 = b2.a.f5233a.m();
                this.f18164z = m11;
                m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f18151m));
                this.f18164z.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f18163y));
                this.A = b2.a.f5233a.c("log_guarda", this.f18164z);
            }
        }
        i();
    }
}
