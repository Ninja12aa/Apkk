package V4;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0628b implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4699a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4700b;

    public /* synthetic */ C0628b(int i6, Object obj) {
        this.f4699a = i6;
        this.f4700b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f4699a) {
            case 0:
                ((AbstractActivityC0630d) this.f4700b).onBackPressed();
                return;
            case 1:
                Function0 function0 = (Function0) this.f4700b;
                G5.i.f("$onBackInvoked", function0);
                function0.invoke();
                return;
            default:
                ((Runnable) this.f4700b).run();
                return;
        }
    }
}
