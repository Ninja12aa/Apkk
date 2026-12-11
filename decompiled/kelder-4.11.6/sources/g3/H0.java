package g3;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.firebase.messaging.Constants;
import java.util.Objects;

/* loaded from: classes.dex */
public final /* synthetic */ class H0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9177S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ T0 f9178T;

    public /* synthetic */ H0(T0 t02, int i5) {
        this.f9177S = i5;
        this.f9178T = t02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9177S) {
            case 0:
                this.f9178T.Z();
                break;
            case 1:
                C1369h0 c1369h0 = this.f9178T.f9323i0;
                C1396q0 c1396q0 = c1369h0.f9591T;
                C1390o0 c1390o0 = c1396q0.f9714Y;
                C1396q0.i(c1390o0);
                c1390o0.C();
                if (c1369h0.e()) {
                    boolean d4 = c1369h0.d();
                    T0 t02 = c1396q0.f9720e0;
                    C1366g0 c1366g0 = c1396q0.f9712W;
                    if (d4) {
                        C1396q0.g(c1366g0);
                        c1366g0.f9577o0.f(null);
                        Bundle bundle = new Bundle();
                        bundle.putString("source", "(not set)");
                        bundle.putString("medium", "(not set)");
                        bundle.putString("_cis", "intent");
                        bundle.putLong("_cc", 1L);
                        C1396q0.h(t02);
                        t02.J("auto", "_cmpx", bundle);
                    } else {
                        C1396q0.g(c1366g0);
                        K3.l lVar = c1366g0.f9577o0;
                        String e6 = lVar.e();
                        if (TextUtils.isEmpty(e6)) {
                            X x6 = c1396q0.f9713X;
                            C1396q0.i(x6);
                            x6.f9396Y.a("Cache still valid but referrer not found");
                        } else {
                            long a3 = c1366g0.p0.a() / 3600000;
                            Uri parse = Uri.parse(e6);
                            Bundle bundle2 = new Bundle();
                            Pair pair = new Pair(parse.getPath(), bundle2);
                            for (String str : parse.getQueryParameterNames()) {
                                bundle2.putString(str, parse.getQueryParameter(str));
                            }
                            ((Bundle) pair.second).putLong("_cc", (a3 - 1) * 3600000);
                            Object obj = pair.first;
                            String str2 = obj == null ? "app" : (String) obj;
                            C1396q0.h(t02);
                            t02.J(str2, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, (Bundle) pair.second);
                        }
                        lVar.f(null);
                    }
                    C1396q0.g(c1366g0);
                    c1366g0.p0.b(0L);
                    break;
                }
                break;
            case 2:
                T0 t03 = this.f9178T;
                t03.C();
                C1396q0 c1396q02 = (C1396q0) t03.f2277S;
                C1366g0 c1366g02 = c1396q02.f9712W;
                C1396q0.g(c1366g02);
                boolean a6 = c1366g02.f9575l0.a();
                X x7 = c1396q02.f9713X;
                if (a6) {
                    C1396q0.i(x7);
                    x7.f9402e0.a("Deferred Deep Link already retrieved. Not fetching again.");
                    break;
                } else {
                    C1366g0 c1366g03 = c1396q02.f9712W;
                    C1396q0.g(c1366g03);
                    C1363f0 c1363f0 = c1366g03.m0;
                    long a7 = c1363f0.a();
                    c1363f0.b(1 + a7);
                    if (a7 >= 5) {
                        C1396q0.i(x7);
                        x7.f9398a0.a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                        c1366g03.f9575l0.b(true);
                        break;
                    } else {
                        if (t03.f9325k0 == null) {
                            t03.f9325k0 = new I0(t03, c1396q02, 3);
                        }
                        t03.f9325k0.b(0L);
                        break;
                    }
                }
            default:
                this.f9178T.Z();
                break;
        }
    }

    public H0(T0 t02) {
        this.f9177S = 1;
        Objects.requireNonNull(t02);
        this.f9178T = t02;
    }
}
