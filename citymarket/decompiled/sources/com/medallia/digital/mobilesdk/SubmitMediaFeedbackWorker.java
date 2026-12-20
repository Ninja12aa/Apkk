package com.medallia.digital.mobilesdk;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.s;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SubmitMediaFeedbackWorker extends Worker {

    /* renamed from: e, reason: collision with root package name */
    private static final String f22949e = "1002";

    /* renamed from: a, reason: collision with root package name */
    private final Context f22950a;

    /* renamed from: b, reason: collision with root package name */
    private final ListenableWorker.a[] f22951b;

    /* renamed from: c, reason: collision with root package name */
    private final CountDownLatch f22952c;

    /* renamed from: d, reason: collision with root package name */
    private final NotificationManager f22953d;

    class a implements m6<String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Boolean f22954a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ w8 f22955b;

        a(Boolean bool, w8 w8Var) {
            this.f22954a = bool;
            this.f22955b = w8Var;
        }

        private void a() {
            SubmitMediaFeedbackWorker.this.f22951b[0] = ListenableWorker.a.c();
            SubmitMediaFeedbackWorker.this.f22952c.countDown();
            SubmitMediaFeedbackWorker.this.a(this.f22955b);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            z3.c("LivingLens Submit Media Feedback failed" + f4Var.getMessage());
            a();
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(String str) {
            z3.e("LivingLens Submit Media Feedback successfully sent ");
            if (!this.f22954a.booleanValue()) {
                o4.a(g4.c().b()).a(new Intent("com.medallia.digital.mobilesdk.sync_userjourney_action"));
            }
            z3.e("LivingLens Media capture response: " + str);
            a();
        }
    }

    public SubmitMediaFeedbackWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f22951b = new ListenableWorker.a[]{ListenableWorker.a.b()};
        this.f22952c = new CountDownLatch(1);
        this.f22950a = context;
        this.f22953d = (NotificationManager) context.getSystemService("notification");
    }

    private void a() {
        if (Build.VERSION.SDK_INT >= 26) {
            v5.b.a();
            NotificationChannel a10 = y3.o1.a(f22949e, this.f22950a.getString(R.string.channel_name), 3);
            a10.setDescription(this.f22950a.getString(R.string.channel_desc));
            this.f22953d.createNotificationChannel(a10);
        }
    }

    private androidx.work.g b() {
        if (Build.VERSION.SDK_INT >= 26) {
            a();
        }
        return new androidx.work.g(0, new s.e(this.f22950a, f22949e).m(this.f22950a.getString(R.string.upload_media_file)).F(this.f22950a.getString(R.string.upload_media_file)).C(R.drawable.ic_black).x(false).z(-2).b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.medallia.digital.mobilesdk.z4] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.medallia.digital.mobilesdk.z4] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.medallia.digital.mobilesdk.q4] */
    protected ListenableWorker.a c() {
        c5 c5Var;
        ?? r02;
        androidx.work.e inputData = getInputData();
        Boolean bool = Boolean.FALSE;
        if (inputData != null) {
            try {
                c5Var = inputData.l("mediaData") != null ? new c5(new JSONObject(inputData.l("mediaData"))) : null;
            } catch (JSONException e10) {
                e = e10;
                c5Var = null;
            }
            try {
                r5 = inputData.l("mediaCaptureConfig") != null ? new z4(new JSONObject(inputData.l("mediaCaptureConfig"))) : null;
                bool = Boolean.valueOf(inputData.h("isPreviewsApp", false));
            } catch (JSONException e11) {
                e = e11;
                z3.c("LivingLens Error getting data from getInputData()" + e.getMessage());
                r02 = r5;
                r5 = c5Var;
                w8 w8Var = new w8(r5.d(), getId().toString());
                b(w8Var);
                q4.h().a(r5, r02, bool, new a(bool, w8Var));
                this.f22952c.await();
                z3.b("LivingLens Return from Submit Media Feedback Worker");
                return this.f22951b[0];
            }
            r02 = r5;
            r5 = c5Var;
        } else {
            r02 = 0;
        }
        w8 w8Var2 = new w8(r5.d(), getId().toString());
        b(w8Var2);
        q4.h().a(r5, r02, bool, new a(bool, w8Var2));
        try {
            this.f22952c.await();
        } catch (InterruptedException e12) {
            z3.c(e12.getMessage());
        }
        z3.b("LivingLens Return from Submit Media Feedback Worker");
        return this.f22951b[0];
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        setForegroundAsync(b());
        return c();
    }

    protected void a(w8 w8Var) {
        if (w8Var == null) {
            return;
        }
        z3.b("Worker Manager Data Delete from DB? " + e1.a().a(w8Var) + " " + w8Var.a());
    }

    protected boolean b(w8 w8Var) {
        if (w8Var == null) {
            return false;
        }
        z3.b("Worker Manager Data Saved in DB: " + w8Var.a());
        return e1.a().c(w8Var);
    }
}
