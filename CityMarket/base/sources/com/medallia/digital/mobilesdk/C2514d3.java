package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2514d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f24670c;

    public C2514d3(int i10, String str) {
        this.f24668a = i10;
        this.f24669b = str;
    }

    public C2514d3(int i10, byte[] bArr) {
        this.f24668a = i10;
        this.f24670c = bArr;
    }

    public byte[] a() {
        return this.f24670c;
    }

    public String b() {
        return this.f24669b;
    }

    public int c() {
        return this.f24668a;
    }
}
