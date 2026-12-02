package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import t2.f;
import u2.h;
import u2.i;
import u2.j;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Deprecated
/* loaded from: classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c, reason: collision with root package name */
    private final Rect f10222c;

    /* renamed from: d, reason: collision with root package name */
    private final RectF f10223d;

    /* renamed from: e, reason: collision with root package name */
    private final RectF f10224e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f10225f;

    /* renamed from: g, reason: collision with root package name */
    private float f10226g;

    /* renamed from: h, reason: collision with root package name */
    private float f10227h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10228a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f10229b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f10230c;

        a(boolean z6, View view, View view2) {
            this.f10228a = z6;
            this.f10229b = view;
            this.f10230c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (!this.f10228a) {
                this.f10229b.setVisibility(4);
                this.f10230c.setAlpha(1.0f);
                this.f10230c.setVisibility(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f10228a) {
                this.f10229b.setVisibility(0);
                this.f10230c.setAlpha(0.0f);
                this.f10230c.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f10232a;

        b(View view) {
            this.f10232a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f10232a.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CircularRevealWidget f10234a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Drawable f10235b;

        c(CircularRevealWidget circularRevealWidget, Drawable drawable) {
            this.f10234a = circularRevealWidget;
            this.f10235b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f10234a.d(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f10234a.d(this.f10235b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CircularRevealWidget f10237a;

        d(CircularRevealWidget circularRevealWidget) {
            this.f10237a = circularRevealWidget;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CircularRevealWidget.e a7 = this.f10237a.a();
            a7.f9342c = Float.MAX_VALUE;
            this.f10237a.b(a7);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public h f10239a;

        /* renamed from: b, reason: collision with root package name */
        public j f10240b;
    }

    public FabTransformationBehavior() {
        this.f10222c = new Rect();
        this.f10223d = new RectF();
        this.f10224e = new RectF();
        this.f10225f = new int[2];
    }

    private ViewGroup K(View view) {
        View findViewById = view.findViewById(f.C);
        if (findViewById != null) {
            return f0(findViewById);
        }
        return f0(view);
    }

    private void L(View view, e eVar, i iVar, i iVar2, float f6, float f7, float f8, float f9, RectF rectF) {
        float S = S(eVar, iVar, f6, f8);
        float S2 = S(eVar, iVar2, f7, f9);
        Rect rect = this.f10222c;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.f10223d;
        rectF2.set(rect);
        RectF rectF3 = this.f10224e;
        T(view, rectF3);
        rectF3.offset(S, S2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void M(View view, RectF rectF) {
        T(view, rectF);
        rectF.offset(this.f10226g, this.f10227h);
    }

    private Pair N(float f6, float f7, boolean z6, e eVar) {
        i e6;
        i e7;
        if (f6 != 0.0f && f7 != 0.0f) {
            if ((z6 && f7 < 0.0f) || (!z6 && f7 > 0.0f)) {
                e6 = eVar.f10239a.e("translationXCurveUpwards");
                e7 = eVar.f10239a.e("translationYCurveUpwards");
            } else {
                e6 = eVar.f10239a.e("translationXCurveDownwards");
                e7 = eVar.f10239a.e("translationYCurveDownwards");
            }
        } else {
            e6 = eVar.f10239a.e("translationXLinear");
            e7 = eVar.f10239a.e("translationYLinear");
        }
        return new Pair(e6, e7);
    }

    private float O(View view, View view2, j jVar) {
        RectF rectF = this.f10223d;
        RectF rectF2 = this.f10224e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(-Q(view, view2, jVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float P(View view, View view2, j jVar) {
        RectF rectF = this.f10223d;
        RectF rectF2 = this.f10224e;
        M(view, rectF);
        T(view2, rectF2);
        rectF2.offset(0.0f, -R(view, view2, jVar));
        return rectF.centerY() - rectF2.top;
    }

    private float Q(View view, View view2, j jVar) {
        float centerX;
        float centerX2;
        float f6;
        RectF rectF = this.f10223d;
        RectF rectF2 = this.f10224e;
        M(view, rectF);
        T(view2, rectF2);
        int i6 = jVar.f15257a & 7;
        if (i6 != 1) {
            if (i6 != 3) {
                if (i6 != 5) {
                    f6 = 0.0f;
                    return f6 + jVar.f15258b;
                }
                centerX = rectF2.right;
                centerX2 = rectF.right;
            } else {
                centerX = rectF2.left;
                centerX2 = rectF.left;
            }
        } else {
            centerX = rectF2.centerX();
            centerX2 = rectF.centerX();
        }
        f6 = centerX - centerX2;
        return f6 + jVar.f15258b;
    }

    private float R(View view, View view2, j jVar) {
        float centerY;
        float centerY2;
        float f6;
        RectF rectF = this.f10223d;
        RectF rectF2 = this.f10224e;
        M(view, rectF);
        T(view2, rectF2);
        int i6 = jVar.f15257a & 112;
        if (i6 != 16) {
            if (i6 != 48) {
                if (i6 != 80) {
                    f6 = 0.0f;
                    return f6 + jVar.f15259c;
                }
                centerY = rectF2.bottom;
                centerY2 = rectF.bottom;
            } else {
                centerY = rectF2.top;
                centerY2 = rectF.top;
            }
        } else {
            centerY = rectF2.centerY();
            centerY2 = rectF.centerY();
        }
        f6 = centerY - centerY2;
        return f6 + jVar.f15259c;
    }

    private float S(e eVar, i iVar, float f6, float f7) {
        long c7 = iVar.c();
        long d6 = iVar.d();
        i e6 = eVar.f10239a.e("expansion");
        return u2.a.a(f6, f7, iVar.e().getInterpolation(((float) (((e6.c() + e6.d()) + 17) - c7)) / ((float) d6)));
    }

    private void T(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f10225f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void U(View view, View view2, boolean z6, boolean z7, e eVar, List list, List list2) {
        ViewGroup K;
        ObjectAnimator ofFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof CircularRevealWidget) && CircularRevealHelper.f9335a == 0) || (K = K(view2)) == null) {
                return;
            }
            if (z6) {
                if (!z7) {
                    u2.d.f15243a.set(K, Float.valueOf(0.0f));
                }
                ofFloat = ObjectAnimator.ofFloat(K, (Property<ViewGroup, Float>) u2.d.f15243a, 1.0f);
            } else {
                ofFloat = ObjectAnimator.ofFloat(K, (Property<ViewGroup, Float>) u2.d.f15243a, 0.0f);
            }
            eVar.f10239a.e("contentFade").a(ofFloat);
            list.add(ofFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void V(View view, View view2, boolean z6, boolean z7, e eVar, List list, List list2) {
        ObjectAnimator ofInt;
        if (!(view2 instanceof CircularRevealWidget)) {
            return;
        }
        CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
        int d02 = d0(view);
        int i6 = 16777215 & d02;
        if (z6) {
            if (!z7) {
                circularRevealWidget.g(d02);
            }
            ofInt = ObjectAnimator.ofInt(circularRevealWidget, (Property<CircularRevealWidget, Integer>) CircularRevealWidget.d.f9339a, i6);
        } else {
            ofInt = ObjectAnimator.ofInt(circularRevealWidget, (Property<CircularRevealWidget, Integer>) CircularRevealWidget.d.f9339a, d02);
        }
        ofInt.setEvaluator(u2.c.b());
        eVar.f10239a.e("color").a(ofInt);
        list.add(ofInt);
    }

    private void W(View view, View view2, boolean z6, e eVar, List list) {
        float Q = Q(view, view2, eVar.f10240b);
        float R = R(view, view2, eVar.f10240b);
        Pair N = N(Q, R, z6, eVar);
        i iVar = (i) N.first;
        i iVar2 = (i) N.second;
        Property property = View.TRANSLATION_X;
        if (!z6) {
            Q = this.f10226g;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, Q);
        Property property2 = View.TRANSLATION_Y;
        if (!z6) {
            R = this.f10227h;
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, R);
        iVar.a(ofFloat);
        iVar2.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    private void X(View view, View view2, boolean z6, boolean z7, e eVar, List list, List list2) {
        ObjectAnimator ofFloat;
        float w6 = ViewCompat.w(view2) - ViewCompat.w(view);
        if (z6) {
            if (!z7) {
                view2.setTranslationZ(-w6);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -w6);
        }
        eVar.f10239a.e("elevation").a(ofFloat);
        list.add(ofFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Y(View view, View view2, boolean z6, boolean z7, e eVar, float f6, float f7, List list, List list2) {
        Animator animator;
        if (!(view2 instanceof CircularRevealWidget)) {
            return;
        }
        CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
        float O = O(view, view2, eVar.f10240b);
        float P = P(view, view2, eVar.f10240b);
        ((FloatingActionButton) view).f(this.f10222c);
        float width = this.f10222c.width() / 2.0f;
        i e6 = eVar.f10239a.e("expansion");
        if (z6) {
            if (!z7) {
                circularRevealWidget.b(new CircularRevealWidget.e(O, P, width));
            }
            if (z7) {
                width = circularRevealWidget.a().f9342c;
            }
            animator = com.google.android.material.circularreveal.a.a(circularRevealWidget, O, P, b3.a.b(O, P, 0.0f, 0.0f, f6, f7));
            animator.addListener(new d(circularRevealWidget));
            b0(view2, e6.c(), (int) O, (int) P, width, list);
        } else {
            float f8 = circularRevealWidget.a().f9342c;
            Animator a7 = com.google.android.material.circularreveal.a.a(circularRevealWidget, O, P, width);
            int i6 = (int) O;
            int i7 = (int) P;
            b0(view2, e6.c(), i6, i7, f8, list);
            a0(view2, e6.c(), e6.d(), eVar.f10239a.f(), i6, i7, width, list);
            animator = a7;
        }
        e6.a(animator);
        list.add(animator);
        list2.add(com.google.android.material.circularreveal.a.b(circularRevealWidget));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Z(View view, View view2, boolean z6, boolean z7, e eVar, List list, List list2) {
        ObjectAnimator ofInt;
        if ((view2 instanceof CircularRevealWidget) && (view instanceof ImageView)) {
            CircularRevealWidget circularRevealWidget = (CircularRevealWidget) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z6) {
                    if (!z7) {
                        drawable.setAlpha(255);
                    }
                    ofInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) u2.e.f15244b, 0);
                } else {
                    ofInt = ObjectAnimator.ofInt(drawable, (Property<Drawable, Integer>) u2.e.f15244b, 255);
                }
                ofInt.addUpdateListener(new b(view2));
                eVar.f10239a.e("iconFade").a(ofInt);
                list.add(ofInt);
                list2.add(new c(circularRevealWidget, drawable));
            }
        }
    }

    private void a0(View view, long j6, long j7, long j8, int i6, int i7, float f6, List list) {
        long j9 = j6 + j7;
        if (j9 < j8) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i6, i7, f6, f6);
            createCircularReveal.setStartDelay(j9);
            createCircularReveal.setDuration(j8 - j9);
            list.add(createCircularReveal);
        }
    }

    private void b0(View view, long j6, int i6, int i7, float f6, List list) {
        if (j6 > 0) {
            Animator createCircularReveal = ViewAnimationUtils.createCircularReveal(view, i6, i7, f6, f6);
            createCircularReveal.setStartDelay(0L);
            createCircularReveal.setDuration(j6);
            list.add(createCircularReveal);
        }
    }

    private void c0(View view, View view2, boolean z6, boolean z7, e eVar, List list, List list2, RectF rectF) {
        i iVar;
        i iVar2;
        ObjectAnimator ofFloat;
        ObjectAnimator ofFloat2;
        float Q = Q(view, view2, eVar.f10240b);
        float R = R(view, view2, eVar.f10240b);
        Pair N = N(Q, R, z6, eVar);
        i iVar3 = (i) N.first;
        i iVar4 = (i) N.second;
        if (z6) {
            if (!z7) {
                view2.setTranslationX(-Q);
                view2.setTranslationY(-R);
            }
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            iVar = iVar4;
            iVar2 = iVar3;
            L(view2, eVar, iVar2, iVar, -Q, -R, 0.0f, 0.0f, rectF);
        } else {
            iVar = iVar4;
            iVar2 = iVar3;
            ofFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -Q);
            ofFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -R);
        }
        iVar2.a(ofFloat);
        iVar.a(ofFloat2);
        list.add(ofFloat);
        list.add(ofFloat2);
    }

    private int d0(View view) {
        ColorStateList s6 = ViewCompat.s(view);
        if (s6 != null) {
            return s6.getColorForState(view.getDrawableState(), s6.getDefaultColor());
        }
        return 0;
    }

    private ViewGroup f0(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    protected AnimatorSet J(View view, View view2, boolean z6, boolean z7) {
        e e02 = e0(view2.getContext(), z6);
        if (z6) {
            this.f10226g = view.getTranslationX();
            this.f10227h = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        X(view, view2, z6, z7, e02, arrayList, arrayList2);
        RectF rectF = this.f10223d;
        c0(view, view2, z6, z7, e02, arrayList, arrayList2, rectF);
        float width = rectF.width();
        float height = rectF.height();
        W(view, view2, z6, e02, arrayList);
        Z(view, view2, z6, z7, e02, arrayList, arrayList2);
        Y(view, view2, z6, z7, e02, width, height, arrayList, arrayList2);
        V(view, view2, z6, z7, e02, arrayList, arrayList2);
        U(view, view2, z6, z7, e02, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        u2.b.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z6, view2, view));
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            animatorSet.addListener((Animator.AnimatorListener) arrayList2.get(i6));
        }
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            if (!(view2 instanceof FloatingActionButton)) {
                return false;
            }
            int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
            if (expandedComponentIdHint != 0 && expandedComponentIdHint != view.getId()) {
                return false;
            }
            return true;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    protected abstract e e0(Context context, boolean z6);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void g(CoordinatorLayout.d dVar) {
        if (dVar.f2542h == 0) {
            dVar.f2542h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10222c = new Rect();
        this.f10223d = new RectF();
        this.f10224e = new RectF();
        this.f10225f = new int[2];
    }
}
