package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.medallia.digital.mobilesdk.Broadcasts;

/* loaded from: classes3.dex */
class a4 extends c0 {

    /* renamed from: a, reason: collision with root package name */
    private MDCustomInterceptListener f22995a;

    /* renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f22996b = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !a4.this.a().equals(intent.getAction())) {
                return;
            }
            try {
                Broadcasts.b.a aVar = (Broadcasts.b.a) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_custom_intercept_command");
                long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_form_preload_timestamp", 0L);
                long longExtra2 = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_target_evaluation_timestamp", 0L);
                String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_engagement_id");
                MDEngagementType mDEngagementType = (MDEngagementType) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_engagement_type");
                MDCustomInterceptPayload mDCustomInterceptPayload = (MDCustomInterceptPayload) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_payload");
                if (a4.this.f22996b != null && Broadcasts.b.a.TargetEvaluationSuccess == aVar) {
                    a4.this.f22995a.onTargetEvaluationSuccess(new MDCustomInterceptListenerData(longExtra, longExtra2, stringExtra, mDEngagementType, mDCustomInterceptPayload));
                    z3.e("MDCustomInterceptListener - onTargetEvaluationSuccess was fired");
                }
                a4.this.a(stringExtra, mDEngagementType);
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f22998a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDEngagementType f22999b;

        b(String str, MDEngagementType mDEngagementType) {
            this.f22998a = str;
            this.f22999b = mDEngagementType;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (a4.this.f22995a != null) {
                AnalyticsBridge.getInstance().reportSetCustomInterceptCallbackEvent(this.f22998a, this.f22999b.toString());
            }
        }
    }

    a4() {
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected BroadcastReceiver c() {
        return this.f22996b;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected String a() {
        return "com.medallia.digital.mobilesdk.custom_intercept_action";
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected Object b() {
        return this.f22995a;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected void a(Object obj) {
        if (this.f22995a != null && obj == null) {
            e();
            this.f22995a = null;
        }
        if (obj instanceof MDCustomInterceptListener) {
            this.f22995a = (MDCustomInterceptListener) obj;
        }
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MDEngagementType mDEngagementType) {
        v7.b().a().execute(new b(str, mDEngagementType));
    }
}
