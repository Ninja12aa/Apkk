package com.freshchat.consumer.sdk.j;

import android.content.Context;
import android.util.Log;
import com.freshchat.consumer.sdk.FreshchatConfig;
import com.freshchat.consumer.sdk.beans.config.AccountConfig;
import com.freshchat.consumer.sdk.exception.InvalidDomainException;
import java.util.UUID;

/* loaded from: classes3.dex */
public class y {
    public static void a(Context context, com.freshchat.consumer.sdk.service.e.l lVar) {
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(context);
        i.setDomain(lVar.getDomain());
        i.o(lVar.getAppId());
        i.p(lVar.getAppKey());
        i.w(lVar.isResponseExpectationEnabled());
        i.d(lVar.isTeamMemberInfoVisible());
        i.e(lVar.isCameraCaptureEnabled());
        i.f(lVar.dI());
        i.g(lVar.isGallerySelectionEnabled());
        i.setUserEventsTrackingEnabled(lVar.isUserEventsTrackingEnabled());
    }

    public static void a(FreshchatConfig freshchatConfig) throws InvalidDomainException {
        if (freshchatConfig == null) {
            throw new IllegalArgumentException(com.freshchat.consumer.sdk.b.c.INVALID_FRESHCHAT_CONFIG.toString());
        }
        if (as.a(freshchatConfig.getDomain()) && !freshchatConfig.getDomain().endsWith(".freshchat.com")) {
            Log.e("FRESHCHAT", com.freshchat.consumer.sdk.b.c.INVALID_FRESHCHAT_CONFIG_NON_FRESCHAT_DOMAIN.toString().replace("{{domain}}", freshchatConfig.getDomain()));
        }
        if (as.isEmpty(freshchatConfig.getAppId())) {
            throw new IllegalArgumentException(com.freshchat.consumer.sdk.b.c.INVALID_FRESHCHAT_CONFIG_APP_ID.toString());
        }
        try {
            UUID.fromString(freshchatConfig.getAppId());
            if (as.isEmpty(freshchatConfig.getAppKey())) {
                throw new IllegalArgumentException(com.freshchat.consumer.sdk.b.c.INVALID_FRESHCHAT_CONFIG_APP_KEY.toString());
            }
            try {
                UUID.fromString(freshchatConfig.getAppKey());
                bt(freshchatConfig.getDomain());
            } catch (Exception unused) {
                throw new IllegalArgumentException(com.freshchat.consumer.sdk.b.c.INVALID_FRESHCHAT_CONFIG_APP_KEY.toString() + ", got app key : " + freshchatConfig.getAppKey());
            }
        } catch (Exception unused2) {
            throw new IllegalArgumentException(com.freshchat.consumer.sdk.b.c.INVALID_FRESHCHAT_CONFIG_APP_ID.toString() + ", got app id : " + freshchatConfig.getAppId());
        }
    }

    public static FreshchatConfig aG(Context context) {
        com.freshchat.consumer.sdk.b.e i = com.freshchat.consumer.sdk.b.e.i(context);
        FreshchatConfig freshchatConfig = new FreshchatConfig(i.getAppId(), i.getAppKey());
        freshchatConfig.setDomain(i.getDomain());
        freshchatConfig.setResponseExpectationEnabled(i.isResponseExpectationEnabled());
        freshchatConfig.setTeamMemberInfoVisible(i.isTeamMemberInfoVisible());
        freshchatConfig.setCameraCaptureEnabled(i.isCameraCaptureEnabled());
        freshchatConfig.setGallerySelectionEnabled(i.isGallerySelectionEnabled());
        freshchatConfig.setUserEventsTrackingEnabled(i.isUserEventsTrackingEnabled());
        return freshchatConfig;
    }

    public static void bt(String str) throws InvalidDomainException {
        if (as.a(str)) {
            str = as.aJ(str);
        }
        if (str == null || a.qx.contains(str)) {
            return;
        }
        ai.e("FRESHCHAT", com.freshchat.consumer.sdk.b.c.INVALID_FRESHCHAT_DOMAIN_IN_CONFIG.toString());
        throw new InvalidDomainException();
    }

    public static boolean cp(Context context) {
        return AccountConfig.FAQAPIVersion.KBASE_SERVICE.asInt() == com.freshchat.consumer.sdk.b.e.i(context).iM();
    }
}
