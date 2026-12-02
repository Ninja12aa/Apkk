package p2;

import android.content.Context;
import android.content.Intent;
import b3.o;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import io.sentry.hints.j;
import q2.AbstractC1566j;
import q2.C1558b;
import q2.C1564h;
import q2.RunnableC1559c;
import t2.AbstractC1711g;
import t2.InterfaceC1707c;
import t2.p;
import u2.w;
import v2.q;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1539a extends AbstractC1711g {

    /* renamed from: k, reason: collision with root package name */
    public static final C1544f f12348k = new Object();

    /* renamed from: l, reason: collision with root package name */
    public static int f12349l = 1;

    public final Intent e() {
        int h6 = h();
        int i6 = h6 - 1;
        if (h6 != 0) {
            InterfaceC1707c interfaceC1707c = this.f13027d;
            Context context = this.f13024a;
            if (i6 != 2) {
                if (i6 != 3) {
                    AbstractC1566j.f12434a.a("getNoImplementationSignInIntent()", new Object[0]);
                    Intent a6 = AbstractC1566j.a(context, (GoogleSignInOptions) interfaceC1707c);
                    a6.setAction("com.google.android.gms.auth.NO_IMPL");
                    return a6;
                }
                return AbstractC1566j.a(context, (GoogleSignInOptions) interfaceC1707c);
            }
            AbstractC1566j.f12434a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a7 = AbstractC1566j.a(context, (GoogleSignInOptions) interfaceC1707c);
            a7.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a7;
        }
        throw null;
    }

    public final o f() {
        boolean z3;
        BasePendingResult basePendingResult;
        int i6 = 1;
        if (h() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1566j.f12434a.a("Revoking access", new Object[0]);
        Context context = this.f13024a;
        String d6 = C1558b.a(context).d("refreshToken");
        AbstractC1566j.b(context);
        if (z3) {
            if (d6 == null) {
                s4.f fVar = RunnableC1559c.f12416M;
                Status status = new Status(4, null, null, null);
                v.a("Status code must not be SUCCESS", !status.b());
                BasePendingResult pVar = new p(status);
                pVar.f(status);
                basePendingResult = pVar;
            } else {
                RunnableC1559c runnableC1559c = new RunnableC1559c(d6);
                new Thread(runnableC1559c).start();
                basePendingResult = runnableC1559c.f12418L;
            }
        } else {
            w wVar = this.f13031h;
            C1564h c1564h = new C1564h(wVar, i6);
            wVar.f13575b.c(1, c1564h);
            basePendingResult = c1564h;
        }
        j jVar = new j(18);
        b3.j jVar2 = new b3.j();
        basePendingResult.b(new q(basePendingResult, jVar2, jVar));
        return jVar2.f6233a;
    }

    public final o g() {
        boolean z3;
        BasePendingResult basePendingResult;
        if (h() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1566j.f12434a.a("Signing out", new Object[0]);
        AbstractC1566j.b(this.f13024a);
        w wVar = this.f13031h;
        if (z3) {
            BasePendingResult qVar = new t2.q(wVar, 1);
            qVar.f(Status.f6531X);
            basePendingResult = qVar;
        } else {
            C1564h c1564h = new C1564h(wVar, 0);
            wVar.f13575b.c(1, c1564h);
            basePendingResult = c1564h;
        }
        j jVar = new j(18);
        b3.j jVar2 = new b3.j();
        basePendingResult.b(new q(basePendingResult, jVar2, jVar));
        return jVar2.f6233a;
    }

    public final synchronized int h() {
        int i6;
        try {
            i6 = f12349l;
            if (i6 == 1) {
                Context context = this.f13024a;
                s2.e eVar = s2.e.f12777d;
                int c6 = eVar.c(context, 12451000);
                if (c6 == 0) {
                    i6 = 4;
                    f12349l = 4;
                } else if (eVar.b(c6, context, null) == null && G2.f.a(context, "com.google.android.gms.auth.api.fallback") != 0) {
                    i6 = 3;
                    f12349l = 3;
                } else {
                    i6 = 2;
                    f12349l = 2;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i6;
    }
}
