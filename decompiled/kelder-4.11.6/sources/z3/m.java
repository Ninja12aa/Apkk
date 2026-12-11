package z3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes.dex */
public final class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final p f12746a;

    /* renamed from: b, reason: collision with root package name */
    public final e3.o f12747b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f12748c;

    /* renamed from: d, reason: collision with root package name */
    public final LatLng f12749d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f12750e;

    /* renamed from: f, reason: collision with root package name */
    public A3.c f12751f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f12752g;

    public m(r rVar, p pVar, LatLng latLng, LatLng latLng2) {
        this.f12752g = rVar;
        this.f12746a = pVar;
        this.f12747b = pVar.f12759a;
        this.f12748c = latLng;
        this.f12749d = latLng2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        o oVar;
        o oVar2;
        if (this.f12750e) {
            r rVar = this.f12752g;
            oVar = rVar.mMarkerCache;
            e3.o oVar3 = this.f12747b;
            oVar.a(oVar3);
            oVar2 = rVar.mClusterMarkerCache;
            oVar2.a(oVar3);
            this.f12751f.b(oVar3);
        }
        this.f12746a.f12760b = this.f12749d;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LatLng latLng;
        e3.o oVar;
        LatLng latLng2 = this.f12749d;
        if (latLng2 == null || (latLng = this.f12748c) == null || (oVar = this.f12747b) == null) {
            return;
        }
        float animatedFraction = valueAnimator.getAnimatedFraction();
        double d4 = latLng2.f8013S;
        double d6 = latLng.f8013S;
        double d7 = animatedFraction;
        double d8 = ((d4 - d6) * d7) + d6;
        double d9 = latLng2.f8014T - latLng.f8014T;
        if (Math.abs(d9) > 180.0d) {
            d9 -= Math.signum(d9) * 360.0d;
        }
        oVar.g(new LatLng(d8, (d9 * d7) + latLng.f8014T));
    }
}
