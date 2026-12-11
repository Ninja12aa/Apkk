package B;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Message;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.suggestedevents.ViewOnClickListener;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import g3.J1;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.core.GeneratedAndroidFirebaseCore;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import k3.C1498k;
import org.json.JSONObject;
import r2.C1694a;
import t2.C1748h;
import u.C1770j;

/* loaded from: classes.dex */
public final /* synthetic */ class Y implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f172S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f173T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f174U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f175V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f176W;

    public /* synthetic */ Y(Object obj, Object obj2, Object obj3, Object obj4, int i5) {
        this.f172S = i5;
        this.f173T = obj;
        this.f174U = obj2;
        this.f175V = obj3;
        this.f176W = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f172S) {
            case 0:
                ((C0013e0) this.f173T).I((C0009c0) this.f174U, (Executor) this.f175V, (J1) this.f176W);
                break;
            case 1:
                ViewOnClickListener.predictAndProcess$lambda$0((JSONObject) this.f173T, (String) this.f174U, (ViewOnClickListener) this.f175V, (String) this.f176W);
                break;
            case 2:
                InAppPurchaseBillingClientWrapperV2V4.querySkuDetailsAsync$lambda$1((InAppPurchaseBillingClientWrapperV2V4) this.f173T, (Runnable) this.f174U, (InAppPurchaseUtils.IAPProductType) this.f175V, (List) this.f176W);
                break;
            case 3:
                InAppPurchaseBillingClientWrapperV5V7.queryProductDetailsAsync$lambda$2((InAppPurchaseBillingClientWrapperV5V7) this.f173T, (Runnable) this.f174U, (InAppPurchaseUtils.IAPProductType) this.f175V, (List) this.f176W);
                break;
            case 4:
                ((UserMetadata) this.f173T).lambda$setNewSession$0((String) this.f174U, (Map) this.f175V, (List) this.f176W);
                break;
            case 5:
                FlutterFirebaseAnalyticsPlugin.handleSetUserProperty$lambda$7((FlutterFirebaseAnalyticsPlugin) this.f173T, (String) this.f174U, (String) this.f175V, (C1498k) this.f176W);
                break;
            case 6:
                ((FlutterFirebaseCorePlugin) this.f173T).lambda$initializeApp$3((GeneratedAndroidFirebaseCore.CoreFirebaseOptions) this.f174U, (String) this.f175V, (C1498k) this.f176W);
                break;
            case 7:
                ((FlutterFirebaseCrashlyticsPlugin) this.f173T).lambda$recordError$5((Map) this.f174U, (Handler) this.f175V, (C1498k) this.f176W);
                break;
            case 8:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f173T).lambda$onFormResubmission$15((WebView) this.f174U, (Message) this.f175V, (Message) this.f176W);
                break;
            case 9:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f173T).lambda$onReceivedSslError$25((WebView) this.f174U, (SslErrorHandler) this.f175V, (SslError) this.f176W);
                break;
            case 10:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f173T).lambda$onReceivedError$7((WebView) this.f174U, (WebResourceRequest) this.f175V, (WebResourceError) this.f176W);
                break;
            case 11:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f173T).lambda$onReceivedHttpError$5((WebView) this.f174U, (WebResourceRequest) this.f175V, (WebResourceResponse) this.f176W);
                break;
            case 12:
                m2.j jVar = (m2.j) this.f174U;
                String str = jVar.f10895a;
                j2.h hVar = (j2.h) this.f175V;
                m2.i iVar = (m2.i) this.f176W;
                C1694a c1694a = (C1694a) this.f173T;
                c1694a.getClass();
                Logger logger = C1694a.f11594f;
                try {
                    n2.h a3 = c1694a.f11597c.a(str);
                    if (a3 == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        hVar.a(new IllegalArgumentException(str2));
                    } else {
                        ((C1748h) c1694a.f11599e).k(new D.Y(c1694a, jVar, ((k2.c) a3).a(iVar), 7));
                        hVar.a(null);
                    }
                    break;
                } catch (Exception e6) {
                    logger.warning("Error scheduling event " + e6.getMessage());
                    hVar.a(e6);
                    return;
                }
            case 13:
                ((CameraCaptureSession.CaptureCallback) ((C1770j) this.f173T).f11994b).onCaptureCompleted((CameraCaptureSession) this.f174U, (CaptureRequest) this.f175V, (TotalCaptureResult) this.f176W);
                break;
            case 14:
                ((CameraCaptureSession.CaptureCallback) ((C1770j) this.f173T).f11994b).onCaptureProgressed((CameraCaptureSession) this.f174U, (CaptureRequest) this.f175V, (CaptureResult) this.f176W);
                break;
            default:
                ((CameraCaptureSession.CaptureCallback) ((C1770j) this.f173T).f11994b).onCaptureFailed((CameraCaptureSession) this.f174U, (CaptureRequest) this.f175V, (CaptureFailure) this.f176W);
                break;
        }
    }
}
