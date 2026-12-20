package com.genexus.android.core.controls;

import java.io.Serializable;

/* loaded from: classes.dex */
public class t1 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private boolean f7015a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7016b;

    /* renamed from: d, reason: collision with root package name */
    private String f7018d;

    /* renamed from: f, reason: collision with root package name */
    private String f7020f;

    /* renamed from: g, reason: collision with root package name */
    private String f7021g;

    /* renamed from: c, reason: collision with root package name */
    private String f7017c = "";

    /* renamed from: e, reason: collision with root package name */
    private String f7019e = "";

    public t1(k3.w wVar, String str, String str2) {
        this.f7015a = false;
        this.f7016b = false;
        this.f7018d = "";
        this.f7020f = "";
        this.f7021g = "";
        this.f7015a = wVar.W0().k("@SearchBoxSearchType").equalsIgnoreCase("Dynamic");
        this.f7016b = wVar.W0().y0("@SearchBoxSearchAutocomplete", false);
        this.f7018d = l3.i.a(wVar.W0().k("@SearchBoxResultsPanel"));
        this.f7021g = str2;
        this.f7020f = str;
    }

    public String a() {
        return this.f7020f;
    }

    public String b() {
        return this.f7018d;
    }

    public String c() {
        return this.f7021g;
    }

    public boolean d() {
        return this.f7015a;
    }
}
