package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;

/* loaded from: classes.dex */
public final class u0 extends Transition.EpicenterCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6079a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rect f6080b;

    public /* synthetic */ u0(int i5, Rect rect) {
        this.f6079a = i5;
        this.f6080b = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public final Rect onGetEpicenter(Transition transition) {
        switch (this.f6079a) {
            case 0:
                return this.f6080b;
            default:
                Rect rect = this.f6080b;
                if (rect == null || rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
