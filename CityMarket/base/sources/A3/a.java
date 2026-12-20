package A3;

import B.l;
import E.x;
import G.C0628f;
import G.p;
import G.t;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.h0;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.common.BundleUtil;
import io.flutter.plugins.webviewflutter.JavaScriptChannel;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.util.List;
import kotlin.Result;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.sequences.Sequence;
import p174kotlin.text.MatchResult;
import p316te.C;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f94a;

    public /* synthetic */ a(int i10) {
        this.f94a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f94a) {
            case 0:
                ((Boolean) obj).booleanValue();
                return Unit.f31176a;
            case 1:
                C0628f.f2334a.getClass();
                return C0628f.b(obj);
            case 2:
                List it = (List) obj;
                p.a aVar = p.f2356f;
                Intrinsics.checkNotNullParameter(it, "it");
                return Unit.f31176a;
            case 3:
                List it2 = (List) obj;
                t.a aVar2 = t.f2369g;
                Intrinsics.checkNotNullParameter(it2, "it");
                return Unit.f31176a;
            case 4:
                Intrinsics.checkNotNullParameter((Ge.a) obj, "<this>");
                return Unit.f31176a;
            case 5:
                Intrinsics.checkNotNullParameter((x) obj, "<unused var>");
                return Boolean.TRUE;
            case 6:
                String str = C1306c.f12063a;
                if (h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "setTorchIfRequired: torch control completed");
                }
                return Unit.f31176a;
            case 7:
                MatchResult it3 = (MatchResult) obj;
                Intrinsics.checkNotNullParameter(it3, "it");
                return l.k(BundleUtil.UNDERLINE_TAG, it3.getValue());
            case 8:
                return JavaScriptChannel.lambda$postMessage$0((Result) obj);
            case 9:
                return WebChromeClientProxyApi.WebChromeClientImpl.lambda$onGeolocationPermissionsHidePrompt$4((Result) obj);
            case 10:
                return WebChromeClientProxyApi.WebChromeClientImpl.lambda$onShowCustomView$1((Result) obj);
            case 11:
                return WebChromeClientProxyApi.WebChromeClientImpl.lambda$onProgressChanged$0((Result) obj);
            case 12:
                return WebChromeClientProxyApi.WebChromeClientImpl.lambda$onHideCustomView$2((Result) obj);
            case 13:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedHttpAuthRequest$12((Result) obj);
            case 14:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onPageStarted$0((Result) obj);
            case 15:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onPageCommitVisible$18((Result) obj);
            case 16:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedClientCertRequest$20((Result) obj);
            case 17:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onPageFinished$2((Result) obj);
            case 18:
                h it4 = (h) obj;
                o3.c.a aVar3 = p225o3.c.f33842b;
                Intrinsics.checkNotNullParameter(it4, "it");
                D3.b.f1138a.getClass();
                D3.b.a().post(new p163k4.b(it4, 6));
                return Unit.f31176a;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                Sequence it5 = (Sequence) obj;
                Intrinsics.checkNotNullParameter(it5, "it");
                return it5.iterator();
            default:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof C) {
                    return (C) element;
                }
                return null;
        }
    }
}
