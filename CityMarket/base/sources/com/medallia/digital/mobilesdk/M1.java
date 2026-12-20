package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
class M1 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MDFeedbackListener f23952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f23953b = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MDFeedbackListener mDFeedbackListener;
            if (intent == null || !"com.medallia.digital.mobilesdk.feedback_action".equals(intent.getAction())) {
                return;
            }
            try {
                long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_timestamp", 0L);
                String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_id");
                FormTriggerType formTriggerType = (FormTriggerType) r4.a(intent, "com.medallia.digital.mobilesdk.extra_form_trigger_type", FormTriggerType.class);
                Broadcasts.e.a aVar = (Broadcasts.e.a) r4.a(intent, "com.medallia.digital.mobilesdk.extra_option", Broadcasts.e.a.class);
                String stringExtra2 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_feedback_payload");
                String stringExtra3 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_feedback_id");
                if (aVar == Broadcasts.e.a.feedbackPayload && (mDFeedbackListener = M1.this.f23952a) != null) {
                    mDFeedbackListener.onFeedbackSubmitted(new MDFeedbackListenerData(stringExtra3, longExtra, stringExtra2, stringExtra));
                }
                if (M1.this.f23952a != null) {
                    AnalyticsBridge.getInstance().reportSetFeedbackCallbackEvent(aVar != null ? aVar.name() : null, stringExtra, formTriggerType, stringExtra3);
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.C
    public String a() {
        return "com.medallia.digital.mobilesdk.feedback_action";
    }

    @Override // com.medallia.digital.mobilesdk.C
    public void a(Object obj) {
        if (this.f23952a != null && obj == null) {
            e();
            this.f23952a = null;
        }
        if (obj instanceof MDFeedbackListener) {
            this.f23952a = (MDFeedbackListener) obj;
        }
    }

    @Override // com.medallia.digital.mobilesdk.C
    public Object b() {
        return this.f23952a;
    }

    @Override // com.medallia.digital.mobilesdk.C
    public BroadcastReceiver c() {
        return this.f23953b;
    }
}
