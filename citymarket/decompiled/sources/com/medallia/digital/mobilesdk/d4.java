package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.medallia.digital.mobilesdk.Broadcasts;

/* loaded from: classes3.dex */
class d4 extends c0 {

    /* renamed from: a, reason: collision with root package name */
    private MDInterceptListener f23241a;

    /* renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f23242b = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !d4.this.a().equals(intent.getAction())) {
                return;
            }
            try {
                String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_id");
                long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_timestamp", 0L);
                c3 c3Var = (c3) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_reason");
                String stringExtra2 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_invite_type");
                MDEngagementType mDEngagementType = (MDEngagementType) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_engagement_type");
                MDAppearanceMode mDAppearanceMode = (MDAppearanceMode) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_intercept_appearance_set");
                MDAppearanceMode mDAppearanceMode2 = (MDAppearanceMode) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_intercept_appearance_display");
                Broadcasts.e.a aVar = (Broadcasts.e.a) intent.getSerializableExtra("com.medallia.digital.mobilesdk.extra_intercept_command");
                if (d4.this.f23241a != null) {
                    if (Broadcasts.e.a.interceptAccepted == aVar) {
                        d4.this.f23241a.onInterceptAccepted(new MDInterceptListenerData(longExtra, stringExtra, mDEngagementType));
                    } else if (Broadcasts.e.a.interceptDeclined == aVar) {
                        d4.this.f23241a.onInterceptDeclined(new MDInterceptListenerData(longExtra, stringExtra, mDEngagementType));
                    } else if (Broadcasts.e.a.interceptDeferred == aVar) {
                        d4.this.f23241a.onInterceptDeferred(new MDInterceptListenerData(longExtra, stringExtra, c3Var != null ? c3Var.a() : null, mDEngagementType));
                    } else if (Broadcasts.e.a.interceptDisplayed == aVar) {
                        d4.this.f23241a.onInterceptDisplayed(new MDInterceptListenerData(longExtra, stringExtra, mDEngagementType, mDAppearanceMode, mDAppearanceMode2));
                    } else if (Broadcasts.e.a.interceptClosed == aVar) {
                        d4.this.f23241a.onInterceptClosed(new MDInterceptListenerData(longExtra, stringExtra, mDEngagementType));
                    } else if (Broadcasts.e.a.interceptTriggered == aVar) {
                        d4.this.f23241a.onInterceptTriggerInAppReview(new MDInterceptListenerData(longExtra, stringExtra));
                    }
                }
                d4.this.a(aVar, stringExtra, stringExtra2, mDEngagementType, c3Var);
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Broadcasts.e.a f23244a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23245b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f23246c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ MDEngagementType f23247d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ c3 f23248e;

        b(Broadcasts.e.a aVar, String str, String str2, MDEngagementType mDEngagementType, c3 c3Var) {
            this.f23244a = aVar;
            this.f23245b = str;
            this.f23246c = str2;
            this.f23247d = mDEngagementType;
            this.f23248e = c3Var;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (d4.this.f23241a != null) {
                AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
                String name = this.f23244a.name();
                String str = this.f23245b;
                String str2 = this.f23246c;
                MDEngagementType mDEngagementType = this.f23247d;
                analyticsBridge.reportSetInterceptCallbackEvent(name, str, str2, mDEngagementType != null ? mDEngagementType.toString() : null, this.f23248e);
            }
        }
    }

    d4() {
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected Object b() {
        return this.f23241a;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected BroadcastReceiver c() {
        return this.f23242b;
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected String a() {
        return "com.medallia.digital.mobilesdk.intercept_action";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Broadcasts.e.a aVar, String str, String str2, MDEngagementType mDEngagementType, c3 c3Var) {
        v7.b().a().execute(new b(aVar, str, str2, mDEngagementType, c3Var));
    }

    @Override // com.medallia.digital.mobilesdk.c0
    protected void a(Object obj) {
        if (this.f23241a != null && obj == null) {
            e();
            this.f23241a = null;
        }
        if (obj instanceof MDInterceptListener) {
            this.f23241a = (MDInterceptListener) obj;
        }
        d();
    }
}
