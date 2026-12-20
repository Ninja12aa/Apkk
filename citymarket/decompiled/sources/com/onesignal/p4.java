package com.onesignal;

import android.content.Context;
import com.google.firebase.iid.GmsRpc;
import com.onesignal.n4;
import com.onesignal.w3;
import java.io.IOException;

/* loaded from: classes3.dex */
abstract class p4 implements n4 {

    /* renamed from: d, reason: collision with root package name */
    private static int f25442d = 5;

    /* renamed from: e, reason: collision with root package name */
    private static int f25443e = 10000;

    /* renamed from: a, reason: collision with root package name */
    private n4.a f25444a;

    /* renamed from: b, reason: collision with root package name */
    private Thread f25445b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f25446c;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25447a;

        a(String str) {
            this.f25447a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (i10 < p4.f25442d && !p4.this.e(this.f25447a, i10)) {
                i10++;
                OSUtils.V(p4.f25443e * i10);
            }
        }
    }

    p4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(String str, int i10) {
        try {
            String g10 = g(str);
            w3.a(w3.w.INFO, "Device registered, push token = " + g10);
            this.f25444a.a(g10, 1);
            return true;
        } catch (IOException e10) {
            int j10 = j(e10);
            String l10 = OSUtils.l(e10);
            if (!GmsRpc.ERROR_SERVICE_NOT_AVAILABLE.equals(l10) && !"AUTHENTICATION_FAILED".equals(l10)) {
                Exception exc = new Exception(e10);
                w3.b(w3.w.ERROR, "Error Getting " + f() + " Token", exc);
                if (!this.f25446c) {
                    this.f25444a.a(null, j10);
                }
                return true;
            }
            Exception exc2 = new Exception(e10);
            if (i10 >= f25442d - 1) {
                w3.b(w3.w.ERROR, "Retry count of " + f25442d + " exceed! Could not get a " + f() + " Token.", exc2);
                return false;
            }
            w3.b(w3.w.INFO, "'Google Play services' returned " + l10 + " error. Current retry count: " + i10, exc2);
            if (i10 != 2) {
                return false;
            }
            this.f25444a.a(null, j10);
            this.f25446c = true;
            return true;
        } catch (Throwable th) {
            Exception exc3 = new Exception(th);
            int j11 = j(th);
            w3.b(w3.w.ERROR, "Unknown error getting " + f() + " Token", exc3);
            this.f25444a.a(null, j11);
            return true;
        }
    }

    private void h(String str) {
        try {
            if (OSUtils.D()) {
                k(str);
            } else {
                y.d();
                w3.a(w3.w.ERROR, "'Google Play services' app not installed or disabled on the device.");
                this.f25444a.a(null, -7);
            }
        } catch (Throwable th) {
            w3.b(w3.w.ERROR, "Could not register with " + f() + " due to an issue with your AndroidManifest.xml or with 'Google Play services'.", th);
            this.f25444a.a(null, -8);
        }
    }

    private boolean i(String str, n4.a aVar) {
        try {
            Float.parseFloat(str);
            return true;
        } catch (Throwable unused) {
            w3.a(w3.w.ERROR, "Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard.");
            aVar.a(null, -6);
            return false;
        }
    }

    private static int j(Throwable th) {
        String l10 = OSUtils.l(th);
        if (!(th instanceof IOException)) {
            return -12;
        }
        if (GmsRpc.ERROR_SERVICE_NOT_AVAILABLE.equals(l10)) {
            return -9;
        }
        return "AUTHENTICATION_FAILED".equals(l10) ? -29 : -11;
    }

    private synchronized void k(String str) {
        Thread thread = this.f25445b;
        if (thread == null || !thread.isAlive()) {
            Thread thread2 = new Thread(new a(str));
            this.f25445b = thread2;
            thread2.start();
        }
    }

    @Override // com.onesignal.n4
    public void a(Context context, String str, n4.a aVar) {
        this.f25444a = aVar;
        if (i(str, aVar)) {
            h(str);
        }
    }

    abstract String f();

    abstract String g(String str);
}
