package com.onesignal;

import android.content.Context;
import com.amazon.device.messaging.ADM;
import com.onesignal.n4;
import com.onesignal.w3;

/* loaded from: classes3.dex */
public class o4 implements n4 {

    /* renamed from: a, reason: collision with root package name */
    private static n4.a f25420a = null;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f25421b = false;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f25422a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n4.a f25423b;

        a(Context context, n4.a aVar) {
            this.f25422a = context;
            this.f25423b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ADM adm = new ADM(this.f25422a);
            String registrationId = adm.getRegistrationId();
            if (registrationId == null) {
                adm.startRegister();
            } else {
                w3.a(w3.w.DEBUG, "ADM Already registered with ID:" + registrationId);
                this.f25423b.a(registrationId, 1);
            }
            try {
                Thread.sleep(30000L);
            } catch (InterruptedException unused) {
            }
            if (o4.f25421b) {
                return;
            }
            w3.a(w3.w.ERROR, "com.onesignal.ADMMessageHandler timed out, please check that your have the receiver, service, and your package name matches(NOTE: Case Sensitive) per the OneSignal instructions.");
            o4.c(null);
        }
    }

    public static void c(String str) {
        n4.a aVar = f25420a;
        if (aVar == null) {
            return;
        }
        f25421b = true;
        aVar.a(str, 1);
    }

    @Override // com.onesignal.n4
    public void a(Context context, String str, n4.a aVar) {
        f25420a = aVar;
        new Thread(new a(context, aVar)).start();
    }
}
