package p163k4;

import J2.a;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IamWebViewClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/mobileengage/iam/webview/IamWebViewClient;", "Landroid/webkit/WebViewClient;", "listener", "Lcom/emarsys/mobileengage/iam/webview/MessageLoadedListener;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/mobileengage/iam/webview/MessageLoadedListener;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f31050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f31051b;

    public c(@NotNull f listener, @NotNull a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f31050a = listener;
        this.f31051b = concurrentHandlerHolder;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(@NotNull WebView view, @NotNull String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        super.onPageFinished(view, url);
        this.f31051b.b(new b(this, 0));
    }
}
