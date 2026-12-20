package com.lacomerapp;

import com.fasterxml.jackson.core.JsonFactory;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class prc_ajustefecha extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f19432i;

    /* renamed from: j, reason: collision with root package name */
    private short f19433j;

    /* renamed from: k, reason: collision with root package name */
    private short f19434k;

    /* renamed from: l, reason: collision with root package name */
    private short f19435l;

    /* renamed from: m, reason: collision with root package name */
    private int f19436m;

    /* renamed from: n, reason: collision with root package name */
    private String f19437n;

    /* renamed from: o, reason: collision with root package name */
    private String f19438o;

    /* renamed from: p, reason: collision with root package name */
    private String f19439p;

    /* renamed from: q, reason: collision with root package name */
    private short[] f19440q;

    /* renamed from: r, reason: collision with root package name */
    private h2.p f19441r;

    /* renamed from: s, reason: collision with root package name */
    private Sdtarray_RestaTiempo_array_RestaTiempoItem f19442s;

    public prc_ajustefecha(int i10) {
        super(i10, new u0(prc_ajustefecha.class), "");
    }

    private void k(String str, String str2, short[] sArr) {
        this.f19437n = str;
        this.f19438o = str2;
        this.f19440q = sArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        j(hVar.k("VersionName"), hVar.k(JsonFactory.FORMAT_NAME_JSON), new short[]{0});
        hVar.b("Valor", d0.trim(d0.str(r1[0], 4, 0)));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19440q[0] = this.f19432i;
        h();
        g();
    }

    public void j(String str, String str2, short[] sArr) {
        k(str, str2, sArr);
    }

    public void l() {
        this.f19441r = new h2.p(Sdtarray_RestaTiempo_array_RestaTiempoItem.class, "array_RestaTiempoItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19439p = "";
        this.f19442s = new Sdtarray_RestaTiempo_array_RestaTiempoItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f19441r.H(this.f19438o, null);
        this.f19439p = d0.trim(d0.strReplace(this.f19437n, ".", ""));
        this.f19433j = (short) d0.lval(r0);
        this.f19436m = 1;
        while (this.f19436m <= this.f19441r.size()) {
            Sdtarray_RestaTiempo_array_RestaTiempoItem sdtarray_RestaTiempo_array_RestaTiempoItem = (Sdtarray_RestaTiempo_array_RestaTiempoItem) this.f19441r.elementAt(this.f19436m - 1);
            this.f19442s = sdtarray_RestaTiempo_array_RestaTiempoItem;
            this.f19439p = d0.trim(d0.strReplace(sdtarray_RestaTiempo_array_RestaTiempoItem.getgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Versioninicial(), ".", ""));
            this.f19434k = (short) d0.lval(r3);
            this.f19439p = d0.trim(d0.strReplace(this.f19442s.getgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Versionfinal(), ".", ""));
            short lval = (short) d0.lval(r3);
            this.f19435l = lval;
            short s10 = this.f19433j;
            if (s10 >= this.f19434k && s10 <= lval) {
                this.f19432i = this.f19442s.getgxTv_Sdtarray_RestaTiempo_array_RestaTiempoItem_Dias();
            }
            this.f19436m++;
        }
        i();
    }
}
