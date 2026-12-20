package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.n6;

/* loaded from: classes3.dex */
class j8 {

    /* renamed from: a, reason: collision with root package name */
    private final n6 f23739a;

    /* renamed from: b, reason: collision with root package name */
    private final String f23740b;

    /* renamed from: c, reason: collision with root package name */
    private n6.a f23741c;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            if (j8.this.f23741c != null) {
                j8.this.f23741c.a(h6Var);
            }
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            if (j8.this.f23741c != null) {
                j8.this.f23741c.a(j6Var);
            }
        }
    }

    j8(n6 n6Var, String str) {
        this.f23739a = n6Var;
        this.f23740b = str;
    }

    protected void a(n6.a aVar) {
        this.f23741c = aVar;
        if (!TextUtils.isEmpty(this.f23740b)) {
            this.f23739a.a(this.f23740b, null, null, q4.h().k().a().a().intValue(), new a());
            return;
        }
        n6.a aVar2 = this.f23741c;
        if (aVar2 != null) {
            aVar2.a((h6) null);
        }
    }
}
