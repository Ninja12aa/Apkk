package com.onesignal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerBase;
import com.onesignal.j0;
import com.onesignal.w3;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ADMMessageHandler extends ADMMessageHandlerBase {
    private static final int JOB_ID = 123891;

    class a implements j0.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f24839a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f24840b;

        a(Bundle bundle, Context context) {
            this.f24839a = bundle;
            this.f24840b = context;
        }

        @Override // com.onesignal.j0.e
        public void a(j0.f fVar) {
            if (fVar.c()) {
                return;
            }
            JSONObject a10 = j0.a(this.f24839a);
            f2 f2Var = new f2(a10);
            k2 k2Var = new k2(this.f24840b);
            k2Var.q(a10);
            k2Var.o(this.f24840b);
            k2Var.r(f2Var);
            j0.m(k2Var, true);
        }
    }

    public ADMMessageHandler() {
        super("ADMMessageHandler");
    }

    protected void onMessage(Intent intent) {
        Context applicationContext = getApplicationContext();
        Bundle extras = intent.getExtras();
        j0.h(applicationContext, extras, new a(extras, applicationContext));
    }

    protected void onRegistered(String str) {
        w3.a(w3.w.INFO, "ADM registration ID: " + str);
        o4.c(str);
    }

    protected void onRegistrationError(String str) {
        w3.w wVar = w3.w.ERROR;
        w3.a(wVar, "ADM:onRegistrationError: " + str);
        if ("INVALID_SENDER".equals(str)) {
            w3.a(wVar, "Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.");
        }
        o4.c(null);
    }

    protected void onUnregistered(String str) {
        w3.a(w3.w.INFO, "ADM:onUnregistered: " + str);
    }
}
