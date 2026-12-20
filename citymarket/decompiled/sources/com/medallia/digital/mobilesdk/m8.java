package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.n6;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class m8 extends k0<String> {

    /* renamed from: g, reason: collision with root package name */
    private final c5 f23941g;

    /* renamed from: h, reason: collision with root package name */
    private final b5 f23942h;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            m8.this.b(h6Var);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            z3.b("LivingLens UploadMediaClient - success");
            m8.this.f23754d.a((m6<T>) j6Var.b());
        }
    }

    m8(n6 n6Var, l0 l0Var, m6<String> m6Var, b5 b5Var, c5 c5Var) {
        super(n6Var, l0Var, m6Var);
        this.f23941g = c5Var;
        this.f23942h = b5Var;
        a(false);
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 a(h6 h6Var) {
        return new q1(f4.a.T);
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected void b() {
        f4 d10 = d();
        if (d10 != null) {
            m6<T> m6Var = this.f23754d;
            if (m6Var != 0) {
                m6Var.a(d10);
                return;
            }
            return;
        }
        try {
            this.f23751a.a(this.f23942h.b(), (HashMap<String, String>) null, (HashMap<String, String>) null, (JSONObject) null, this.f23941g.e(), q4.h().k().e().a().intValue(), new a());
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.k0
    protected f4 d() {
        if (TextUtils.isEmpty(this.f23942h.b())) {
            f4.a aVar = f4.a.S;
            z3.c(aVar.toString());
            return new q1(aVar);
        }
        if (this.f23941g != null) {
            return null;
        }
        f4.a aVar2 = f4.a.T;
        z3.c(aVar2.toString());
        return new q1(aVar2);
    }
}
