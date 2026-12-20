package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.q4;
import java.util.HashMap;

/* loaded from: classes3.dex */
abstract class k0<T> {

    /* renamed from: a, reason: collision with root package name */
    protected n6 f23751a;

    /* renamed from: b, reason: collision with root package name */
    protected l0 f23752b;

    /* renamed from: c, reason: collision with root package name */
    protected w f23753c;

    /* renamed from: d, reason: collision with root package name */
    protected m6<T> f23754d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f23755e = true;

    /* renamed from: f, reason: collision with root package name */
    private int f23756f;

    k0(n6 n6Var, l0 l0Var, m6<T> m6Var) {
        this.f23751a = n6Var;
        this.f23752b = l0Var == null ? new l0() : l0Var;
        this.f23753c = new w(n6Var);
        this.f23754d = m6Var;
    }

    protected abstract f4 a(h6 h6Var);

    HashMap<String, String> a(q4.c cVar) {
        return this.f23753c.a(cVar);
    }

    protected abstract void b();

    protected void b(h6 h6Var) {
        int i10;
        if (h6Var.b() == 401 && (i10 = this.f23756f) < 2) {
            this.f23756f = i10 + 1;
            a();
        } else {
            m6<T> m6Var = this.f23754d;
            if (m6Var != null) {
                m6Var.a(a(h6Var));
            }
        }
    }

    protected void c() {
        if (this.f23755e) {
            a();
        } else {
            b();
        }
    }

    protected abstract f4 d();

    class a implements m6<Void> {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            k0.this.f23754d.a(f4Var);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(Void r12) {
            k0.this.b();
        }
    }

    HashMap<String, String> a(String str) {
        return this.f23753c.a(str);
    }

    protected void a() {
        this.f23753c.a(new a());
    }

    protected void a(boolean z10) {
        this.f23755e = z10;
    }
}
