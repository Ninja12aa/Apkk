package io.flutter.plugins.webviewflutter;

import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.datastore.preferences.protobuf.C1443e;
import com.appsflyer.AppsFlyerProperties;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidWebkitLibrary.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 G2\u00020\u0001:\u0001GB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH&J,\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H&J@\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H&J,\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00102\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0019H&J \u0010\u001a\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u001bH&J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\tH&J\u0018\u0010#\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u001eH&J4\u0010%\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u00102\u001a\u0010'\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100)\u0012\u0004\u0012\u00020\u000e0(H&J\u0012\u0010*\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\tH&J\u0010\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u001eH&J\u001a\u0010-\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010/H&J\u0018\u00100\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u00101\u001a\u000202H&J\u0018\u00103\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0010H&J\u001a\u00105\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\b\u00106\u001a\u0004\u0018\u000107H&J\u001a\u00108\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u000109H&J\u0018\u0010:\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010;\u001a\u00020<H&J\u0010\u0010=\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\tH&J(\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\t2\u0018\u0010'\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0)\u0012\u0004\u0012\u00020\u000e0(JH\u0010@\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\t2\u0006\u0010A\u001a\u00020<2\u0006\u0010B\u001a\u00020<2\u0006\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020<2\u0018\u0010'\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0)\u0012\u0004\u0012\u00020\u000e0(J\u0006\u0010E\u001a\u00020FR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006H"}, d2 = {"Lio/flutter/plugins/webviewflutter/PigeonApiWebView;", "", "pigeonRegistrar", "Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonProxyApiRegistrar;", "<init>", "(Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonProxyApiRegistrar;)V", "getPigeonRegistrar", "()Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonProxyApiRegistrar;", "pigeon_defaultConstructor", "Landroid/webkit/WebView;", "settings", "Landroid/webkit/WebSettings;", "pigeon_instance", "loadData", "", "data", "", "mimeType", "encoding", "loadDataWithBaseUrl", "baseUrl", "historyUrl", "loadUrl", "url", "headers", "", "postUrl", "", "getUrl", "canGoBack", "", "canGoForward", "goBack", "goForward", "reload", "clearCache", "includeDiskFiles", "evaluateJavascript", "javascriptString", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "getTitle", "setWebContentsDebuggingEnabled", "enabled", "setWebViewClient", "client", "Landroid/webkit/WebViewClient;", "addJavaScriptChannel", AppsFlyerProperties.CHANNEL, "Lio/flutter/plugins/webviewflutter/JavaScriptChannel;", "removeJavaScriptChannel", Constants.NAME, "setDownloadListener", "listener", "Landroid/webkit/DownloadListener;", "setWebChromeClient", "Lio/flutter/plugins/webviewflutter/WebChromeClientProxyApi$WebChromeClientImpl;", "setBackgroundColor", "color", "", "destroy", "pigeon_newInstance", "pigeon_instanceArg", "onScrollChanged", "leftArg", "topArg", "oldLeftArg", "oldTopArg", "pigeon_getPigeonApiView", "Lio/flutter/plugins/webviewflutter/PigeonApiView;", "Companion", "webview_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PigeonApiWebView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;

    /* JADX INFO: compiled from: AndroidWebkitLibrary.g.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lio/flutter/plugins/webviewflutter/PigeonApiWebView$Companion;", "", "<init>", "()V", "setUpMessageHandlers", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "api", "Lio/flutter/plugins/webviewflutter/PigeonApiWebView;", "webview_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$0$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Long");
            try {
                pigeonApiWebView.getPigeonRegistrar().getInstanceManager().addDartCreatedInstance(pigeonApiWebView.pigeon_defaultConstructor(), ((Long) obj2).longValue());
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$1$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Long");
            try {
                pigeonApiWebView.getPigeonRegistrar().getInstanceManager().addDartCreatedInstance(pigeonApiWebView.settings(webView), ((Long) obj3).longValue());
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$10$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                pigeonApiWebView.goForward((WebView) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$11$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                pigeonApiWebView.reload((WebView) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$12$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            try {
                pigeonApiWebView.clearCache(webView, ((Boolean) obj3).booleanValue());
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$13$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            pigeonApiWebView.evaluateJavascript((WebView) obj2, (String) obj3, new C2892o(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUpMessageHandlers$lambda$13$0$0(BasicMessageChannel.Reply reply, Result result) {
            Throwable thB = Result.b(result.f10351a);
            if (thB != null) {
                reply.reply(AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(thB));
            } else {
                Object obj = result.f10351a;
                if (obj instanceof Result.b) {
                    obj = null;
                }
                reply.reply(AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapResult((String) obj));
            }
            return Unit.f31176a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$14$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                listWrapError = C2979o.c(pigeonApiWebView.getTitle((WebView) obj2));
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$15$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            try {
                pigeonApiWebView.setWebContentsDebuggingEnabled(((Boolean) obj2).booleanValue());
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$16$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                pigeonApiWebView.setWebViewClient((WebView) obj2, (WebViewClient) list.get(1));
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$17$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
            try {
                pigeonApiWebView.addJavaScriptChannel(webView, (JavaScriptChannel) obj3);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$18$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            try {
                pigeonApiWebView.removeJavaScriptChannel(webView, (String) obj3);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$19$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                pigeonApiWebView.setDownloadListener((WebView) obj2, (DownloadListener) list.get(1));
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$2$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            try {
                pigeonApiWebView.loadData(webView, (String) obj3, (String) list.get(2), (String) list.get(3));
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$20$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                pigeonApiWebView.setWebChromeClient((WebView) obj2, (WebChromeClientProxyApi.WebChromeClientImpl) list.get(1));
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$21$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Long");
            try {
                pigeonApiWebView.setBackgroundColor(webView, ((Long) obj3).longValue());
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$22$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                pigeonApiWebView.destroy((WebView) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$3$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            String str = (String) list.get(1);
            Object obj3 = list.get(2);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            try {
                pigeonApiWebView.loadDataWithBaseUrl(webView, str, (String) obj3, (String) list.get(3), (String) list.get(4), (String) list.get(5));
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$4$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            try {
                pigeonApiWebView.loadUrl(webView, str, (Map) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$5$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            WebView webView = (WebView) obj2;
            Object obj3 = list.get(1);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj3;
            Object obj4 = list.get(2);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
            try {
                pigeonApiWebView.postUrl(webView, str, (byte[]) obj4);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$6$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                listWrapError = C2979o.c(pigeonApiWebView.getUrl((WebView) obj2));
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$7$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(pigeonApiWebView.canGoBack((WebView) obj2)));
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$8$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                listWrapError = C2979o.c(Boolean.valueOf(pigeonApiWebView.canGoForward((WebView) obj2)));
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUpMessageHandlers$lambda$9$0(PigeonApiWebView pigeonApiWebView, Object obj, BasicMessageChannel.Reply reply) {
            List<Object> listWrapError;
            Intrinsics.checkNotNullParameter(reply, "reply");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.d(obj2, "null cannot be cast to non-null type android.webkit.WebView");
            try {
                pigeonApiWebView.goBack((WebView) obj2);
                listWrapError = C2979o.c(null);
            } catch (Throwable th) {
                listWrapError = AndroidWebkitLibraryPigeonUtils.INSTANCE.wrapError(th);
            }
            reply.reply(listWrapError);
        }

        public final void setUpMessageHandlers(@NotNull BinaryMessenger binaryMessenger, @Nullable final PigeonApiWebView api) {
            MessageCodec<Object> androidWebkitLibraryPigeonCodec;
            AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar;
            Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
            if (api == null || (pigeonRegistrar = api.getPigeonRegistrar()) == null || (androidWebkitLibraryPigeonCodec = pigeonRegistrar.getCodec()) == null) {
                androidWebkitLibraryPigeonCodec = new AndroidWebkitLibraryPigeonCodec();
            }
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i10 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.C
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$2$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$7$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$13$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$16$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.settings", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i11 = 0;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.E
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$22$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$4$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$10$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$9$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$12$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$18$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i12 = 2;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.C
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$2$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$7$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$13$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$16$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i13 = 2;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.D
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$19$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$21$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$3$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$6$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$11$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$17$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i14 = 2;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.E
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i14) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$22$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$4$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$10$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$9$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$12$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$18$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i15 = 3;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.C
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i15) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$2$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$7$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$13$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$16$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i16 = 3;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.D
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i16) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$19$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$21$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$3$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$6$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$11$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$17$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i17 = 4;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.C
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i17) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$2$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$7$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$13$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$16$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i18 = 4;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.D
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i18) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$19$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$21$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$3$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$6$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$11$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$17$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i19 = 4;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.E
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i19) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$22$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$4$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$10$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$9$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$12$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$18$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i20 = 3;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.E
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i20) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$22$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$4$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$10$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$9$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$12$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$18$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.reload", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i21 = 5;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.D
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i21) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$19$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$21$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$3$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$6$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$11$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$17$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i22 = 5;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.E
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i22) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$22$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$4$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$10$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$9$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$12$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$18$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i23 = 5;
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.C
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i23) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$2$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$7$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$13$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$16$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i24 = 6;
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.D
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i24) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$19$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$21$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$3$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$6$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$11$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$17$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i25 = 6;
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.E
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i25) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$22$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$4$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$10$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$9$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$12$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$18$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i26 = 6;
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.C
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i26) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$2$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$7$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$13$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$16$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i27 = 7;
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.D
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i27) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$19$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$21$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$3$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$6$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$11$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$17$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i28 = 7;
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.E
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i28) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$22$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$4$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$10$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$9$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$12$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$18$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i29 = 0;
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.D
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i29) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$19$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$21$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$3$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$6$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$11$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$17$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i30 = 1;
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.C
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i30) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$0$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$20$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$2$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$5$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$7$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$13$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$16$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor", androidWebkitLibraryPigeonCodec);
            if (api != null) {
                final int i31 = 1;
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.D
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i31) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$19$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$21$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$3$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$6$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$8$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$11$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$14$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$17$0(api, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy", androidWebkitLibraryPigeonCodec);
            if (api == null) {
                basicMessageChannel23.setMessageHandler(null);
            } else {
                final int i32 = 1;
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.webviewflutter.E
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i32) {
                            case 0:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$1$0(api, obj, reply);
                                break;
                            case 1:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$22$0(api, obj, reply);
                                break;
                            case 2:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$4$0(api, obj, reply);
                                break;
                            case 3:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$10$0(api, obj, reply);
                                break;
                            case 4:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$9$0(api, obj, reply);
                                break;
                            case 5:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$12$0(api, obj, reply);
                                break;
                            case 6:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$15$0(api, obj, reply);
                                break;
                            default:
                                PigeonApiWebView.Companion.setUpMessageHandlers$lambda$18$0(api, obj, reply);
                                break;
                        }
                    }
                });
            }
        }
    }

    public PigeonApiWebView(@NotNull AndroidWebkitLibraryPigeonProxyApiRegistrar pigeonRegistrar) {
        Intrinsics.checkNotNullParameter(pigeonRegistrar, "pigeonRegistrar");
        this.pigeonRegistrar = pigeonRegistrar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScrollChanged$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            C1443e.t(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        C1443e.t(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pigeon_newInstance$lambda$0(Function1 function1, String str, Object obj) {
        if (!(obj instanceof List)) {
            Result.a aVar = Result.f10350b;
            C1443e.t(AndroidWebkitLibraryPigeonUtils.INSTANCE.createConnectionError(str), function1);
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.a aVar2 = Result.f10350b;
            function1.invoke(Result.a(Unit.f31176a));
            return;
        }
        Result.a aVar3 = Result.f10350b;
        Object obj2 = list.get(0);
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        C1443e.t(new AndroidWebKitError((String) obj2, (String) obj3, (String) list.get(2)), function1);
    }

    public abstract void addJavaScriptChannel(@NotNull WebView pigeon_instance, @NotNull JavaScriptChannel channel);

    public abstract boolean canGoBack(@NotNull WebView pigeon_instance);

    public abstract boolean canGoForward(@NotNull WebView pigeon_instance);

    public abstract void clearCache(@NotNull WebView pigeon_instance, boolean includeDiskFiles);

    public abstract void destroy(@NotNull WebView pigeon_instance);

    public abstract void evaluateJavascript(@NotNull WebView pigeon_instance, @NotNull String javascriptString, @NotNull Function1<? super Result<String>, Unit> callback);

    @NotNull
    public AndroidWebkitLibraryPigeonProxyApiRegistrar getPigeonRegistrar() {
        return this.pigeonRegistrar;
    }

    @Nullable
    public abstract String getTitle(@NotNull WebView pigeon_instance);

    @Nullable
    public abstract String getUrl(@NotNull WebView pigeon_instance);

    public abstract void goBack(@NotNull WebView pigeon_instance);

    public abstract void goForward(@NotNull WebView pigeon_instance);

    public abstract void loadData(@NotNull WebView pigeon_instance, @NotNull String data, @Nullable String mimeType, @Nullable String encoding);

    public abstract void loadDataWithBaseUrl(@NotNull WebView pigeon_instance, @Nullable String baseUrl, @NotNull String data, @Nullable String mimeType, @Nullable String encoding, @Nullable String historyUrl);

    public abstract void loadUrl(@NotNull WebView pigeon_instance, @NotNull String url, @NotNull Map<String, String> headers);

    public final void onScrollChanged(@NotNull WebView pigeon_instanceArg, long leftArg, long topArg, long oldLeftArg, long oldTopArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(pigeon_instanceArg, "pigeon_instanceArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            Result.a aVar = Result.f10350b;
            C1443e.u("ignore-calls-error", "Calls to Dart are being ignored.", "", callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged", getPigeonRegistrar().getCodec()).send(p174kotlin.collections.p.g(pigeon_instanceArg, Long.valueOf(leftArg), Long.valueOf(topArg), Long.valueOf(oldLeftArg), Long.valueOf(oldTopArg)), new C2889l(17, callback));
        } else {
            Result.a aVar2 = Result.f10350b;
            C1443e.u("missing-instance-error", "Callback to `WebView.onScrollChanged` failed because native instance was not in the instance manager.", "", callback);
        }
    }

    @NotNull
    public abstract WebView pigeon_defaultConstructor();

    @NotNull
    public final PigeonApiView pigeon_getPigeonApiView() {
        return getPigeonRegistrar().getPigeonApiView();
    }

    public final void pigeon_newInstance(@NotNull WebView pigeon_instanceArg, @NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(pigeon_instanceArg, "pigeon_instanceArg");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getPigeonRegistrar().getIgnoreCallsToDart()) {
            Result.a aVar = Result.f10350b;
            C1443e.u("ignore-calls-error", "Calls to Dart are being ignored.", "", callback);
        } else if (getPigeonRegistrar().getInstanceManager().containsInstance(pigeon_instanceArg)) {
            Result.a aVar2 = Result.f10350b;
            callback.invoke(Result.a(Unit.f31176a));
        } else {
            new BasicMessageChannel(getPigeonRegistrar().getBinaryMessenger(), "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", getPigeonRegistrar().getCodec()).send(C2979o.c(Long.valueOf(getPigeonRegistrar().getInstanceManager().addHostCreatedInstance(pigeon_instanceArg))), new C2891n(13, callback));
        }
    }

    public abstract void postUrl(@NotNull WebView pigeon_instance, @NotNull String url, @NotNull byte[] data);

    public abstract void reload(@NotNull WebView pigeon_instance);

    public abstract void removeJavaScriptChannel(@NotNull WebView pigeon_instance, @NotNull String name);

    public abstract void setBackgroundColor(@NotNull WebView pigeon_instance, long color);

    public abstract void setDownloadListener(@NotNull WebView pigeon_instance, @Nullable DownloadListener listener);

    public abstract void setWebChromeClient(@NotNull WebView pigeon_instance, @Nullable WebChromeClientProxyApi.WebChromeClientImpl client);

    public abstract void setWebContentsDebuggingEnabled(boolean enabled);

    public abstract void setWebViewClient(@NotNull WebView pigeon_instance, @Nullable WebViewClient client);

    @NotNull
    public abstract WebSettings settings(@NotNull WebView pigeon_instance);
}
