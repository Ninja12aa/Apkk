package com.medallia.digital.mobilesdk;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2518e1 implements InterfaceC2533g4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C2518e1 f24678c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C2570n f24679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2498b f24680b;

    public static C2518e1 c() {
        if (f24678c == null) {
            f24678c = new C2518e1();
        }
        return f24678c;
    }

    public R1.a a(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f24680b = null;
            return R1.a.f24264q;
        }
        C2498b c2498bCreateAccessToken = ModelFactory.getInstance().createAccessToken(str);
        this.f24680b = c2498bCreateAccessToken;
        if (c2498bCreateAccessToken == null) {
            return R1.a.f24258k;
        }
        return null;
    }

    public C2498b a() {
        return this.f24680b;
    }

    public void a(C2498b c2498b) {
        this.f24680b = c2498b;
    }

    public void a(C2570n c2570n) {
        this.f24679a = c2570n;
    }

    public C2570n b() {
        return this.f24679a;
    }

    @Override // com.medallia.digital.mobilesdk.InterfaceC2533g4
    public void clearAndDisconnect() {
        this.f24679a = null;
        this.f24680b = null;
        f24678c = null;
    }
}
