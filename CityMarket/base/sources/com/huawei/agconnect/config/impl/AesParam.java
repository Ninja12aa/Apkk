package com.huawei.agconnect.config.impl;

/* JADX INFO: loaded from: classes.dex */
public class AesParam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f22485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22487g;

    public AesParam(String str, String str2, String str3, String str4, String str5, int i10) {
        this.f22487g = 0;
        this.f22481a = str;
        this.f22482b = str2;
        this.f22483c = str3;
        this.f22484d = str4;
        this.f22485e = str5;
        this.f22486f = i10;
        if (str != null) {
            this.f22487g = str.length() / 2;
        }
    }
}
