package com.lacomerapp;

import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_validaseleccioncupon extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19549i;

    /* renamed from: j, reason: collision with root package name */
    private int f19550j;

    /* renamed from: k, reason: collision with root package name */
    private long f19551k;

    /* renamed from: l, reason: collision with root package name */
    private String f19552l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f19553m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f19554n;

    /* renamed from: o, reason: collision with root package name */
    private boolean[] f19555o;

    /* renamed from: p, reason: collision with root package name */
    private String f19556p;

    /* renamed from: q, reason: collision with root package name */
    private String f19557q;

    /* renamed from: r, reason: collision with root package name */
    private String f19558r;

    /* renamed from: s, reason: collision with root package name */
    private String f19559s;

    /* renamed from: t, reason: collision with root package name */
    private short[] f19560t;

    /* renamed from: u, reason: collision with root package name */
    private h2.p f19561u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSDTCupon_Cupon f19562v;

    public prc_validaseleccioncupon(int i10) {
        super(i10, new u0(prc_validaseleccioncupon.class), "");
    }

    private void k(String str, String str2, long j10, String str3, short[] sArr) {
        this.f19556p = str;
        this.f19557q = str2;
        this.f19551k = j10;
        this.f19558r = str3;
        this.f19560t = sArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("AutBinW"), hVar.k("TokenRestric"), d0.lval(hVar.k("ClienteId")), hVar.k("CuponesJSON"), new short[]{0});
        hVar.b("Item", d0.trim(d0.str(r8[0], 4, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19560t[0] = this.f19549i;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, short[] sArr) {
        k(str, str2, j10, str3, sArr);
    }

    public void l() {
        this.f19552l = "";
        this.f19555o = new boolean[1];
        this.f19559s = "";
        this.f19553m = new String[1];
        this.f19561u = new h2.p(SdtSDTCupon_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.f19562v = new SdtSDTCupon_Cupon(this.f28598a, this.f28599b);
        this.f19552l = "prc_ValidaSeleccionCupon";
    }

    protected void m() {
        this.f19555o[0] = this.f19554n;
        this.f19553m[0] = this.f19559s;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f19556p, this.f19551k, false, this.f19552l, this.f19555o, this.f19553m);
        boolean z10 = this.f19555o[0];
        this.f19554n = z10;
        this.f19559s = this.f19553m[0];
        if (z10) {
            this.f19561u.H(this.f19558r, null);
            this.f19549i = (short) 0;
            this.f19550j = 1;
            while (this.f19550j <= this.f19561u.size()) {
                SdtSDTCupon_Cupon sdtSDTCupon_Cupon = (SdtSDTCupon_Cupon) this.f19561u.elementAt(this.f19550j - 1);
                this.f19562v = sdtSDTCupon_Cupon;
                if (sdtSDTCupon_Cupon.getgxTv_SdtSDTCupon_Cupon_Isselect()) {
                    this.f19549i = (short) (this.f19549i + 1);
                }
                this.f19550j++;
            }
        }
        i();
    }
}
