package com.onesignal;

import android.app.Activity;
import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import com.onesignal.AlertDialogPrepromptForAndroidSettings;
import com.onesignal.OneSignal;
import com.onesignal.PermissionsActivity;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class NotificationPermissionController implements PermissionsActivity.PermissionCallback {
    private static final String ANDROID_PERMISSION_STRING = "android.permission.POST_NOTIFICATIONS";

    @NotNull
    public static final NotificationPermissionController INSTANCE;
    private static final String PERMISSION_TYPE = "NOTIFICATION";
    private static boolean awaitingForReturnFromSystemSettings;
    private static final Set<OneSignal.PromptForPushNotificationPermissionResponseHandler> callbacks;

    @ChecksSdkIntAtLeast
    private static final boolean supportsNativePrompt;

    static {
        boolean z6;
        NotificationPermissionController notificationPermissionController = new NotificationPermissionController();
        INSTANCE = notificationPermissionController;
        callbacks = new HashSet();
        PermissionsActivity.registerAsCallback(PERMISSION_TYPE, notificationPermissionController);
        if (Build.VERSION.SDK_INT > 32 && OSUtils.getTargetSdkVersion(OneSignal.appContext) > 32) {
            z6 = true;
        } else {
            z6 = false;
        }
        supportsNativePrompt = z6;
    }

    private NotificationPermissionController() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireCallBacks(boolean z6) {
        Iterator<T> it = callbacks.iterator();
        while (it.hasNext()) {
            ((OneSignal.PromptForPushNotificationPermissionResponseHandler) it.next()).response(z6);
        }
        callbacks.clear();
    }

    private final boolean notificationsEnabled() {
        return OSUtils.areNotificationsEnabled(OneSignal.appContext);
    }

    private final boolean showFallbackAlertDialog() {
        final Activity currentActivity = OneSignal.getCurrentActivity();
        if (currentActivity != null) {
            h.e(currentActivity, "OneSignal.getCurrentActivity() ?: return false");
            AlertDialogPrepromptForAndroidSettings alertDialogPrepromptForAndroidSettings = AlertDialogPrepromptForAndroidSettings.INSTANCE;
            String string = currentActivity.getString(R.string.notification_permission_name_for_title);
            h.e(string, "activity.getString(R.str…ermission_name_for_title)");
            String string2 = currentActivity.getString(R.string.notification_permission_settings_message);
            h.e(string2, "activity.getString(R.str…mission_settings_message)");
            alertDialogPrepromptForAndroidSettings.show(currentActivity, string, string2, new AlertDialogPrepromptForAndroidSettings.Callback() { // from class: com.onesignal.NotificationPermissionController$showFallbackAlertDialog$1
                @Override // com.onesignal.AlertDialogPrepromptForAndroidSettings.Callback
                public void onAccept() {
                    NavigateToAndroidSettingsForNotifications.INSTANCE.show(currentActivity);
                    NotificationPermissionController notificationPermissionController = NotificationPermissionController.INSTANCE;
                    NotificationPermissionController.awaitingForReturnFromSystemSettings = true;
                }

                @Override // com.onesignal.AlertDialogPrepromptForAndroidSettings.Callback
                public void onDecline() {
                    NotificationPermissionController.INSTANCE.fireCallBacks(false);
                }
            });
            return true;
        }
        return false;
    }

    public final boolean getSupportsNativePrompt() {
        return supportsNativePrompt;
    }

    @Override // com.onesignal.PermissionsActivity.PermissionCallback
    public void onAccept() {
        OneSignal.refreshNotificationPermissionState();
        fireCallBacks(true);
    }

    public final void onAppForegrounded() {
        if (!awaitingForReturnFromSystemSettings) {
            return;
        }
        awaitingForReturnFromSystemSettings = false;
        fireCallBacks(notificationsEnabled());
    }

    @Override // com.onesignal.PermissionsActivity.PermissionCallback
    public void onReject(boolean z6) {
        boolean z7;
        if (z6) {
            z7 = showFallbackAlertDialog();
        } else {
            z7 = false;
        }
        if (!z7) {
            fireCallBacks(false);
        }
    }

    public final void prompt(boolean z6, @Nullable OneSignal.PromptForPushNotificationPermissionResponseHandler promptForPushNotificationPermissionResponseHandler) {
        if (promptForPushNotificationPermissionResponseHandler != null) {
            callbacks.add(promptForPushNotificationPermissionResponseHandler);
        }
        if (notificationsEnabled()) {
            fireCallBacks(true);
            return;
        }
        if (!supportsNativePrompt) {
            if (z6) {
                showFallbackAlertDialog();
                return;
            } else {
                fireCallBacks(false);
                return;
            }
        }
        PermissionsActivity.startPrompt(z6, PERMISSION_TYPE, ANDROID_PERMISSION_STRING, NotificationPermissionController.class);
    }
}
