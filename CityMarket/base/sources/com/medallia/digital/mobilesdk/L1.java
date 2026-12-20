package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
class L1 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MDCustomInterceptListener f23940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f23941b = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !L1.this.a().equals(intent.getAction())) {
                return;
            }
            try {
                Broadcasts.c.a aVar = (Broadcasts.c.a) r4.a(intent, "com.medallia.digital.mobilesdk.extra_custom_intercept_command", Broadcasts.c.a.class);
                long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_form_preload_timestamp", 0L);
                long longExtra2 = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_target_evaluation_timestamp", 0L);
                String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_engagement_id");
                MDEngagementType mDEngagementType = (MDEngagementType) r4.a(intent, "com.medallia.digital.mobilesdk.extra_engagement_type", MDEngagementType.class);
                MDCustomInterceptPayload mDCustomInterceptPayload = (MDCustomInterceptPayload) r4.a(intent, "com.medallia.digital.mobilesdk.extra_payload", MDCustomInterceptPayload.class);
                L1 l9 = L1.this;
                if (l9.f23941b != null && Broadcasts.c.a.TargetEvaluationSuccess == aVar) {
                    l9.f23940a.onTargetEvaluationSuccess(new MDCustomInterceptListenerData(longExtra, longExtra2, stringExtra, mDEngagementType, mDCustomInterceptPayload));
                    J1.e("MDCustomInterceptListener - onTargetEvaluationSuccess was fired");
                }
                L1.this.a(stringExtra, mDEngagementType);
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MDEngagementType f23944b;

        public b(String str, MDEngagementType mDEngagementType) {
            this.f23943a = str;
            this.f23944b = mDEngagementType;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (L1.this.f23940a != null) {
                AnalyticsBridge.getInstance().reportSetCustomInterceptCallbackEvent(this.f23943a, this.f23944b.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MDEngagementType mDEngagementType) {
        S3.b().a().execute(new b(str, mDEngagementType));
    }

    @Override // com.medallia.digital.mobilesdk.C
    public String a() {
        return "com.medallia.digital.mobilesdk.custom_intercept_action";
    }

    @Override // com.medallia.digital.mobilesdk.C
    public void a(Object obj) {
        if (this.f23940a != null && obj == null) {
            e();
            this.f23940a = null;
        }
        if (obj instanceof MDCustomInterceptListener) {
            this.f23940a = (MDCustomInterceptListener) obj;
        }
        d();
    }

    @Override // com.medallia.digital.mobilesdk.C
    public Object b() {
        return this.f23940a;
    }

    @Override // com.medallia.digital.mobilesdk.C
    public BroadcastReceiver c() {
        return this.f23941b;
    }
}
