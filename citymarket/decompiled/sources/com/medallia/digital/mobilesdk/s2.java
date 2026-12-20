package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.n6;

/* loaded from: classes3.dex */
class s2 extends k0<String> {

    /* renamed from: g, reason: collision with root package name */
    private final String f24383g;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            s2.this.b(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            z3.e("LivingLens GetUrlMediaClient - success");
            s2.this.f23754d.a((m6<T>) j6Var.b());
        }
    }

    s2(n6 n6Var, l0 l0Var, m6<String> m6Var) {
        super(n6Var, l0Var, m6Var);
        this.f24383g = l0Var.e();
        a(false);
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 a(h6 h6Var) {
        return new q1(f4.a.S);
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected void b() {
        f4 d10 = d();
        if (d10 == null) {
            this.f23751a.a(this.f24383g, this.f23752b.c(), null, q4.h().k().e().a().intValue(), new a());
            return;
        }
        m6<T> m6Var = this.f23754d;
        if (m6Var != 0) {
            m6Var.a(d10);
        }
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 d() {
        if (!TextUtils.isEmpty(this.f24383g)) {
            return null;
        }
        f4.a aVar = f4.a.S;
        z3.c(aVar.toString());
        return new q1(aVar);
    }
}
