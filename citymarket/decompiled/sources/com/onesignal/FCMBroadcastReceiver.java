package com.onesignal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.genexus.android.websockets.WebSocketClient;
import com.google.firebase.messaging.Constants;
import com.onesignal.j0;
import com.onesignal.w3;

/* loaded from: classes3.dex */
public class FCMBroadcastReceiver extends h0.a {

    class a implements j0.e {
        a() {
        }

        @Override // com.onesignal.j0.e
        public void a(j0.f fVar) {
            if (fVar == null) {
                FCMBroadcastReceiver.this.g();
            } else if (fVar.a() || fVar.b()) {
                FCMBroadcastReceiver.this.e();
            } else {
                FCMBroadcastReceiver.this.g();
            }
        }
    }

    class b implements j0.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j0.e f24845a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f24846b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Bundle f24847c;

        b(j0.e eVar, Context context, Bundle bundle) {
            this.f24845a = eVar;
            this.f24846b = context;
            this.f24847c = bundle;
        }

        @Override // com.onesignal.j0.e
        public void a(j0.f fVar) {
            if (fVar == null || !fVar.c()) {
                FCMBroadcastReceiver.h(this.f24846b, this.f24847c);
            }
            this.f24845a.a(fVar);
        }
    }

    private static boolean c(Intent intent) {
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction())) {
            return false;
        }
        String stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MESSAGE_TYPE);
        return stringExtra == null || Constants.MessageTypes.MESSAGE.equals(stringExtra);
    }

    private static void d(Context context, Intent intent, Bundle bundle, j0.e eVar) {
        if (!c(intent)) {
            eVar.a(null);
        }
        j0.h(context, bundle, new b(eVar, context, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (isOrderedBroadcast()) {
            abortBroadcast();
            setResultCode(-1);
        }
    }

    private static k f(Bundle bundle, k kVar) {
        kVar.c("json_payload", j0.a(bundle).toString());
        kVar.d("timestamp", Long.valueOf(w3.z0().getCurrentTimeMillis() / 1000));
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (isOrderedBroadcast()) {
            setResultCode(-1);
        }
    }

    static void h(Context context, Bundle bundle) {
        w3.w wVar = w3.w.DEBUG;
        w3.a(wVar, "startFCMService from: " + context + " and bundle: " + bundle);
        if (!j0.c(bundle)) {
            w3.a(wVar, "startFCMService with no remote resources, no need for services");
            j0.j(context, f(bundle, m.a()));
            return;
        }
        if (Integer.parseInt(bundle.getString("pri", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED)) > 9 || Build.VERSION.SDK_INT < 26) {
            try {
                j(context, bundle);
                return;
            } catch (IllegalStateException unused) {
            }
        }
        i(context, bundle);
    }

    private static void i(Context context, Bundle bundle) {
        k f10 = f(bundle, m.a());
        Intent intent = new Intent(context, (Class<?>) FCMIntentJobService.class);
        intent.putExtra("Bundle:Parcelable:Extras", (Parcelable) f10.e());
        FCMIntentJobService.j(context, intent);
    }

    private static void j(Context context, Bundle bundle) {
        h0.a.startWakefulService(context, new Intent().replaceExtras((Bundle) f(bundle, new l()).e()).setComponent(new ComponentName(context.getPackageName(), FCMIntentService.class.getName())));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || "google.com/iid".equals(extras.getString(Constants.MessagePayloadKeys.FROM))) {
            return;
        }
        w3.O0(context);
        d(context, intent, extras, new a());
    }
}
