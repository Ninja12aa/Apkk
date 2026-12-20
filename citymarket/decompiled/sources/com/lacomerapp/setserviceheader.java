package com.lacomerapp;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class setserviceheader extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f22633i;

    /* renamed from: j, reason: collision with root package name */
    private String f22634j;

    /* renamed from: k, reason: collision with root package name */
    private SdtSDTService_HeaderItem[] f22635k;

    /* renamed from: l, reason: collision with root package name */
    private SdtSDTService_HeaderItem f22636l;

    public setserviceheader(int i10) {
        super(i10, new u0(setserviceheader.class), "");
    }

    private void l(String str, String str2, SdtSDTService_HeaderItem[] sdtSDTService_HeaderItemArr) {
        this.f22633i = str;
        this.f22634j = str2;
        this.f22635k = sdtSDTService_HeaderItemArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDTService_HeaderItem[] sdtSDTService_HeaderItemArr = {new SdtSDTService_HeaderItem()};
        j(hVar.k(PropertyTypeAPI.PROPERTY_KEY), hVar.k(PropertyTypeAPI.PROPERTY_VALUE), sdtSDTService_HeaderItemArr);
        b2.d j10 = b2.a.f5233a.j("", "SDTService.HeaderItem", null);
        SdtSDTService_HeaderItem sdtSDTService_HeaderItem = sdtSDTService_HeaderItemArr[0];
        if (sdtSDTService_HeaderItem != null) {
            sdtSDTService_HeaderItem.sdttoentity(j10);
        }
        hVar.b("sdtServiceHeader", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22635k[0] = this.f22636l;
        h();
        g();
    }

    public void j(String str, String str2, SdtSDTService_HeaderItem[] sdtSDTService_HeaderItemArr) {
        l(str, str2, sdtSDTService_HeaderItemArr);
    }

    public SdtSDTService_HeaderItem k(String str, String str2) {
        this.f22633i = str;
        this.f22634j = str2;
        this.f22635k = new SdtSDTService_HeaderItem[]{new SdtSDTService_HeaderItem()};
        m();
        n();
        return this.f22635k[0];
    }

    public void m() {
        this.f22636l = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
    }

    protected void n() {
        SdtSDTService_HeaderItem sdtSDTService_HeaderItem = new SdtSDTService_HeaderItem(this.f28598a, this.f28599b);
        this.f22636l = sdtSDTService_HeaderItem;
        sdtSDTService_HeaderItem.setgxTv_SdtSDTService_HeaderItem_Key(this.f22633i);
        this.f22636l.setgxTv_SdtSDTService_HeaderItem_Value(this.f22634j);
        i();
    }

    public setserviceheader(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
