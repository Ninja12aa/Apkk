package p022b6;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import p183l7.h;

/* JADX INFO: compiled from: MotionTiming.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f16279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16281e;

    public j(long j10, long j11) {
        this.f16279c = null;
        this.f16280d = 0;
        this.f16281e = 1;
        this.f16277a = j10;
        this.f16278b = j11;
    }

    public j(long j10, long j11, @NonNull TimeInterpolator timeInterpolator) {
        this.f16280d = 0;
        this.f16281e = 1;
        this.f16277a = j10;
        this.f16278b = j11;
        this.f16279c = timeInterpolator;
    }

    public final void a(@NonNull Animator animator) {
        animator.setStartDelay(this.f16277a);
        animator.setDuration(this.f16278b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f16280d);
            valueAnimator.setRepeatMode(this.f16281e);
        }
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f16279c;
        return timeInterpolator != null ? timeInterpolator : b.f16264b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f16277a == jVar.f16277a && this.f16278b == jVar.f16278b && this.f16280d == jVar.f16280d && this.f16281e == jVar.f16281e) {
            return b().getClass().equals(jVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f16277a;
        long j11 = this.f16278b;
        return ((((b().getClass().hashCode() + (((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) ((j11 >>> 32) ^ j11))) * 31)) * 31) + this.f16280d) * 31) + this.f16281e;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(getClass().getName());
        sb2.append('{');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" delay: ");
        sb2.append(this.f16277a);
        sb2.append(" duration: ");
        sb2.append(this.f16278b);
        sb2.append(" interpolator: ");
        sb2.append(b().getClass());
        sb2.append(" repeatCount: ");
        sb2.append(this.f16280d);
        sb2.append(" repeatMode: ");
        return h.g(sb2, this.f16281e, "}\n");
    }
}
