package I9;

import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Lambda f3113b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c(Function0 function0, int i10) {
        this.f3112a = i10;
        this.f3113b = (Lambda) function0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.jvm.functions.Function0, kotlin.jvm.internal.s] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? tmp0 = this.f3113b;
        switch (this.f3112a) {
            case 0:
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke();
                break;
            default:
                int i10 = WebViewManager.f25819r;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke();
                break;
        }
    }
}
