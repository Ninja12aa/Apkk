package u7;

import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.webkit.ClientCertRequest;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.HttpAuthHandler;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import x7.C1498g;

/* renamed from: u7.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1317g extends defpackage.f {

    /* renamed from: e, reason: collision with root package name */
    public final C4.k f16669e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1317g(C4.k registrar) {
        super(2);
        kotlin.jvm.internal.k.f(registrar, "registrar");
        this.f16669e = registrar;
    }

    public static final void l(String str, Object obj, Throwable th) {
        Log.w("PigeonProxyApiBaseCodec", "Failed to create new Dart proxy instance of " + str + ": " + obj + ". " + th);
    }

    @Override // defpackage.f, Z6.w
    public final Object f(byte b9, ByteBuffer byteBuffer) {
        if (b9 != Byte.MIN_VALUE) {
            return super.f(b9, byteBuffer);
        }
        Object e9 = e(byteBuffer);
        kotlin.jvm.internal.k.d(e9, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) e9).longValue();
        Object e10 = ((C1313c) this.f16669e.f1097b).e(longValue);
        if (e10 == null) {
            Log.e("PigeonProxyApiBaseCodec", "Failed to find instance with identifier: " + longValue);
        }
        return e10;
    }

    @Override // defpackage.f, Z6.w
    public final void k(ByteArrayOutputStream stream, Object obj) {
        kotlin.jvm.internal.k.f(stream, "stream");
        if ((obj instanceof Boolean) || (obj instanceof byte[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof List) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Map) || (obj instanceof String) || (obj instanceof EnumC1327q) || (obj instanceof EnumC1320j) || (obj instanceof EnumC1332v) || (obj instanceof EnumC1305M) || (obj instanceof EnumC1331u) || obj == null) {
            super.k(stream, obj);
            return;
        }
        boolean z8 = obj instanceof WebResourceRequest;
        Object obj2 = null;
        C4.k kVar = this.f16669e;
        if (z8) {
            kVar.getClass();
            WebResourceRequest webResourceRequest = (WebResourceRequest) obj;
            C1316f c1316f = new C1316f(obj, 0);
            C1313c c1313c = (C1313c) kVar.f1097b;
            if (!c1313c.d(webResourceRequest)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(y7.h.K(Long.valueOf(c1313c.b(webResourceRequest)), webResourceRequest.getUrl().toString(), Boolean.valueOf(webResourceRequest.isForMainFrame()), Boolean.valueOf(webResourceRequest.isRedirect()), Boolean.valueOf(webResourceRequest.hasGesture()), webResourceRequest.getMethod(), webResourceRequest.getRequestHeaders() == null ? Collections.EMPTY_MAP : webResourceRequest.getRequestHeaders()), new C1300H(c1316f, 0));
            }
        } else if (obj instanceof WebResourceResponse) {
            kVar.getClass();
            WebResourceResponse webResourceResponse = (WebResourceResponse) obj;
            C1316f c1316f2 = new C1316f(obj, 25);
            C1313c c1313c2 = (C1313c) kVar.f1097b;
            if (!c1313c2.d(webResourceResponse)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(y7.h.K(Long.valueOf(c1313c2.b(webResourceResponse)), Long.valueOf(webResourceResponse.getStatusCode())), new C1300H(c1316f2, 1));
            }
        } else if (obj instanceof WebResourceError) {
            kVar.getClass();
            WebResourceError webResourceError = (WebResourceError) obj;
            C1316f c1316f3 = new C1316f(obj, 12);
            C1313c c1313c3 = (C1313c) kVar.f1097b;
            if (!c1313c3.d(webResourceError)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebResourceError.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(y7.h.K(Long.valueOf(c1313c3.b(webResourceError)), Long.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription().toString()), new e3.g(c1316f3, 29));
            }
        } else if (obj instanceof X) {
            kVar.getClass();
            X x8 = (X) obj;
            C1316f c1316f4 = new C1316f(obj, 13);
            C1313c c1313c4 = (C1313c) kVar.f1097b;
            if (!c1313c4.d(x8)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewPoint.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(y7.h.K(Long.valueOf(c1313c4.b(x8)), Long.valueOf(x8.f16637a), Long.valueOf(x8.f16638b)), new C1300H(c1316f4, 8));
            }
        } else if (obj instanceof ConsoleMessage) {
            kVar.getClass();
            ConsoleMessage consoleMessage = (ConsoleMessage) obj;
            C1316f c1316f5 = new C1316f(obj, 14);
            C1313c c1313c5 = (C1313c) kVar.f1097b;
            if (!c1313c5.d(consoleMessage)) {
                long b9 = c1313c5.b(consoleMessage);
                long lineNumber = consoleMessage.lineNumber();
                String message = consoleMessage.message();
                int i9 = AbstractC1321k.f16681a[consoleMessage.messageLevel().ordinal()];
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(y7.h.K(Long.valueOf(b9), Long.valueOf(lineNumber), message, i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? EnumC1320j.f16678u : EnumC1320j.f16673c : EnumC1320j.f16674d : EnumC1320j.f16677t : EnumC1320j.f16675e : EnumC1320j.f16676f, consoleMessage.sourceId()), new e3.g(c1316f5, 12));
            }
        } else if (obj instanceof CookieManager) {
            kVar.getClass();
            CookieManager cookieManager = (CookieManager) obj;
            C1316f c1316f6 = new C1316f(obj, 15);
            C1313c c1313c6 = (C1313c) kVar.f1097b;
            if (!c1313c6.d(cookieManager)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.CookieManager.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c6.b(cookieManager))), new e3.g(c1316f6, 13));
            }
        } else if (obj instanceof WebView) {
            kVar.getClass();
            WebView webView = (WebView) obj;
            C1316f c1316f7 = new C1316f(obj, 16);
            C1313c c1313c7 = (C1313c) kVar.f1097b;
            if (!c1313c7.d(webView)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c7.b(webView))), new C1300H(c1316f7, 5));
            }
        } else if (obj instanceof WebSettings) {
            kVar.getClass();
            WebSettings webSettings = (WebSettings) obj;
            C1316f c1316f8 = new C1316f(obj, 17);
            C1313c c1313c8 = (C1313c) kVar.f1097b;
            if (!c1313c8.d(webSettings)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebSettings.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c8.b(webSettings))), new C1300H(c1316f8, 2));
            }
        } else if (obj instanceof C1329s) {
            kVar.getClass();
            if (!((C1313c) kVar.f1097b).d((C1329s) obj)) {
                l("JavaScriptChannel", obj, C1498g.a(p8.a.e(new C1311a("new-instance-error", "Attempting to create a new Dart instance of JavaScriptChannel, but the class has a nonnull callback method.", StringUtils.EMPTY))));
            }
        } else if (obj instanceof WebViewClient) {
            kVar.getClass();
            WebViewClient webViewClient = (WebViewClient) obj;
            C1316f c1316f9 = new C1316f(obj, 11);
            C1313c c1313c9 = (C1313c) kVar.f1097b;
            if (!c1313c9.d(webViewClient)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c9.b(webViewClient))), new C1300H(c1316f9, 6));
            }
        } else if (obj instanceof DownloadListener) {
            kVar.getClass();
            if (!((C1313c) kVar.f1097b).d((DownloadListener) obj)) {
                l("DownloadListener", obj, C1498g.a(p8.a.e(new C1311a("new-instance-error", "Attempting to create a new Dart instance of DownloadListener, but the class has a nonnull callback method.", StringUtils.EMPTY))));
            }
        } else if (obj instanceof C1310S) {
            kVar.getClass();
            if (!((C1313c) kVar.f1097b).d((C1310S) obj)) {
                l("WebChromeClient", obj, C1498g.a(p8.a.e(new C1311a("new-instance-error", "Attempting to create a new Dart instance of WebChromeClient, but the class has a nonnull callback method.", StringUtils.EMPTY))));
            }
        } else if (obj instanceof C1328r) {
            kVar.getClass();
            C1328r c1328r = (C1328r) obj;
            C1316f c1316f10 = new C1316f(obj, 18);
            C1313c c1313c10 = (C1313c) kVar.f1097b;
            if (!c1313c10.d(c1328r)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.FlutterAssetManager.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c10.b(c1328r))), new e3.g(c1316f10, 17));
            }
        } else if (obj instanceof WebStorage) {
            kVar.getClass();
            WebStorage webStorage = (WebStorage) obj;
            C1316f c1316f11 = new C1316f(obj, 19);
            C1313c c1313c11 = (C1313c) kVar.f1097b;
            if (!c1313c11.d(webStorage)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebStorage.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c11.b(webStorage))), new C1300H(c1316f11, 3));
            }
        } else if (obj instanceof WebChromeClient.FileChooserParams) {
            kVar.getClass();
            WebChromeClient.FileChooserParams fileChooserParams = (WebChromeClient.FileChooserParams) obj;
            C1316f c1316f12 = new C1316f(obj, 20);
            C1313c c1313c12 = (C1313c) kVar.f1097b;
            if (!c1313c12.d(fileChooserParams)) {
                long b10 = c1313c12.b(fileChooserParams);
                boolean isCaptureEnabled = fileChooserParams.isCaptureEnabled();
                List asList = Arrays.asList(fileChooserParams.getAcceptTypes());
                int mode = fileChooserParams.getMode();
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.FileChooserParams.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(y7.h.K(Long.valueOf(b10), Boolean.valueOf(isCaptureEnabled), asList, mode != 0 ? mode != 1 ? mode != 3 ? EnumC1327q.f16697f : EnumC1327q.f16696e : EnumC1327q.f16695d : EnumC1327q.f16694c, fileChooserParams.getFilenameHint()), new e3.g(c1316f12, 16));
            }
        } else if (obj instanceof PermissionRequest) {
            kVar.getClass();
            PermissionRequest permissionRequest = (PermissionRequest) obj;
            C1316f c1316f13 = new C1316f(obj, 21);
            C1313c c1313c13 = (C1313c) kVar.f1097b;
            if (!c1313c13.d(permissionRequest)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(y7.h.K(Long.valueOf(c1313c13.b(permissionRequest)), Arrays.asList(permissionRequest.getResources())), new e3.g(c1316f13, 21));
            }
        } else if (obj instanceof WebChromeClient.CustomViewCallback) {
            kVar.getClass();
            WebChromeClient.CustomViewCallback customViewCallback = (WebChromeClient.CustomViewCallback) obj;
            C1316f c1316f14 = new C1316f(obj, 22);
            C1313c c1313c14 = (C1313c) kVar.f1097b;
            if (!c1313c14.d(customViewCallback)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c14.b(customViewCallback))), new e3.g(c1316f14, 14));
            }
        } else if (obj instanceof View) {
            kVar.getClass();
            View view = (View) obj;
            C1316f c1316f15 = new C1316f(obj, 23);
            C1313c c1313c15 = (C1313c) kVar.f1097b;
            if (!c1313c15.d(view)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.View.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c15.b(view))), new e3.g(c1316f15, 28));
            }
        } else if (obj instanceof GeolocationPermissions.Callback) {
            kVar.getClass();
            GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj;
            C1316f c1316f16 = new C1316f(obj, 24);
            C1313c c1313c16 = (C1313c) kVar.f1097b;
            if (!c1313c16.d(callback)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c16.b(callback))), new e3.g(c1316f16, 18));
            }
        } else if (obj instanceof HttpAuthHandler) {
            kVar.getClass();
            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj;
            C1316f c1316f17 = new C1316f(obj, 1);
            C1313c c1313c17 = (C1313c) kVar.f1097b;
            if (!c1313c17.d(httpAuthHandler)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c17.b(httpAuthHandler))), new e3.g(c1316f17, 19));
            }
        } else if (obj instanceof Message) {
            kVar.getClass();
            Message message2 = (Message) obj;
            C1316f c1316f18 = new C1316f(obj, 2);
            C1313c c1313c18 = (C1313c) kVar.f1097b;
            if (!c1313c18.d(message2)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c18.b(message2))), new e3.g(c1316f18, 9));
            }
        } else if (obj instanceof ClientCertRequest) {
            kVar.getClass();
            ClientCertRequest clientCertRequest = (ClientCertRequest) obj;
            C1316f c1316f19 = new C1316f(obj, 3);
            C1313c c1313c19 = (C1313c) kVar.f1097b;
            if (!c1313c19.d(clientCertRequest)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.ClientCertRequest.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c19.b(clientCertRequest))), new e3.g(c1316f19, 11));
            }
        } else if (obj instanceof PrivateKey) {
            kVar.getClass();
            PrivateKey privateKey = (PrivateKey) obj;
            C1316f c1316f20 = new C1316f(obj, 4);
            C1313c c1313c20 = (C1313c) kVar.f1097b;
            if (!c1313c20.d(privateKey)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c20.b(privateKey))), new e3.g(c1316f20, 22));
            }
        } else if (obj instanceof X509Certificate) {
            kVar.getClass();
            X509Certificate x509Certificate = (X509Certificate) obj;
            C1316f c1316f21 = new C1316f(obj, 5);
            C1313c c1313c21 = (C1313c) kVar.f1097b;
            if (!c1313c21.d(x509Certificate)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.X509Certificate.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c21.b(x509Certificate))), new C1300H(c1316f21, 9));
            }
        } else if (obj instanceof SslErrorHandler) {
            kVar.getClass();
            SslErrorHandler sslErrorHandler = (SslErrorHandler) obj;
            C1316f c1316f22 = new C1316f(obj, 6);
            C1313c c1313c22 = (C1313c) kVar.f1097b;
            if (!c1313c22.d(sslErrorHandler)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c22.b(sslErrorHandler))), new e3.g(c1316f22, 27));
            }
        } else if (obj instanceof SslError) {
            kVar.getClass();
            SslError sslError = (SslError) obj;
            C1316f c1316f23 = new C1316f(obj, 7);
            C1313c c1313c23 = (C1313c) kVar.f1097b;
            if (!c1313c23.d(sslError)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.SslError.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(y7.h.K(Long.valueOf(c1313c23.b(sslError)), sslError.getCertificate(), sslError.getUrl()), new e3.g(c1316f23, 25));
            }
        } else if (obj instanceof SslCertificate.DName) {
            kVar.getClass();
            SslCertificate.DName dName = (SslCertificate.DName) obj;
            C1316f c1316f24 = new C1316f(obj, 8);
            C1313c c1313c24 = (C1313c) kVar.f1097b;
            if (!c1313c24.d(dName)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c24.b(dName))), new e3.g(c1316f24, 24));
            }
        } else if (obj instanceof SslCertificate) {
            kVar.getClass();
            SslCertificate sslCertificate = (SslCertificate) obj;
            C1316f c1316f25 = new C1316f(obj, 9);
            C1313c c1313c25 = (C1313c) kVar.f1097b;
            if (!c1313c25.d(sslCertificate)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c25.b(sslCertificate))), new e3.g(c1316f25, 23));
            }
        } else if (obj instanceof Certificate) {
            kVar.getClass();
            Certificate certificate = (Certificate) obj;
            C1316f c1316f26 = new C1316f(obj, 10);
            C1313c c1313c26 = (C1313c) kVar.f1097b;
            if (!c1313c26.d(certificate)) {
                new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.Certificate.pigeon_newInstance", (Object) kVar.n(), obj2, 16).E(AbstractC1198l.m(Long.valueOf(c1313c26.b(certificate))), new e3.g(c1316f26, 10));
            }
        }
        if (!((C1313c) kVar.f1097b).d(obj)) {
            throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass().getName() + "'");
        }
        stream.write(128);
        C1313c c1313c27 = (C1313c) kVar.f1097b;
        c1313c27.f();
        Long l = (Long) c1313c27.f16653b.get(new C1312b(obj));
        if (l != null) {
            c1313c27.f16655d.put(l, obj);
        }
        k(stream, l);
    }
}
