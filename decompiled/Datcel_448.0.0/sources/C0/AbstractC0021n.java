package C0;

import android.graphics.Insets;
import android.media.RouteDiscoveryPreference;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import x4.AbstractC1451L;

/* renamed from: C0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0021n {
    public static /* synthetic */ RouteDiscoveryPreference.Builder i(AbstractC1451L abstractC1451L) {
        return new RouteDiscoveryPreference.Builder(abstractC1451L, false);
    }

    public static /* synthetic */ WindowInsetsAnimation.Bounds l(Insets insets, Insets insets2) {
        return new WindowInsetsAnimation.Bounds(insets, insets2);
    }

    public static /* synthetic */ WindowInsetsAnimation m(int i9, Interpolator interpolator, long j9) {
        return new WindowInsetsAnimation(i9, interpolator, j9);
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation n(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void x() {
    }
}
