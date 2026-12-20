package com.onesignal;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.e;
import androidx.work.n;
import com.onesignal.j4;
import com.onesignal.w3;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
class OSReceiveReceiptController {

    /* renamed from: d, reason: collision with root package name */
    private static OSReceiveReceiptController f24870d;

    /* renamed from: a, reason: collision with root package name */
    private int f24871a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f24872b = 25;

    /* renamed from: c, reason: collision with root package name */
    private final w2 f24873c = w3.n0();

    public static class ReceiveReceiptWorker extends Worker {

        class a extends j4.g {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f24874a;

            a(String str) {
                this.f24874a = str;
            }

            @Override // com.onesignal.j4.g
            void a(int i10, String str, Throwable th) {
                w3.a(w3.w.ERROR, "Receive receipt failed with statusCode: " + i10 + " response: " + str);
            }

            @Override // com.onesignal.j4.g
            void b(String str) {
                w3.a(w3.w.DEBUG, "Receive receipt sent for notificationID: " + this.f24874a);
            }
        }

        public ReceiveReceiptWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
        }

        void a(String str) {
            Integer num;
            String str2 = w3.f25642d;
            String r02 = (str2 == null || str2.isEmpty()) ? w3.r0() : w3.f25642d;
            String C0 = w3.C0();
            v2 v2Var = new v2();
            try {
                num = Integer.valueOf(new OSUtils().e());
            } catch (NullPointerException e10) {
                e10.printStackTrace();
                num = null;
            }
            Integer num2 = num;
            w3.a(w3.w.DEBUG, "ReceiveReceiptWorker: Device Type is: " + num2);
            v2Var.a(r02, C0, num2, str, new a(str));
        }

        @Override // androidx.work.Worker
        public ListenableWorker.a doWork() {
            a(getInputData().l("os_notification_id"));
            return ListenableWorker.a.c();
        }
    }

    private OSReceiveReceiptController() {
    }

    public static synchronized OSReceiveReceiptController c() {
        OSReceiveReceiptController oSReceiveReceiptController;
        synchronized (OSReceiveReceiptController.class) {
            try {
                if (f24870d == null) {
                    f24870d = new OSReceiveReceiptController();
                }
                oSReceiveReceiptController = f24870d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oSReceiveReceiptController;
    }

    void a(Context context, String str) {
        if (!this.f24873c.j()) {
            w3.a(w3.w.DEBUG, "sendReceiveReceipt disabled");
            return;
        }
        int j10 = OSUtils.j(this.f24871a, this.f24872b);
        androidx.work.n nVar = (androidx.work.n) ((n.a) ((n.a) ((n.a) new n.a(ReceiveReceiptWorker.class).f(b())).g(j10, TimeUnit.SECONDS)).h(new e.a().h("os_notification_id", str).a())).b();
        w3.a(w3.w.DEBUG, "OSReceiveReceiptController enqueueing send receive receipt work with notificationId: " + str + " and delay: " + j10 + " seconds");
        androidx.work.v g10 = androidx.work.v.g(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("_receive_receipt");
        g10.e(sb2.toString(), androidx.work.f.KEEP, nVar);
    }

    androidx.work.c b() {
        return new c.a().b(androidx.work.m.CONNECTED).a();
    }
}
