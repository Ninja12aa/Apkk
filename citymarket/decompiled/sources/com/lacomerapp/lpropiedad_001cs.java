package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientStorage;
import com.medallia.digital.mobilesdk.o2;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class lpropiedad_001cs extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f18706i;

    /* renamed from: j, reason: collision with root package name */
    private String f18707j;

    /* renamed from: k, reason: collision with root package name */
    private String[] f18708k;

    /* renamed from: l, reason: collision with root package name */
    private Date f18709l;

    /* renamed from: m, reason: collision with root package name */
    private Date f18710m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f18711n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18712o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18713p;

    /* renamed from: q, reason: collision with root package name */
    private String f18714q;

    /* renamed from: r, reason: collision with root package name */
    private String f18715r;

    /* renamed from: s, reason: collision with root package name */
    private String[] f18716s;

    public lpropiedad_001cs(int i10) {
        super(i10, new u0(lpropiedad_001cs.class), "");
    }

    private void l(String str, boolean z10, int i10, String[] strArr) {
        this.f18714q = str;
        this.f18711n = z10;
        this.f18706i = i10;
        this.f18716s = strArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        k(hVar.k("Id_propiedad"), d0.boolval(hVar.k("IsCifra")), (int) d0.lval(hVar.k("cTime")), strArr);
        hVar.b("VALOR", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    public void i() {
        this.f18713p = false;
        String str = this.f18715r;
        this.f18707j = str;
        this.f18708k[0] = str;
        new lpropiedad_001(this.f28598a, this.f28599b).j(this.f18714q, this.f18711n, this.f18708k);
        String str2 = this.f18708k[0];
        this.f18707j = str2;
        this.f18715r = str2;
        if (d0.strcmp("", str2) == 0) {
            new SdtClientStorage(this.f28598a, this.f28599b).m("BD_PRO_" + d0.trim(this.f18714q) + "_FCH", "");
            return;
        }
        this.f18710m = d0.nowms();
        new SdtClientStorage(this.f28598a, this.f28599b).m("BD_PRO_" + d0.trim(this.f18714q), this.f18715r);
        new SdtClientStorage(this.f28598a, this.f28599b).m("BD_PRO_" + d0.trim(this.f18714q) + "_FCH", this.f28600c.ttoc(this.f18710m, 10, 12, 0, 3, o2.f23978c, ":", " "));
    }

    protected void j() {
        this.f18716s[0] = this.f18715r;
        h();
        g();
    }

    public void k(String str, boolean z10, int i10, String[] strArr) {
        l(str, z10, i10, strArr);
    }

    public void m() {
        this.f18715r = "";
        this.f18709l = d0.resetTime(d0.nullDate());
        this.f18710m = d0.resetTime(d0.nullDate());
        this.f18707j = "";
        this.f18708k = new String[1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00bb, code lost:
    
        if (r5.f18713p != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0076, code lost:
    
        if (h2.d0.dateCompare(r5.f18709l, r5.f18710m) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0082, code lost:
    
        if (r5.f18713p != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0084, code lost:
    
        r5.f18713p = true;
        j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0089, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void n() {
        this.f18709l = this.f28600c.ctot(new SdtClientStorage(this.f28598a, this.f28599b).k("BD_PRO_" + d0.trim(this.f18714q) + "_FCH"), 3);
        this.f18710m = d0.nowms();
        if (d0.dateCompare(d0.resetTime(d0.resetTime(this.f18709l)), d0.resetTime(d0.resetTime(this.f18710m)))) {
            int i10 = this.f18706i;
            this.f18706i = i10 * (-1);
            Date dtadd = d0.dtadd(this.f18710m, i10 * (-60));
            this.f18710m = dtadd;
            if (!this.f18709l.before(dtadd)) {
            }
        }
        this.f18712o = true;
        if (!this.f18712o) {
            String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("BD_PRO_" + d0.trim(this.f18714q));
            this.f18715r = k10;
            if (d0.strcmp("", k10) == 0) {
                i();
            }
            j();
            return;
        }
        i();
    }

    public lpropiedad_001cs(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
