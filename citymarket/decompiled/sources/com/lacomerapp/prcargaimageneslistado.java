package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prcargaimageneslistado extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19581i;

    /* renamed from: j, reason: collision with root package name */
    private String f19582j;

    /* renamed from: k, reason: collision with root package name */
    private String f19583k;

    /* renamed from: l, reason: collision with root package name */
    private String f19584l;

    /* renamed from: m, reason: collision with root package name */
    private String f19585m;

    /* renamed from: n, reason: collision with root package name */
    private String f19586n;

    /* renamed from: o, reason: collision with root package name */
    private String f19587o;

    /* renamed from: p, reason: collision with root package name */
    private String f19588p;

    /* renamed from: q, reason: collision with root package name */
    private String f19589q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f19590r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f19591s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f19592t;

    /* renamed from: u, reason: collision with root package name */
    private String[] f19593u;

    public prcargaimageneslistado(int i10) {
        super(i10, new u0(prcargaimageneslistado.class), "");
    }

    private void k(short s10, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
        this.f19581i = s10;
        this.f19590r = strArr;
        this.f19591s = strArr2;
        this.f19592t = strArr3;
        this.f19593u = strArr4;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        String[] strArr3 = {""};
        String[] strArr4 = {""};
        j((short) d0.lval(hVar.k("Icono")), strArr, strArr2, strArr3, strArr4);
        hVar.b("Imagen1", d0.trim(strArr[0]));
        hVar.b("Imagen2", d0.trim(strArr2[0]));
        hVar.b("Imagen3", d0.trim(strArr3[0]));
        hVar.b("Imagen4", d0.trim(strArr4[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19590r[0] = this.f19586n;
        this.f19591s[0] = this.f19587o;
        this.f19592t[0] = this.f19588p;
        this.f19593u[0] = this.f19589q;
        h();
        g();
    }

    public void j(short s10, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
        k(s10, strArr, strArr2, strArr3, strArr4);
    }

    public void l() {
        this.f19586n = "";
        this.f19587o = "";
        this.f19588p = "";
        this.f19589q = "";
        this.f19582j = "";
        this.f19583k = "";
        this.f19584l = "";
        this.f19585m = "";
    }

    protected void m() {
        String str;
        p0 j10;
        String g10;
        p0 j11;
        String g11;
        p0 j12;
        String g12;
        p0 j13;
        String g13;
        short s10 = this.f19581i;
        String str2 = "2221ce00-1288-492d-b2be-68011fa9face";
        String str3 = "b73935dd-8f94-45a3-9823-fed5e5ca7c8b";
        String str4 = "5a674734-c547-43b2-a2e8-c8f48e43491c";
        if (s10 == 1) {
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "3ca38379-5925-446a-ab09-3fbd404a0b80";
        } else {
            str = "d89bec68-2afb-492d-892c-0ceeebaef1fe";
            if (s10 == 2) {
                this.f19586n = this.f28599b.j().c("d89bec68-2afb-492d-892c-0ceeebaef1fe", "", this.f28599b.j().g());
                this.f19582j = h2.r.d(this.f28599b.j().c("d89bec68-2afb-492d-892c-0ceeebaef1fe", "", this.f28599b.j().g()), this.f28599b.j());
                j13 = this.f28599b.j();
                g13 = this.f28599b.j().g();
                str4 = "14344857-d8f4-4378-8571-ef2c69369a6b";
                this.f19587o = j13.c(str4, "", g13);
                this.f19583k = h2.r.d(this.f28599b.j().c(str4, "", this.f28599b.j().g()), this.f28599b.j());
                j12 = this.f28599b.j();
                g12 = this.f28599b.j().g();
                this.f19588p = j12.c(str3, "", g12);
                this.f19584l = h2.r.d(this.f28599b.j().c(str3, "", this.f28599b.j().g()), this.f28599b.j());
                j11 = this.f28599b.j();
                g11 = this.f28599b.j().g();
                this.f19589q = j11.c(str2, "", g11);
                this.f19585m = h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j());
                i();
            }
            if (s10 == 3) {
                this.f19586n = this.f28599b.j().c("d89bec68-2afb-492d-892c-0ceeebaef1fe", "", this.f28599b.j().g());
                this.f19582j = h2.r.d(this.f28599b.j().c("d89bec68-2afb-492d-892c-0ceeebaef1fe", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19587o = this.f28599b.j().c("5a674734-c547-43b2-a2e8-c8f48e43491c", "", this.f28599b.j().g());
                this.f19583k = h2.r.d(this.f28599b.j().c("5a674734-c547-43b2-a2e8-c8f48e43491c", "", this.f28599b.j().g()), this.f28599b.j());
                j12 = this.f28599b.j();
                g12 = this.f28599b.j().g();
                str3 = "33ec66cb-7a8d-4d05-abcd-cd2f39814471";
                this.f19588p = j12.c(str3, "", g12);
                this.f19584l = h2.r.d(this.f28599b.j().c(str3, "", this.f28599b.j().g()), this.f28599b.j());
                j11 = this.f28599b.j();
                g11 = this.f28599b.j().g();
                this.f19589q = j11.c(str2, "", g11);
                this.f19585m = h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j());
                i();
            }
            if (s10 == 4) {
                this.f19586n = this.f28599b.j().c("d89bec68-2afb-492d-892c-0ceeebaef1fe", "", this.f28599b.j().g());
                this.f19582j = h2.r.d(this.f28599b.j().c("d89bec68-2afb-492d-892c-0ceeebaef1fe", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19587o = this.f28599b.j().c("5a674734-c547-43b2-a2e8-c8f48e43491c", "", this.f28599b.j().g());
                this.f19583k = h2.r.d(this.f28599b.j().c("5a674734-c547-43b2-a2e8-c8f48e43491c", "", this.f28599b.j().g()), this.f28599b.j());
                this.f19588p = this.f28599b.j().c("b73935dd-8f94-45a3-9823-fed5e5ca7c8b", "", this.f28599b.j().g());
                this.f19584l = h2.r.d(this.f28599b.j().c("b73935dd-8f94-45a3-9823-fed5e5ca7c8b", "", this.f28599b.j().g()), this.f28599b.j());
                j11 = this.f28599b.j();
                g11 = this.f28599b.j().g();
                str2 = "524dbb60-b9f3-48d7-a043-943ba5f99b09";
                this.f19589q = j11.c(str2, "", g11);
                this.f19585m = h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j());
                i();
            }
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
        }
        this.f19586n = j10.c(str, "", g10);
        this.f19582j = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
        j13 = this.f28599b.j();
        g13 = this.f28599b.j().g();
        this.f19587o = j13.c(str4, "", g13);
        this.f19583k = h2.r.d(this.f28599b.j().c(str4, "", this.f28599b.j().g()), this.f28599b.j());
        j12 = this.f28599b.j();
        g12 = this.f28599b.j().g();
        this.f19588p = j12.c(str3, "", g12);
        this.f19584l = h2.r.d(this.f28599b.j().c(str3, "", this.f28599b.j().g()), this.f28599b.j());
        j11 = this.f28599b.j();
        g11 = this.f28599b.j().g();
        this.f19589q = j11.c(str2, "", g11);
        this.f19585m = h2.r.d(this.f28599b.j().c(str2, "", this.f28599b.j().g()), this.f28599b.j());
        i();
    }
}
