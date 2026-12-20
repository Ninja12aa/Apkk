package com.onesignal;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.common.ApiException;
import com.onesignal.n4;
import com.onesignal.w3;

/* loaded from: classes3.dex */
class r4 implements n4 {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f25548a;

    /* renamed from: b, reason: collision with root package name */
    private static n4.a f25549b;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25550a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n4.a f25551b;

        a(Context context, n4.a aVar) {
            this.f25550a = context;
            this.f25551b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                r4.this.d(this.f25550a, this.f25551b);
            } catch (ApiException e10) {
                w3.b(w3.w.ERROR, "HMS ApiException getting Huawei push token!", e10);
                this.f25551b.a(null, e10.getStatusCode() == 907135000 ? -26 : -27);
            }
        }
    }

    r4() {
    }

    private static void c() {
        try {
            Thread.sleep(30000L);
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void d(Context context, n4.a aVar) {
        if (!OSUtils.p()) {
            aVar.a(null, -28);
            return;
        }
        String token = HmsInstanceId.getInstance(context).getToken(AGConnectServicesConfig.fromContext(context).getString("client/app_id"), "HCM");
        if (TextUtils.isEmpty(token)) {
            e(aVar);
        } else {
            w3.a(w3.w.INFO, "Device registered for HMS, push token = " + token);
            aVar.a(token, 1);
        }
    }

    private void e(n4.a aVar) {
        c();
        if (f25548a) {
            return;
        }
        w3.a(w3.w.ERROR, "HmsMessageServiceOneSignal.onNewToken timed out.");
        aVar.a(null, -25);
    }

    @Override // com.onesignal.n4
    public void a(Context context, String str, n4.a aVar) {
        f25549b = aVar;
        new Thread(new a(context, aVar), "OS_HMS_GET_TOKEN").start();
    }
}
