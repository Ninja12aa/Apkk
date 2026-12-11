package z3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.google.android.gms.maps.model.LatLng;
import e3.C1306a;

/* renamed from: z3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1902d extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final C1906h f12710a;

    /* renamed from: b, reason: collision with root package name */
    public final C1306a f12711b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f12712c;

    /* renamed from: d, reason: collision with root package name */
    public final LatLng f12713d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12714e;

    /* renamed from: f, reason: collision with root package name */
    public A3.c f12715f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f12716g;

    public C1902d(k kVar, C1906h c1906h, LatLng latLng, LatLng latLng2) {
        this.f12716g = kVar;
        this.f12710a = c1906h;
        this.f12711b = c1906h.f12732a;
        this.f12712c = latLng;
        this.f12713d = latLng2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C1904f c1904f;
        C1904f c1904f2;
        if (this.f12714e) {
            k kVar = this.f12716g;
            c1904f = kVar.mMarkerCache;
            C1306a c1306a = this.f12711b;
            c1904f.a(c1306a);
            c1904f2 = kVar.mClusterMarkerCache;
            c1904f2.a(c1306a);
            this.f12715f.b(c1306a);
        }
        this.f12710a.f12733b = this.f12713d;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        LatLng latLng = this.f12713d;
        double d4 = latLng.f8013S;
        LatLng latLng2 = this.f12712c;
        double d6 = latLng2.f8013S;
        double d7 = animatedFraction;
        double d8 = ((d4 - d6) * d7) + d6;
        double d9 = latLng.f8014T;
        double d10 = latLng2.f8014T;
        double d11 = d9 - d10;
        if (Math.abs(d11) > 180.0d) {
            d11 -= Math.signum(d11) * 360.0d;
        }
        this.f12711b.g(new LatLng(d8, (d11 * d7) + d10));
    }
}
