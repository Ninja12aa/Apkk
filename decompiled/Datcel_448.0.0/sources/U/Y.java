package U;

import C0.AbstractC0021n;
import android.os.Build;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public X f6655a;

    public Y(int i9, Interpolator interpolator, long j9) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f6655a = new W(AbstractC0021n.m(i9, interpolator, j9));
        } else {
            this.f6655a = new U(i9, interpolator, j9);
        }
    }
}
