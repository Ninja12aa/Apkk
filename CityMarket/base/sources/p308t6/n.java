package p308t6;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ReversableAnimatedValueInterpolator.java */
/* JADX INFO: loaded from: classes.dex */
public class n implements TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeInterpolator f36143a;

    public n(@NonNull TimeInterpolator timeInterpolator) {
        this.f36143a = timeInterpolator;
    }

    @NonNull
    public static TimeInterpolator a(boolean z10, @NonNull Interpolator interpolator) {
        return z10 ? interpolator : new n(interpolator);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return 1.0f - this.f36143a.getInterpolation(f10);
    }
}
