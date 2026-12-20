package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lapp_002validalogpanel extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18277i;

    /* renamed from: j, reason: collision with root package name */
    private String f18278j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f18279k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f18280l;

    /* renamed from: m, reason: collision with root package name */
    private String f18281m;

    /* renamed from: n, reason: collision with root package name */
    private String f18282n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f18283o;

    /* renamed from: p, reason: collision with root package name */
    private boolean[] f18284p;

    public lapp_002validalogpanel(int i10) {
        super(i10, new u0(lapp_002validalogpanel.class), "");
    }

    private void k(String str, String[] strArr, boolean[] zArr) {
        this.f18277i = str;
        this.f18283o = strArr;
        this.f18284p = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        boolean[] zArr = {false};
        j(hVar.k("LogPanel"), strArr, zArr);
        hVar.b("ServJson", d0.trim(strArr[0]));
        hVar.b("IsPanel", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18283o[0] = this.f18281m;
        this.f18284p[0] = this.f18280l;
        h();
        g();
    }

    public void j(String str, String[] strArr, boolean[] zArr) {
        k(str, strArr, zArr);
    }

    public void l() {
        this.f18281m = "";
        this.f18282n = "";
        this.f18278j = "";
        this.f18279k = new String[1];
    }

    protected void m() {
        String str = this.f18282n;
        this.f18278j = str;
        this.f18279k[0] = str;
        new lpropiedad_001cs(this.f28598a, this.f28599b).k("PANEL_LOG_DEVICE", false, 60, this.f18279k);
        String str2 = this.f18279k[0];
        this.f18278j = str2;
        this.f18282n = str2;
        if (d0.contains(str2, "\"" + d0.trim(this.f18277i) + "\"") || d0.strcmp("", this.f18282n) == 0) {
            String str3 = this.f18281m;
            this.f18278j = str3;
            this.f18279k[0] = str3;
            new lservicioapp_01cadenacs(this.f28598a, this.f28599b).k("GuardaInfoDispositivo", true, 60, this.f18279k);
            String str4 = this.f18279k[0];
            this.f18278j = str4;
            this.f18281m = str4;
            this.f18280l = true;
        }
        i();
    }
}
