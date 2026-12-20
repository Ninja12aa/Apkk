package com.lacomerapp;

import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class obtienelistabiller extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f19292i;

    /* renamed from: j, reason: collision with root package name */
    private h2.p[] f19293j;

    /* renamed from: k, reason: collision with root package name */
    private h2.p f19294k;

    /* renamed from: l, reason: collision with root package name */
    private SdtSDTBiller_Cat_SDTBiller_CatItem f19295l;

    public obtienelistabiller(int i10) {
        super(i10, new u0(obtienelistabiller.class), "");
    }

    private void k(String str, h2.p[] pVarArr) {
        this.f19292i = str;
        this.f19293j = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTBiller_Cat_SDTBiller_CatItem.class, "SDTBiller_CatItem", "LaComerApp_PerfHorario", this.f28598a)};
        j(hVar.k("formato"), pVarArr);
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTBiller_Cat_SDTBiller_CatItem sdtSDTBiller_Cat_SDTBiller_CatItem = (SdtSDTBiller_Cat_SDTBiller_CatItem) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTBiller_Cat.SDTBiller_CatItem", null, f10);
                sdtSDTBiller_Cat_SDTBiller_CatItem.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTBiller_Cat", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19293j[0] = this.f19294k;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr) {
        k(str, pVarArr);
    }

    public void l() {
        this.f19294k = new h2.p(SdtSDTBiller_Cat_SDTBiller_CatItem.class, "SDTBiller_CatItem", "LaComerApp_PerfHorario", this.f28598a);
        this.f19295l = new SdtSDTBiller_Cat_SDTBiller_CatItem(this.f28598a, this.f28599b);
    }

    protected void m() {
        this.f19294k.clear();
        SdtSDTBiller_Cat_SDTBiller_CatItem sdtSDTBiller_Cat_SDTBiller_CatItem = new SdtSDTBiller_Cat_SDTBiller_CatItem(this.f28598a, this.f28599b);
        this.f19295l = sdtSDTBiller_Cat_SDTBiller_CatItem;
        sdtSDTBiller_Cat_SDTBiller_CatItem.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_id(5L);
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen_gxi(h2.r.d(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()), this.f28599b.j()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_nombre("Pago a la tesoreria CDMX");
        this.f19294k.l(this.f19295l, 0);
        SdtSDTBiller_Cat_SDTBiller_CatItem sdtSDTBiller_Cat_SDTBiller_CatItem2 = new SdtSDTBiller_Cat_SDTBiller_CatItem(this.f28598a, this.f28599b);
        this.f19295l = sdtSDTBiller_Cat_SDTBiller_CatItem2;
        sdtSDTBiller_Cat_SDTBiller_CatItem2.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_id(6L);
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen_gxi(h2.r.d(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()), this.f28599b.j()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_nombre("Gobierno del Edo Mex");
        this.f19294k.l(this.f19295l, 0);
        SdtSDTBiller_Cat_SDTBiller_CatItem sdtSDTBiller_Cat_SDTBiller_CatItem3 = new SdtSDTBiller_Cat_SDTBiller_CatItem(this.f28598a, this.f28599b);
        this.f19295l = sdtSDTBiller_Cat_SDTBiller_CatItem3;
        sdtSDTBiller_Cat_SDTBiller_CatItem3.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_id(7L);
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen_gxi(h2.r.d(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()), this.f28599b.j()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_nombre("Gobierno de Guanajuato");
        this.f19294k.l(this.f19295l, 0);
        SdtSDTBiller_Cat_SDTBiller_CatItem sdtSDTBiller_Cat_SDTBiller_CatItem4 = new SdtSDTBiller_Cat_SDTBiller_CatItem(this.f28598a, this.f28599b);
        this.f19295l = sdtSDTBiller_Cat_SDTBiller_CatItem4;
        sdtSDTBiller_Cat_SDTBiller_CatItem4.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_id(8L);
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen_gxi(h2.r.d(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()), this.f28599b.j()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_nombre("Gobierno de Jalisco");
        this.f19294k.l(this.f19295l, 0);
        SdtSDTBiller_Cat_SDTBiller_CatItem sdtSDTBiller_Cat_SDTBiller_CatItem5 = new SdtSDTBiller_Cat_SDTBiller_CatItem(this.f28598a, this.f28599b);
        this.f19295l = sdtSDTBiller_Cat_SDTBiller_CatItem5;
        sdtSDTBiller_Cat_SDTBiller_CatItem5.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_id(9L);
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_imagen_gxi(h2.r.d(this.f28599b.j().c("47101e1b-0f67-465a-ac8c-7ac89f39aa87", "", this.f28599b.j().g()), this.f28599b.j()));
        this.f19295l.setgxTv_SdtSDTBiller_Cat_SDTBiller_CatItem_Biller_cat_nombre("H Ayuntamiento Huixquilucan");
        this.f19294k.l(this.f19295l, 0);
        i();
    }

    public obtienelistabiller(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
