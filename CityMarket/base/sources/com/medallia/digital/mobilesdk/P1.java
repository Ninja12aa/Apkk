package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
class P1 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MDTouchListener f24160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f24161b = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !P1.this.a().equals(intent.getAction())) {
                return;
            }
            try {
                Broadcasts.k.a aVar = (Broadcasts.k.a) r4.a(intent, "com.medallia.digital.mobilesdk.extra_touch_event_command", Broadcasts.k.a.class);
                int intExtra = intent.getIntExtra("com.medallia.digital.mobilesdk.extra_motion_event_action", 0);
                MDTouchListener mDTouchListener = P1.this.f24160a;
                if (mDTouchListener != null && Broadcasts.k.a.TouchEvent == aVar) {
                    mDTouchListener.onMDTouchEvent(new MDTouchListenerData(intExtra));
                    J1.e("MDTouchListener - onMDTouchEvent was fired");
                }
                P1.this.a(intExtra);
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24163a;

        public b(int i10) {
            this.f24163a = i10;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (P1.this.f24160a != null) {
                J1.e("reportTouchEventCallbackEvent");
                AnalyticsBridge.getInstance().reportTouchEventCallbackEvent(this.f24163a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        S3.b().a().execute(new b(i10));
    }

    @Override // com.medallia.digital.mobilesdk.C
    public String a() {
        return "com.medallia.digital.mobilesdk.touch_event_action";
    }

    @Override // com.medallia.digital.mobilesdk.C
    public void a(Object obj) {
        if (this.f24160a != null && obj == null) {
            e();
            this.f24160a = null;
        }
        if (obj instanceof MDTouchListener) {
            this.f24160a = (MDTouchListener) obj;
        }
        d();
    }

    @Override // com.medallia.digital.mobilesdk.C
    public Object b() {
        return this.f24160a;
    }

    @Override // com.medallia.digital.mobilesdk.C
    public BroadcastReceiver c() {
        return this.f24161b;
    }
}
