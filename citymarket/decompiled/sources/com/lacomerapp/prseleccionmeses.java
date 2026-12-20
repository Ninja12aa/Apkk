package com.lacomerapp;

import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class prseleccionmeses extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19749i;

    /* renamed from: j, reason: collision with root package name */
    private int f19750j;

    /* renamed from: k, reason: collision with root package name */
    private long f19751k;

    /* renamed from: l, reason: collision with root package name */
    private String f19752l;

    /* renamed from: m, reason: collision with root package name */
    private String[] f19753m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f19754n;

    /* renamed from: o, reason: collision with root package name */
    private boolean[] f19755o;

    /* renamed from: p, reason: collision with root package name */
    private String f19756p;

    /* renamed from: q, reason: collision with root package name */
    private String f19757q;

    /* renamed from: r, reason: collision with root package name */
    private String f19758r;

    /* renamed from: s, reason: collision with root package name */
    private String f19759s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p[] f19760t;

    /* renamed from: u, reason: collision with root package name */
    private h2.p f19761u;

    /* renamed from: v, reason: collision with root package name */
    private SdtSdtConsultaMSI_SdtConsultaMSIItem f19762v;

    public prseleccionmeses(int i10) {
        super(i10, new u0(prseleccionmeses.class), "");
    }

    private void k(String str, String str2, long j10, h2.p[] pVarArr, String str3, short s10) {
        this.f19756p = str;
        this.f19757q = str2;
        this.f19751k = j10;
        this.f19761u = pVarArr[0];
        this.f19760t = pVarArr;
        this.f19758r = str3;
        this.f19749i = s10;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSdtConsultaMSI_SdtConsultaMSIItem.class, "SdtConsultaMSIItem", "LaComerApp_PerfHorario", this.f28598a)};
        String k10 = hVar.k("AutBinW");
        String k11 = hVar.k("TokenRestric");
        long lval = d0.lval(hVar.k("ClienteId"));
        List<b2.d> list = (List) hVar.a("SDTConsultaMSI");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem = new SdtSdtConsultaMSI_SdtConsultaMSIItem();
                sdtSdtConsultaMSI_SdtConsultaMSIItem.entitytosdt(dVar);
                pVarArr[0].add(sdtSdtConsultaMSI_SdtConsultaMSIItem);
            }
        }
        j(k10, k11, lval, pVarArr, hVar.k("Formato"), (short) d0.lval(hVar.k("planId")));
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem2 = (SdtSdtConsultaMSI_SdtConsultaMSIItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SdtConsultaMSI.SdtConsultaMSIItem", null, f10);
                sdtSdtConsultaMSI_SdtConsultaMSIItem2.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTConsultaMSI", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19760t[0] = this.f19761u;
        h();
        g();
    }

    public void j(String str, String str2, long j10, h2.p[] pVarArr, String str3, short s10) {
        k(str, str2, j10, pVarArr, str3, s10);
    }

    public void l() {
        this.f19752l = "";
        this.f19755o = new boolean[1];
        this.f19759s = "";
        this.f19753m = new String[1];
        this.f19762v = new SdtSdtConsultaMSI_SdtConsultaMSIItem(this.f28598a, this.f28599b);
        this.f19752l = "PRSeleccionMeses";
    }

    protected void m() {
        SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem;
        p0 j10;
        String g10;
        String str;
        this.f19755o[0] = this.f19754n;
        this.f19753m[0] = this.f19759s;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f19756p, this.f19751k, false, this.f19752l, this.f19755o, this.f19753m);
        boolean z10 = this.f19755o[0];
        this.f19754n = z10;
        this.f19759s = this.f19753m[0];
        if (z10) {
            this.f19750j = 1;
            while (this.f19750j <= this.f19761u.size()) {
                SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem2 = (SdtSdtConsultaMSI_SdtConsultaMSIItem) this.f19761u.elementAt(this.f19750j - 1);
                this.f19762v = sdtSdtConsultaMSI_SdtConsultaMSIItem2;
                long j11 = sdtSdtConsultaMSI_SdtConsultaMSIItem2.getgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planid();
                long j12 = this.f19749i;
                SdtSdtConsultaMSI_SdtConsultaMSIItem sdtSdtConsultaMSI_SdtConsultaMSIItem3 = this.f19762v;
                if (j11 == j12) {
                    sdtSdtConsultaMSI_SdtConsultaMSIItem3.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planseleccion(true);
                    if (d0.strcmp(this.f19758r, "LC") == 0) {
                        sdtSdtConsultaMSI_SdtConsultaMSIItem = this.f19762v;
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str = "2f911dec-de2d-4187-9ffc-0c79d82106ed";
                    } else if (d0.strcmp(this.f19758r, "F") == 0) {
                        sdtSdtConsultaMSI_SdtConsultaMSIItem = this.f19762v;
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str = "658ca214-de7a-48a9-ac31-1e39eb4d117c";
                    } else if (d0.strcmp(this.f19758r, "CM") == 0) {
                        sdtSdtConsultaMSI_SdtConsultaMSIItem = this.f19762v;
                        j10 = this.f28599b.j();
                        g10 = this.f28599b.j().g();
                        str = "d7eeb271-61ae-49b2-a53e-a34779592f25";
                    } else {
                        this.f19750j++;
                    }
                } else {
                    sdtSdtConsultaMSI_SdtConsultaMSIItem3.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planseleccion(false);
                    sdtSdtConsultaMSI_SdtConsultaMSIItem = this.f19762v;
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "4dd76d4f-d3b9-475a-b1ba-0db9306632f3";
                }
                sdtSdtConsultaMSI_SdtConsultaMSIItem.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage(j10.c(str, "", g10));
                this.f19762v.setgxTv_SdtSdtConsultaMSI_SdtConsultaMSIItem_Planimage_gxi(h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j()));
                this.f19750j++;
            }
        }
        i();
    }
}
