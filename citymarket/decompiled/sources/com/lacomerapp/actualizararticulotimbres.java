package com.lacomerapp;

import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class actualizararticulotimbres extends y implements b2.g {
    private SdtSDTListaArticuloTimbres_Item A;

    /* renamed from: i, reason: collision with root package name */
    private short f17083i;

    /* renamed from: j, reason: collision with root package name */
    private short f17084j;

    /* renamed from: k, reason: collision with root package name */
    private short f17085k;

    /* renamed from: l, reason: collision with root package name */
    private short f17086l;

    /* renamed from: m, reason: collision with root package name */
    private short f17087m;

    /* renamed from: n, reason: collision with root package name */
    private int f17088n;

    /* renamed from: o, reason: collision with root package name */
    private int f17089o;

    /* renamed from: p, reason: collision with root package name */
    private String f17090p;

    /* renamed from: q, reason: collision with root package name */
    private String f17091q;

    /* renamed from: r, reason: collision with root package name */
    private String f17092r;

    /* renamed from: s, reason: collision with root package name */
    private String f17093s;

    /* renamed from: t, reason: collision with root package name */
    private String f17094t;

    /* renamed from: u, reason: collision with root package name */
    private String f17095u;

    /* renamed from: v, reason: collision with root package name */
    private String f17096v;

    /* renamed from: w, reason: collision with root package name */
    private short[] f17097w;

    /* renamed from: x, reason: collision with root package name */
    private short[] f17098x;

    /* renamed from: y, reason: collision with root package name */
    private h2.p[] f17099y;

    /* renamed from: z, reason: collision with root package name */
    private h2.p f17100z;

    public actualizararticulotimbres(int i10) {
        super(i10, new u0(actualizararticulotimbres.class), "");
    }

    private void k(String str, String str2, short s10, short s11, short s12, String str3, short[] sArr, short[] sArr2, h2.p[] pVarArr) {
        this.f17090p = str;
        this.f17091q = str2;
        this.f17083i = s10;
        this.f17084j = s11;
        this.f17085k = s12;
        this.f17092r = str3;
        this.f17097w = sArr;
        this.f17098x = sArr2;
        this.f17099y = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("Formato"), hVar.k("Id"), (short) d0.lval(hVar.k("Timbres")), (short) d0.lval(hVar.k("TimbresUsados")), (short) d0.lval(hVar.k("TimbresSeleccionados")), hVar.k("ArticulosConTimbresJson"), new short[]{0}, new short[]{0}, pVarArr);
        hVar.b("TimbresCanjeados", d0.trim(d0.str(r12[0], 4, 0)));
        hVar.b("TimbresRestantes", d0.trim(d0.str(r14[0], 4, 0)));
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item = (SdtSDTListaArticuloTimbres_Item) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTListaArticuloTimbres.Item", null, f10);
                sdtSDTListaArticuloTimbres_Item.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("ArticulosConTimbres", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17097w[0] = this.f17086l;
        this.f17098x[0] = this.f17087m;
        this.f17099y[0] = this.f17100z;
        h();
        g();
    }

    public void j(String str, String str2, short s10, short s11, short s12, String str3, short[] sArr, short[] sArr2, h2.p[] pVarArr) {
        k(str, str2, s10, s11, s12, str3, sArr, sArr2, pVarArr);
    }

    public void l() {
        this.f17100z = new h2.p(SdtSDTListaArticuloTimbres_Item.class, "Item", "LaComerApp_PerfHorario", this.f28598a);
        this.f17095u = "";
        this.f17093s = "";
        this.f17096v = "";
        this.f17094t = "";
        this.A = new SdtSDTListaArticuloTimbres_Item(this.f28598a, this.f28599b);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x01f0 A[LOOP:1: B:19:0x01e6->B:21:0x01f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e0 A[EDGE_INSN: B:32:0x01e0->B:18:0x01e0 BREAK  A[LOOP:0: B:6:0x0134->B:10:0x01d9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        p0 j10;
        String g10;
        String str;
        SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item;
        String str2;
        SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item2;
        String str3;
        this.f17100z.H(this.f17092r, null);
        if (d0.strcmp(this.f17090p, "LC") == 0) {
            this.f17095u = this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g());
            this.f17093s = h2.r.d(this.f28599b.j().c("00c039c2-b93d-469c-8e10-edf77dc55365", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "d05ecbf1-7e4b-4875-95d8-7aab0d4add9b";
        } else {
            if (d0.strcmp(this.f17090p, "F") != 0) {
                if (d0.strcmp(this.f17090p, "CM") == 0) {
                    this.f17095u = this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g());
                    this.f17093s = h2.r.d(this.f28599b.j().c("7ed1f10a-c489-480a-a8fe-78366e0f423b", "", this.f28599b.j().g()), this.f28599b.j());
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "db2c5caf-2aa0-4fcd-875f-b710612316fb";
                }
                this.f17088n = 1;
                while (true) {
                    if (this.f17088n <= this.f17100z.size()) {
                        break;
                    }
                    SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item3 = (SdtSDTListaArticuloTimbres_Item) this.f17100z.elementAt(this.f17088n - 1);
                    this.A = sdtSDTListaArticuloTimbres_Item3;
                    if (d0.strcmp(sdtSDTListaArticuloTimbres_Item3.getgxTv_SdtSDTListaArticuloTimbres_Item_Id(), this.f17091q) == 0) {
                        short s10 = this.f17085k;
                        if (s10 == 0) {
                            this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.f17095u);
                            this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.f17093s);
                            this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.f17096v);
                            sdtSDTListaArticuloTimbres_Item2 = this.A;
                            str3 = this.f17094t;
                        } else if (s10 == 15) {
                            this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.f17096v);
                            this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.f17094t);
                            this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.f17095u);
                            sdtSDTListaArticuloTimbres_Item2 = this.A;
                            str3 = this.f17093s;
                        } else {
                            if (s10 == 30) {
                                this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono(this.f17096v);
                                this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Icono_gxi(this.f17094t);
                                this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince(this.f17096v);
                                this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(this.f17094t);
                                this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(this.f17095u);
                                sdtSDTListaArticuloTimbres_Item = this.A;
                                str2 = this.f17093s;
                                sdtSDTListaArticuloTimbres_Item.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(str2);
                            }
                            this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres(this.f17085k);
                        }
                        sdtSDTListaArticuloTimbres_Item2.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconoquince_gxi(str3);
                        this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta(this.f17096v);
                        sdtSDTListaArticuloTimbres_Item = this.A;
                        str2 = this.f17094t;
                        sdtSDTListaArticuloTimbres_Item.setgxTv_SdtSDTListaArticuloTimbres_Item_Iconotreinta_gxi(str2);
                        this.A.setgxTv_SdtSDTListaArticuloTimbres_Item_Timbres(this.f17085k);
                    } else {
                        this.f17088n++;
                    }
                }
                this.f17086l = this.f17084j;
                this.f17089o = 1;
                while (this.f17089o <= this.f17100z.size()) {
                    SdtSDTListaArticuloTimbres_Item sdtSDTListaArticuloTimbres_Item4 = (SdtSDTListaArticuloTimbres_Item) this.f17100z.elementAt(this.f17089o - 1);
                    this.A = sdtSDTListaArticuloTimbres_Item4;
                    this.f17086l = (short) (this.f17086l + sdtSDTListaArticuloTimbres_Item4.getgxTv_SdtSDTListaArticuloTimbres_Item_Timbres());
                    this.f17089o++;
                }
                this.f17087m = (short) (this.f17083i - this.f17086l);
                i();
            }
            this.f17095u = this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g());
            this.f17093s = h2.r.d(this.f28599b.j().c("01920559-400c-44d4-8100-084fb521b5b0", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            str = "b4e604bc-ff1c-4a5d-a4cf-a25a434707c8";
        }
        this.f17096v = j10.c(str, "", g10);
        this.f17094t = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
        this.f17088n = 1;
        while (true) {
            if (this.f17088n <= this.f17100z.size()) {
            }
            this.f17088n++;
        }
        this.f17086l = this.f17084j;
        this.f17089o = 1;
        while (this.f17089o <= this.f17100z.size()) {
        }
        this.f17087m = (short) (this.f17083i - this.f17086l);
        i();
    }
}
