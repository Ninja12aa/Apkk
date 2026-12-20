package com.onesignal;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import com.onesignal.w3;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes3.dex */
abstract class z0 {

    /* renamed from: a, reason: collision with root package name */
    static final String f25734a = Integer.toString(49);

    static void a(Context context, int i10) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                c(context, i10);
            } else {
                b(context, i10);
            }
        } catch (Throwable unused) {
            b(context, i10);
        }
    }

    static void b(Context context, int i10) {
        boolean isClosed;
        int count;
        d4 g10 = d4.g(context);
        Cursor cursor = null;
        try {
            cursor = g10.b("notification", new String[]{"android_notification_id"}, d4.n().toString(), null, null, null, "_id", e() + i10);
            count = (cursor.getCount() - d()) + i10;
        } catch (Throwable th) {
            try {
                w3.b(w3.w.ERROR, "Error clearing oldest notifications over limit! ", th);
                if (cursor == null) {
                    return;
                } else {
                    if (isClosed) {
                        return;
                    }
                }
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
            }
        }
        if (count < 1) {
            if (cursor.isClosed()) {
                return;
            }
            cursor.close();
            return;
        }
        while (cursor.moveToNext()) {
            w3.r1(cursor.getInt(cursor.getColumnIndex("android_notification_id")));
            count--;
            if (count <= 0) {
                break;
            }
        }
        if (cursor.isClosed()) {
        }
    }

    static void c(Context context, int i10) {
        StatusBarNotification[] d10 = g4.d(context);
        int length = (d10.length - d()) + i10;
        if (length < 1) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (StatusBarNotification statusBarNotification : d10) {
            if (!f(statusBarNotification)) {
                treeMap.put(Long.valueOf(statusBarNotification.getNotification().when), Integer.valueOf(statusBarNotification.getId()));
            }
        }
        Iterator it = treeMap.entrySet().iterator();
        while (it.hasNext()) {
            w3.r1(((Integer) ((Map.Entry) it.next()).getValue()).intValue());
            length--;
            if (length <= 0) {
                return;
            }
        }
    }

    private static int d() {
        return 49;
    }

    private static String e() {
        return f25734a;
    }

    static boolean f(StatusBarNotification statusBarNotification) {
        return (statusBarNotification.getNotification().flags & 512) != 0;
    }
}
