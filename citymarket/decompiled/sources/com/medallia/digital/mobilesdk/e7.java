package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.h6;
import com.medallia.digital.mobilesdk.n6;
import com.medallia.digital.mobilesdk.q4;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class e7 extends k0<Void> {

    /* renamed from: g, reason: collision with root package name */
    private final boolean f23357g;

    /* renamed from: h, reason: collision with root package name */
    private final JSONObject f23358h;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            e7.this.b(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            z3.e(e7.this.f23357g ? "Analytics V2 was submitted successfully" : "Analytics was submitted successfully");
            m6<T> m6Var = e7.this.f23754d;
            if (m6Var != 0) {
                m6Var.a((m6<T>) null);
            }
        }
    }

    class b implements n6.a {
        b() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            e7.this.b(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            z3.e(e7.this.f23357g ? "Analytics V2 was submitted successfully" : "Analytics was submitted successfully");
            m6<T> m6Var = e7.this.f23754d;
            if (m6Var != 0) {
                m6Var.a((m6<T>) null);
            }
        }
    }

    e7(n6 n6Var, l0 l0Var, JSONObject jSONObject, m6<Void> m6Var) {
        super(n6Var, l0Var, m6Var);
        this.f23358h = jSONObject;
        this.f23357g = false;
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 a(h6 h6Var) {
        q1 q1Var = h6.a.NO_CONNECTION.equals(h6Var.a()) ? new q1(f4.a.f23390i) : h6.a.TIMEOUT.equals(h6Var.a()) ? new q1(f4.a.M) : new q1(f4.a.M);
        z3.c(q1Var.getMessage());
        return q1Var;
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected void b() {
        z3.b(this.f23357g ? "Submit Analytics V2 started" : "Submit Analytics started");
        f4 d10 = d();
        if (d10 != null) {
            m6<T> m6Var = this.f23754d;
            if (m6Var != 0) {
                m6Var.a(d10);
                return;
            }
            return;
        }
        if (this.f23752b.d() != null) {
            this.f23751a.a(this.f23752b.d(), this.f23752b.e(), (HashMap<String, String>) null, this.f23752b.b(), this.f23358h, q4.h().k().b().a().intValue(), new a());
        } else {
            this.f23751a.b(this.f23752b.e(), null, a(q4.c.ACCESS_TOKEN), this.f23358h, q4.h().k().b().a().intValue(), new b());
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
        f4.a aVar2 = f4.a.N;
        z3.c(aVar2.toString());
        return new f4(aVar2);
    }

    e7(n6 n6Var, l0 l0Var, JSONObject jSONObject, m6<Void> m6Var, boolean z10) {
        super(n6Var, l0Var, m6Var);
        this.f23358h = jSONObject;
        this.f23357g = z10;
    }
}
