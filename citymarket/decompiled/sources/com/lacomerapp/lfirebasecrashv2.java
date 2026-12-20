package com.lacomerapp;

import com.genexuscore.genexus.common.SdtCrashAnalytics;
import com.genexuscore.genexus.common.SdtLog;
import com.lacomerapp.mobile.propiedadofflinebool;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lfirebasecrashv2 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18580i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f18581j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18582k;

    /* renamed from: l, reason: collision with root package name */
    private boolean[] f18583l;

    /* renamed from: m, reason: collision with root package name */
    private String f18584m;

    /* renamed from: n, reason: collision with root package name */
    private String f18585n;

    /* renamed from: o, reason: collision with root package name */
    private String f18586o;

    /* renamed from: p, reason: collision with root package name */
    private String f18587p;

    /* renamed from: q, reason: collision with root package name */
    private SdtsdtTokenDevice f18588q;

    /* renamed from: r, reason: collision with root package name */
    private SdtsdtTokenDevice f18589r;

    /* renamed from: s, reason: collision with root package name */
    private SdtsdtTokenDevice[] f18590s;

    public lfirebasecrashv2(int i10) {
        super(i10, new u0(lfirebasecrashv2.class), "");
    }

    private void k(String str, String str2, String str3) {
        this.f18586o = str;
        this.f18587p = str2;
        this.f18584m = str3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("AutBinW"), hVar.k("cPgmname"), hVar.k("Log"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2, String str3) {
        k(str, str2, str3);
    }

    public void l() {
        this.f18588q = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f18589r = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f18590s = new SdtsdtTokenDevice[1];
        this.f18583l = new boolean[1];
        this.f18585n = "";
        this.f18580i = "lFireBaseCrashV2";
    }

    protected void m() {
        SdtsdtTokenDevice sdtsdtTokenDevice = this.f18588q;
        this.f18589r = sdtsdtTokenDevice;
        this.f18590s[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f18586o, this.f18590s);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.f18590s[0];
        this.f18589r = sdtsdtTokenDevice2;
        this.f18588q = sdtsdtTokenDevice2;
        boolean z10 = this.f18581j;
        this.f18582k = z10;
        this.f18583l[0] = z10;
        new propiedadofflinebool(this.f28598a, this.f28599b).j("ENABLE_FIREBASE_LOGv2", this.f18583l);
        boolean z11 = this.f18583l[0];
        this.f18582k = z11;
        this.f18581j = z11;
        if (z11) {
            this.f18585n = d0.trim(this.f18588q.getgxTv_SdtsdtTokenDevice_Dispositivo()) + " :: " + d0.trim(d0.str(this.f18588q.getgxTv_SdtsdtTokenDevice_Pedidoid(), 10, 0)) + " :: " + this.f18587p + " - " + this.f18584m;
            new SdtCrashAnalytics(this.f28598a, this.f28599b).k(this.f18585n);
        }
        new SdtLog(this.f28598a, this.f28599b).n(this.f18585n, this.f18580i);
        i();
    }
}
