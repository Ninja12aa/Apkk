package f;

import android.window.OnBackInvokedCallback;
import k.x;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11895a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11896b;

    public /* synthetic */ q(Object obj, int i9) {
        this.f11895a = i9;
        this.f11896b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f11895a) {
            case 0:
                ((p) this.f11896b).invoke();
                break;
            case 1:
                ((x) this.f11896b).C();
                break;
            default:
                ((Runnable) this.f11896b).run();
                break;
        }
    }
}
