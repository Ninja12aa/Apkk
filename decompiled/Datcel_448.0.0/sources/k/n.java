package k;

import U.L;
import U.P;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13580a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f13581b;

    public /* synthetic */ n(x xVar, int i9) {
        this.f13580a = i9;
        this.f13581b = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f13580a) {
            case 0:
                x xVar = this.f13581b;
                if ((xVar.f13647m0 & 1) != 0) {
                    xVar.u(0);
                }
                if ((xVar.f13647m0 & 4096) != 0) {
                    xVar.u(108);
                }
                xVar.f13646l0 = false;
                xVar.f13647m0 = 0;
                break;
            default:
                x xVar2 = this.f13581b;
                xVar2.f13620J.showAtLocation(xVar2.f13619I, 55, 0, 0);
                P p9 = xVar2.f13622L;
                if (p9 != null) {
                    p9.b();
                }
                if (!(xVar2.f13623M && (viewGroup = xVar2.f13624N) != null && viewGroup.isLaidOut())) {
                    xVar2.f13619I.setAlpha(1.0f);
                    xVar2.f13619I.setVisibility(0);
                    break;
                } else {
                    xVar2.f13619I.setAlpha(0.0f);
                    P a2 = L.a(xVar2.f13619I);
                    a2.a(1.0f);
                    xVar2.f13622L = a2;
                    a2.d(new p(this, 0));
                    break;
                }
        }
    }
}
