package com.medallia.digital.mobilesdk;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SubmitMediaFeedbackWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f24302e = "1002";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.k.a[] f24304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CountDownLatch f24305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final NotificationManager f24306d;

    public class a implements InterfaceC2532g3<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Boolean f24307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t4 f24308b;

        public a(Boolean bool, t4 t4Var) {
            this.f24307a = bool;
            this.f24308b = t4Var;
        }

        private void a() {
            SubmitMediaFeedbackWorker.this.f24304b[0] = new androidx.work.k.a.c();
            SubmitMediaFeedbackWorker.this.f24305c.countDown();
            SubmitMediaFeedbackWorker.this.a(this.f24308b);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            J1.c("LivingLens Submit Media Feedback failed" + r10.getMessage());
            a();
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String str) {
            J1.e("LivingLens Submit Media Feedback successfully sent ");
            if (!this.f24307a.booleanValue()) {
                Broadcasts.i.a(Broadcasts.i.a.submitFeedback);
            }
            J1.e(B.l.k("LivingLens Media capture response: ", str));
            a();
        }
    }

    public SubmitMediaFeedbackWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f24304b = new androidx.work.k.a[]{new androidx.work.k.a.b()};
        this.f24305c = new CountDownLatch(1);
        this.f24303a = context;
        this.f24306d = (NotificationManager) context.getSystemService("notification");
    }

    private void a() {
        NotificationChannel notificationChannel = new NotificationChannel(f24302e, this.f24303a.getString(R.string.channel_name), 3);
        notificationChannel.setDescription(this.f24303a.getString(R.string.channel_desc));
        this.f24306d.createNotificationChannel(notificationChannel);
    }

    @NonNull
    private androidx.work.e b() {
        a();
        p238p0.w wVar = new p238p0.w(this.f24303a, f24302e);
        wVar.f34319e = p238p0.w.b(this.f24303a.getString(R.string.upload_media_file));
        wVar.i(this.f24303a.getString(R.string.upload_media_file));
        wVar.f34311N.icon = R.drawable.ic_black;
        wVar.d(2, false);
        wVar.f34326l = -2;
        return new androidx.work.e(0, wVar.a());
    }

    public void a(t4 t4Var) {
        if (t4Var == null) {
            return;
        }
        J1.b("Worker Manager Data Delete from DB? " + C2541i0.a().a(t4Var) + " " + t4Var.a());
    }

    public boolean b(t4 t4Var) {
        if (t4Var == null) {
            return false;
        }
        J1.b("Worker Manager Data Saved in DB: " + t4Var.a());
        return C2541i0.a().c(t4Var);
    }

    public androidx.work.k.a c() {
        C2607t2 c2607t2;
        androidx.work.d inputData = getInputData();
        Boolean boolValueOf = Boolean.FALSE;
        C2622w2 c2622w2 = null;
        c2622w2 = null;
        C2607t2 c2607t3 = null;
        if (inputData != null) {
            try {
                C2622w2 c2622w3 = inputData.b("mediaData") != null ? new C2622w2(new JSONObject(inputData.b("mediaData"))) : null;
                try {
                    c2607t3 = inputData.b("mediaCaptureConfig") != null ? new C2607t2(new JSONObject(inputData.b("mediaCaptureConfig"))) : null;
                    Object obj = inputData.f16081a.get("isPreviewsApp");
                    boolValueOf = Boolean.valueOf(obj instanceof Boolean ? ((Boolean) obj).booleanValue() : false);
                    c2607t2 = c2607t3;
                    c2622w2 = c2622w3;
                } catch (JSONException e10) {
                    e = e10;
                    c2607t2 = c2607t3;
                    c2622w2 = c2622w3;
                    J1.c("LivingLens Error getting data from getInputData()" + e.getMessage());
                }
            } catch (JSONException e11) {
                e = e11;
                c2607t2 = null;
            }
        } else {
            c2607t2 = null;
        }
        t4 t4Var = new t4(c2622w2.d(), getId().toString());
        b(t4Var);
        C2555k2.f().a(c2622w2, c2607t2, boolValueOf, new a(boolValueOf, t4Var));
        try {
            this.f24305c.await();
        } catch (InterruptedException e12) {
            J1.c(e12.getMessage());
        }
        J1.b("LivingLens Return from Submit Media Feedback Worker");
        return this.f24304b[0];
    }

    @Override // androidx.work.Worker
    @NonNull
    public androidx.work.k.a doWork() {
        setForegroundAsync(b());
        return c();
    }
}
