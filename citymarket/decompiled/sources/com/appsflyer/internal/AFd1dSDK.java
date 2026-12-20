package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.FirebaseMessagingServiceListener;
import com.appsflyer.internal.AFc1gSDK.AnonymousClass1;
import com.google.firebase.iid.ServiceStarter;
import com.google.firebase.messaging.FirebaseMessagingService;

/* loaded from: classes.dex */
public final class AFd1dSDK {
    public static String AFKeystoreWrapper;
    public final AFd1mSDK AFInAppEventType;

    static {
        StringBuilder sb2 = new StringBuilder("https://%sregister.%s/api/v");
        sb2.append(AFb1zSDK.AFKeystoreWrapper);
        AFKeystoreWrapper = sb2.toString();
    }

    public AFd1dSDK(Context context) {
        this.AFInAppEventType = AFb1zSDK.AFInAppEventType().AFInAppEventParameterName(context);
    }

    public static boolean valueOf(SharedPreferences sharedPreferences) {
        return sharedPreferences.getBoolean("sentRegisterRequestToAF", false);
    }

    public static void values(String str) {
        AFb1aSDK valueOf = AFb1zSDK.AFInAppEventType().valueOf();
        AFd1lSDK aFd1lSDK = new AFd1lSDK(str, valueOf);
        AFc1gSDK afDebugLog = valueOf.afDebugLog();
        afDebugLog.valueOf.execute(afDebugLog.new AnonymousClass1(aFd1lSDK));
    }

    public final AFb1rSDK AFInAppEventType() {
        String string;
        String string2;
        String AFKeystoreWrapper2 = this.AFInAppEventType.AFKeystoreWrapper("afUninstallToken", (String) null);
        long valueOf = this.AFInAppEventType.valueOf("afUninstallToken_received_time");
        boolean values = this.AFInAppEventType.values("afUninstallToken_queued");
        this.AFInAppEventType.AFInAppEventParameterName("afUninstallToken_queued", false);
        if (AFKeystoreWrapper2 == null && (string2 = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            AFKeystoreWrapper2 = string2.split(",")[r0.length - 1];
        }
        if (valueOf == 0 && (string = AppsFlyerProperties.getInstance().getString("afUninstallToken")) != null) {
            String[] split = string.split(",");
            if (split.length >= 2) {
                try {
                    valueOf = Long.parseLong(split[split.length - 2]);
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (AFKeystoreWrapper2 != null) {
            return new AFb1rSDK(AFKeystoreWrapper2, valueOf, values);
        }
        return null;
    }

    public static boolean AFInAppEventType(Context context) {
        if (AppsFlyerLib.getInstance().isStopped()) {
            return false;
        }
        try {
            String str = FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT;
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            AFLogger.afErrorLog("An error occurred while trying to verify manifest declarations: ", th);
        }
        return AFb1wSDK.valueOf(context, new Intent(ServiceStarter.ACTION_MESSAGING_EVENT, null, context, FirebaseMessagingServiceListener.class));
    }
}
