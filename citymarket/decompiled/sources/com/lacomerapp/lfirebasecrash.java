package com.lacomerapp;

import com.genexuscore.genexus.common.SdtCrashAnalytics;
import com.genexuscore.genexus.common.SdtLog;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class lfirebasecrash extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f18576i;

    /* renamed from: j, reason: collision with root package name */
    private String f18577j;

    /* renamed from: k, reason: collision with root package name */
    private String f18578k;

    /* renamed from: l, reason: collision with root package name */
    private String f18579l;

    public lfirebasecrash(int i10) {
        super(i10, new u0(lfirebasecrash.class), "");
    }

    private void k(String str, String str2) {
        this.f18579l = str;
        this.f18577j = str2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("cPgmname"), hVar.k("Log"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, String str2) {
        k(str, str2);
    }

    public void l() {
        this.f18578k = "";
    }

    protected void m() {
        boolean z10 = new SdtCrashAnalytics(this.f28598a, this.f28599b).getgxTv_SdtCrashAnalytics_Enabled();
        this.f18576i = z10;
        if (z10) {
            this.f18578k = this.f18579l + " - " + this.f18577j;
            new SdtCrashAnalytics(this.f28598a, this.f28599b).k(this.f18578k);
        }
        new SdtLog(this.f28598a, this.f28599b).n(this.f18577j, this.f18579l);
        i();
    }

    public lfirebasecrash(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
