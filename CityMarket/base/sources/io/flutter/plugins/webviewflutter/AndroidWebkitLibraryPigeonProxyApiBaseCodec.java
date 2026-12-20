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
import com.medallia.digital.mobilesdk.S0;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidWebkitLibrary.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonProxyApiBaseCodec;", "Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonCodec;", "registrar", "Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonProxyApiRegistrar;", "<init>", "(Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonProxyApiRegistrar;)V", "getRegistrar", "()Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonProxyApiRegistrar;", "readValueOfType", "", S0.f24292a, "", "buffer", "Ljava/nio/ByteBuffer;", "writeValue", "", "stream", "Ljava/io/ByteArrayOutputStream;", "value", "webview_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class AndroidWebkitLibraryPigeonProxyApiBaseCodec extends AndroidWebkitLibraryPigeonCodec {

    @NotNull
    private final AndroidWebkitLibraryPigeonProxyApiRegistrar registrar;

    public AndroidWebkitLibraryPigeonProxyApiBaseCodec(@NotNull AndroidWebkitLibraryPigeonProxyApiRegistrar registrar) {
        Intrinsics.checkNotNullParameter(registrar, "registrar");
        this.registrar = registrar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$0(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebResourceRequest", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$1(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebResourceResponse", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$10(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebViewClient", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$11(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("DownloadListener", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$12(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebChromeClient", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$13(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("FlutterAssetManager", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$14(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebStorage", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$15(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("FileChooserParams", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$16(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("PermissionRequest", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$17(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("CustomViewCallback", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$18(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("View", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$19(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("GeolocationPermissionsCallback", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$2(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebResourceError", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$20(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("HttpAuthHandler", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$21(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("AndroidMessage", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$22(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("ClientCertRequest", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$23(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("PrivateKey", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$24(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("X509Certificate", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$25(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("SslErrorHandler", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$26(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("SslError", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$27(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("SslCertificateDName", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$28(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("SslCertificate", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$29(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("Certificate", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$3(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebResourceErrorCompat", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$30(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebSettingsCompat", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$31(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebViewFeature", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$4(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebViewPoint", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$5(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("ConsoleMessage", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$6(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("CookieManager", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$7(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebView", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$8(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("WebSettings", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeValue$lambda$9(Object obj, Result result) {
        Object obj2 = result.f10351a;
        if (obj2 instanceof Result.b) {
            writeValue$logNewInstanceFailure("JavaScriptChannel", obj, Result.b(obj2));
        }
        return Unit.f31176a;
    }

    private static final void writeValue$logNewInstanceFailure(String str, Object obj, Throwable th) {
        Log.w("PigeonProxyApiBaseCodec", "Failed to create new Dart proxy instance of " + str + ": " + obj + ". " + th);
    }

    @NotNull
    public final AndroidWebkitLibraryPigeonProxyApiRegistrar getRegistrar() {
        return this.registrar;
    }

    @Override // io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonCodec, io.flutter.plugin.common.StandardMessageCodec
    @Nullable
    public Object readValueOfType(byte type, @NotNull ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (type != -128) {
            return super.readValueOfType(type, buffer);
        }
        Object value = readValue(buffer);
        Intrinsics.d(value, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) value).longValue();
        Object androidWebkitLibraryPigeonInstanceManager = this.registrar.getInstanceManager().getInstance(jLongValue);
        if (androidWebkitLibraryPigeonInstanceManager == null) {
            Log.e("PigeonProxyApiBaseCodec", "Failed to find instance with identifier: " + jLongValue);
        }
        return androidWebkitLibraryPigeonInstanceManager;
    }

    @Override // io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonCodec, io.flutter.plugin.common.StandardMessageCodec
    public void writeValue(@NotNull ByteArrayOutputStream stream, @Nullable final Object value) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        if ((value instanceof Boolean) || (value instanceof byte[]) || (value instanceof Double) || (value instanceof double[]) || (value instanceof float[]) || (value instanceof Integer) || (value instanceof int[]) || (value instanceof List) || (value instanceof Long) || (value instanceof long[]) || (value instanceof Map) || (value instanceof String) || (value instanceof FileChooserMode) || (value instanceof ConsoleMessageLevel) || (value instanceof OverScrollMode) || (value instanceof SslErrorType) || (value instanceof MixedContentMode) || value == null) {
            super.writeValue(stream, value);
            return;
        }
        if (value instanceof WebResourceRequest) {
            this.registrar.getPigeonApiWebResourceRequest().pigeon_newInstance((WebResourceRequest) value, new C2883f(value, 0));
        } else if (value instanceof WebResourceResponse) {
            final int i10 = 0;
            this.registrar.getPigeonApiWebResourceResponse().pigeon_newInstance((WebResourceResponse) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i10) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof WebResourceError) {
            final int i11 = 4;
            this.registrar.getPigeonApiWebResourceError().pigeon_newInstance((WebResourceError) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i11) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof B1.a) {
            final int i12 = 5;
            this.registrar.getPigeonApiWebResourceErrorCompat().pigeon_newInstance((B1.a) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i12) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof WebViewPoint) {
            this.registrar.getPigeonApiWebViewPoint().pigeon_newInstance((WebViewPoint) value, new C2883f(value, 6));
        } else if (value instanceof ConsoleMessage) {
            final int i13 = 6;
            this.registrar.getPigeonApiConsoleMessage().pigeon_newInstance((ConsoleMessage) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i13) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof CookieManager) {
            final int i14 = 6;
            this.registrar.getPigeonApiCookieManager().pigeon_newInstance((CookieManager) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i14) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof WebView) {
            this.registrar.getPigeonApiWebView().pigeon_newInstance((WebView) value, new C2883f(value, 7));
        } else if (value instanceof WebSettings) {
            final int i15 = 7;
            this.registrar.getPigeonApiWebSettings().pigeon_newInstance((WebSettings) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i15) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof JavaScriptChannel) {
            this.registrar.getPigeonApiJavaScriptChannel().pigeon_newInstance((JavaScriptChannel) value, new C2883f(value, 8));
        } else if (value instanceof WebViewClient) {
            final int i16 = 3;
            this.registrar.getPigeonApiWebViewClient().pigeon_newInstance((WebViewClient) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i16) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof DownloadListener) {
            final int i17 = 7;
            this.registrar.getPigeonApiDownloadListener().pigeon_newInstance((DownloadListener) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i17) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof WebChromeClientProxyApi.WebChromeClientImpl) {
            final int i18 = 8;
            this.registrar.getPigeonApiWebChromeClient().pigeon_newInstance((WebChromeClientProxyApi.WebChromeClientImpl) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i18) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof FlutterAssetManager) {
            final int i19 = 8;
            this.registrar.getPigeonApiFlutterAssetManager().pigeon_newInstance((FlutterAssetManager) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i19) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof WebStorage) {
            this.registrar.getPigeonApiWebStorage().pigeon_newInstance((WebStorage) value, new C2883f(value, 9));
        } else if (value instanceof WebChromeClient.FileChooserParams) {
            final int i20 = 9;
            this.registrar.getPigeonApiFileChooserParams().pigeon_newInstance((WebChromeClient.FileChooserParams) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i20) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof PermissionRequest) {
            final int i21 = 9;
            this.registrar.getPigeonApiPermissionRequest().pigeon_newInstance((PermissionRequest) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i21) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof WebChromeClient.CustomViewCallback) {
            this.registrar.getPigeonApiCustomViewCallback().pigeon_newInstance((WebChromeClient.CustomViewCallback) value, new C2883f(value, 10));
        } else if (value instanceof View) {
            final int i22 = 10;
            this.registrar.getPigeonApiView().pigeon_newInstance((View) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i22) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof GeolocationPermissions.Callback) {
            final int i23 = 0;
            this.registrar.getPigeonApiGeolocationPermissionsCallback().pigeon_newInstance((GeolocationPermissions.Callback) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i23) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof HttpAuthHandler) {
            this.registrar.getPigeonApiHttpAuthHandler().pigeon_newInstance((HttpAuthHandler) value, new C2883f(value, 1));
        } else if (value instanceof Message) {
            final int i24 = 1;
            this.registrar.getPigeonApiAndroidMessage().pigeon_newInstance((Message) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i24) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof ClientCertRequest) {
            final int i25 = 1;
            this.registrar.getPigeonApiClientCertRequest().pigeon_newInstance((ClientCertRequest) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i25) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof PrivateKey) {
            this.registrar.getPigeonApiPrivateKey().pigeon_newInstance((PrivateKey) value, new C2883f(value, 2));
        } else if (value instanceof X509Certificate) {
            final int i26 = 2;
            this.registrar.getPigeonApiX509Certificate().pigeon_newInstance((X509Certificate) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i26) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof SslErrorHandler) {
            final int i27 = 2;
            this.registrar.getPigeonApiSslErrorHandler().pigeon_newInstance((SslErrorHandler) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.h
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i27) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$1(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$22(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$25(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$10(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$2(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$3(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$6(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$8(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$13(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$16(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof SslError) {
            this.registrar.getPigeonApiSslError().pigeon_newInstance((SslError) value, new C2883f(value, 3));
        } else if (value instanceof SslCertificate.DName) {
            final int i28 = 3;
            this.registrar.getPigeonApiSslCertificateDName().pigeon_newInstance((SslCertificate.DName) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i28) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof SslCertificate) {
            this.registrar.getPigeonApiSslCertificate().pigeon_newInstance((SslCertificate) value, new C2883f(value, 4));
        } else if (value instanceof Certificate) {
            final int i29 = 4;
            this.registrar.getPigeonApiCertificate().pigeon_newInstance((Certificate) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i29) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        } else if (value instanceof B1.b) {
            this.registrar.getPigeonApiWebSettingsCompat().pigeon_newInstance((B1.b) value, new C2883f(value, 5));
        } else if (value instanceof B1.d) {
            final int i30 = 5;
            this.registrar.getPigeonApiWebViewFeature().pigeon_newInstance((B1.d) value, new Function1() { // from class: io.flutter.plugins.webviewflutter.g
                @Override // p174kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i30) {
                        case 0:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$19(value, (Result) obj);
                        case 1:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$21(value, (Result) obj);
                        case 2:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$24(value, (Result) obj);
                        case 3:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$27(value, (Result) obj);
                        case 4:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$29(value, (Result) obj);
                        case 5:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$31(value, (Result) obj);
                        case 6:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$5(value, (Result) obj);
                        case 7:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$11(value, (Result) obj);
                        case 8:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$12(value, (Result) obj);
                        case 9:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$15(value, (Result) obj);
                        default:
                            return AndroidWebkitLibraryPigeonProxyApiBaseCodec.writeValue$lambda$18(value, (Result) obj);
                    }
                }
            });
        }
        if (this.registrar.getInstanceManager().containsInstance(value)) {
            stream.write(128);
            writeValue(stream, this.registrar.getInstanceManager().getIdentifierForStrongReference(value));
            return;
        }
        throw new IllegalArgumentException("Unsupported value: '" + value + "' of type '" + value.getClass().getName() + "'");
    }
}
