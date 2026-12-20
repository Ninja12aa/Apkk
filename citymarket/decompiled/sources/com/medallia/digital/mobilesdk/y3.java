package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
class y3 extends c0 {

    /* renamed from: a, reason: collision with root package name */
    private MDCallback f24799a;

    /* renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f24800b = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"com.medallia.digital.mobilesdk.localization_action".equals(intent.getAction()) || y3.this.f24799a == null) {
                return;
            }
            MDExternalError mDExternalError = (MDExternalError) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_error");
            String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_success");
            if (mDExternalError != null) {
                y3.this.f24799a.onError(mDExternalError);
            } else {
                y3.this.f24799a.onSuccess(stringExtra);
            }
        }
    }

    y3() {
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected Object b() {
        return this.f24799a;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected BroadcastReceiver c() {
        return this.f24800b;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected String a() {
        return "com.medallia.digital.mobilesdk.localization_action";
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected void a(Object obj) {
        if (this.f24799a != null && obj == null) {
            e();
            this.f24799a = null;
        }
        if (obj instanceof MDCallback) {
            this.f24799a = (MDCallback) obj;
        }
    }
}
