package com.genexus.xml;

/* loaded from: classes.dex */
public class i extends e {

    /* renamed from: a, reason: collision with root package name */
    String f7840a;

    /* renamed from: b, reason: collision with root package name */
    int f7841b;

    public i(int i10, String str) {
        this.f7841b = i10;
        this.f7840a = str;
    }

    @Override // com.genexus.xml.e
    public int h() {
        return this.f7841b;
    }

    @Override // com.genexus.xml.e
    public String i() {
        return this.f7840a;
    }

    @Override // com.genexus.xml.e
    public void j(String str) {
        this.f7840a = str;
    }

    public void k(int i10) {
        this.f7841b = i10;
    }
}
