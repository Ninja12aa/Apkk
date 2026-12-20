package com.lacomerapp;

import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class addheader extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f17114i;

    /* renamed from: j, reason: collision with root package name */
    private String f17115j;

    /* renamed from: k, reason: collision with root package name */
    private SdtsdtHeader_sdtHeaderItem[] f17116k;

    /* renamed from: l, reason: collision with root package name */
    private SdtsdtHeader_sdtHeaderItem f17117l;

    public addheader(int i10) {
        super(i10, new u0(addheader.class), "");
    }

    private void l(String str, String str2, SdtsdtHeader_sdtHeaderItem[] sdtsdtHeader_sdtHeaderItemArr) {
        this.f17114i = str;
        this.f17115j = str2;
        this.f17116k = sdtsdtHeader_sdtHeaderItemArr;
        m();
        n();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtsdtHeader_sdtHeaderItem[] sdtsdtHeader_sdtHeaderItemArr = {new SdtsdtHeader_sdtHeaderItem()};
        j(hVar.k("key"), hVar.k(PropertyTypeAPI.PROPERTY_VALUE), sdtsdtHeader_sdtHeaderItemArr);
        b2.d j10 = b2.a.f5233a.j("", "sdtHeader.sdtHeaderItem", null);
        SdtsdtHeader_sdtHeaderItem sdtsdtHeader_sdtHeaderItem = sdtsdtHeader_sdtHeaderItemArr[0];
        if (sdtsdtHeader_sdtHeaderItem != null) {
            sdtsdtHeader_sdtHeaderItem.sdttoentity(j10);
        }
        hVar.b("sdtHeaderItem", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17116k[0] = this.f17117l;
        h();
        g();
    }

    public void j(String str, String str2, SdtsdtHeader_sdtHeaderItem[] sdtsdtHeader_sdtHeaderItemArr) {
        l(str, str2, sdtsdtHeader_sdtHeaderItemArr);
    }

    public SdtsdtHeader_sdtHeaderItem k(String str, String str2) {
        this.f17114i = str;
        this.f17115j = str2;
        this.f17116k = new SdtsdtHeader_sdtHeaderItem[]{new SdtsdtHeader_sdtHeaderItem()};
        m();
        n();
        return this.f17116k[0];
    }

    public void m() {
        this.f17117l = new SdtsdtHeader_sdtHeaderItem(this.f28598a, this.f28599b);
    }

    protected void n() {
        SdtsdtHeader_sdtHeaderItem sdtsdtHeader_sdtHeaderItem = new SdtsdtHeader_sdtHeaderItem(this.f28598a, this.f28599b);
        this.f17117l = sdtsdtHeader_sdtHeaderItem;
        sdtsdtHeader_sdtHeaderItem.setgxTv_SdtsdtHeader_sdtHeaderItem_Value(this.f17115j);
        this.f17117l.setgxTv_SdtsdtHeader_sdtHeaderItem_Key(this.f17114i);
        i();
    }

    public addheader(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
