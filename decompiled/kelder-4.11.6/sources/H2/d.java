package H2;

import D2.h;
import D2.i;
import E2.n;
import F2.r;
import J2.g;
import U2.l;
import W2.s;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.internal.measurement.C0838g5;
import i3.C1452a;
import u.o0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static s f2008b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2009a;

    public /* synthetic */ d(int i5) {
        this.f2009a = i5;
    }

    public D2.c a(Context context, Looper looper, o0 o0Var, Object obj, h hVar, i iVar) {
        switch (this.f2009a) {
            case 4:
                return new C0838g5(context, looper, 51, o0Var, hVar, iVar);
            case 5:
                o0Var.getClass();
                Integer num = (Integer) o0Var.f12066f;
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
                return new C1452a(context, looper, o0Var, bundle, hVar, iVar);
            case 6:
                obj.getClass();
                throw new ClassCastException();
            default:
                n nVar = (n) hVar;
                n nVar2 = (n) iVar;
                switch (this.f2009a) {
                    case 0:
                        return new a(context, looper, 449, o0Var, nVar, nVar2);
                    case 1:
                        return new f(context, looper, o0Var, (r) obj, nVar, nVar2);
                    case 2:
                        return new g(context, looper, 308, o0Var, nVar, nVar2);
                    case 3:
                        return new l(context, looper, o0Var, nVar, nVar2);
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                }
        }
    }
}
