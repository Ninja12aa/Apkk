package T5;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import p243p5.h;
import p275r5.C3236e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p243p5.a.AbstractC0435a {
    @Override // p243p5.a.AbstractC0435a
    public final p5.a.f b(Context context, Looper looper, C3236e c3236e, Object obj, h.b bVar, h.c cVar) {
        c3236e.getClass();
        Integer num = c3236e.f35560h;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c3236e.f35553a);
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
        return new U5.a(context, looper, true, c3236e, bundle, bVar, cVar);
    }
}
