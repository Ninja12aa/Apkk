package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
class I1 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MDCallback f23825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f23826b = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"com.medallia.digital.mobilesdk.localization_action".equals(intent.getAction()) || I1.this.f23825a == null) {
                return;
            }
            MDExternalError mDExternalError = (MDExternalError) r4.a(intent, "com.medallia.digital.mobilesdk.extra_error", MDExternalError.class);
            String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_success");
            if (mDExternalError != null) {
                I1.this.f23825a.onError(mDExternalError);
            } else {
                I1.this.f23825a.onSuccess(stringExtra);
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.C
    public String a() {
        return "com.medallia.digital.mobilesdk.localization_action";
    }

    @Override // com.medallia.digital.mobilesdk.C
    public void a(Object obj) {
        if (this.f23825a != null && obj == null) {
            e();
            this.f23825a = null;
        }
        if (obj instanceof MDCallback) {
            this.f23825a = (MDCallback) obj;
        }
    }

    @Override // com.medallia.digital.mobilesdk.C
    public Object b() {
        return this.f23825a;
    }

    @Override // com.medallia.digital.mobilesdk.C
    public BroadcastReceiver c() {
        return this.f23826b;
    }
}
