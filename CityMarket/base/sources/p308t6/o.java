package p308t6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: StateListAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<b> f36144a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f36145b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f36146c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f36147d = new a();

    /* JADX INFO: compiled from: StateListAnimator.java */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            o oVar = o.this;
            if (oVar.f36146c == animator) {
                oVar.f36146c = null;
            }
        }
    }

    /* JADX INFO: compiled from: StateListAnimator.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f36149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ValueAnimator f36150b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f36149a = iArr;
            this.f36150b = valueAnimator;
        }
    }

    public final void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f36147d);
        this.f36144a.add(bVar);
    }
}
