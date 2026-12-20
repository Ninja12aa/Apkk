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
@e(c = "com.onesignal.inAppMessages.internal.display.impl.WebViewManager", f = "WebViewManager.kt", l = {762, 388, 395, 396}, m = "showMessageView")
public final class z extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f16647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f16650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16652f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(WebViewManager webViewManager, b<? super z> bVar) {
        super(bVar);
        this.f16651e = webViewManager;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16650d = obj;
        this.f16652f |= Integer.MIN_VALUE;
        int i10 = WebViewManager.f25819r;
        return this.f16651e.j(null, this);
    }
}
