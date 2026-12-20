package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerJobBase;
import com.onesignal.j0;
import com.onesignal.w3;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ADMMessageHandlerJob extends ADMMessageHandlerJobBase {

    public static final class a implements j0.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f24842a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f24843b;

        a(Bundle bundle, Context context) {
            this.f24842a = bundle;
            this.f24843b = context;
        }

        @Override // com.onesignal.j0.e
        public void a(j0.f fVar) {
            if (fVar == null || !fVar.c()) {
                JSONObject a10 = j0.a(this.f24842a);
                aa.k.e(a10, "NotificationBundleProces…undleAsJSONObject(bundle)");
                f2 f2Var = new f2(a10);
                k2 k2Var = new k2(this.f24843b);
                k2Var.q(a10);
                k2Var.o(this.f24843b);
                k2Var.r(f2Var);
                j0.m(k2Var, true);
            }
        }
    }

    protected void onMessage(Context context, Intent intent) {
        Bundle extras = intent != null ? intent.getExtras() : null;
        j0.h(context, extras, new a(extras, context));
    }

    protected void onRegistered(Context context, String str) {
        w3.a(w3.w.INFO, "ADM registration ID: " + str);
        o4.c(str);
    }

    protected void onRegistrationError(Context context, String str) {
        w3.w wVar = w3.w.ERROR;
        w3.a(wVar, "ADM:onRegistrationError: " + str);
        if (aa.k.a("INVALID_SENDER", str)) {
            w3.a(wVar, "Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.");
        }
        o4.c(null);
    }

    protected void onUnregistered(Context context, String str) {
        w3.a(w3.w.INFO, "ADM:onUnregistered: " + str);
    }
}
