package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import k3.InterfaceC1493f;

/* loaded from: classes.dex */
final class ProxyNotificationPreferences {
    private static final String FCM_PREFERENCES = "com.google.firebase.messaging";

    private ProxyNotificationPreferences() {
    }

    private static SharedPreferences getPreference(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static boolean isProxyNotificationInitialized(Context context) {
        return getPreference(context).getBoolean("proxy_notification_initialized", false);
    }

    public static boolean isProxyNotificationRetentionSet(SharedPreferences sharedPreferences, boolean z2) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z2;
    }

    public static void setProxyNotificationsInitialized(Context context, boolean z2) {
        SharedPreferences.Editor edit = getPreference(context).edit();
        edit.putBoolean("proxy_notification_initialized", z2);
        edit.apply();
    }

    public static void setProxyRetention(final Context context, GmsRpc gmsRpc, final boolean z2) {
        if (Build.VERSION.SDK_INT < 29 || isProxyNotificationRetentionSet(getPreference(context), z2)) {
            return;
        }
        gmsRpc.setRetainProxiedNotifications(z2).e(new X0.c(), new InterfaceC1493f() { // from class: com.google.firebase.messaging.n
            @Override // k3.InterfaceC1493f
            public final void onSuccess(Object obj) {
                ProxyNotificationPreferences.setProxyRetentionPreferences(context, z2);
            }
        });
    }

    public static void setProxyRetentionPreferences(Context context, boolean z2) {
        SharedPreferences.Editor edit = getPreference(context).edit();
        edit.putBoolean("proxy_retention", z2);
        edit.apply();
    }
}
