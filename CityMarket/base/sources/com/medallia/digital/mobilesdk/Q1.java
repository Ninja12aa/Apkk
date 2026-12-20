package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
class Q1 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC2581o4 f24196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f24197b = new a();

    public class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.Q1$a$a, reason: collision with other inner class name */
        public class C0287a extends RunnableC2573n2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Intent f24199a;

            public C0287a(Intent intent) {
                this.f24199a = intent;
            }

            @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
            public void a() {
                Intent intent = this.f24199a;
                if (intent == null || !"com.medallia.digital.mobilesdk.sync_userjourney_action".equals(intent.getAction()) || Q1.this.f24196a == null) {
                    return;
                }
                Q1.this.f24196a.a(this.f24199a.getStringExtra("com.medallia.digital.mobilesdk.extra_trigger"));
            }
        }

        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            S3.b().a().execute(new C0287a(intent));
        }
    }

    @Override // com.medallia.digital.mobilesdk.C
    public String a() {
        return "com.medallia.digital.mobilesdk.sync_userjourney_action";
    }

    @Override // com.medallia.digital.mobilesdk.C
    public void a(Object obj) {
        if (this.f24196a != null && obj == null) {
            e();
            this.f24196a = null;
        }
        if (obj instanceof InterfaceC2581o4) {
            this.f24196a = (InterfaceC2581o4) obj;
        }
        d();
    }

    @Override // com.medallia.digital.mobilesdk.C
    public Object b() {
        return this.f24196a;
    }

    @Override // com.medallia.digital.mobilesdk.C
    public BroadcastReceiver c() {
        return this.f24197b;
    }
}
