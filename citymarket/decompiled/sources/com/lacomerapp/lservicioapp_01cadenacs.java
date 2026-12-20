package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientStorage;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class lservicioapp_01cadenacs extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f18806i;

    /* renamed from: j, reason: collision with root package name */
    private String f18807j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f18808k;

    /* renamed from: l, reason: collision with root package name */
    private Date f18809l;

    /* renamed from: m, reason: collision with root package name */
    private Date f18810m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18811n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18812o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18813p;

    /* renamed from: q, reason: collision with root package name */
    private String f18814q;

    /* renamed from: r, reason: collision with root package name */
    private String f18815r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f18816s;

    public lservicioapp_01cadenacs(int i10) {
        super(i10, new u0(lservicioapp_01cadenacs.class), "");
    }

    private void l(String str, boolean z10, int i10, String[] strArr) {
        this.f18814q = str;
        this.f18811n = z10;
        this.f18806i = i10;
        this.f18816s = strArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        k(hVar.k("ServicioId"), d0.boolval(hVar.k("IsEncript")), (int) d0.lval(hVar.k("cTime")), strArr);
        hVar.b("Json", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f18813p = false;
        String str = this.f18815r;
        this.f18807j = str;
        this.f18808k[0] = str;
        new lservicioapp_01cadena(this.f28598a, this.f28599b).j(this.f18814q, this.f18811n, this.f18808k);
        String str2 = this.f18808k[0];
        this.f18807j = str2;
        this.f18815r = str2;
        if (d0.strcmp("", str2) == 0) {
            new SdtClientStorage(this.f28598a, this.f28599b).m("BD_SERV_" + d0.trim(this.f18814q) + "_FCH", "");
            return;
        }
        this.f18810m = d0.nowms();
        new SdtClientStorage(this.f28598a, this.f28599b).m("BD_SERV_" + d0.trim(this.f18814q) + "_FCH", this.f28600c.ttoc(this.f18810m, 10, 12, 0, 3, o2.f23978c, ":", " "));
        new SdtClientStorage(this.f28598a, this.f28599b).m("BD_SERV_" + d0.trim(this.f18814q), this.f18815r);
    }

    protected void j() {
        this.f18816s[0] = this.f18815r;
        h();
        g();
    }

    public void k(String str, boolean z10, int i10, String[] strArr) {
        l(str, z10, i10, strArr);
    }

    public void m() {
        this.f18815r = "";
        this.f18809l = d0.resetTime(d0.nullDate());
        this.f18810m = d0.resetTime(d0.nullDate());
        this.f18807j = "";
        this.f18808k = new String[1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00bb, code lost:
    
        if (r5.f18813p != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (h2.d0.dateCompare(r5.f18809l, r5.f18810m) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0082, code lost:
    
        if (r5.f18813p != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0084, code lost:
    
        r5.f18813p = true;
        j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0089, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n() {
        this.f18809l = this.f28600c.ctot(new SdtClientStorage(this.f28598a, this.f28599b).k("BD_SERV_" + d0.trim(this.f18814q) + "_FCH"), 3);
        this.f18810m = d0.nowms();
        if (d0.dateCompare(d0.resetTime(d0.resetTime(this.f18809l)), d0.resetTime(d0.resetTime(this.f18810m)))) {
            int i10 = this.f18806i;
            this.f18806i = i10 * (-1);
            Date dtadd = d0.dtadd(this.f18810m, i10 * (-60));
            this.f18810m = dtadd;
            if (!this.f18809l.before(dtadd)) {
            }
        }
        this.f18812o = true;
        if (!this.f18812o) {
            String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("BD_SERV_" + d0.trim(this.f18814q));
            this.f18815r = k10;
            if (d0.strcmp("", k10) == 0) {
                i();
            }
            j();
            return;
        }
        i();
    }

    public lservicioapp_01cadenacs(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
