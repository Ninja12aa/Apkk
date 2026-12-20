package p340v6;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: MaterialMainContainerBackHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends p340v6.a<View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f36672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f36673h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f36674i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f36675j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f36676k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f36677l;

    /* JADX INFO: compiled from: MaterialMainContainerBackHelper.java */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f36678a;

        public a(f fVar, View view) {
            this.f36678a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            View view = this.f36678a;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public f(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f36672g = resources.getDimension(R.dimen.m3_back_progress_main_container_min_edge_gap);
        this.f36673h = resources.getDimension(R.dimen.m3_back_progress_main_container_max_translation_y);
    }

    @NonNull
    public final AnimatorSet b(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        V v10 = this.f36658b;
        animatorSet.playTogether(ObjectAnimator.ofFloat(v10, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v10, (Property<V, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(v10, (Property<V, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(v10, (Property<V, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new a(this, view));
        return animatorSet;
    }

    public final int c() {
        WindowInsets rootWindowInsets;
        if (this.f36677l == null) {
            int[] iArr = new int[2];
            V v10 = this.f36658b;
            v10.getLocationOnScreen(iArr);
            int iMax = 0;
            if (iArr[1] == 0 && Build.VERSION.SDK_INT >= 31 && (rootWindowInsets = v10.getRootWindowInsets()) != null) {
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                int radius = roundedCorner != null ? roundedCorner.getRadius() : 0;
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                int iMax2 = Math.max(radius, roundedCorner2 != null ? roundedCorner2.getRadius() : 0);
                RoundedCorner roundedCorner3 = rootWindowInsets.getRoundedCorner(3);
                int radius2 = roundedCorner3 != null ? roundedCorner3.getRadius() : 0;
                RoundedCorner roundedCorner4 = rootWindowInsets.getRoundedCorner(2);
                iMax = Math.max(iMax2, Math.max(radius2, roundedCorner4 != null ? roundedCorner4.getRadius() : 0));
            }
            this.f36677l = Integer.valueOf(iMax);
        }
        return this.f36677l.intValue();
    }
}
