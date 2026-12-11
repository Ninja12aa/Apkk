package S0;

import android.window.OnBackInvokedCallback;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3036b;

    public /* synthetic */ l(int i5, Object obj) {
        this.f3035a = i5;
        this.f3036b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f3035a) {
            case 0:
                ((k) this.f3036b).a();
                break;
            default:
                ((Runnable) this.f3036b).run();
                break;
        }
    }
}
