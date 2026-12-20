package com.onesignal;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.e;
import androidx.work.n;
import com.onesignal.w3;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class OSNotificationWorkManager {

    /* renamed from: a, reason: collision with root package name */
    private static Set f24869a = OSUtils.K();

    public static class NotificationWorker extends Worker {
        public NotificationWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
        }

        private void a(Context context, int i10, JSONObject jSONObject, boolean z10, Long l10) {
            f2 f2Var = new f2(null, jSONObject, i10);
            p2 p2Var = new p2(new h2(context, f2Var, jSONObject, z10, true, l10), f2Var);
            w3.a0 a0Var = w3.f25659m;
            if (a0Var == null) {
                w3.a(w3.w.WARN, "remoteNotificationReceivedHandler not setup, displaying normal OneSignal notification");
                p2Var.b(f2Var);
                return;
            }
            try {
                a0Var.remoteNotificationReceived(context, p2Var);
            } catch (Throwable th) {
                w3.b(w3.w.ERROR, "remoteNotificationReceived throw an exception. Displaying normal OneSignal notification.", th);
                p2Var.b(f2Var);
                throw th;
            }
        }

        @Override // androidx.work.Worker
        public ListenableWorker.a doWork() {
            androidx.work.e inputData = getInputData();
            try {
                w3.g1(w3.w.DEBUG, "NotificationWorker running doWork with data: " + inputData);
                a(getApplicationContext(), inputData.i("android_notif_id", 0), new JSONObject(inputData.l("json_payload")), inputData.h("is_restoring", false), Long.valueOf(inputData.k("timestamp", System.currentTimeMillis() / 1000)));
                return ListenableWorker.a.c();
            } catch (JSONException e10) {
                w3.g1(w3.w.ERROR, "Error occurred doing work for job with id: " + getId().toString());
                e10.printStackTrace();
                return ListenableWorker.a.a();
            }
        }
    }

    static boolean a(String str) {
        if (!OSUtils.I(str)) {
            return true;
        }
        if (!f24869a.contains(str)) {
            f24869a.add(str);
            return true;
        }
        w3.a(w3.w.DEBUG, "OSNotificationWorkManager notification with notificationId: " + str + " already queued");
        return false;
    }

    static void b(Context context, String str, int i10, String str2, long j10, boolean z10, boolean z11) {
        androidx.work.n nVar = (androidx.work.n) ((n.a) new n.a(NotificationWorker.class).h(new e.a().f("android_notif_id", i10).h("json_payload", str2).g("timestamp", j10).e("is_restoring", z10).a())).b();
        w3.a(w3.w.DEBUG, "OSNotificationWorkManager enqueueing notification work with notificationId: " + str + " and jsonPayload: " + str2);
        androidx.work.v.g(context).e(str, androidx.work.f.KEEP, nVar);
    }

    static void c(String str) {
        if (OSUtils.I(str)) {
            f24869a.remove(str);
        }
    }
}
