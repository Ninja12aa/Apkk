package G;

import E.O;
import P0.C0984d;
import Y7.InterfaceC1291m;
import android.util.Log;
import androidx.camera.core.UseCase;
import io.flutter.plugins.webviewflutter.DownloadListenerProxyApi;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import io.flutter.plugins.webviewflutter.WebViewProxyApi;
import java.util.List;
import kotlin.Result;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2366a;

    public /* synthetic */ r(int i10) {
        this.f2366a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = 1;
        int i11 = 0;
        switch (this.f2366a) {
            case 0:
                t.a aVar = t.f2369g;
                Intrinsics.checkNotNullParameter((List) obj, "it");
                return Unit.f31176a;
            case 1:
                Ge.a buildSerialDescriptor = (Ge.a) obj;
                Je.m mVar = Je.m.f4090a;
                Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
                Ge.a.a(buildSerialDescriptor, "JsonPrimitive", new Je.n(new Je.j(i11)));
                Ge.a.a(buildSerialDescriptor, "JsonNull", new Je.n(new Je.k(i11)));
                Ge.a.a(buildSerialDescriptor, "JsonLiteral", new Je.n(new Je.l(i11)));
                Ge.a.a(buildSerialDescriptor, "JsonObject", new Je.n(new Je.j(i10)));
                Ge.a.a(buildSerialDescriptor, "JsonArray", new Je.n(new Je.k(i10)));
                return Unit.f31176a;
            case 2:
                UseCase it = (UseCase) obj;
                Q.s sVar = Q.s.f6101a;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.f13575h;
            case 3:
                C0984d ex = (C0984d) obj;
                InterfaceC1291m.a.C0139a c0139a = InterfaceC1291m.a.C0139a.f10062a;
                Intrinsics.checkNotNullParameter(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", ex);
                p024b8.j.f16338a.getClass();
                return p024b8.j.f16339b;
            case 4:
                Intrinsics.checkNotNullParameter((O) obj, "it");
                return Unit.f31176a;
            case 5:
                return DownloadListenerProxyApi.DownloadListenerImpl.lambda$onDownloadStart$0((Result) obj);
            case 6:
                return WebChromeClientProxyApi.WebChromeClientImpl.lambda$onGeolocationPermissionsShowPrompt$3((Result) obj);
            case 7:
                return WebChromeClientProxyApi.WebChromeClientImpl.lambda$onPermissionRequest$6((Result) obj);
            case 8:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onFormResubmission$14((Result) obj);
            case 9:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$shouldOverrideUrlLoading$8((Result) obj);
            case 10:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedLoginRequest$22((Result) obj);
            case 11:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onLoadResource$16((Result) obj);
            case 12:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedError$6((Result) obj);
            case 13:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onScaleChanged$26((Result) obj);
            case 14:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedSslError$24((Result) obj);
            case 15:
                return WebViewProxyApi.WebViewPlatformView.lambda$onScrollChanged$0((Result) obj);
            case 16:
                A3.h it2 = (A3.h) obj;
                o3.b.a aVar2 = p225o3.b.f33839a;
                Intrinsics.checkNotNullParameter(it2, "it");
                D3.b.f1138a.getClass();
                D3.b.a().post(new C6.h(it2, 27));
                return Unit.f31176a;
            case 17:
                return obj;
            default:
                String str = (String) obj;
                if (str != null) {
                    p161k2.c cVar = p161k2.c.f31020a;
                    p193m3.n.b().f(str);
                }
                return Unit.f31176a;
        }
    }
}
