package com.facebook;

import G5.i;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import t1.C1696b;
import t1.C1699e;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class CurrentAccessTokenExpirationBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        i.f("context", context);
        i.f("intent", intent);
        if ("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED".equals(intent.getAction()) && s.f13009o.get()) {
            C1699e d6 = C1699e.f12940f.d();
            C1696b c1696b = d6.f12944c;
            d6.b(c1696b, c1696b);
        }
    }
}
