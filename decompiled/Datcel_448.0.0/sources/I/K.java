package I;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.RemoteInput;
import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public abstract class K {
    public static Notification.Builder a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static List b(NotificationManager notificationManager) {
        return notificationManager.getNotificationChannels();
    }

    public static void c(RemoteInput.Builder builder, String str) {
        builder.setAllowDataType(str, true);
    }

    public static void d(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    public static void e(Notification.Builder builder, boolean z8) {
        builder.setColorized(z8);
    }

    public static void f(Notification.Builder builder, int i9) {
        builder.setGroupAlertBehavior(i9);
    }

    public static void g(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    public static void h(Notification.Builder builder, String str) {
        builder.setShortcutId(str);
    }

    public static void i(Notification.Builder builder, long j9) {
        builder.setTimeoutAfter(j9);
    }
}
