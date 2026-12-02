package com.onesignal;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.onesignal.OneSignalDbContract;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OneSignalNotificationManager {
    private static final int GROUPLESS_SUMMARY_ID = -718463522;
    private static final String GROUPLESS_SUMMARY_KEY = "os_group_undefined";

    @Nullable
    public static boolean areNotificationsEnabled(Context context, String str) {
        NotificationChannel notificationChannel;
        if (!NotificationManagerCompat.d(context).a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26 && (notificationChannel = getNotificationManager(context).getNotificationChannel(str)) != null && notificationChannel.getImportance() == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi
    public static void assignGrouplessNotifications(Context context, ArrayList<StatusBarNotification> arrayList) {
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            StatusBarNotification statusBarNotification = arrayList.get(i6);
            i6++;
            StatusBarNotification statusBarNotification2 = statusBarNotification;
            NotificationManagerCompat.d(context).f(statusBarNotification2.getId(), Notification.Builder.recoverBuilder(context, statusBarNotification2.getNotification()).setGroup(GROUPLESS_SUMMARY_KEY).setOnlyAlertOnce(true).build());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi
    public static ArrayList<StatusBarNotification> getActiveGrouplessNotifications(Context context) {
        boolean z6;
        ArrayList<StatusBarNotification> arrayList = new ArrayList<>();
        for (StatusBarNotification statusBarNotification : getActiveNotifications(context)) {
            Notification notification = statusBarNotification.getNotification();
            boolean isGroupSummary = NotificationLimitManager.isGroupSummary(statusBarNotification);
            if (notification.getGroup() != null && !notification.getGroup().equals(getGrouplessSummaryKey())) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!isGroupSummary && z6) {
                arrayList.add(statusBarNotification);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi
    public static StatusBarNotification[] getActiveNotifications(Context context) {
        try {
            return getNotificationManager(context).getActiveNotifications();
        } catch (Throwable unused) {
            return new StatusBarNotification[0];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi
    public static Integer getGrouplessNotifsCount(Context context) {
        int i6 = 0;
        for (StatusBarNotification statusBarNotification : getActiveNotifications(context)) {
            if (!NotificationCompat.b(statusBarNotification.getNotification()) && GROUPLESS_SUMMARY_KEY.equals(statusBarNotification.getNotification().getGroup())) {
                i6++;
            }
        }
        return Integer.valueOf(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getGrouplessSummaryId() {
        return GROUPLESS_SUMMARY_ID;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getGrouplessSummaryKey() {
        return GROUPLESS_SUMMARY_KEY;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Integer getMostRecentNotifIdFromGroup(OneSignalDbHelper oneSignalDbHelper, String str, boolean z6) {
        String str2;
        String[] strArr;
        if (z6) {
            str2 = "group_id IS NULL";
        } else {
            str2 = "group_id = ?";
        }
        String str3 = str2 + " AND dismissed = 0 AND opened = 0 AND is_summary = 0";
        if (z6) {
            strArr = null;
        } else {
            strArr = new String[]{str};
        }
        Cursor query = oneSignalDbHelper.query(OneSignalDbContract.NotificationTable.TABLE_NAME, null, str3, strArr, null, null, "created_time DESC", "1");
        if (!query.moveToFirst()) {
            query.close();
            return null;
        }
        Integer valueOf = Integer.valueOf(query.getInt(query.getColumnIndex(OneSignalDbContract.NotificationTable.COLUMN_NAME_ANDROID_NOTIFICATION_ID)));
        query.close();
        return valueOf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NotificationManager getNotificationManager(Context context) {
        return (NotificationManager) context.getSystemService(OneSignalDbContract.NotificationTable.TABLE_NAME);
    }
}
