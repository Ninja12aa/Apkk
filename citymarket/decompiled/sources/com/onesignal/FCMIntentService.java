package com.onesignal;

import android.app.IntentService;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.j0;

/* loaded from: classes3.dex */
public class FCMIntentService extends IntentService {

    class a implements j0.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Intent f24849a;

        a(Intent intent) {
            this.f24849a = intent;
        }

        @Override // com.onesignal.j0.e
        public void a(j0.f fVar) {
            h0.a.completeWakefulIntent(this.f24849a);
        }
    }

    public FCMIntentService() {
        super("FCMIntentService");
        setIntentRedelivery(true);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return;
        }
        w3.O0(this);
        j0.h(this, extras, new a(intent));
    }
}
