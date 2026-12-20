package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class logoformato extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f18659i;

    /* renamed from: j, reason: collision with root package name */
    private String f18660j;

    /* renamed from: k, reason: collision with root package name */
    private String f18661k;

    /* renamed from: l, reason: collision with root package name */
    private String f18662l;

    /* renamed from: m, reason: collision with root package name */
    private String f18663m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18664n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f18665o;

    public logoformato(int i10) {
        super(i10, new u0(logoformato.class), "");
    }

    private void k(String str, String[] strArr, String[] strArr2) {
        this.f18659i = str;
        this.f18664n = strArr;
        this.f18665o = strArr2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        j(hVar.k("formato"), strArr, strArr2);
        hVar.b("ImaLogo", d0.trim(strArr[0]));
        hVar.b("ImaCalenda", d0.trim(strArr2[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18664n[0] = this.f18662l;
        this.f18665o[0] = this.f18663m;
        h();
        g();
    }

    public void j(String str, String[] strArr, String[] strArr2) {
        k(str, strArr, strArr2);
    }

    public void l() {
        this.f18662l = "";
        this.f18663m = "";
        this.f18660j = "";
        this.f18661k = "";
    }

    protected void m() {
        p0 j10;
        String g10;
        String str;
        if (d0.strcmp(this.f18659i, "LC") == 0) {
            this.f18662l = this.f28599b.j().c("ecc2e492-95d9-420e-9cda-5f8ea5e9ee00", "", this.f28599b.j().g());
            this.f18660j = h2.r.d(this.f28599b.j().c("ecc2e492-95d9-420e-9cda-5f8ea5e9ee00", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "3b6e6fe5-6ea8-4e1c-a9b2-09adbfd1ed60";
        } else {
            if (d0.strcmp(this.f18659i, "CM") != 0) {
                if (d0.strcmp(this.f18659i, "F") == 0) {
                    this.f18662l = this.f28599b.j().c("1c95066d-de6f-4665-8e5d-486be420a918", "", this.f28599b.j().g());
                    this.f18660j = h2.r.d(this.f28599b.j().c("1c95066d-de6f-4665-8e5d-486be420a918", "", this.f28599b.j().g()), this.f28599b.j());
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "392117ac-d6f2-4cbf-8606-ccf2322b4486";
                }
                i();
            }
            this.f18662l = this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g());
            this.f18660j = h2.r.d(this.f28599b.j().c("3e2d0c90-79e5-43bc-a0d4-284af283993f", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "d37c3394-44cf-4b7e-91d3-f4ffd113cc2d";
        }
        this.f18663m = j10.c(str, "", g10);
        this.f18661k = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
        i();
    }

    public logoformato(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
