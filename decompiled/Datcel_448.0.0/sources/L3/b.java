package L3;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.C0573h;
import com.google.android.gms.common.internal.v;
import com.google.android.gms.internal.auth.zzam;
import com.google.android.gms.internal.auth.zzbe;
import com.google.android.gms.internal.p000authapi.zbe;
import com.google.android.gms.internal.p001authapiphone.zzw;
import java.util.Collections;
import java.util.List;
import m3.C0989c;
import m3.C0990d;
import s3.e;
import w3.C1417c;

/* loaded from: classes.dex */
public final class b extends com.google.android.gms.common.api.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4327a;

    public /* synthetic */ b(int i9) {
        this.f4327a = i9;
    }

    @Override // com.google.android.gms.common.api.a
    public g buildClient(Context context, Looper looper, C0573h c0573h, Object obj, m mVar, n nVar) {
        switch (this.f4327a) {
            case 0:
                c0573h.getClass();
                Integer num = c0573h.f10154g;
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
                return new M3.a(context, looper, c0573h, bundle, mVar, nVar);
            case 1:
                obj.getClass();
                throw new ClassCastException();
            case 2:
                return new zzam(context, looper, c0573h, mVar, nVar);
            case 3:
                return new zbe(context, looper, c0573h, (C0990d) obj, mVar, nVar);
            case 4:
                return new e(context, looper, c0573h, (GoogleSignInOptions) obj, mVar, nVar);
            default:
                return super.buildClient(context, looper, c0573h, obj, mVar, nVar);
        }
    }

    @Override // com.google.android.gms.common.api.f
    public /* bridge */ /* synthetic */ List getImpliedScopes(Object obj) {
        switch (this.f4327a) {
            case 4:
                GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
                return googleSignInOptions == null ? Collections.EMPTY_LIST : googleSignInOptions.h();
            default:
                return super.getImpliedScopes(obj);
        }
    }

    @Override // com.google.android.gms.common.api.a
    public /* synthetic */ g buildClient(Context context, Looper looper, C0573h c0573h, Object obj, InterfaceC0547f interfaceC0547f, InterfaceC0556o interfaceC0556o) {
        switch (this.f4327a) {
            case 5:
                return new zzbe(context, looper, c0573h, (C0989c) obj, interfaceC0547f, interfaceC0556o);
            case 6:
                return new zzw(context, looper, c0573h, interfaceC0547f, interfaceC0556o);
            case 7:
                return new C1417c(context, looper, c0573h, (v) obj, interfaceC0547f, interfaceC0556o);
            default:
                return super.buildClient(context, looper, c0573h, obj, interfaceC0547f, interfaceC0556o);
        }
    }
}
