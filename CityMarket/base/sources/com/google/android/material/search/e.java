package com.google.android.material.search;

import E0.L;
import E0.V;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.e;
import java.util.WeakHashMap;
import p022b6.b;
import p183l7.h;
import p308t6.g;
import p308t6.l;
import p308t6.m;
import p308t6.n;
import p308t6.t;
import p308t6.v;
import p340v6.f;

/* JADX INFO: compiled from: SearchViewAnimationHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchView f20205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f20206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ClippableRoundedCornerLayout f20207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f20208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f20209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MaterialToolbar f20210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Toolbar f20211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f20212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EditText f20213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ImageButton f20214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f20215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TouchObserverFrameLayout f20216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f20217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AnimatorSet f20218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SearchBar f20219o;

    /* JADX INFO: compiled from: SearchViewAnimationHelper.java */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f20220a;

        public a(boolean z10) {
            this.f20220a = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f10 = this.f20220a ? 1.0f : 0.0f;
            e eVar = e.this;
            e.a(eVar, f10);
            ClippableRoundedCornerLayout clippableRoundedCornerLayout = eVar.f20207c;
            clippableRoundedCornerLayout.f20135a = null;
            clippableRoundedCornerLayout.f20136b = 0.0f;
            clippableRoundedCornerLayout.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            e.a(e.this, this.f20220a ? 0.0f : 1.0f);
        }
    }

    public e(SearchView searchView) {
        this.f20205a = searchView;
        this.f20206b = searchView.f20173a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f20174b;
        this.f20207c = clippableRoundedCornerLayout;
        this.f20208d = searchView.f20177e;
        this.f20209e = searchView.f20178f;
        this.f20210f = searchView.f20179g;
        this.f20211g = searchView.f20180h;
        this.f20212h = searchView.f20181i;
        this.f20213i = searchView.f20182j;
        this.f20214j = searchView.f20183k;
        this.f20215k = searchView.f20184l;
        this.f20216l = searchView.f20185m;
        this.f20217m = new f(clippableRoundedCornerLayout);
    }

    public static void a(e eVar, float f10) {
        ActionMenuView actionMenuViewA;
        eVar.f20214j.setAlpha(f10);
        eVar.f20215k.setAlpha(f10);
        eVar.f20216l.setAlpha(f10);
        if (!eVar.f20205a.f20195w || (actionMenuViewA = t.a(eVar.f20210f)) == null) {
            return;
        }
        actionMenuViewA.setAlpha(f10);
    }

    public final void b(AnimatorSet animatorSet) {
        ImageButton imageButtonB = t.b(this.f20210f);
        if (imageButtonB == null) {
            return;
        }
        Drawable drawableB = p334v0.a.b(imageButtonB.getDrawable());
        if (!this.f20205a.f20194v) {
            if (drawableB instanceof p190m.b) {
                p190m.b bVar = (p190m.b) drawableB;
                if (bVar.f33163i != 1.0f) {
                    bVar.f33163i = 1.0f;
                    bVar.invalidateSelf();
                }
            }
            if (drawableB instanceof p308t6.f) {
                ((p308t6.f) drawableB).a(1.0f);
                return;
            }
            return;
        }
        if (drawableB instanceof p190m.b) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new F6.c((p190m.b) drawableB, 2));
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawableB instanceof p308t6.f) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new p117h6.b((p308t6.f) drawableB, 2));
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
    }

    public final AnimatorSet c(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.f20210f;
        ImageButton imageButtonB = t.b(materialToolbar);
        if (imageButtonB != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f(imageButtonB), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new l(new p246p8.a(9), imageButtonB));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(g(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(l.a(imageButtonB));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuViewA = t.a(materialToolbar);
        if (actionMenuViewA != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(e(actionMenuViewA), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(new l(new p246p8.a(9), actionMenuViewA));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(g(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(l.a(actionMenuViewA));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(n.a(z10, p022b6.b.f16264b));
        return animatorSet;
    }

    public final AnimatorSet d(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.f20218n == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            b(animatorSet2);
            animatorSet2.setDuration(z10 ? 300L : 250L);
            animatorSet2.setInterpolator(n.a(z10, p022b6.b.f16264b));
            animatorSet.playTogether(animatorSet2, c(z10));
        }
        Interpolator interpolator = z10 ? p022b6.b.f16263a : p022b6.b.f16264b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(n.a(z10, interpolator));
        valueAnimatorOfFloat.addUpdateListener(new l(new p246p8.a(10), this.f20206b));
        f fVar = this.f20217m;
        Rect rect = fVar.f36675j;
        Rect rectA = fVar.f36676k;
        SearchView searchView = this.f20205a;
        if (rect == null) {
            rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f20207c;
        if (rectA == null) {
            rectA = v.a(clippableRoundedCornerLayout, this.f20219o);
        }
        final Rect rect2 = new Rect(rectA);
        final float cornerSize = this.f20219o.getCornerSize();
        final float fMax = Math.max(clippableRoundedCornerLayout.getCornerRadius(), fVar.c());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new m(rect2), rectA, rect);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z6.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                e eVar = this.f38267a;
                eVar.getClass();
                float fA = b.a(cornerSize, fMax, valueAnimator.getAnimatedFraction());
                ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = eVar.f20207c;
                clippableRoundedCornerLayout2.getClass();
                Rect rect3 = rect2;
                clippableRoundedCornerLayout2.a(rect3.left, rect3.top, rect3.right, rect3.bottom, fA);
            }
        });
        valueAnimatorOfObject.setDuration(z10 ? 300L : 250L);
        p001a1.b bVar = p022b6.b.f16264b;
        valueAnimatorOfObject.setInterpolator(n.a(z10, bVar));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z10 ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z10 ? 250L : 0L);
        LinearInterpolator linearInterpolator = p022b6.b.f16263a;
        valueAnimatorOfFloat2.setInterpolator(n.a(z10, linearInterpolator));
        valueAnimatorOfFloat2.addUpdateListener(new l(new p246p8.a(10), this.f20214j));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z10 ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z10 ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(n.a(z10, linearInterpolator));
        View view = this.f20215k;
        TouchObserverFrameLayout touchObserverFrameLayout = this.f20216l;
        valueAnimatorOfFloat3.addUpdateListener(new l(new p246p8.a(10), view, touchObserverFrameLayout));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(n.a(z10, bVar));
        valueAnimatorOfFloat4.addUpdateListener(l.a(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(n.a(z10, bVar));
        valueAnimatorOfFloat5.addUpdateListener(new l(new h(11), touchObserverFrameLayout));
        animatorSet3.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        Animator animatorI = i(z10, false, this.f20208d);
        Toolbar toolbar = this.f20211g;
        Animator animatorI2 = i(z10, false, toolbar);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z10 ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(n.a(z10, bVar));
        if (searchView.f20195w) {
            valueAnimatorOfFloat6.addUpdateListener(new g(t.a(toolbar), t.a(this.f20210f)));
        }
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, animatorI, animatorI2, valueAnimatorOfFloat6, i(z10, true, this.f20213i), i(z10, true, this.f20212h));
        animatorSet.addListener(new a(z10));
        return animatorSet;
    }

    public final int e(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        return v.c(this.f20219o) ? this.f20219o.getLeft() - marginEnd : (this.f20219o.getRight() - this.f20205a.getWidth()) + marginEnd;
    }

    public final int f(View view) {
        int marginStart = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginStart();
        SearchBar searchBar = this.f20219o;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        int paddingStart = searchBar.getPaddingStart();
        return v.c(this.f20219o) ? ((this.f20219o.getWidth() - this.f20219o.getRight()) + marginStart) - paddingStart : (this.f20219o.getLeft() - marginStart) + paddingStart;
    }

    public final int g() {
        FrameLayout frameLayout = this.f20209e;
        return ((this.f20219o.getBottom() + this.f20219o.getTop()) / 2) - ((frameLayout.getBottom() + frameLayout.getTop()) / 2);
    }

    public final AnimatorSet h(boolean z10) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f20207c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(l.a(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        b(animatorSet);
        animatorSet.setInterpolator(n.a(z10, p022b6.b.f16264b));
        animatorSet.setDuration(z10 ? 350L : 300L);
        return animatorSet;
    }

    public final AnimatorSet i(boolean z10, boolean z11, View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z11 ? f(view) : e(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new l(new p246p8.a(9), view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(g(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(l.a(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z10 ? 300L : 250L);
        animatorSet.setInterpolator(n.a(z10, p022b6.b.f16264b));
        return animatorSet;
    }

    public final AnimatorSet j() {
        SearchBar searchBar = this.f20219o;
        SearchView searchView = this.f20205a;
        if (searchBar != null) {
            if (searchView.g()) {
                searchView.f();
            }
            AnimatorSet animatorSetD = d(false);
            animatorSetD.addListener(new b(this));
            animatorSetD.start();
            return animatorSetD;
        }
        if (searchView.g()) {
            searchView.f();
        }
        AnimatorSet animatorSetH = h(false);
        animatorSetH.addListener(new d(this));
        animatorSetH.start();
        return animatorSetH;
    }
}
