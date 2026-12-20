package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
class O1 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MDInterceptListener f24124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BroadcastReceiver f24125b = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !O1.this.a().equals(intent.getAction())) {
                return;
            }
            try {
                String stringExtra = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_id");
                long longExtra = intent.getLongExtra("com.medallia.digital.mobilesdk.extra_timestamp", 0L);
                C2566m1 c2566m1 = (C2566m1) r4.a(intent, "com.medallia.digital.mobilesdk.extra_reason", C2566m1.class);
                String stringExtra2 = intent.getStringExtra("com.medallia.digital.mobilesdk.extra_invite_type");
                MDEngagementType mDEngagementType = (MDEngagementType) r4.a(intent, "com.medallia.digital.mobilesdk.extra_engagement_type", MDEngagementType.class);
                MDAppearanceMode mDAppearanceMode = (MDAppearanceMode) r4.a(intent, "com.medallia.digital.mobilesdk.extra_intercept_appearance_set", MDAppearanceMode.class);
                MDAppearanceMode mDAppearanceMode2 = (MDAppearanceMode) r4.a(intent, "com.medallia.digital.mobilesdk.extra_intercept_appearance_display", MDAppearanceMode.class);
                Broadcasts.f.a aVar = (Broadcasts.f.a) r4.a(intent, "com.medallia.digital.mobilesdk.extra_intercept_command", Broadcasts.f.a.class);
                MDInterceptListener mDInterceptListener = O1.this.f24124a;
                if (mDInterceptListener != null) {
                    if (Broadcasts.f.a.interceptAccepted == aVar) {
                        mDInterceptListener.onInterceptAccepted(new MDInterceptListenerData(longExtra, stringExtra, mDEngagementType));
                    } else if (Broadcasts.f.a.interceptDeclined == aVar) {
                        mDInterceptListener.onInterceptDeclined(new MDInterceptListenerData(longExtra, stringExtra, mDEngagementType));
                    } else if (Broadcasts.f.a.interceptDeferred == aVar) {
                        mDInterceptListener.onInterceptDeferred(new MDInterceptListenerData(longExtra, stringExtra, c2566m1 != null ? c2566m1.a() : null, mDEngagementType));
                    } else if (Broadcasts.f.a.interceptDisplayed == aVar) {
                        mDInterceptListener.onInterceptDisplayed(new MDInterceptListenerData(longExtra, stringExtra, mDEngagementType, mDAppearanceMode, mDAppearanceMode2));
                    } else if (Broadcasts.f.a.interceptClosed == aVar) {
                        mDInterceptListener.onInterceptClosed(new MDInterceptListenerData(longExtra, stringExtra, mDEngagementType));
                    } else if (Broadcasts.f.a.interceptTriggered == aVar) {
                        mDInterceptListener.onInterceptTriggerInAppReview(new MDInterceptListenerData(longExtra, stringExtra));
                    }
                }
                O1.this.a(aVar, stringExtra, stringExtra2, mDEngagementType, c2566m1);
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
    }

    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Broadcasts.f.a f24127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f24129c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MDEngagementType f24130d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ C2566m1 f24131e;

        public b(Broadcasts.f.a aVar, String str, String str2, MDEngagementType mDEngagementType, C2566m1 c2566m1) {
            this.f24127a = aVar;
            this.f24128b = str;
            this.f24129c = str2;
            this.f24130d = mDEngagementType;
            this.f24131e = c2566m1;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            if (O1.this.f24124a != null) {
                AnalyticsBridge analyticsBridge = AnalyticsBridge.getInstance();
                String strName = this.f24127a.name();
                String str = this.f24128b;
                String str2 = this.f24129c;
                MDEngagementType mDEngagementType = this.f24130d;
                analyticsBridge.reportSetInterceptCallbackEvent(strName, str, str2, mDEngagementType != null ? mDEngagementType.toString() : null, this.f24131e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Broadcasts.f.a aVar, String str, String str2, MDEngagementType mDEngagementType, C2566m1 c2566m1) {
        S3.b().a().execute(new b(aVar, str, str2, mDEngagementType, c2566m1));
    }

    @Override // com.medallia.digital.mobilesdk.C
    public String a() {
        return "com.medallia.digital.mobilesdk.intercept_action";
    }

    @Override // com.medallia.digital.mobilesdk.C
    public void a(Object obj) {
        if (this.f24124a != null && obj == null) {
            e();
            this.f24124a = null;
        }
        if (obj instanceof MDInterceptListener) {
            this.f24124a = (MDInterceptListener) obj;
        }
        d();
    }

    @Override // com.medallia.digital.mobilesdk.C
    public Object b() {
        return this.f24124a;
    }

    @Override // com.medallia.digital.mobilesdk.C
    public BroadcastReceiver c() {
        return this.f24125b;
    }
}
