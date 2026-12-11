package com.google.firebase.crashlytics.internal.common;

import android.webkit.WebView;
import com.google.firebase.crashlytics.internal.metadata.EventMetadata;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8110S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ boolean f8111T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8112U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f8113V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f8114W;

    public /* synthetic */ h(Object obj, Object obj2, Object obj3, boolean z2, int i5) {
        this.f8110S = i5;
        this.f8112U = obj;
        this.f8113V = obj2;
        this.f8114W = obj3;
        this.f8111T = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8110S) {
            case 0:
                ((SessionReportingCoordinator) this.f8112U).lambda$persistEvent$0((CrashlyticsReport.Session.Event) this.f8113V, (EventMetadata) this.f8114W, this.f8111T);
                break;
            default:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f8112U).lambda$doUpdateVisitedHistory$11((WebView) this.f8113V, (String) this.f8114W, this.f8111T);
                break;
        }
    }
}
