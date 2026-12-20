package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class serviciooffline extends y implements b2.g {
    private String[] A;
    private boolean[] B;
    private String[] C;
    private boolean[] D;
    private int[] E;
    private boolean[] F;
    private byte[] G;
    private boolean[] H;
    private short[] I;
    private boolean[] J;
    private SdtSDTService K;

    /* renamed from: i, reason: collision with root package name */
    private byte f22397i;

    /* renamed from: j, reason: collision with root package name */
    private short f22398j;

    /* renamed from: k, reason: collision with root package name */
    private int f22399k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f22400l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f22401m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f22402n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f22403o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f22404p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f22405q;

    /* renamed from: r, reason: collision with root package name */
    private String f22406r;

    /* renamed from: s, reason: collision with root package name */
    private String f22407s;

    /* renamed from: t, reason: collision with root package name */
    private String f22408t;

    /* renamed from: u, reason: collision with root package name */
    private String f22409u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDTService[] f22410v;

    /* renamed from: w, reason: collision with root package name */
    private m6.n f22411w;

    /* renamed from: x, reason: collision with root package name */
    private String[] f22412x;

    /* renamed from: y, reason: collision with root package name */
    private String[] f22413y;

    /* renamed from: z, reason: collision with root package name */
    private boolean[] f22414z;

    public serviciooffline(int i10) {
        super(i10, new u0(serviciooffline.class), "");
    }

    private void k(String str, SdtSDTService[] sdtSDTServiceArr) {
        this.f22406r = str;
        this.f22410v = sdtSDTServiceArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTService[] sdtSDTServiceArr = {new SdtSDTService()};
        j(hVar.k("ServicioId"), sdtSDTServiceArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTService", null);
        SdtSDTService sdtSDTService = sdtSDTServiceArr[0];
        if (sdtSDTService != null) {
            sdtSDTService.sdttoentity(j10);
        }
        hVar.b("sdtService", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22410v[0] = this.K;
        h();
        g();
    }

    public void j(String str, SdtSDTService[] sdtSDTServiceArr) {
        k(str, sdtSDTServiceArr);
    }

    public void l() {
        this.K = new SdtSDTService(this.f28598a, this.f28599b);
        this.f22412x = new String[]{""};
        this.f22413y = new String[]{""};
        this.f22414z = new boolean[]{false};
        this.A = new String[]{""};
        this.B = new boolean[]{false};
        this.C = new String[]{""};
        this.D = new boolean[]{false};
        this.E = new int[1];
        this.F = new boolean[]{false};
        this.G = new byte[1];
        this.H = new boolean[]{false};
        this.I = new short[1];
        this.J = new boolean[]{false};
        this.f22407s = "";
        this.f22408t = "";
        this.f22409u = "";
        this.f22411w = new m6.f(this.f28599b, this.f28598a, new q(), new Object[]{new Object[]{this.f22412x, this.f22413y, this.f22414z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J}});
    }

    protected void m() {
        this.f22411w.f(0, new Object[]{this.f22406r});
        if (this.f22411w.a(0) != 101) {
            String str = this.f22413y[0];
            this.f22407s = str;
            this.f22400l = this.f22414z[0];
            this.f22408t = this.A[0];
            this.f22401m = this.B[0];
            this.f22409u = this.C[0];
            this.f22402n = this.D[0];
            this.f22399k = this.E[0];
            this.f22403o = this.F[0];
            this.f22397i = this.G[0];
            this.f22404p = this.H[0];
            this.f22398j = this.I[0];
            this.f22405q = this.J[0];
            this.K.setgxTv_SdtSDTService_Serviciobaseurl(str);
            this.K.setgxTv_SdtSDTService_Serviciohost(this.f22408t);
            this.K.setgxTv_SdtSDTService_Servicioid(this.f22406r);
            this.K.setgxTv_SdtSDTService_Servicioname(this.f22409u);
            this.K.setgxTv_SdtSDTService_Servicioport(this.f22399k);
            this.K.setgxTv_SdtSDTService_Serviciosecure(this.f22397i);
            SdtSDTService sdtSDTService = this.K;
            short s10 = this.f22398j;
            if (s10 == 0) {
                s10 = 15;
            }
            sdtSDTService.setgxTv_SdtSDTService_Serviciotimeout(s10);
        }
        this.f22411w.c(0);
        i();
    }
}
