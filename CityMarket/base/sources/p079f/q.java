package p079f;

import android.window.OnBackInvokedCallback;
import p158k.g;
import p340v6.b;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27177b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f27176a = i10;
        this.f27177b = obj;
    }

    public final void onBackInvoked() {
        Object obj = this.f27177b;
        switch (this.f27176a) {
            case 0:
                p.f fVar = p.f.f27168a;
                ((p.e) obj).invoke();
                break;
            case 1:
                ((g) obj).U();
                break;
            default:
                ((b) obj).b();
                break;
        }
    }
}
