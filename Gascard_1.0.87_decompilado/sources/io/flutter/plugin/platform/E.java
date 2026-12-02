package io.flutter.plugin.platform;

import B0.K;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7889H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f7890L;

    public /* synthetic */ E(int i6, Object obj) {
        this.f7889H = i6;
        this.f7890L = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7889H) {
            case 0:
                K k6 = (K) this.f7890L;
                ((View) k6.f419L).postDelayed((p) k6.f420M, 128L);
                return;
            default:
                F f2 = (F) this.f7890L;
                f2.f7891H.getViewTreeObserver().removeOnDrawListener(f2);
                return;
        }
    }
}
