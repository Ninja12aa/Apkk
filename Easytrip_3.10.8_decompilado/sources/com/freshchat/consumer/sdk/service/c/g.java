package com.freshchat.consumer.sdk.service.c;

import android.content.Context;
import com.freshchat.consumer.sdk.beans.config.RemoteConfig;
import com.freshchat.consumer.sdk.exception.DeletedException;
import com.freshchat.consumer.sdk.j.ap;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.service.e.f;
import com.huawei.location.lite.common.config.ConfigManager;

/* loaded from: classes3.dex */
public class g extends a<com.freshchat.consumer.sdk.service.e.e, com.freshchat.consumer.sdk.service.e.k> {
    private static void a(Context context, RemoteConfig remoteConfig, RemoteConfig remoteConfig2) {
        if (remoteConfig == null || remoteConfig2 == null || remoteConfig.getUserAuthConfig().isJwtAuthEnabled() || !remoteConfig2.getUserAuthConfig().isJwtAuthEnabled()) {
            return;
        }
        com.freshchat.consumer.sdk.b.a.aY(context);
    }

    private void b(Context context, RemoteConfig remoteConfig, RemoteConfig remoteConfig2) {
        if (remoteConfig == null || remoteConfig2 == null || remoteConfig.getAccountConfig().getFcFaqApiVersion() == remoteConfig2.getAccountConfig().getFcFaqApiVersion()) {
            return;
        }
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(context);
        int i2 = ai.rg[remoteConfig2.getAccountConfig().getFcFaqApiVersion().ordinal()];
        if (i2 == 1) {
            i.iL();
            com.freshchat.consumer.sdk.j.b.a(context, f.a.NORMAL);
        } else if (i2 == 2) {
            new com.freshchat.consumer.sdk.c.d(context).iR();
            com.freshchat.consumer.sdk.b.e.i(context).iP();
        }
        i.iO();
        com.freshchat.consumer.sdk.b.a.co(context);
    }

    public boolean a(com.freshchat.consumer.sdk.service.e.e eVar) {
        String bz = dw().bz();
        if (as.isEmpty(bz)) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long parseLong = Long.parseLong(bz);
        long remoteConfigFetchInterval = getRefreshIntervals().getRemoteConfigFetchInterval();
        if (!com.freshchat.consumer.sdk.j.w.ay(getContext())) {
            remoteConfigFetchInterval = Math.max(ConfigManager.EXPIRED_TIME, remoteConfigFetchInterval);
        }
        return currentTimeMillis - parseLong > remoteConfigFetchInterval;
    }

    @Override // com.freshchat.consumer.sdk.service.c.j
    public com.freshchat.consumer.sdk.service.e.k b(com.freshchat.consumer.sdk.service.e.e eVar) {
        boolean z = false;
        try {
        } catch (DeletedException | Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        if (!a(eVar)) {
            return new com.freshchat.consumer.sdk.service.e.h(false);
        }
        RemoteConfig bD = ap.bD(getContext());
        boolean aZ = ap.aZ(getContext());
        RemoteConfig gg = new com.freshchat.consumer.sdk.e.a(getContext()).gg();
        if (gg != null) {
            ap.a(getContext(), gg);
            a(getContext(), bD, gg);
            b(getContext(), bD, gg);
            z = true;
        }
        if (ap.aZ(getContext())) {
            if (!aZ) {
                com.freshchat.consumer.sdk.b.a.cm(getContext());
            }
            dw().bA();
        }
        return new com.freshchat.consumer.sdk.service.e.h(z);
    }
}
