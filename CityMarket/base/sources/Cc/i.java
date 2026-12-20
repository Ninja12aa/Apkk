package Cc;

import E.L;
import O.AbstractC0961l;
import U4.k;
import W5.C1246k;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.os.Message;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.camera.camera2.impl.C1322k;
import com.appsflyer.internal.AFd1zSDK;
import com.appsflyer.internal.AFj1rSDK;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.crashlytics.generated.RecordErrorRequest;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Logger;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.F;
import p364x.n;
import p364x.q;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1077e;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f1073a = i10;
        this.f1074b = obj;
        this.f1075c = obj2;
        this.f1076d = obj3;
        this.f1077e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f1077e;
        Object obj2 = this.f1076d;
        Object obj3 = this.f1075c;
        Object obj4 = this.f1074b;
        switch (this.f1073a) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.recordError$lambda$0((RecordErrorRequest) obj4, (FlutterFirebaseCrashlyticsPlugin) obj3, (Function1) obj2, (Handler) obj);
                return;
            case 1:
                C1322k.a aVar = C1322k.f12233d;
                ((C1322k) obj3).getClass();
                ((AbstractC0961l) obj4).b(C1322k.d((L) obj2), (q) obj);
                return;
            case 2:
                C1322k.a aVar2 = C1322k.f12233d;
                ((n.a) obj4).f37259a.onCaptureFailed((CameraCaptureSession) obj3, (CaptureRequest) obj2, (CaptureFailure) obj);
                return;
            case 3:
                X4.n nVar = (X4.n) obj3;
                k kVar = (k) obj2;
                X4.b bVar = (X4.b) obj;
                Logger logger = p037c5.b.f16477f;
                p037c5.b bVar2 = (p037c5.b) obj4;
                bVar2.getClass();
                Logger logger2 = p037c5.b.f16477f;
                try {
                    Y4.k kVarA = bVar2.f16480c.a(nVar.b());
                    if (kVarA == null) {
                        String str = "Transport backend '" + nVar.b() + "' is not registered";
                        logger2.warning(str);
                        kVar.e(new IllegalArgumentException(str));
                    } else {
                        bVar2.f16482e.b(new p037c5.a(bVar2, nVar, kVarA.b(bVar)));
                        kVar.e(null);
                    }
                    return;
                } catch (Exception e10) {
                    logger2.warning("Error scheduling event " + e10.getMessage());
                    kVar.e(e10);
                    return;
                }
            case 4:
                ((AFj1rSDK) obj4).AFAdRevenueData((Context) obj3, (Runnable) obj2, (AFd1zSDK) obj);
                return;
            case 5:
                F f10 = (F) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    try {
                        ((Activity) obj4).startActivity((Intent) obj3);
                        break;
                    } catch (Exception unused) {
                        f10.f31217a = false;
                        break;
                    }
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 6:
                ((p097g2.a) obj4).f27437b.error((String) obj3, (String) obj2, obj);
                return;
            case 7:
                FlutterFirebaseAnalyticsPlugin.handleSetUserProperty$lambda$0((FlutterFirebaseAnalyticsPlugin) obj4, (String) obj3, (String) obj2, (C1246k) obj);
                return;
            case 8:
                ((WebViewClientProxyApi.WebViewClientImpl) obj4).lambda$onFormResubmission$15((WebView) obj3, (Message) obj2, (Message) obj);
                return;
            case 9:
                ((WebViewClientProxyApi.WebViewClientImpl) obj4).lambda$onReceivedError$7((WebView) obj3, (WebResourceRequest) obj2, (WebResourceError) obj);
                return;
            default:
                ((WebViewClientProxyApi.WebViewClientImpl) obj4).lambda$onReceivedHttpError$5((WebView) obj3, (WebResourceRequest) obj2, (WebResourceResponse) obj);
                return;
        }
    }
}
