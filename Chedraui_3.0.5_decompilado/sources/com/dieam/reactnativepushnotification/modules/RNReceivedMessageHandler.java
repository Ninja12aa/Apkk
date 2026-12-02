package com.dieam.reactnativepushnotification.modules;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.lwansbrough.RCTCamera.RCTCameraModule;
import java.security.SecureRandom;
import java.util.Map;

/* loaded from: classes.dex */
public class RNReceivedMessageHandler {
    private FirebaseMessagingService mFirebaseMessagingService;

    public RNReceivedMessageHandler(FirebaseMessagingService service) {
        this.mFirebaseMessagingService = service;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleReceivedMessage(RemoteMessage message) {
        String str;
        Integer notificationPriority;
        String str2;
        Uri imageUrl;
        message.getFrom();
        RemoteMessage.Notification notification = message.getNotification();
        final Bundle bundle = new Bundle();
        if (notification != null) {
            RNPushNotificationConfig rNPushNotificationConfig = new RNPushNotificationConfig(this.mFirebaseMessagingService.getApplication());
            String localizedString = getLocalizedString(notification.getTitle(), notification.getTitleLocalizationKey(), notification.getTitleLocalizationArgs());
            String localizedString2 = getLocalizedString(notification.getBody(), notification.getBodyLocalizationKey(), notification.getBodyLocalizationArgs());
            bundle.putString("title", localizedString);
            bundle.putString("message", localizedString2);
            bundle.putString("sound", notification.getSound());
            bundle.putString(ViewProps.COLOR, notification.getColor());
            bundle.putString("tag", notification.getTag());
            if (notification.getIcon() != null) {
                bundle.putString("smallIcon", notification.getIcon());
            } else {
                bundle.putString("smallIcon", "ic_notification");
            }
            if (notification.getChannelId() != null) {
                bundle.putString("channelId", notification.getChannelId());
            } else {
                bundle.putString("channelId", rNPushNotificationConfig.getNotificationDefaultChannelId());
            }
            Integer visibility = notification.getVisibility();
            if (visibility != null) {
                int intValue = visibility.intValue();
                if (intValue == -1) {
                    str = "secret";
                } else if (intValue == 1) {
                    str = "public";
                }
                bundle.putString("visibility", str);
                notificationPriority = notification.getNotificationPriority();
                if (notificationPriority != null) {
                    int intValue2 = notificationPriority.intValue();
                    if (intValue2 == -2) {
                        str2 = "min";
                    } else if (intValue2 == -1) {
                        str2 = RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_LOW;
                    } else if (intValue2 == 0) {
                        str2 = "default";
                    } else if (intValue2 == 2) {
                        str2 = "max";
                    }
                    bundle.putString("priority", str2);
                    imageUrl = notification.getImageUrl();
                    if (imageUrl != null) {
                        String uri = imageUrl.toString();
                        bundle.putString("bigPictureUrl", uri);
                        bundle.putString("largeIconUrl", uri);
                    }
                }
                str2 = RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH;
                bundle.putString("priority", str2);
                imageUrl = notification.getImageUrl();
                if (imageUrl != null) {
                }
            }
            str = "private";
            bundle.putString("visibility", str);
            notificationPriority = notification.getNotificationPriority();
            if (notificationPriority != null) {
            }
            str2 = RCTCameraModule.RCT_CAMERA_CAPTURE_QUALITY_HIGH;
            bundle.putString("priority", str2);
            imageUrl = notification.getImageUrl();
            if (imageUrl != null) {
            }
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry<String, String> entry : message.getData().entrySet()) {
            bundle2.putString(entry.getKey(), entry.getValue());
        }
        bundle.putParcelable("data", bundle2);
        Log.v(RNPushNotification.LOG_TAG, "onMessageReceived: " + bundle);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.dieam.reactnativepushnotification.modules.RNReceivedMessageHandler.1
            @Override // java.lang.Runnable
            public void run() {
                final ReactInstanceManager reactInstanceManager = ((ReactApplication) RNReceivedMessageHandler.this.mFirebaseMessagingService.getApplication()).getReactNativeHost().getReactInstanceManager();
                ReactContext currentReactContext = reactInstanceManager.getCurrentReactContext();
                if (currentReactContext != null) {
                    RNReceivedMessageHandler.this.handleRemotePushNotification((ReactApplicationContext) currentReactContext, bundle);
                    return;
                }
                reactInstanceManager.addReactInstanceEventListener(new ReactInstanceManager.ReactInstanceEventListener() { // from class: com.dieam.reactnativepushnotification.modules.RNReceivedMessageHandler.1.1
                    @Override // com.facebook.react.ReactInstanceManager.ReactInstanceEventListener
                    public void onReactContextInitialized(ReactContext context) {
                        RNReceivedMessageHandler.this.handleRemotePushNotification((ReactApplicationContext) context, bundle);
                        reactInstanceManager.removeReactInstanceEventListener(this);
                    }
                });
                if (reactInstanceManager.hasStartedCreatingInitialContext()) {
                    return;
                }
                reactInstanceManager.createReactContextInBackground();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleRemotePushNotification(ReactApplicationContext context, Bundle bundle) {
        if (bundle.getString("id") == null) {
            bundle.putString("id", String.valueOf(new SecureRandom().nextInt()));
        }
        Application application = (Application) context.getApplicationContext();
        RNPushNotificationConfig rNPushNotificationConfig = new RNPushNotificationConfig(this.mFirebaseMessagingService.getApplication());
        RNPushNotificationHelper rNPushNotificationHelper = new RNPushNotificationHelper(application);
        boolean isApplicationInForeground = rNPushNotificationHelper.isApplicationInForeground();
        RNPushNotificationJsDelivery rNPushNotificationJsDelivery = new RNPushNotificationJsDelivery(context);
        bundle.putBoolean("foreground", isApplicationInForeground);
        bundle.putBoolean("userInteraction", false);
        rNPushNotificationJsDelivery.notifyNotification(bundle);
        if (bundle.getString("contentAvailable", "false").equalsIgnoreCase("true")) {
            rNPushNotificationJsDelivery.notifyRemoteFetch(bundle);
        }
        if (rNPushNotificationConfig.getNotificationForeground() || !isApplicationInForeground) {
            Log.v(RNPushNotification.LOG_TAG, "sendNotification: " + bundle);
            rNPushNotificationHelper.sendToNotificationCentre(bundle);
        }
    }

    private String getLocalizedString(String text, String locKey, String[] locArgs) {
        int identifier;
        if (text != null) {
            return text;
        }
        Context applicationContext = this.mFirebaseMessagingService.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        if (locKey == null || (identifier = applicationContext.getResources().getIdentifier(locKey, "string", packageName)) == 0) {
            return null;
        }
        if (locArgs != null) {
            return applicationContext.getResources().getString(identifier, locArgs);
        }
        return applicationContext.getResources().getString(identifier);
    }
}
