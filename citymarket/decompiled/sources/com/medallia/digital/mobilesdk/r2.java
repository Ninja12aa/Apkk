package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.h6;
import com.medallia.digital.mobilesdk.n6;
import com.medallia.digital.mobilesdk.q4;
import java.io.File;

/* loaded from: classes3.dex */
class r2 extends k0<File> {

    /* renamed from: g, reason: collision with root package name */
    private final boolean f24245g;

    /* renamed from: h, reason: collision with root package name */
    private final String f24246h;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            r2.this.b(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            z3.e("getResource - success");
            File a10 = e2.a(r2.this.f24246h, j6Var.a());
            m6<T> m6Var = r2.this.f23754d;
            if (m6Var != 0) {
                m6Var.a((m6<T>) a10);
            }
        }
    }

    r2(n6 n6Var, l0 l0Var, String str, m6<File> m6Var, boolean z10) {
        super(n6Var, l0Var, m6Var);
        this.f24246h = str;
        this.f24245g = z10;
        a(z10);
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 a(h6 h6Var) {
        q1 q1Var = h6.a.NO_CONNECTION.equals(h6Var.a()) ? new q1(f4.a.f23390i) : h6.a.TIMEOUT.equals(h6Var.a()) ? new q1(f4.a.Q) : new q1(f4.a.P);
        z3.c(q1Var.getMessage());
        return q1Var;
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected void b() {
        f4 d10 = d();
        if (d10 == null) {
            this.f23751a.a(j3.a(this.f23752b.e(), true), this.f24245g ? a(q4.c.ACCESS_TOKEN) : null, q4.h().k().g().a().intValue(), new a());
            return;
        }
        m6<T> m6Var = this.f23754d;
        if (m6Var != 0) {
            m6Var.a(d10);
        }
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 d() {
        if (u2.c().a() == null) {
            f4.a aVar = f4.a.f23401t;
            z3.c(aVar.toString());
            return new q1(aVar);
        }
        if (!TextUtils.isEmpty(this.f23752b.e())) {
            return null;
        }
        f4.a aVar2 = f4.a.f23403v;
        z3.c(aVar2.toString());
        return new q1(aVar2);
    }
}
