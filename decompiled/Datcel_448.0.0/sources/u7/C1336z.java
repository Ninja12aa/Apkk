package u7;

import android.net.http.SslError;
import android.util.Log;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.List;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import p7.C1073K;
import r2.AbstractC1198l;

/* renamed from: u7.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1336z implements Z6.c, Z6.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16717a;

    public /* synthetic */ C1336z(Object obj, int i9) {
        this.f16717a = i9;
    }

    @Override // Z6.c
    public void h(Object obj) {
        switch (this.f16717a) {
            case 0:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.DownloadListener.onDownloadStart'.", StringUtils.EMPTY);
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() > 1) {
                        Object obj2 = list.get(0);
                        kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj2, (String) obj3, (String) list.get(2)));
                        break;
                    }
                }
                break;
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 15:
            case 16:
            default:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedSslError'.", StringUtils.EMPTY);
                    int i9 = V.f16632c;
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        int i10 = V.f16632c;
                        break;
                    } else {
                        Object obj4 = list2.get(0);
                        kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj4, (String) obj5, (String) list2.get(2)));
                        int i11 = V.f16632c;
                        break;
                    }
                }
            case 2:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage'.", StringUtils.EMPTY);
                    break;
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj6, (String) obj7, (String) list3.get(2)));
                        break;
                    }
                }
                break;
            case 8:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView'.", StringUtils.EMPTY);
                    int i12 = C1310S.f16617h;
                    break;
                } else {
                    List list4 = (List) obj;
                    if (list4.size() <= 1) {
                        int i13 = C1310S.f16617h;
                        break;
                    } else {
                        Object obj8 = list4.get(0);
                        kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list4.get(1);
                        kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj8, (String) obj9, (String) list4.get(2)));
                        int i14 = C1310S.f16617h;
                        break;
                    }
                }
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged'.", StringUtils.EMPTY);
                    int i15 = C1310S.f16617h;
                    break;
                } else {
                    List list5 = (List) obj;
                    if (list5.size() <= 1) {
                        int i16 = C1310S.f16617h;
                        break;
                    } else {
                        Object obj10 = list5.get(0);
                        kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                        Object obj11 = list5.get(1);
                        kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj10, (String) obj11, (String) list5.get(2)));
                        int i17 = C1310S.f16617h;
                        break;
                    }
                }
            case 10:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest'.", StringUtils.EMPTY);
                    int i18 = C1310S.f16617h;
                    break;
                } else {
                    List list6 = (List) obj;
                    if (list6.size() <= 1) {
                        int i19 = C1310S.f16617h;
                        break;
                    } else {
                        Object obj12 = list6.get(0);
                        kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                        Object obj13 = list6.get(1);
                        kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj12, (String) obj13, (String) list6.get(2)));
                        int i20 = C1310S.f16617h;
                        break;
                    }
                }
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView'.", StringUtils.EMPTY);
                    int i21 = C1310S.f16617h;
                    break;
                } else {
                    List list7 = (List) obj;
                    if (list7.size() <= 1) {
                        int i22 = C1310S.f16617h;
                        break;
                    } else {
                        Object obj14 = list7.get(0);
                        kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                        Object obj15 = list7.get(1);
                        kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj14, (String) obj15, (String) list7.get(2)));
                        int i23 = C1310S.f16617h;
                        break;
                    }
                }
            case 12:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage'.", StringUtils.EMPTY);
                    int i24 = C1310S.f16617h;
                    break;
                } else {
                    List list8 = (List) obj;
                    if (list8.size() <= 1) {
                        int i25 = C1310S.f16617h;
                        break;
                    } else {
                        Object obj16 = list8.get(0);
                        kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                        Object obj17 = list8.get(1);
                        kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj16, (String) obj17, (String) list8.get(2)));
                        int i26 = C1310S.f16617h;
                        break;
                    }
                }
            case 13:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt'.", StringUtils.EMPTY);
                    int i27 = C1310S.f16617h;
                    break;
                } else {
                    List list9 = (List) obj;
                    if (list9.size() <= 1) {
                        int i28 = C1310S.f16617h;
                        break;
                    } else {
                        Object obj18 = list9.get(0);
                        kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type kotlin.String");
                        Object obj19 = list9.get(1);
                        kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj18, (String) obj19, (String) list9.get(2)));
                        int i29 = C1310S.f16617h;
                        break;
                    }
                }
            case 14:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt'.", StringUtils.EMPTY);
                    int i30 = C1310S.f16617h;
                    break;
                } else {
                    List list10 = (List) obj;
                    if (list10.size() <= 1) {
                        int i31 = C1310S.f16617h;
                        break;
                    } else {
                        Object obj20 = list10.get(0);
                        kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type kotlin.String");
                        Object obj21 = list10.get(1);
                        kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj20, (String) obj21, (String) list10.get(2)));
                        int i32 = C1310S.f16617h;
                        break;
                    }
                }
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebView.onScrollChanged'.", StringUtils.EMPTY);
                    int i33 = Z.f16644d;
                    break;
                } else {
                    List list11 = (List) obj;
                    if (list11.size() <= 1) {
                        int i34 = Z.f16644d;
                        break;
                    } else {
                        Object obj22 = list11.get(0);
                        kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type kotlin.String");
                        Object obj23 = list11.get(1);
                        kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj22, (String) obj23, (String) list11.get(2)));
                        int i35 = Z.f16644d;
                        break;
                    }
                }
            case 18:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpError'.", StringUtils.EMPTY);
                    int i36 = V.f16632c;
                    break;
                } else {
                    List list12 = (List) obj;
                    if (list12.size() <= 1) {
                        int i37 = V.f16632c;
                        break;
                    } else {
                        Object obj24 = list12.get(0);
                        kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type kotlin.String");
                        Object obj25 = list12.get(1);
                        kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj24, (String) obj25, (String) list12.get(2)));
                        int i38 = V.f16632c;
                        break;
                    }
                }
            case 19:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource'.", StringUtils.EMPTY);
                    int i39 = V.f16632c;
                    break;
                } else {
                    List list13 = (List) obj;
                    if (list13.size() <= 1) {
                        int i40 = V.f16632c;
                        break;
                    } else {
                        Object obj26 = list13.get(0);
                        kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                        Object obj27 = list13.get(1);
                        kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj26, (String) obj27, (String) list13.get(2)));
                        int i41 = V.f16632c;
                        break;
                    }
                }
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedLoginRequest'.", StringUtils.EMPTY);
                    int i42 = V.f16632c;
                    break;
                } else {
                    List list14 = (List) obj;
                    if (list14.size() <= 1) {
                        int i43 = V.f16632c;
                        break;
                    } else {
                        Object obj28 = list14.get(0);
                        kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type kotlin.String");
                        Object obj29 = list14.get(1);
                        kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj28, (String) obj29, (String) list14.get(2)));
                        int i44 = V.f16632c;
                        break;
                    }
                }
            case 21:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted'.", StringUtils.EMPTY);
                    int i45 = V.f16632c;
                    break;
                } else {
                    List list15 = (List) obj;
                    if (list15.size() <= 1) {
                        int i46 = V.f16632c;
                        break;
                    } else {
                        Object obj30 = list15.get(0);
                        kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.String");
                        Object obj31 = list15.get(1);
                        kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj30, (String) obj31, (String) list15.get(2)));
                        int i47 = V.f16632c;
                        break;
                    }
                }
            case 22:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest'.", StringUtils.EMPTY);
                    int i48 = V.f16632c;
                    break;
                } else {
                    List list16 = (List) obj;
                    if (list16.size() <= 1) {
                        int i49 = V.f16632c;
                        break;
                    } else {
                        Object obj32 = list16.get(0);
                        kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                        Object obj33 = list16.get(1);
                        kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj32, (String) obj33, (String) list16.get(2)));
                        int i50 = V.f16632c;
                        break;
                    }
                }
            case 23:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading'.", StringUtils.EMPTY);
                    int i51 = V.f16632c;
                    break;
                } else {
                    List list17 = (List) obj;
                    if (list17.size() <= 1) {
                        int i52 = V.f16632c;
                        break;
                    } else {
                        Object obj34 = list17.get(0);
                        kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.String");
                        Object obj35 = list17.get(1);
                        kotlin.jvm.internal.k.d(obj35, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj34, (String) obj35, (String) list17.get(2)));
                        int i53 = V.f16632c;
                        break;
                    }
                }
            case 24:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible'.", StringUtils.EMPTY);
                    int i54 = V.f16632c;
                    break;
                } else {
                    List list18 = (List) obj;
                    if (list18.size() <= 1) {
                        int i55 = V.f16632c;
                        break;
                    } else {
                        Object obj36 = list18.get(0);
                        kotlin.jvm.internal.k.d(obj36, "null cannot be cast to non-null type kotlin.String");
                        Object obj37 = list18.get(1);
                        kotlin.jvm.internal.k.d(obj37, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj36, (String) obj37, (String) list18.get(2)));
                        int i56 = V.f16632c;
                        break;
                    }
                }
            case 25:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedRequestError'.", StringUtils.EMPTY);
                    int i57 = V.f16632c;
                    break;
                } else {
                    List list19 = (List) obj;
                    if (list19.size() <= 1) {
                        int i58 = V.f16632c;
                        break;
                    } else {
                        Object obj38 = list19.get(0);
                        kotlin.jvm.internal.k.d(obj38, "null cannot be cast to non-null type kotlin.String");
                        Object obj39 = list19.get(1);
                        kotlin.jvm.internal.k.d(obj39, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj38, (String) obj39, (String) list19.get(2)));
                        int i59 = V.f16632c;
                        break;
                    }
                }
            case 26:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished'.", StringUtils.EMPTY);
                    int i60 = V.f16632c;
                    break;
                } else {
                    List list20 = (List) obj;
                    if (list20.size() <= 1) {
                        int i61 = V.f16632c;
                        break;
                    } else {
                        Object obj40 = list20.get(0);
                        kotlin.jvm.internal.k.d(obj40, "null cannot be cast to non-null type kotlin.String");
                        Object obj41 = list20.get(1);
                        kotlin.jvm.internal.k.d(obj41, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj40, (String) obj41, (String) list20.get(2)));
                        int i62 = V.f16632c;
                        break;
                    }
                }
            case 27:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedHttpAuthRequest'.", StringUtils.EMPTY);
                    int i63 = V.f16632c;
                    break;
                } else {
                    List list21 = (List) obj;
                    if (list21.size() <= 1) {
                        int i64 = V.f16632c;
                        break;
                    } else {
                        Object obj42 = list21.get(0);
                        kotlin.jvm.internal.k.d(obj42, "null cannot be cast to non-null type kotlin.String");
                        Object obj43 = list21.get(1);
                        kotlin.jvm.internal.k.d(obj43, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj42, (String) obj43, (String) list21.get(2)));
                        int i65 = V.f16632c;
                        break;
                    }
                }
            case 28:
                if (!(obj instanceof List)) {
                    h.e.n("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebViewClient.onFormResubmission'.", StringUtils.EMPTY);
                    int i66 = V.f16632c;
                    break;
                } else {
                    List list22 = (List) obj;
                    if (list22.size() <= 1) {
                        int i67 = V.f16632c;
                        break;
                    } else {
                        Object obj44 = list22.get(0);
                        kotlin.jvm.internal.k.d(obj44, "null cannot be cast to non-null type kotlin.String");
                        Object obj45 = list22.get(1);
                        kotlin.jvm.internal.k.d(obj45, "null cannot be cast to non-null type kotlin.String");
                        p8.a.e(new C1311a((String) obj44, (String) obj45, (String) list22.get(2)));
                        int i68 = V.f16632c;
                        break;
                    }
                }
        }
    }

    @Override // Z6.b
    public void t(Object obj, R2.C c3) {
        List K8;
        List K9;
        List K10;
        List K11;
        List K12;
        List K13;
        List K14;
        List K15;
        switch (this.f16717a) {
            case 1:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type android.webkit.GeolocationPermissions.Callback");
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) obj2;
                Object obj3 = list.get(1);
                kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj3;
                Object obj4 = list.get(2);
                kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue = ((Boolean) obj4).booleanValue();
                Object obj5 = list.get(3);
                kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    callback.invoke(str, booleanValue, ((Boolean) obj5).booleanValue());
                    K8 = AbstractC1198l.m(null);
                } catch (Throwable th) {
                    if (th instanceof C1311a) {
                        C1311a c1311a = th;
                        K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                    } else {
                        K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                    }
                }
                c3.h(K8);
                break;
            case 3:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj6 = list2.get(0);
                kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                PermissionRequest permissionRequest = (PermissionRequest) obj6;
                Object obj7 = list2.get(1);
                kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                try {
                    permissionRequest.grant((String[]) ((List) obj7).toArray(new String[0]));
                    K9 = AbstractC1198l.m(null);
                } catch (Throwable th2) {
                    if (th2 instanceof C1311a) {
                        C1311a c1311a2 = th2;
                        K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                    } else {
                        K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                    }
                }
                c3.h(K9);
                break;
            case 4:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj8 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.PermissionRequest");
                try {
                    ((PermissionRequest) obj8).deny();
                    K10 = AbstractC1198l.m(null);
                } catch (Throwable th3) {
                    if (th3 instanceof C1311a) {
                        C1311a c1311a3 = th3;
                        K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                    } else {
                        K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                    }
                }
                c3.h(K10);
                break;
            case 5:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj9 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type android.net.http.SslError");
                try {
                    int primaryError = ((SslError) obj9).getPrimaryError();
                    K11 = AbstractC1198l.m(primaryError != 0 ? primaryError != 1 ? primaryError != 2 ? primaryError != 3 ? primaryError != 4 ? primaryError != 5 ? EnumC1305M.f16605v : EnumC1305M.f16602f : EnumC1305M.f16599c : EnumC1305M.f16604u : EnumC1305M.f16601e : EnumC1305M.f16600d : EnumC1305M.f16603t);
                } catch (Throwable th4) {
                    if (th4 instanceof C1311a) {
                        C1311a c1311a4 = th4;
                        K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                    } else {
                        K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                    }
                }
                c3.h(K11);
                break;
            case 6:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj10 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj10).cancel();
                    K12 = AbstractC1198l.m(null);
                } catch (Throwable th5) {
                    if (th5 instanceof C1311a) {
                        C1311a c1311a5 = th5;
                        K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                    } else {
                        K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                    }
                }
                c3.h(K12);
                break;
            case 7:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj11 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type android.webkit.SslErrorHandler");
                try {
                    ((SslErrorHandler) obj11).proceed();
                    K13 = AbstractC1198l.m(null);
                } catch (Throwable th6) {
                    if (th6 instanceof C1311a) {
                        C1311a c1311a6 = th6;
                        K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                    } else {
                        K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                    }
                }
                c3.h(K13);
                break;
            case 15:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list3 = (List) obj;
                Object obj12 = list3.get(0);
                kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                WebSettings webSettings = (WebSettings) obj12;
                Object obj13 = list3.get(1);
                kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                try {
                    C1073K.C(webSettings, ((Boolean) obj13).booleanValue());
                    K14 = AbstractC1198l.m(null);
                } catch (Throwable th7) {
                    if (th7 instanceof C1311a) {
                        C1311a c1311a7 = th7;
                        K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                    } else {
                        K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                    }
                }
                c3.h(K14);
                break;
            default:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj14 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebStorage");
                try {
                    ((WebStorage) obj14).deleteAllData();
                    K15 = AbstractC1198l.m(null);
                } catch (Throwable th8) {
                    if (th8 instanceof C1311a) {
                        C1311a c1311a8 = th8;
                        K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                    } else {
                        K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                    }
                }
                c3.h(K15);
                break;
        }
    }
}
