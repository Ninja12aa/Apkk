package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.f4;

/* loaded from: classes3.dex */
class u2 implements l8 {

    /* renamed from: c, reason: collision with root package name */
    private static u2 f24452c;

    /* renamed from: a, reason: collision with root package name */
    private n f24453a;

    /* renamed from: b, reason: collision with root package name */
    private b f24454b;

    u2() {
    }

    protected static u2 c() {
        if (f24452c == null) {
            f24452c = new u2();
        }
        return f24452c;
    }

    public b a() {
        return this.f24454b;
    }

    protected n b() {
        return this.f24453a;
    }

    @Override // com.medallia.digital.mobilesdk.l8
    public void clearAndDisconnect() {
        this.f24453a = null;
        this.f24454b = null;
        f24452c = null;
    }

    protected f4.a a(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f24454b = null;
            return f4.a.f23401t;
        }
        b createAccessToken = ModelFactory.getInstance().createAccessToken(str);
        this.f24454b = createAccessToken;
        if (createAccessToken == null) {
            return f4.a.f23395n;
        }
        return null;
    }

    public void a(b bVar) {
        this.f24454b = bVar;
    }

    protected void a(n nVar) {
        this.f24453a = nVar;
    }
}
