package p042ca;

import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager", f = "WebViewManager.kt", l = {278, 283, 292}, m = "calculateHeightAndShowWebViewAfterNewActivity")
public final class t extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebViewManager f16625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f16626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16629e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(WebViewManager webViewManager, b<? super t> bVar) {
        super(bVar);
        this.f16628d = webViewManager;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16627c = obj;
        this.f16629e |= Integer.MIN_VALUE;
        return WebViewManager.b(this.f16628d, this);
    }
}
