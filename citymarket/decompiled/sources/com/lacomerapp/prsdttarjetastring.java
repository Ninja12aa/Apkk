package com.lacomerapp;

import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prsdttarjetastring extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private long f19721i;

    /* renamed from: j, reason: collision with root package name */
    private String f19722j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f19723k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f19724l;

    /* renamed from: m, reason: collision with root package name */
    private boolean[] f19725m;

    /* renamed from: n, reason: collision with root package name */
    private String f19726n;

    /* renamed from: o, reason: collision with root package name */
    private String f19727o;

    /* renamed from: p, reason: collision with root package name */
    private String f19728p;

    /* renamed from: q, reason: collision with root package name */
    private String f19729q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f19730r;

    /* renamed from: s, reason: collision with root package name */
    private SdtSDTTarjetaPrincipal f19731s;

    public prsdttarjetastring(int i10) {
        super(i10, new u0(prsdttarjetastring.class), "");
    }

    private void k(String str, String str2, long j10, SdtSDTTarjetaPrincipal sdtSDTTarjetaPrincipal, String[] strArr) {
        this.f19726n = str;
        this.f19727o = str2;
        this.f19721i = j10;
        this.f19731s = sdtSDTTarjetaPrincipal;
        this.f19730r = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTTarjetaPrincipal sdtSDTTarjetaPrincipal = new SdtSDTTarjetaPrincipal();
        String[] strArr = {""};
        String k10 = hVar.k("AutBinW");
        String k11 = hVar.k("TokenRestric");
        long lval = d0.lval(hVar.k("ClienteId"));
        b2.d dVar = (b2.d) hVar.a("SDTTarjetaPrincipal");
        if (dVar != null) {
            sdtSDTTarjetaPrincipal.entitytosdt(dVar);
        }
        j(k10, k11, lval, sdtSDTTarjetaPrincipal, strArr);
        hVar.b("Tarjeta", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19730r[0] = this.f19728p;
        h();
        g();
    }

    public void j(String str, String str2, long j10, SdtSDTTarjetaPrincipal sdtSDTTarjetaPrincipal, String[] strArr) {
        k(str, str2, j10, sdtSDTTarjetaPrincipal, strArr);
    }

    public void l() {
        this.f19728p = "";
        this.f19725m = new boolean[1];
        this.f19729q = "";
        this.f19723k = new String[1];
        this.f19722j = "PRSDTTarjetaString";
    }

    protected void m() {
        this.f19725m[0] = this.f19724l;
        this.f19723k[0] = this.f19729q;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f19726n, this.f19721i, false, this.f19722j, this.f19725m, this.f19723k);
        boolean z10 = this.f19725m[0];
        this.f19724l = z10;
        this.f19729q = this.f19723k[0];
        if (z10) {
            this.f19728p = this.f19731s.toJSonString(false, true);
        }
        i();
    }
}
