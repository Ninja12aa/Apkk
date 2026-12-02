package androidx.transition;

import android.view.View;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class x extends w {

    /* renamed from: f, reason: collision with root package name */
    private static boolean f4665f = true;

    @Override // androidx.transition.a0
    public void d(View view, int i6, int i7, int i8, int i9) {
        if (f4665f) {
            try {
                view.setLeftTopRightBottom(i6, i7, i8, i9);
            } catch (NoSuchMethodError unused) {
                f4665f = false;
            }
        }
    }
}
