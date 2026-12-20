package com.genexus.xml;

import hc.t;

/* loaded from: classes.dex */
public class a extends d {

    /* renamed from: e, reason: collision with root package name */
    ic.d f7825e;

    /* renamed from: f, reason: collision with root package name */
    String f7826f;

    /* renamed from: g, reason: collision with root package name */
    int[] f7827g;

    /* renamed from: h, reason: collision with root package name */
    int f7828h;

    /* renamed from: i, reason: collision with root package name */
    boolean f7829i;

    a(String str, String str2, String str3, String str4, ic.d dVar, boolean z10) {
        super(str, str2, str3, str4);
        this.f7827g = new int[10];
        this.f7829i = z10;
        j("");
        o(dVar);
    }

    @Override // com.genexus.xml.e
    public int a(String str) {
        return this.f7825e.b(str) != null ? 1 : 0;
    }

    @Override // com.genexus.xml.e
    public String b(int i10) {
        String e10;
        return (i10 < 0 || i10 >= this.f7828h || (e10 = this.f7825e.e(this.f7827g[i10])) == null) ? "" : e10;
    }

    @Override // com.genexus.xml.e
    public int c() {
        return this.f7828h;
    }

    @Override // com.genexus.xml.e
    public String d(int i10) {
        String a10;
        return (i10 < 0 || i10 >= this.f7828h || (a10 = this.f7825e.a(this.f7827g[i10])) == null) ? "" : a10;
    }

    @Override // com.genexus.xml.e
    public String e(int i10) {
        String c10;
        return (i10 < 0 || i10 >= this.f7828h || (c10 = this.f7825e.c(this.f7827g[i10])) == null) ? "" : c10;
    }

    @Override // com.genexus.xml.e
    public int h() {
        return 1;
    }

    @Override // com.genexus.xml.e
    public String i() {
        return this.f7826f;
    }

    @Override // com.genexus.xml.e
    public void j(String str) {
        if (str == null) {
            str = "";
        }
        this.f7826f = str;
    }

    public void o(ic.d dVar) {
        int length = dVar.getLength();
        if (this.f7825e == null) {
            this.f7825e = new t();
        }
        this.f7825e.f();
        for (int i10 = 0; i10 < length; i10++) {
            ic.c cVar = new ic.c();
            dVar.s(i10, cVar);
            this.f7825e.o(cVar, dVar.getType(i10), dVar.e(i10));
        }
        this.f7828h = 0;
        int[] iArr = this.f7827g;
        if (iArr == null || iArr.length < length) {
            this.f7827g = new int[length];
        }
        for (int i11 = 0; i11 < length; i11++) {
            String c10 = this.f7825e.c(i11);
            if (this.f7829i || (!c10.startsWith("xmlns:") && !c10.equals("xmlns"))) {
                int[] iArr2 = this.f7827g;
                int i12 = this.f7828h;
                this.f7828h = i12 + 1;
                iArr2[i12] = i11;
            }
        }
    }
}
