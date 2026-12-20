package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import com.genexuscore.genexus.client.SdtClientStorage;
import com.genexuscore.genexus.common.SdtLog;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class ldiccionario_001 extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f18563i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f18564j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18565k;

    /* renamed from: l, reason: collision with root package name */
    private String f18566l;

    /* renamed from: m, reason: collision with root package name */
    private String f18567m;

    /* renamed from: n, reason: collision with root package name */
    private String f18568n;

    /* renamed from: o, reason: collision with root package name */
    private String f18569o;

    /* renamed from: p, reason: collision with root package name */
    private String f18570p;

    /* renamed from: q, reason: collision with root package name */
    private h2.p f18571q;

    /* renamed from: r, reason: collision with root package name */
    private h2.p f18572r;

    /* renamed from: s, reason: collision with root package name */
    private SdtsdtDiccionario_sdtDiccionarioItem f18573s;

    public ldiccionario_001(int i10) {
        super(i10, new u0(ldiccionario_001.class), "");
    }

    private void k(String str, String str2, String str3) {
        this.f18568n = str;
        this.f18569o = str2;
        this.f18566l = str3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("pDiccionario"), hVar.k("k"), hVar.k("V"));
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
        this.f18570p = "";
        this.f18567m = "";
        this.f18572r = new h2.p(SdtsdtDiccionario_sdtDiccionarioItem.class, "sdtDiccionarioItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f18571q = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
        this.f18573s = new SdtsdtDiccionario_sdtDiccionarioItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f18570p = "CS_" + d0.trim(d0.upper(this.f18568n));
        String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k(this.f18570p);
        this.f18567m = k10;
        if (d0.strcmp("", k10) == 0) {
            this.f18572r = new h2.p(SdtsdtDiccionario_sdtDiccionarioItem.class, "sdtDiccionarioItem", "LaComerApp_PerfHorario", this.f28598a);
        } else {
            this.f18564j = this.f18572r.H(this.f18567m, this.f18571q);
        }
        this.f18565k = false;
        this.f18563i = (short) 1;
        while (true) {
            if (this.f18563i > this.f18572r.size()) {
                break;
            }
            if (d0.strcmp(d0.trim(((SdtsdtDiccionario_sdtDiccionarioItem) this.f18572r.elementAt(this.f18563i - 1)).getgxTv_SdtsdtDiccionario_sdtDiccionarioItem_K()), d0.trim(this.f18569o)) == 0) {
                int strcmp = d0.strcmp("", this.f18566l);
                this.f18565k = true;
                h2.p pVar = this.f18572r;
                if (strcmp == 0) {
                    pVar.s(pVar.L((SdtsdtDiccionario_sdtDiccionarioItem) pVar.elementAt(this.f18563i - 1)));
                } else {
                    ((SdtsdtDiccionario_sdtDiccionarioItem) pVar.elementAt(this.f18563i - 1)).setgxTv_SdtsdtDiccionario_sdtDiccionarioItem_V(d0.trim(this.f18566l));
                }
            } else {
                this.f18563i = (short) (this.f18563i + 1);
            }
        }
        if (!this.f18565k && d0.strcmp("", this.f18566l) != 0) {
            SdtsdtDiccionario_sdtDiccionarioItem sdtsdtDiccionario_sdtDiccionarioItem = new SdtsdtDiccionario_sdtDiccionarioItem(this.f28598a, this.f28599b);
            this.f18573s = sdtsdtDiccionario_sdtDiccionarioItem;
            sdtsdtDiccionario_sdtDiccionarioItem.setgxTv_SdtsdtDiccionario_sdtDiccionarioItem_K(d0.trim(this.f18569o));
            this.f18573s.setgxTv_SdtsdtDiccionario_sdtDiccionarioItem_V(d0.trim(this.f18566l));
            this.f18572r.l(this.f18573s, 0);
        }
        new SdtClientStorage(this.f28598a, this.f28599b).m(this.f18570p, this.f18572r.Z(false));
        new SdtLog(this.f28598a, this.f28599b).o(this.f18572r.Z(false), this.f18570p);
        i();
    }
}
