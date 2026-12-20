package x2;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Pair;
import g3.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import y3.x1;

/* loaded from: classes.dex */
public abstract class z extends b {

    /* renamed from: h, reason: collision with root package name */
    protected String f36029h;

    /* renamed from: i, reason: collision with root package name */
    protected boolean f36030i;

    /* renamed from: j, reason: collision with root package name */
    private final e3.b f36031j;

    /* renamed from: k, reason: collision with root package name */
    protected u3.f0 f36032k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f36033l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f36034m;

    z(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
        this.f36029h = "";
        this.f36030i = false;
        this.f36031j = f.e(aVar, "@returnValue", "assignExpression");
    }

    private static u3.f0 U(List list, int i10, String str, String str2, String str3) {
        String str4;
        String str5;
        int i11 = i10 + 1;
        if (list.size() > i11) {
            str4 = ((q.b) list.get(i10)).l();
            str5 = ((q.b) list.get(i11)).l();
        } else {
            str4 = "";
            str5 = str4;
        }
        int i12 = i10 + 2;
        r3.b f10 = (list.size() <= i12 || ((q.b) list.get(i12)).o() != q.a.SDT) ? null : ((q.b) list.get(i12)).f();
        e3.z zVar = u3.g0.f34456a.get();
        Map p10 = zVar.A().p(str, str4, str5, null, f10);
        if (str3 != null) {
            p10.put("native_token", str3);
        }
        return u3.g0.f34461f.w(zVar.f27247h.l(), p10, str2);
    }

    private boolean W(x3.r rVar) {
        if (rVar.d() != x1.e.TFA_REQUIRED) {
            return false;
        }
        X("TwoFactorAuthenticationRequested");
        return true;
    }

    private void X(String str) {
        n0 n0Var = new n0("GeneXusSecurity.GAMLoginEvents", str);
        d5.c h10 = n0Var.h((com.genexus.android.core.activities.z) b());
        if (h10 == null) {
            u3.g0.f34465j.c(String.format("Event '%s' not fired as it wasn't found", str));
        } else {
            n0Var.e(new ArrayList(), h10, null);
        }
    }

    private boolean Y(x3.r rVar) {
        if (rVar.d() != x1.e.OTP_REQUIRED) {
            return false;
        }
        X("OTPAuthenticationRequested");
        return true;
    }

    private static String Z(List list) {
        if (list.isEmpty()) {
            return "";
        }
        return x3.v.i(list.get(0) != null ? ((q.b) list.get(0)).l() : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c0() {
        u3.g0.f34456a.get().A().e(getContext(), new x1.d() { // from class: x2.v
            @Override // y3.x1.d
            public final String a(String str) {
                return y3.l.g(str);
            }
        }, this.f36032k);
        h0(i.SUCCESS_CONTINUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(DialogInterface dialogInterface, int i10) {
        this.f36033l = true;
        h0(y3.l.b(getContext(), 1).e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e0() {
        S();
        h0(i.SUCCESS_CONTINUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f0(DialogInterface dialogInterface, int i10) {
        n5.p.e(new Runnable() { // from class: x2.y
            @Override // java.lang.Runnable
            public final void run() {
                z.this.e0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(b());
        u3.a0 a0Var = u3.g0.f34473r;
        builder.setMessage(a0Var.n(i2.w.f29176i, a0Var.q(i2.w.f29194r))).setPositiveButton(u3.g0.f34473r.q(i2.w.f29171f0), new DialogInterface.OnClickListener() { // from class: x2.w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                z.this.d0(dialogInterface, i10);
            }
        }).setNegativeButton(u3.g0.f34473r.q(i2.w.C), new DialogInterface.OnClickListener() { // from class: x2.x
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                z.this.f0(dialogInterface, i10);
            }
        }).setCancelable(false).create().show();
    }

    private void h0(i iVar) {
        if (iVar == i.FAILURE) {
            d.g(this);
        } else {
            if (iVar == i.SUCCESS_WAIT) {
                return;
            }
            this.f36034m = true;
            u3.g0.f34465j.b("Set result from processResult true");
            m0(q.b.t(true));
            d.o(b(), false, this);
        }
    }

    private boolean i0(x3.r rVar) {
        if (rVar.d() != x1.e.CHANGE_PASSWORD) {
            return false;
        }
        e3.z zVar = u3.g0.f34456a.get();
        String f10 = zVar.f();
        if (!u3.g0.f34473r.i(f10)) {
            return false;
        }
        u3.g0.f34465j.b("do logout and call changePasswordPanel");
        zVar.A().v();
        e5.b.h(f10, "Target", e5.c.f27324c.a());
        if (!com.genexus.android.core.activities.k.j(getContext(), f10, 20)) {
            return false;
        }
        u3.g0.f34468m.d(rVar.e());
        this.f36030i = true;
        return true;
    }

    protected Pair Q(int i10, int i11, Intent intent) {
        if (this.f36034m) {
            this.f36034m = false;
            return new Pair(i.SUCCESS_CONTINUE, Boolean.TRUE);
        }
        if (!this.f36033l) {
            return new Pair(i.SUCCESS_CONTINUE, Boolean.FALSE);
        }
        this.f36033l = false;
        com.genexus.android.core.externalapi.m c10 = y3.l.c(i10, i11, intent);
        if (c10 != null) {
            i e10 = c10.e();
            i iVar = i.SUCCESS_CONTINUE;
            if (e10 != iVar || ((Boolean) c10.h()).booleanValue()) {
                if (c10.e() != iVar) {
                    return new Pair(c10.e(), Boolean.TRUE);
                }
                n5.p.e(new Runnable() { // from class: x2.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        z.this.c0();
                    }
                });
                return new Pair(i.SUCCESS_WAIT, Boolean.TRUE);
            }
        }
        u3.g0.f34465j.b("Set result from afterActivityResultBiometrics false");
        m0(q.b.t(false));
        return new Pair(i.FAILURE, Boolean.TRUE);
    }

    public u3.f0 R(String str) {
        u3.g0.f34476u.a().a(Z(w()));
        return null;
    }

    protected abstract boolean S();

    protected boolean T(x3.r rVar) {
        boolean z10 = true;
        if (rVar.f()) {
            u3.g0.f34465j.b("Set result from afterLoginCommon true");
            m0(q.b.t(true));
            return true;
        }
        if (i0(rVar)) {
            this.f36029h = "";
            return true;
        }
        boolean z11 = Y(rVar) || W(rVar);
        if (!z11 && !a0()) {
            z10 = false;
        }
        u3.g0.f34465j.b("Set result from afterLoginCommon shouldFireEvent " + z11);
        m0(q.b.t(z11));
        this.f36029h = z10 ? "" : rVar.e();
        return z10;
    }

    protected boolean V() {
        if (!this.f36032k.b() || !y3.l.i() || !y3.l.k(getContext())) {
            return S();
        }
        y3.l.h(getContext());
        b().runOnUiThread(new Runnable() { // from class: x2.u
            @Override // java.lang.Runnable
            public final void run() {
                z.this.g0();
            }
        });
        this.f36030i = true;
        return true;
    }

    protected boolean a0() {
        return this.f36031j.a() != null || x3.v.d(this.f36031j.c());
    }

    protected boolean b0() {
        if (u3.g0.f34456a.n()) {
            throw null;
        }
        return true;
    }

    @Override // x2.b
    public boolean h() {
        return this.f36030i;
    }

    public u3.f0 j0() {
        return U(w(), 0, "password", null, null);
    }

    public u3.f0 k0(String str) {
        List w10 = w();
        return U(w10, 1, Z(w10), str, null);
    }

    public boolean l0() {
        u3.g0.f34476u.a().a(Z(w()));
        return false;
    }

    protected void m0(q.b bVar) {
        E(this.f36031j, bVar);
    }

    @Override // x2.b
    public String r() {
        return this.f36029h;
    }
}
