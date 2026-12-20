package x2;

import android.content.Intent;
import android.net.Uri;
import android.util.Pair;
import g3.q;

/* loaded from: classes.dex */
class c0 extends z {

    /* renamed from: n, reason: collision with root package name */
    private boolean f35902n;

    c0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0() {
        u3.g0.f34468m.b(b(), this.f36029h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(x3.r rVar) {
        u3.g0.f34468m.b(b(), rVar.e());
    }

    @Override // x2.z
    protected boolean S() {
        return T(u3.g0.f34456a.get().A().b(this.f36032k));
    }

    @Override // x2.b
    public boolean d() {
        if (!b0()) {
            return false;
        }
        if (l0()) {
            this.f35902n = true;
        } else {
            u3.f0 k02 = k0(com.genexus.android.gam.a.b());
            this.f36032k = k02;
            if (k02 == null || k02.f34449a != 303) {
                return V();
            }
            com.genexus.android.gam.a.c(b(), Uri.parse(this.f36032k.f34450b));
        }
        this.f36030i = true;
        return true;
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        if (this.f35902n) {
            u3.f0 R = R(com.genexus.android.gam.a.b());
            this.f36032k = R;
            if (R != null) {
                if (S()) {
                    return i.SUCCESS_CONTINUE;
                }
                if (x3.v.d(this.f36029h)) {
                    b().runOnUiThread(new Runnable() { // from class: x2.a0
                        @Override // java.lang.Runnable
                        public final void run() {
                            c0.this.p0();
                        }
                    });
                }
            }
            if (a0()) {
                m0(q.b.t(false));
                return i.SUCCESS_CONTINUE;
            }
            d.g(null);
            return i.FAILURE;
        }
        Pair Q = Q(i10, i11, intent);
        if (!((Boolean) Q.second).booleanValue() && intent != null && i11 == -1) {
            final x3.r rVar = (x3.r) y3.f1.i(intent, "com.artech.android.gam.AuthBrowserHelper.EXTERNAL_LOGIN_RESULT", x3.r.class);
            if (rVar != null) {
                u3.g0.f34465j.b("Set result from afterActivityResultBiometrics " + rVar.f());
                m0(q.b.H(Boolean.valueOf(rVar.f())));
                if (!rVar.f() && !a0()) {
                    if (x3.v.d(rVar.e())) {
                        b().runOnUiThread(new Runnable() { // from class: x2.b0
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0.this.q0(rVar);
                            }
                        });
                    }
                    d.g(null);
                    return i.FAILURE;
                }
            }
        } else {
            if (!((Boolean) Q.second).booleanValue() && !a0()) {
                d.g(null);
                return i.FAILURE;
            }
            if (((Boolean) Q.second).booleanValue()) {
                Object obj = Q.first;
                i iVar = i.SUCCESS_WAIT;
                if (obj == iVar) {
                    return iVar;
                }
            }
        }
        return i.SUCCESS_CONTINUE;
    }
}
