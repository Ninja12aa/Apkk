package d4;

import W2.n;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.google.android.gms.maps.model.LatLng;
import e4.C0925a;
import e4.C0926b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final f f7135a;

    /* renamed from: b, reason: collision with root package name */
    public final n f7136b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f7137c;

    /* renamed from: d, reason: collision with root package name */
    public final LatLng f7138d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7139e;

    /* renamed from: f, reason: collision with root package name */
    public C0926b f7140f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f7141g;

    public b(i iVar, f fVar, LatLng latLng, LatLng latLng2) {
        this.f7141g = iVar;
        this.f7135a = fVar;
        this.f7136b = fVar.f7157a;
        this.f7137c = latLng;
        this.f7138d = latLng2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f7139e) {
            i iVar = this.f7141g;
            d dVar = iVar.j;
            n nVar = this.f7136b;
            dVar.c(nVar);
            iVar.f7181m.c(nVar);
            C0925a c0925a = (C0925a) this.f7140f.f7361H.get(nVar);
            if (c0925a != null) {
                C0926b c0926b = c0925a.f7355b;
                if (c0925a.f7354a.remove(nVar)) {
                    c0926b.f7361H.remove(nVar);
                    C0926b.c(nVar);
                }
            }
        }
        this.f7135a.f7158b = this.f7138d;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LatLng latLng;
        n nVar;
        LatLng latLng2 = this.f7138d;
        if (latLng2 != null && (latLng = this.f7137c) != null && (nVar = this.f7136b) != null) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            double d6 = latLng2.f6961H;
            double d7 = latLng.f6961H;
            double d8 = animatedFraction;
            double d9 = ((d6 - d7) * d8) + d7;
            double d10 = latLng2.f6962L - latLng.f6962L;
            if (Math.abs(d10) > 180.0d) {
                d10 -= Math.signum(d10) * 360.0d;
            }
            nVar.f(new LatLng(d9, (d10 * d8) + latLng.f6962L));
        }
    }
}
