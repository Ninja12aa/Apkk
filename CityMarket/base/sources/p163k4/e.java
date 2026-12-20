package p163k4;

import J2.a;
import android.content.Context;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import org.jetbrains.annotations.NotNull;
import p068e4.d;
import p068e4.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IamWebViewFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/mobileengage/iam/webview/IamWebViewFactory;", "", "jsBridgeFactory", "Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridgeFactory;", "jsCommandFactoryProvider", "Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactoryProvider;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridgeFactory;Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactoryProvider;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "create", "Lcom/emarsys/mobileengage/iam/webview/IamWebView;", "context", "Landroid/content/Context;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f31053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f31054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f31055c;

    public e(@NotNull d jsBridgeFactory, @NotNull h jsCommandFactoryProvider, @NotNull a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(jsBridgeFactory, "jsBridgeFactory");
        Intrinsics.checkNotNullParameter(jsCommandFactoryProvider, "jsCommandFactoryProvider");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f31053a = jsBridgeFactory;
        this.f31054b = jsCommandFactoryProvider;
        this.f31055c = concurrentHandlerHolder;
    }

    @NotNull
    public final a a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        h hVar = this.f31054b;
        Q2.a aVar = hVar.f26687g;
        return new a(this.f31055c, this.f31053a, new JSCommandFactory(hVar.f26681a, hVar.f26682b, hVar.f26683c, hVar.f26684d, hVar.f26685e, hVar.f26686f, aVar, hVar.f26688h), context);
    }
}
