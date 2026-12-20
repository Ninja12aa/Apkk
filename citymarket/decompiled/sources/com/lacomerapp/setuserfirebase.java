package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientInformation;
import com.genexuscore.genexus.common.SdtCrashAnalytics;
import com.lacomerapp.mobile.propiedadofflinebool;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class setuserfirebase extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f22637i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f22638j;

    /* renamed from: k, reason: collision with root package name */
    private boolean[] f22639k;

    /* renamed from: l, reason: collision with root package name */
    private String f22640l;

    public setuserfirebase(int i10) {
        super(i10, new u0(setuserfirebase.class), "");
    }

    private void k(String str) {
        this.f22640l = str;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("DeviceId"));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str) {
        k(str);
    }

    public void l() {
        this.f22639k = new boolean[1];
    }

    protected void m() {
        SdtCrashAnalytics sdtCrashAnalytics;
        String str;
        boolean z10 = this.f22637i;
        this.f22638j = z10;
        this.f22639k[0] = z10;
        new propiedadofflinebool(this.f28598a, this.f28599b).j("APP_FIREBASE_ENABLE", this.f22639k);
        boolean z11 = this.f22639k[0];
        this.f22638j = z11;
        this.f22637i = z11;
        if (z11) {
            boolean z12 = new SdtCrashAnalytics(this.f28598a, this.f28599b).getgxTv_SdtCrashAnalytics_Enabled();
            this.f22637i = z12;
            if (z12) {
                if (d0.strcmp("", this.f22640l) == 0) {
                    sdtCrashAnalytics = new SdtCrashAnalytics(this.f28598a, this.f28599b);
                    str = new SdtClientInformation(this.f28598a, this.f28599b).getgxTv_SdtClientInformation_Id();
                } else {
                    sdtCrashAnalytics = new SdtCrashAnalytics(this.f28598a, this.f28599b);
                    str = this.f22640l;
                }
                sdtCrashAnalytics.l(str);
            }
        }
        i();
    }
}
