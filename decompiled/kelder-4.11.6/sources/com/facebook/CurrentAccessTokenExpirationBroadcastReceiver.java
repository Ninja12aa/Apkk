package com.facebook;

import H1.C0144a;
import H1.C0153j;
import H1.w;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CurrentAccessTokenExpirationBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        l.f(context, "context");
        l.f(intent, "intent");
        if ("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED".equals(intent.getAction()) && w.f2000o.get()) {
            C0153j b2 = C0153j.f1925f.b();
            C0144a c0144a = b2.f1929c;
            b2.b(c0144a, c0144a);
        }
    }
}
