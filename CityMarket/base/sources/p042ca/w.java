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
@e(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager", f = "WebViewManager.kt", l = {604}, m = "dismissAndAwaitNextMessage")
public final class w extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebViewManager f16633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16636d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(WebViewManager webViewManager, b<? super w> bVar) {
        super(bVar);
        this.f16635c = webViewManager;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16634b = obj;
        this.f16636d |= Integer.MIN_VALUE;
        return this.f16635c.d(this);
    }
}
