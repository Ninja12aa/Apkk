package A2;

import B.AbstractC0025m0;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import o2.C1497b;
import q2.C1561e;
import t2.InterfaceC1708d;
import t2.InterfaceC1712h;
import t2.InterfaceC1713i;
import u.f0;
import u2.t;
import v2.AbstractC1844f;
import v2.n;
import x2.C1887c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36a;

    public /* synthetic */ g(int i6) {
        this.f36a = i6;
    }

    public InterfaceC1708d a(Context context, Looper looper, f0 f0Var, Object obj, InterfaceC1712h interfaceC1712h, InterfaceC1713i interfaceC1713i) {
        switch (this.f36a) {
            case 4:
                f0Var.getClass();
                Integer num = (Integer) f0Var.f13244Y;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new Z2.a(context, looper, f0Var, bundle, interfaceC1712h, interfaceC1713i);
            case 5:
                throw AbstractC0025m0.f(obj);
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
            default:
                t tVar = (t) interfaceC1712h;
                t tVar2 = (t) interfaceC1713i;
                switch (this.f36a) {
                    case 0:
                        return new AbstractC1844f(context, looper, 308, f0Var, tVar, tVar2, 0);
                    case 1:
                        return new L2.h(context, looper, f0Var, tVar, tVar2);
                    case 2:
                        return new AbstractC1844f(context, looper, 198, f0Var, tVar, tVar2, 0);
                    case 3:
                        return new AbstractC1844f(context, looper, 198, f0Var, tVar, tVar2, 0);
                    case 4:
                    case 5:
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    case 8:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        return new AbstractC1844f(context, looper, 224, f0Var, tVar, tVar2, 0);
                    case 9:
                        return new C1887c(context, looper, f0Var, (n) obj, tVar, tVar2);
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new H2.e(context, looper, f0Var, (C1497b) obj, (t) interfaceC1712h, (t) interfaceC1713i);
            case 8:
                return new C1561e(context, looper, f0Var, (GoogleSignInOptions) obj, (t) interfaceC1712h, (t) interfaceC1713i);
        }
    }
}
