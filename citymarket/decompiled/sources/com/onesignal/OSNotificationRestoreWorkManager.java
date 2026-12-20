package com.onesignal;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.n;
import com.google.api.client.http.HttpStatusCodes;
import com.onesignal.w3;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
abstract class OSNotificationRestoreWorkManager {

    /* renamed from: a, reason: collision with root package name */
    static final String[] f24866a = {"notification_id", "android_notification_id", "full_data", "created_time"};

    /* renamed from: b, reason: collision with root package name */
    private static final String f24867b = NotificationRestoreWorker.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f24868c;

    public static class NotificationRestoreWorker extends Worker {
        public NotificationRestoreWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
        }

        @Override // androidx.work.Worker
        public ListenableWorker.a doWork() {
            Context applicationContext = getApplicationContext();
            if (w3.f25638b == null) {
                w3.O0(applicationContext);
            }
            if (OSUtils.a(applicationContext) && !OSNotificationRestoreWorkManager.f24868c) {
                OSNotificationRestoreWorkManager.f24868c = true;
                w3.a(w3.w.INFO, "Restoring notifications");
                d4 g10 = d4.g(applicationContext);
                StringBuilder n10 = d4.n();
                OSNotificationRestoreWorkManager.f(applicationContext, n10);
                OSNotificationRestoreWorkManager.d(applicationContext, g10, n10);
                return ListenableWorker.a.c();
            }
            return ListenableWorker.a.a();
        }
    }

    public static void c(Context context, boolean z10) {
        androidx.work.v.g(context).e(f24867b, androidx.work.f.KEEP, (androidx.work.n) ((n.a) new n.a(NotificationRestoreWorker.class).g(z10 ? 15 : 0, TimeUnit.SECONDS)).b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context, d4 d4Var, StringBuilder sb2) {
        w3.a(w3.w.INFO, "Querying DB for notifications to restore: " + sb2.toString());
        Cursor cursor = null;
        try {
            cursor = d4Var.b("notification", f24866a, sb2.toString(), null, null, null, "_id DESC", z0.f25734a);
            e(context, cursor, HttpStatusCodes.STATUS_CODE_OK);
            j.c(d4Var, context);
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

    static void e(Context context, Cursor cursor, int i10) {
        if (cursor.moveToFirst()) {
            do {
                OSNotificationWorkManager.b(context, cursor.getString(cursor.getColumnIndex("notification_id")), cursor.getInt(cursor.getColumnIndex("android_notification_id")), cursor.getString(cursor.getColumnIndex("full_data")), cursor.getLong(cursor.getColumnIndex("created_time")), true, false);
                if (i10 > 0) {
                    OSUtils.V(i10);
                }
            } while (cursor.moveToNext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Context context, StringBuilder sb2) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        StatusBarNotification[] d10 = g4.d(context);
        if (d10.length == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : d10) {
            arrayList.add(Integer.valueOf(statusBarNotification.getId()));
        }
        sb2.append(" AND android_notification_id NOT IN (");
        sb2.append(TextUtils.join(",", arrayList));
        sb2.append(")");
    }
}
