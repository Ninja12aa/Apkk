package com.onesignal;

import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onesignal.w3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class e1 {
    static void a(Context context, d4 d4Var, String str) {
        Integer b10 = b(d4Var, str);
        boolean equals = str.equals(g4.g());
        NotificationManager i10 = g4.i(context);
        Integer h10 = g4.h(d4Var, str, equals);
        if (h10 != null) {
            if (!w3.Q()) {
                w3.r1(h10.intValue());
                return;
            }
            if (equals) {
                b10 = Integer.valueOf(g4.f());
            }
            if (b10 != null) {
                i10.cancel(b10.intValue());
            }
        }
    }

    static Integer b(c4 c4Var, String str) {
        Integer num;
        Cursor c10;
        Cursor cursor = null;
        try {
            c10 = c4Var.c("notification", new String[]{"android_notification_id"}, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 1", new String[]{str}, null, null, null);
        } catch (Throwable th) {
            th = th;
            num = null;
        }
        try {
            if (!c10.moveToFirst()) {
                c10.close();
                if (!c10.isClosed()) {
                    c10.close();
                }
                return null;
            }
            Integer valueOf = Integer.valueOf(c10.getInt(c10.getColumnIndex("android_notification_id")));
            c10.close();
            if (c10.isClosed()) {
                return valueOf;
            }
            c10.close();
            return valueOf;
        } catch (Throwable th2) {
            th = th2;
            cursor = c10;
            num = null;
            try {
                w3.b(w3.w.ERROR, "Error getting android notification id for summary notification group: " + str, th);
                return num;
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
            }
        }
    }

    private static Cursor c(Context context, c4 c4Var, String str, boolean z10) {
        Long valueOf;
        String string;
        Cursor c10 = c4Var.c("notification", new String[]{"android_notification_id", "created_time", "full_data"}, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", new String[]{str}, null, null, "_id DESC");
        int count = c10.getCount();
        if (count == 0) {
            c10.close();
            Integer b10 = b(c4Var, str);
            if (b10 == null) {
                return c10;
            }
            g4.i(context).cancel(b10.intValue());
            ContentValues contentValues = new ContentValues();
            contentValues.put(z10 ? "dismissed" : "opened", (Integer) 1);
            c4Var.a("notification", contentValues, "android_notification_id = " + b10, null);
            return c10;
        }
        if (count == 1) {
            c10.close();
            if (b(c4Var, str) == null) {
                return c10;
            }
            d(context, str);
            return c10;
        }
        try {
            c10.moveToFirst();
            valueOf = Long.valueOf(c10.getLong(c10.getColumnIndex("created_time")));
            string = c10.getString(c10.getColumnIndex("full_data"));
            c10.close();
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        if (b(c4Var, str) == null) {
            return c10;
        }
        k2 k2Var = new k2(context);
        k2Var.y(true);
        k2Var.z(valueOf);
        k2Var.q(new JSONObject(string));
        u.M(k2Var);
        return c10;
    }

    private static void d(Context context, String str) {
        String[] strArr = {str};
        Cursor cursor = null;
        try {
            cursor = d4.g(context).c("notification", OSNotificationRestoreWorkManager.f24866a, "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", strArr, null, null, null);
            OSNotificationRestoreWorkManager.e(context, cursor, 0);
        } catch (Throwable th) {
            try {
                w3.b(w3.w.ERROR, "Error restoring notification records! ", th);
                if (cursor == null || cursor.isClosed()) {
                    return;
                }
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
            }
        }
    }

    static void e(Context context, c4 c4Var, int i10) {
        Cursor c10 = c4Var.c("notification", new String[]{FirebaseAnalytics.Param.GROUP_ID}, "android_notification_id = " + i10, null, null, null, null);
        if (!c10.moveToFirst()) {
            c10.close();
            return;
        }
        String string = c10.getString(c10.getColumnIndex(FirebaseAnalytics.Param.GROUP_ID));
        c10.close();
        if (string != null) {
            f(context, c4Var, string, true);
        }
    }

    static void f(Context context, c4 c4Var, String str, boolean z10) {
        try {
            Cursor c10 = c(context, c4Var, str, z10);
            if (c10 == null || c10.isClosed()) {
                return;
            }
            c10.close();
        } catch (Throwable th) {
            w3.b(w3.w.ERROR, "Error running updateSummaryNotificationAfterChildRemoved!", th);
        }
    }
}
