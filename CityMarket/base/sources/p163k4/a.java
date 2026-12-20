package p163k4;

import B1.b;
import C1.h;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.datastore.preferences.protobuf.C1443e;
import com.emarsys.mobileengage.iam.jsbridge.IamJsBridge;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p068e4.d;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: IamWebView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010.\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u001c2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020 H\u0016J\b\u00106\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R@\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u00152\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0098\u0001\u0010#\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001bj\u0004\u0018\u0001`\"2@\u0010\u0012\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001bj\u0004\u0018\u0001`\"@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00067"}, d2 = {"Lcom/emarsys/mobileengage/iam/webview/IamWebView;", "", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "jsBridgeFactory", "Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridgeFactory;", "commandFactory", "Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactory;", "activity", "Landroid/content/Context;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridgeFactory;Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactory;Landroid/content/Context;)V", "webView", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "setWebView", "(Landroid/webkit/WebView;)V", "value", "Lkotlin/Function0;", "", "Lcom/emarsys/mobileengage/iam/jsbridge/OnCloseListener;", "onCloseTriggered", "getOnCloseTriggered", "()Lkotlin/jvm/functions/Function0;", "setOnCloseTriggered", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", Constants.NAME, "property", "Lorg/json/JSONObject;", "json", "Lcom/emarsys/mobileengage/iam/jsbridge/OnAppEventListener;", "onAppEventTriggered", "getOnAppEventTriggered", "()Lkotlin/jvm/functions/Function2;", "setOnAppEventTriggered", "(Lkotlin/jvm/functions/Function2;)V", "jsBridge", "Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridge;", "getJsBridge", "()Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridge;", "setJsBridge", "(Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridge;)V", "load", "html", "inAppMetaData", "Lcom/emarsys/mobileengage/iam/model/InAppMetaData;", "messageLoadedListener", "Lcom/emarsys/mobileengage/iam/webview/MessageLoadedListener;", "respondToJS", "payload", "purge", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J2.a f31042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final JSCommandFactory f31043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final WebView f31044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public Function0<Unit> f31045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Function2<? super String, ? super JSONObject, Unit> f31046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final IamJsBridge f31047f;

    public a(@NotNull J2.a concurrentHandlerHolder, @NotNull d jsBridgeFactory, @NotNull JSCommandFactory jsCommandFactory, @Nullable Context context) throws d {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(jsBridgeFactory, "jsBridgeFactory");
        Intrinsics.checkNotNullParameter(jsCommandFactory, "commandFactory");
        this.f31042a = concurrentHandlerHolder;
        this.f31043b = jsCommandFactory;
        if (context == null) {
            throw new d(null, 1, null);
        }
        try {
            WebView webView = new WebView(context);
            this.f31044c = webView;
            jsBridgeFactory.getClass();
            Intrinsics.checkNotNullParameter(jsCommandFactory, "jsCommandFactory");
            IamJsBridge iamJsBridge = new IamJsBridge(jsBridgeFactory.f26672a, jsCommandFactory);
            this.f31047f = iamJsBridge;
            iamJsBridge.f17020c = this;
            webView.getSettings().setJavaScriptEnabled(true);
            webView.addJavascriptInterface(iamJsBridge, "Android");
            webView.setBackgroundColor(0);
            Intrinsics.checkNotNullParameter(webView, "<this>");
            p051d3.a.f26437a.getClass();
            if (Build.VERSION.SDK_INT >= 33 || !B1.d.a("FORCE_DARK")) {
                return;
            }
            int i10 = webView.getContext().getResources().getConfiguration().uiMode & 48;
            if (i10 == 0 || i10 == 16) {
                WebSettings settings = webView.getSettings();
                C1.a.i iVar = h.f955b;
                if (iVar.b()) {
                    settings.setForceDark(0);
                    return;
                } else {
                    if (!iVar.c()) {
                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                    }
                    b.a(settings).a(0);
                    return;
                }
            }
            if (i10 != 32) {
                return;
            }
            WebSettings settings2 = webView.getSettings();
            C1.a.i iVar2 = h.f955b;
            if (iVar2.b()) {
                settings2.setForceDark(2);
            } else {
                if (!iVar2.c()) {
                    throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                }
                b.a(settings2).a(2);
            }
        } catch (Exception unused) {
            throw new d(null, 1, null);
        }
    }

    public final void a(@NotNull String html, @NotNull p084f4.b inAppMetaData, @NotNull f messageLoadedListener) {
        Intrinsics.checkNotNullParameter(html, "html");
        Intrinsics.checkNotNullParameter(inAppMetaData, "inAppMetaData");
        Intrinsics.checkNotNullParameter(messageLoadedListener, "messageLoadedListener");
        WebView webView = this.f31044c;
        webView.setWebViewClient(new c(messageLoadedListener, this.f31042a));
        this.f31043b.f17016i = inAppMetaData;
        webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
    }

    public final void b(@NotNull JSONObject payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        WebView webView = this.f31044c;
        StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
        webView.evaluateJavascript(C1443e.m(1, "MEIAM.handleResponse(%s);", "format(...)", new Object[]{payload}), null);
    }
}
