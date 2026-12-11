package g3;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;

/* renamed from: g3.u1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1408u1 extends AbstractC1386n {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9783e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f9784f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408u1(C1411v1 c1411v1, InterfaceC1418y0 interfaceC1418y0) {
        super(interfaceC1418y0);
        Objects.requireNonNull(c1411v1);
        this.f9784f = c1411v1;
    }

    @Override // g3.AbstractC1386n
    public final void a() {
        BroadcastOptions makeBasic;
        BroadcastOptions shareIdentityEnabled;
        Bundle bundle;
        switch (this.f9783e) {
            case 0:
                C1411v1 c1411v1 = (C1411v1) this.f9784f;
                C1414w1 c1414w1 = c1411v1.f9793d;
                c1414w1.C();
                C1396q0 c1396q0 = (C1396q0) c1414w1.f2277S;
                c1396q0.f9718c0.getClass();
                c1411v1.a(SystemClock.elapsedRealtime(), false, false);
                C1417y c1417y = c1396q0.f9721f0;
                C1396q0.e(c1417y);
                c1396q0.f9718c0.getClass();
                c1417y.F(SystemClock.elapsedRealtime());
                break;
            case 1:
                B1 b12 = (B1) this.f9784f;
                b12.H();
                X x6 = ((C1396q0) b12.f2277S).f9713X;
                C1396q0.i(x6);
                x6.f9403f0.a("Starting upload from DelayedRunnable");
                b12.f9019T.q();
                break;
            default:
                N1 n12 = (N1) this.f9784f;
                n12.k().C();
                String str = (String) n12.f9234i0.pollFirst();
                if (str != null) {
                    ((L2.c) n12.o()).getClass();
                    n12.f9217A0 = SystemClock.elapsedRealtime();
                    n12.f().f9403f0.b(str, "Sending trigger URI notification to app");
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    Context context = n12.f9229d0.f9708S;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        makeBasic = BroadcastOptions.makeBasic();
                        shareIdentityEnabled = makeBasic.setShareIdentityEnabled(true);
                        bundle = shareIdentityEnabled.toBundle();
                        context.sendBroadcast(intent, null, bundle);
                    }
                }
                n12.H();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408u1(B1 b12, InterfaceC1418y0 interfaceC1418y0) {
        super(interfaceC1418y0);
        Objects.requireNonNull(b12);
        this.f9784f = b12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408u1(N1 n12, InterfaceC1418y0 interfaceC1418y0) {
        super(interfaceC1418y0);
        Objects.requireNonNull(n12);
        this.f9784f = n12;
    }
}
