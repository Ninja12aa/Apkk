package com.onesignal;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import com.genexus.android.websockets.WebSocketClient;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class g4 {
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        r4 = i(r4).getNotificationChannel(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Context context, String str) {
        NotificationChannel notificationChannel;
        int importance;
        if (!androidx.core.app.u0.f(context).a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26 && notificationChannel != null) {
            importance = notificationChannel.getImportance();
            if (importance == 0) {
                return false;
            }
        }
        return true;
    }

    static void b(Context context, ArrayList arrayList) {
        Notification.Builder recoverBuilder;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) it.next();
            recoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
            androidx.core.app.u0.f(context).i(statusBarNotification.getId(), recoverBuilder.setGroup("os_group_undefined").setOnlyAlertOnce(true).build());
        }
    }

    static ArrayList c(Context context) {
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : d(context)) {
            Notification notification = statusBarNotification.getNotification();
            boolean f10 = z0.f(statusBarNotification);
            boolean z10 = notification.getGroup() == null || notification.getGroup().equals(g());
            if (!f10 && z10) {
                arrayList.add(statusBarNotification);
            }
        }
        return arrayList;
    }

    static StatusBarNotification[] d(Context context) {
        StatusBarNotification[] activeNotifications;
        StatusBarNotification[] statusBarNotificationArr = new StatusBarNotification[0];
        try {
            activeNotifications = i(context).getActiveNotifications();
            return activeNotifications;
        } catch (Throwable unused) {
            return statusBarNotificationArr;
        }
    }

    static Integer e(Context context) {
        int i10 = 0;
        for (StatusBarNotification statusBarNotification : d(context)) {
            if (!androidx.core.app.s.b(statusBarNotification.getNotification()) && "os_group_undefined".equals(statusBarNotification.getNotification().getGroup())) {
                i10++;
            }
        }
        return Integer.valueOf(i10);
    }

    static int f() {
        return -718463522;
    }

    static String g() {
        return "os_group_undefined";
    }

    static Integer h(d4 d4Var, String str, boolean z10) {
        Cursor b10 = d4Var.b("notification", null, (z10 ? "group_id IS NULL" : "group_id = ?") + " AND dismissed = 0 AND opened = 0 AND is_summary = 0", z10 ? null : new String[]{str}, null, null, "created_time DESC", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        if (!b10.moveToFirst()) {
            b10.close();
            return null;
        }
        Integer valueOf = Integer.valueOf(b10.getInt(b10.getColumnIndex("android_notification_id")));
        b10.close();
        return valueOf;
    }

    static NotificationManager i(Context context) {
        return (NotificationManager) context.getSystemService("notification");
    }
}
