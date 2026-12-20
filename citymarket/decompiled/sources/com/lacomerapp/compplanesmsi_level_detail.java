package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientStorage;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class compplanesmsi_level_detail extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f17856i;

    /* renamed from: j, reason: collision with root package name */
    private int f17857j;

    /* renamed from: k, reason: collision with root package name */
    private int f17858k;

    /* renamed from: l, reason: collision with root package name */
    private int f17859l;

    /* renamed from: m, reason: collision with root package name */
    private String f17860m;

    /* renamed from: n, reason: collision with root package name */
    private String f17861n;

    /* renamed from: o, reason: collision with root package name */
    private String f17862o;

    /* renamed from: p, reason: collision with root package name */
    private String f17863p;

    /* renamed from: q, reason: collision with root package name */
    private String f17864q;

    /* renamed from: r, reason: collision with root package name */
    private String f17865r;

    /* renamed from: s, reason: collision with root package name */
    private SdtcompPlanesMsi_Level_DetailSdt[] f17866s;

    /* renamed from: t, reason: collision with root package name */
    private b2.b f17867t;

    /* renamed from: u, reason: collision with root package name */
    private b0 f17868u;

    /* renamed from: v, reason: collision with root package name */
    private b0 f17869v;

    /* renamed from: w, reason: collision with root package name */
    private h2.p f17870w;

    /* renamed from: x, reason: collision with root package name */
    private h2.p f17871x;

    /* renamed from: y, reason: collision with root package name */
    private h2.p[] f17872y;

    /* renamed from: z, reason: collision with root package name */
    private SdtcompPlanesMsi_Level_DetailSdt f17873z;

    public compplanesmsi_level_detail(int i10) {
        super(i10, new u0(compplanesmsi_level_detail.class), "");
    }

    private void k(int i10, SdtcompPlanesMsi_Level_DetailSdt[] sdtcompPlanesMsi_Level_DetailSdtArr) {
        this.f17857j = i10;
        this.f17866s = sdtcompPlanesMsi_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtcompPlanesMsi_Level_DetailSdt[] sdtcompPlanesMsi_Level_DetailSdtArr = {new SdtcompPlanesMsi_Level_DetailSdt()};
        j((int) d0.lval(hVar.k("gxid")), sdtcompPlanesMsi_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "compPlanesMsi_Level_Detail", null);
        SdtcompPlanesMsi_Level_DetailSdt sdtcompPlanesMsi_Level_DetailSdt = sdtcompPlanesMsi_Level_DetailSdtArr[0];
        if (sdtcompPlanesMsi_Level_DetailSdt != null) {
            sdtcompPlanesMsi_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17866s[0] = this.f17873z;
        h();
        g();
    }

    public void j(int i10, SdtcompPlanesMsi_Level_DetailSdt[] sdtcompPlanesMsi_Level_DetailSdtArr) {
        k(i10, sdtcompPlanesMsi_Level_DetailSdtArr);
    }

    public void l() {
        this.f17873z = new SdtcompPlanesMsi_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17860m = "";
        this.f17867t = b2.a.f5233a.k();
        this.f17870w = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem.class, "sdtPlanesMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17862o = "";
        this.f17871x = new h2.p(SdtsdtPlanesMSI_sdtPlanesMSIItem.class, "sdtPlanesMSIItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f17872y = new h2.p[1];
        this.f17861n = "";
        this.f17863p = "";
        this.f17864q = "";
        this.f17868u = new b0(String.class, "internal", "");
        this.f17865r = "";
        this.f17869v = new b0(String.class, "internal", "");
    }

    protected void m() {
        String str;
        String str2 = "gxid_" + d0.str(this.f17857j, 8, 0);
        this.f17860m = str2;
        if (d0.strcmp(this.f17867t.b(str2), "") == 0) {
            this.f17867t.setObject(this.f17860m + "gxvar_Sdtplanesmsi", this.f17870w);
            this.f17867t.c(this.f17860m, "true");
        } else {
            this.f17870w = (h2.p) this.f17867t.getObject(this.f17860m + "gxvar_Sdtplanesmsi");
        }
        this.f17862o = new SdtClientStorage(this.f28598a, this.f28599b).k("@@ARTICULO_PLAN_MSI");
        h2.p pVar = this.f17870w;
        this.f17871x = pVar;
        this.f17872y[0] = pVar;
        new planesmsifromjson(this.f28598a, this.f28599b).j(this.f17862o, this.f17872y);
        h2.p pVar2 = this.f17872y[0];
        this.f17871x = pVar2;
        this.f17870w = pVar2;
        this.f17858k = 1;
        while (this.f17858k <= this.f17870w.size()) {
            h2.p pVar3 = this.f17870w;
            pVar3.D((SdtsdtPlanesMSI_sdtPlanesMSIItem) pVar3.elementAt(this.f17858k - 1));
            this.f17856i = (short) 0;
            this.f17859l = 1;
            while (true) {
                str = ", ";
                if (this.f17859l > ((SdtsdtPlanesMSI_sdtPlanesMSIItem) this.f17870w.E()).getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes().size()) {
                    break;
                }
                ((SdtsdtPlanesMSI_sdtPlanesMSIItem) this.f17870w.E()).getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes().D((SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem) ((SdtsdtPlanesMSI_sdtPlanesMSIItem) this.f17870w.E()).getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes().elementAt(this.f17859l - 1));
                this.f17861n = d0.str(((SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem) ((SdtsdtPlanesMSI_sdtPlanesMSIItem) this.f17870w.E()).getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes().E()).getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Meses(), 10, 0);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f17863p);
                sb2.append(d0.strcmp(this.f17863p, "") == 0 ? "" : ", ");
                sb2.append("[\"Lblmeses\",\"Caption\",\"");
                sb2.append(d0.encodeJSON(this.f17861n));
                sb2.append("\"]");
                this.f17863p = sb2.toString();
                this.f17864q = ((SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem) ((SdtsdtPlanesMSI_sdtPlanesMSIItem) this.f17870w.E()).getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_Planes().E()).getgxTv_SdtsdtPlanesMSI_sdtPlanesMSIItem_planesItem_Montominimporte();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f17863p);
                if (d0.strcmp(this.f17863p, "") == 0) {
                    str = "";
                }
                sb3.append(str);
                sb3.append("[\"Lblimporte\",\"Caption\",\"");
                sb3.append(d0.encodeJSON(this.f17864q));
                sb3.append("\"]");
                this.f17863p = sb3.toString();
                String str3 = "[" + this.f17863p + "]";
                this.f17863p = str3;
                this.f17868u.l(str3, 0);
                this.f17863p = "";
                this.f17859l++;
            }
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f17865r);
            if (d0.strcmp(this.f17865r, "") == 0) {
                str = "";
            }
            sb4.append(str);
            sb4.append("[\"Gridplanes\",\"Gxprops\",\"");
            sb4.append(d0.encodeJSON(this.f17868u.Z(false)));
            sb4.append("\"]");
            this.f17865r = sb4.toString();
            this.f17868u.clear();
            String str4 = "[" + this.f17865r + "]";
            this.f17865r = str4;
            this.f17869v.l(str4, 0);
            this.f17865r = "";
            this.f17858k++;
        }
        this.f17873z.setgxTv_SdtcompPlanesMsi_Level_DetailSdt_Gxprops_sdtplanesmsi(this.f17869v.Z(false));
        this.f17869v.clear();
        this.f17873z.setgxTv_SdtcompPlanesMsi_Level_DetailSdt_Sdtplanesmsi(this.f17870w);
        this.f17867t.setObject(this.f17860m + "gxvar_Sdtplanesmsi", this.f17870w);
        i();
    }
}
