package p042ca;

import android.view.animation.Interpolator;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OneSignalBounceInterpolator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lca/q;", "Landroid/view/animation/Interpolator;", "", "amplitude", "frequency", "<init>", "(DD)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class q implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f16620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f16621b;

    public q(double d10, double d11) {
        this.f16620a = d10;
        this.f16621b = d11;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        return (float) ((Math.cos(this.f16621b * ((double) f10)) * Math.pow(2.718281828459045d, ((double) (-f10)) / this.f16620a) * ((double) (-1))) + ((double) 1));
    }
}
