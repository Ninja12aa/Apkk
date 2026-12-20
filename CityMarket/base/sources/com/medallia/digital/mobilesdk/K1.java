package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
class K1 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MDCustomFormListener f23918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f23919b = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"com.medallia.digital.mobilesdk.custom_form_action".equals(intent.getAction())) {
                return;
            }
            try {
                long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_timestamp", 0L);
                String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_form_id");
                FormTriggerType formTriggerType = (FormTriggerType) r4.a(intent, "com.medallia.digital.mobilesdk.extra_form_trigger_type", FormTriggerType.class);
                Broadcasts.b.a aVar = (Broadcasts.b.a) r4.a(intent, "com.medallia.digital.mobilesdk.extra_option", Broadcasts.b.a.class);
                if (K1.this.f23918a == null || aVar != Broadcasts.b.a.customFormTrigger) {
                    return;
                }
                J1.b("Creating MDCustomFormListenerData for formId: " + stringExtra);
                K1.this.f23918a.onCustomFormTrigger(new MDCustomFormListenerData(longExtra, stringExtra, formTriggerType));
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.C
    public String a() {
        return "com.medallia.digital.mobilesdk.custom_form_action";
    }

    @Override // com.medallia.digital.mobilesdk.C
    public void a(Object obj) {
        if (this.f23918a != null && obj == null) {
            e();
            this.f23918a = null;
        }
        if (obj instanceof MDCustomFormListener) {
            this.f23918a = (MDCustomFormListener) obj;
        }
        d();
    }

    @Override // com.medallia.digital.mobilesdk.C
    public Object b() {
        return this.f23918a;
    }

    @Override // com.medallia.digital.mobilesdk.C
    public BroadcastReceiver c() {
        return this.f23919b;
    }
}
