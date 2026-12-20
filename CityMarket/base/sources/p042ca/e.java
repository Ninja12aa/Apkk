package p042ca;

import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import java.util.concurrent.atomic.AtomicReference;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: InAppDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class e extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1501a f16583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16584b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(C1501a c1501a, WebViewManager webViewManager) {
        super(0);
        this.f16583a = c1501a;
        this.f16584b = webViewManager;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Unit invoke() {
        WebViewManager webViewManager;
        AtomicReference<WebViewManager> atomicReference = this.f16583a.f16567i;
        do {
            webViewManager = this.f16584b;
            if (atomicReference.compareAndSet(webViewManager, null)) {
                break;
            }
        } while (atomicReference.get() == webViewManager);
        return Unit.f31176a;
    }
}
