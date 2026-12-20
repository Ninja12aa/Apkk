package com.onesignal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class i2 extends f1 {

    /* renamed from: a, reason: collision with root package name */
    private final d4 f25183a;

    /* renamed from: b, reason: collision with root package name */
    private final e2 f25184b;

    class a extends i {
        a() {
        }

        @Override // com.onesignal.i, java.lang.Runnable
        public void run() {
            super.run();
            i2.this.f25183a.d("notification", "created_time < ?", new String[]{String.valueOf((w3.z0().getCurrentTimeMillis() / 1000) - 604800)});
        }
    }

    class b extends i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f25186a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f25187b;

        b(WeakReference weakReference, int i10) {
            this.f25186a = weakReference;
            this.f25187b = i10;
        }

        @Override // com.onesignal.i, java.lang.Runnable
        public void run() {
            super.run();
            Context context = (Context) this.f25186a.get();
            if (context == null) {
                return;
            }
            String str = "android_notification_id = " + this.f25187b + " AND opened = 0 AND dismissed = 0";
            ContentValues contentValues = new ContentValues();
            contentValues.put("dismissed", (Integer) 1);
            if (i2.this.f25183a.a("notification", contentValues, str, null) > 0) {
                e1.e(context, i2.this.f25183a, this.f25187b);
            }
            j.c(i2.this.f25183a, context);
            g4.i(context).cancel(this.f25187b);
        }
    }

    class c extends i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25189a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f25190b;

        c(String str, d dVar) {
            this.f25189a = str;
            this.f25190b = dVar;
        }

        @Override // com.onesignal.i, java.lang.Runnable
        public void run() {
            boolean z10;
            super.run();
            Cursor c10 = i2.this.f25183a.c("notification", new String[]{"notification_id"}, "notification_id = ?", new String[]{this.f25189a}, null, null, null);
            boolean moveToFirst = c10.moveToFirst();
            c10.close();
            if (moveToFirst) {
                i2.this.f25184b.b("Notification notValidOrDuplicated with id duplicated, duplicate FCM message received, skip processing of " + this.f25189a);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f25190b.a(z10);
        }
    }

    interface d {
        void a(boolean z10);
    }

    public i2(d4 d4Var, e2 e2Var) {
        this.f25183a = d4Var;
        this.f25184b = e2Var;
    }

    private void g() {
        d(new a(), "OS_NOTIFICATIONS_THREAD");
    }

    private void i(String str, d dVar) {
        if (str == null || "".equals(str)) {
            dVar.a(false);
        } else if (OSNotificationWorkManager.a(str)) {
            d(new c(str, dVar), "OS_NOTIFICATIONS_THREAD");
        } else {
            this.f25184b.b("Notification notValidOrDuplicated with id duplicated");
            dVar.a(true);
        }
    }

    void h() {
        g();
    }

    void j(JSONObject jSONObject, d dVar) {
        String b10 = j2.b(jSONObject);
        if (b10 != null) {
            i(b10, dVar);
        } else {
            this.f25184b.b("Notification notValidOrDuplicated with id null");
            dVar.a(true);
        }
    }

    void k(int i10, WeakReference weakReference) {
        d(new b(weakReference, i10), "OS_NOTIFICATIONS_THREAD");
    }
}
