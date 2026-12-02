package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.activity.ComponentDialog$$ExternalSyntheticApiModelOutline0;

/* loaded from: classes.dex */
class NotificationApiHelperForO {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isChannelEnabled(NotificationManager manager, String channelId) {
        NotificationChannel notificationChannel;
        int importance;
        notificationChannel = manager.getNotificationChannel(channelId);
        if (notificationChannel != null) {
            importance = notificationChannel.getImportance();
            if (importance == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Notification copyNotificationOntoChannel(Context context, NotificationManager manager, Notification notification, String channelId, String channelName) {
        NotificationChannel notificationChannel;
        int importance;
        Notification.Builder recoverBuilder;
        manager.createNotificationChannel(ComponentDialog$$ExternalSyntheticApiModelOutline0.m(channelId, channelName, 3));
        notificationChannel = manager.getNotificationChannel(channelId);
        importance = notificationChannel.getImportance();
        if (importance == 0) {
            return null;
        }
        recoverBuilder = Notification.Builder.recoverBuilder(context, notification);
        recoverBuilder.setChannelId(channelId);
        return recoverBuilder.build();
    }

    private NotificationApiHelperForO() {
    }
}
