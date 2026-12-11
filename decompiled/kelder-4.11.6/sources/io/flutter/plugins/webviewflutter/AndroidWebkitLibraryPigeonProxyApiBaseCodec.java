package io.flutter.plugins.webviewflutter;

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
import io.flutter.Build;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class AndroidWebkitLibraryPigeonProxyApiBaseCodec extends AndroidWebkitLibraryPigeonCodec {
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar registrar;

    public AndroidWebkitLibraryPigeonProxyApiBaseCodec(AndroidWebkitLibraryPigeonProxyApiRegistrar registrar) {
        kotlin.jvm.internal.l.f(registrar, "registrar");
        this.registrar = registrar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$0(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebResourceRequest", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$1(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebResourceResponse", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$10(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebViewClient", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$11(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("DownloadListener", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$12(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebChromeClient", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$13(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("FlutterAssetManager", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$14(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebStorage", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$15(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("FileChooserParams", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$16(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("PermissionRequest", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$17(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("CustomViewCallback", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$18(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("View", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$19(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("GeolocationPermissionsCallback", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$2(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebResourceError", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$20(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("HttpAuthHandler", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$21(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("AndroidMessage", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$22(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("ClientCertRequest", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$23(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("PrivateKey", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$24(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("X509Certificate", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$25(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("SslErrorHandler", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$26(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("SslError", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$27(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("SslCertificateDName", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$28(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("SslCertificate", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$29(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("Certificate", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    private static final F4.p writeValue$lambda$3(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebResourceErrorCompat", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    private static final F4.p writeValue$lambda$30(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebSettingsCompat", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    private static final F4.p writeValue$lambda$31(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebViewFeature", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$4(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebViewPoint", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$5(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("ConsoleMessage", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$6(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("CookieManager", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$7(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebView", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$8(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("WebSettings", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p writeValue$lambda$9(Object obj, F4.j jVar) {
        Object obj2 = jVar.f1649S;
        if (obj2 instanceof F4.i) {
            writeValue$logNewInstanceFailure("JavaScriptChannel", obj, F4.j.a(obj2));
        }
        return F4.p.f1660a;
    }

    private static final void writeValue$logNewInstanceFailure(String str, Object obj, Throwable th) {
        Log.w("PigeonProxyApiBaseCodec", "Failed to create new Dart proxy instance of " + str + ": " + obj + ". " + th);
    }

    public final AndroidWebkitLibraryPigeonProxyApiRegistrar getRegistrar() {
        return this.registrar;
    }

    @Override // io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonCodec, io.flutter.plugin.common.StandardMessageCodec
    public Object readValueOfType(byte b2, ByteBuffer buffer) {
        kotlin.jvm.internal.l.f(buffer, "buffer");
        if (b2 != Byte.MIN_VALUE) {
            return super.readValueOfType(b2, buffer);
        }
        Object readValue = readValue(buffer);
        kotlin.jvm.internal.l.d(readValue, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) readValue).longValue();
        Object androidWebkitLibraryPigeonInstanceManager = this.registrar.getInstanceManager().getInstance(longValue);
        if (androidWebkitLibraryPigeonInstanceManager == null) {
            Log.e("PigeonProxyApiBaseCodec", "Failed to find instance with identifier: " + longValue);
        }
        return androidWebkitLibraryPigeonInstanceManager;
    }

    @Override // io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonCodec, io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(ByteArrayOutputStream stream, final Object obj) {
        kotlin.jvm.internal.l.f(stream, "stream");
        if ((obj instanceof Boolean) || (obj instanceof byte[]) || (obj instanceof Double) || (obj instanceof double[]) || (obj instanceof float[]) || (obj instanceof Integer) || (obj instanceof int[]) || (obj instanceof List) || (obj instanceof Long) || (obj instanceof long[]) || (obj instanceof Map) || (obj instanceof String) || (obj instanceof FileChooserMode) || (obj instanceof ConsoleMessageLevel) || (obj instanceof OverScrollMode) || (obj instanceof SslErrorType) || (obj instanceof MixedContentMode) || (obj instanceof WindowInsetsType) || obj == null) {
            super.writeValue(stream, obj);
            return;
        }
        if (obj instanceof WebResourceRequest) {
            final int i5 = 0;
            this.registrar.getPigeonApiWebResourceRequest().pigeon_newInstance((WebResourceRequest) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i5) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebResourceResponse) {
            final int i6 = 2;
            this.registrar.getPigeonApiWebResourceResponse().pigeon_newInstance((WebResourceResponse) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i6) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebResourceError) {
            final int i7 = 14;
            this.registrar.getPigeonApiWebResourceError().pigeon_newInstance((WebResourceError) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i7) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebViewPoint) {
            final int i8 = 15;
            this.registrar.getPigeonApiWebViewPoint().pigeon_newInstance((WebViewPoint) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i8) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof ConsoleMessage) {
            final int i9 = 16;
            this.registrar.getPigeonApiConsoleMessage().pigeon_newInstance((ConsoleMessage) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i9) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof CookieManager) {
            final int i10 = 17;
            this.registrar.getPigeonApiCookieManager().pigeon_newInstance((CookieManager) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i10) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebView) {
            final int i11 = 18;
            this.registrar.getPigeonApiWebView().pigeon_newInstance((WebView) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i11) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebSettings) {
            final int i12 = 19;
            this.registrar.getPigeonApiWebSettings().pigeon_newInstance((WebSettings) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i12) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof JavaScriptChannel) {
            final int i13 = 20;
            this.registrar.getPigeonApiJavaScriptChannel().pigeon_newInstance((JavaScriptChannel) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i13) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebViewClient) {
            final int i14 = 11;
            this.registrar.getPigeonApiWebViewClient().pigeon_newInstance((WebViewClient) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i14) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof DownloadListener) {
            final int i15 = 21;
            this.registrar.getPigeonApiDownloadListener().pigeon_newInstance((DownloadListener) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i15) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebChromeClientProxyApi.WebChromeClientImpl) {
            final int i16 = 22;
            this.registrar.getPigeonApiWebChromeClient().pigeon_newInstance((WebChromeClientProxyApi.WebChromeClientImpl) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i16) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof FlutterAssetManager) {
            final int i17 = 23;
            this.registrar.getPigeonApiFlutterAssetManager().pigeon_newInstance((FlutterAssetManager) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i17) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebStorage) {
            final int i18 = 24;
            this.registrar.getPigeonApiWebStorage().pigeon_newInstance((WebStorage) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i18) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebChromeClient.FileChooserParams) {
            final int i19 = 25;
            this.registrar.getPigeonApiFileChooserParams().pigeon_newInstance((WebChromeClient.FileChooserParams) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i19) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof PermissionRequest) {
            final int i20 = 26;
            this.registrar.getPigeonApiPermissionRequest().pigeon_newInstance((PermissionRequest) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i20) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof WebChromeClient.CustomViewCallback) {
            final int i21 = 27;
            this.registrar.getPigeonApiCustomViewCallback().pigeon_newInstance((WebChromeClient.CustomViewCallback) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i21) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof View) {
            final int i22 = 28;
            this.registrar.getPigeonApiView().pigeon_newInstance((View) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i22) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof GeolocationPermissions.Callback) {
            final int i23 = 1;
            this.registrar.getPigeonApiGeolocationPermissionsCallback().pigeon_newInstance((GeolocationPermissions.Callback) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i23) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof HttpAuthHandler) {
            final int i24 = 3;
            this.registrar.getPigeonApiHttpAuthHandler().pigeon_newInstance((HttpAuthHandler) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i24) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof Message) {
            final int i25 = 4;
            this.registrar.getPigeonApiAndroidMessage().pigeon_newInstance((Message) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i25) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof ClientCertRequest) {
            final int i26 = 5;
            this.registrar.getPigeonApiClientCertRequest().pigeon_newInstance((ClientCertRequest) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i26) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof PrivateKey) {
            final int i27 = 6;
            this.registrar.getPigeonApiPrivateKey().pigeon_newInstance((PrivateKey) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i27) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof X509Certificate) {
            final int i28 = 7;
            this.registrar.getPigeonApiX509Certificate().pigeon_newInstance((X509Certificate) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i28) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof SslErrorHandler) {
            final int i29 = 8;
            this.registrar.getPigeonApiSslErrorHandler().pigeon_newInstance((SslErrorHandler) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i29) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof SslError) {
            final int i30 = 9;
            this.registrar.getPigeonApiSslError().pigeon_newInstance((SslError) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i30) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof SslCertificate.DName) {
            final int i31 = 10;
            this.registrar.getPigeonApiSslCertificateDName().pigeon_newInstance((SslCertificate.DName) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i31) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof SslCertificate) {
            final int i32 = 12;
            this.registrar.getPigeonApiSslCertificate().pigeon_newInstance((SslCertificate) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i32) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        } else if (obj instanceof Certificate) {
            final int i33 = 13;
            this.registrar.getPigeonApiCertificate().pigeon_newInstance((Certificate) obj, new R4.l() { // from class: io.flutter.plugins.webviewflutter.e
                @Override // R4.l
                public final Object invoke(Object obj2) {
                    F4.p writeValue$lambda$0;
                    F4.p writeValue$lambda$19;
                    F4.p writeValue$lambda$1;
                    F4.p writeValue$lambda$20;
                    F4.p writeValue$lambda$21;
                    F4.p writeValue$lambda$22;
                    F4.p writeValue$lambda$23;
                    F4.p writeValue$lambda$24;
                    F4.p writeValue$lambda$25;
                    F4.p writeValue$lambda$26;
                    F4.p writeValue$lambda$27;
                    F4.p writeValue$lambda$10;
                    F4.p writeValue$lambda$28;
                    F4.p writeValue$lambda$29;
                    F4.p writeValue$lambda$2;
                    F4.p writeValue$lambda$4;
                    F4.p writeValue$lambda$5;
                    F4.p writeValue$lambda$6;
                    F4.p writeValue$lambda$7;
                    F4.p writeValue$lambda$8;
                    F4.p writeValue$lambda$9;
                    F4.p writeValue$lambda$11;
                    F4.p writeValue$lambda$12;
                    F4.p writeValue$lambda$13;
                    F4.p writeValue$lambda$14;
                    F4.p writeValue$lambda$15;
                    F4.p writeValue$lambda$16;
                    F4.p writeValue$lambda$17;
                    F4.p writeValue$lambda$18;
                    switch (i33) {
                        case 0:
                            writeValue$lambda$0 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$0(obj, (F4.j) obj2);
                            return writeValue$lambda$0;
                        case 1:
                            writeValue$lambda$19 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(obj, (F4.j) obj2);
                            return writeValue$lambda$19;
                        case 2:
                            writeValue$lambda$1 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(obj, (F4.j) obj2);
                            return writeValue$lambda$1;
                        case 3:
                            writeValue$lambda$20 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$20(obj, (F4.j) obj2);
                            return writeValue$lambda$20;
                        case 4:
                            writeValue$lambda$21 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(obj, (F4.j) obj2);
                            return writeValue$lambda$21;
                        case 5:
                            writeValue$lambda$22 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(obj, (F4.j) obj2);
                            return writeValue$lambda$22;
                        case 6:
                            writeValue$lambda$23 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$23(obj, (F4.j) obj2);
                            return writeValue$lambda$23;
                        case 7:
                            writeValue$lambda$24 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(obj, (F4.j) obj2);
                            return writeValue$lambda$24;
                        case 8:
                            writeValue$lambda$25 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(obj, (F4.j) obj2);
                            return writeValue$lambda$25;
                        case 9:
                            writeValue$lambda$26 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$26(obj, (F4.j) obj2);
                            return writeValue$lambda$26;
                        case 10:
                            writeValue$lambda$27 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(obj, (F4.j) obj2);
                            return writeValue$lambda$27;
                        case 11:
                            writeValue$lambda$10 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(obj, (F4.j) obj2);
                            return writeValue$lambda$10;
                        case 12:
                            writeValue$lambda$28 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$28(obj, (F4.j) obj2);
                            return writeValue$lambda$28;
                        case 13:
                            writeValue$lambda$29 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(obj, (F4.j) obj2);
                            return writeValue$lambda$29;
                        case 14:
                            writeValue$lambda$2 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(obj, (F4.j) obj2);
                            return writeValue$lambda$2;
                        case 15:
                            writeValue$lambda$4 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$4(obj, (F4.j) obj2);
                            return writeValue$lambda$4;
                        case 16:
                            writeValue$lambda$5 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(obj, (F4.j) obj2);
                            return writeValue$lambda$5;
                        case 17:
                            writeValue$lambda$6 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(obj, (F4.j) obj2);
                            return writeValue$lambda$6;
                        case IWLAN_VALUE:
                            writeValue$lambda$7 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$7(obj, (F4.j) obj2);
                            return writeValue$lambda$7;
                        case LTE_CA_VALUE:
                            writeValue$lambda$8 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(obj, (F4.j) obj2);
                            return writeValue$lambda$8;
                        case 20:
                            writeValue$lambda$9 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$9(obj, (F4.j) obj2);
                            return writeValue$lambda$9;
                        case Build.API_LEVELS.API_21 /* 21 */:
                            writeValue$lambda$11 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(obj, (F4.j) obj2);
                            return writeValue$lambda$11;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            writeValue$lambda$12 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(obj, (F4.j) obj2);
                            return writeValue$lambda$12;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            writeValue$lambda$13 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(obj, (F4.j) obj2);
                            return writeValue$lambda$13;
                        case 24:
                            writeValue$lambda$14 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$14(obj, (F4.j) obj2);
                            return writeValue$lambda$14;
                        case 25:
                            writeValue$lambda$15 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(obj, (F4.j) obj2);
                            return writeValue$lambda$15;
                        case Build.API_LEVELS.API_26 /* 26 */:
                            writeValue$lambda$16 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(obj, (F4.j) obj2);
                            return writeValue$lambda$16;
                        case Build.API_LEVELS.API_27 /* 27 */:
                            writeValue$lambda$17 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$17(obj, (F4.j) obj2);
                            return writeValue$lambda$17;
                        default:
                            writeValue$lambda$18 = AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(obj, (F4.j) obj2);
                            return writeValue$lambda$18;
                    }
                }
            });
        }
        if (this.registrar.getInstanceManager().containsInstance(obj)) {
            stream.write(128);
            writeValue(stream, this.registrar.getInstanceManager().getIdentifierForStrongReference(obj));
            return;
        }
        throw new IllegalArgumentException("Unsupported value: '" + obj + "' of type '" + obj.getClass().getName() + "'");
    }
}
