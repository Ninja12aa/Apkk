package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
class e4 extends c0 {

    /* renamed from: a, reason: collision with root package name */
    private r8 f23343a;

    /* renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f23344b = new a();

    class a extends BroadcastReceiver {

        /* renamed from: com.medallia.digital.mobilesdk.e4$a$a, reason: collision with other inner class name */
        class C0164a extends t4 {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Intent f23346a;

            C0164a(Intent intent) {
                this.f23346a = intent;
            }

            @Override // com.medallia.digital.mobilesdk.t4
            public void a() {
                Intent intent = this.f23346a;
                if (intent == null || !"com.medallia.digital.mobilesdk.sync_userjourney_action".equals(intent.getAction()) || e4.this.f23343a == null) {
                    return;
                }
                e4.this.f23343a.a();
            }
        }

        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            v7.b().a().execute(new C0164a(intent));
        }
    }

    e4() {
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected Object b() {
        return this.f23343a;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected BroadcastReceiver c() {
        return this.f23344b;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected String a() {
        return "com.medallia.digital.mobilesdk.sync_userjourney_action";
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected void a(Object obj) {
        if (this.f23343a != null && obj == null) {
            e();
            this.f23343a = null;
        }
        if (obj instanceof r8) {
            this.f23343a = (r8) obj;
        }
        d();
    }
}
