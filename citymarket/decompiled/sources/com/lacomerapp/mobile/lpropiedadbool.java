package com.lacomerapp.mobile;

import b2.g;
import b2.h;
import h2.d0;
import h2.u0;
import h2.y;
import m6.f;
import m6.n;

/* loaded from: classes3.dex */
public final class lpropiedadbool extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private boolean f19158i;

    /* renamed from: j, reason: collision with root package name */
    private String f19159j;

    /* renamed from: k, reason: collision with root package name */
    private String f19160k;

    /* renamed from: l, reason: collision with root package name */
    private boolean[] f19161l;

    /* renamed from: m, reason: collision with root package name */
    private n f19162m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f19163n;

    /* renamed from: o, reason: collision with root package name */
    private String[] f19164o;

    public lpropiedadbool(int i10) {
        super(i10, new u0(lpropiedadbool.class), "");
    }

    private void k(String str, boolean[] zArr) {
        this.f19159j = str;
        this.f19161l = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        boolean[] zArr = {false};
        j(hVar.k("ID_PROPIEDAD"), zArr);
        hVar.b("IsTRUE", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19161l[0] = this.f19158i;
        h();
        g();
    }

    public void j(String str, boolean[] zArr) {
        k(str, zArr);
    }

    public void l() {
        this.f19163n = new String[]{""};
        this.f19164o = new String[]{""};
        this.f19160k = "";
        this.f19162m = new f(this.f28599b, this.f28598a, new a(), new Object[]{new Object[]{this.f19163n, this.f19164o}});
    }

    protected void m() {
        this.f19162m.f(0, new Object[]{this.f19159j});
        if (this.f19162m.a(0) != 101) {
            this.f19160k = this.f19164o[0];
            this.f19158i = true;
        }
        this.f19162m.c(0);
        i();
    }

    public lpropiedadbool(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
