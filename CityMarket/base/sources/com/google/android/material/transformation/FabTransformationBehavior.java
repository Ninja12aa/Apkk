package com.google.android.material.transformation;

import E0.L;
import E0.V;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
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
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p022b6.d;
import p022b6.f;
import p022b6.i;
import p022b6.j;
import p022b6.k;
import p080f0.h;
import p182l6.e;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f20478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f20479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f20480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f20481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f20482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f20483h;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f20484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f20485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f20486c;

        public a(FabTransformationBehavior fabTransformationBehavior, boolean z10, View view, View view2) {
            this.f20484a = z10;
            this.f20485b = view;
            this.f20486c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f20484a) {
                return;
            }
            this.f20485b.setVisibility(4);
            View view = this.f20486c;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            if (this.f20484a) {
                this.f20485b.setVisibility(0);
                View view = this.f20486c;
                view.setAlpha(0.0f);
                view.setVisibility(4);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public i f20487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public k f20488b;
    }

    public FabTransformationBehavior() {
        this.f20478c = new Rect();
        this.f20479d = new RectF();
        this.f20480e = new RectF();
        this.f20481f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20478c = new Rect();
        this.f20479d = new RectF();
        this.f20480e = new RectF();
        this.f20481f = new int[2];
    }

    public static float B(@NonNull b bVar, @NonNull j jVar, float f10) {
        long j10 = jVar.f16277a;
        j jVarF = bVar.f20487a.f("expansion");
        return p022b6.b.a(f10, 0.0f, jVar.b().getInterpolation((((jVarF.f16277a + jVarF.f16278b) + 17) - j10) / jVar.f16278b));
    }

    @NonNull
    public static Pair y(float f10, float f11, boolean z10, @NonNull b bVar) {
        j jVarF;
        j jVarF2;
        if (f10 == 0.0f || f11 == 0.0f) {
            jVarF = bVar.f20487a.f("translationXLinear");
            jVarF2 = bVar.f20487a.f("translationYLinear");
        } else if ((!z10 || f11 >= 0.0f) && (z10 || f11 <= 0.0f)) {
            jVarF = bVar.f20487a.f("translationXCurveDownwards");
            jVarF2 = bVar.f20487a.f("translationYCurveDownwards");
        } else {
            jVarF = bVar.f20487a.f("translationXCurveUpwards");
            jVarF2 = bVar.f20487a.f("translationYCurveUpwards");
        }
        return new Pair(jVarF, jVarF2);
    }

    public final float A(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        float fCenterY;
        float fCenterY2;
        float f10;
        RectF rectF = this.f20479d;
        RectF rectF2 = this.f20480e;
        C(view, rectF);
        rectF.offset(this.f20482g, this.f20483h);
        C(view2, rectF2);
        int i10 = kVar.f16282a & 112;
        if (i10 == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i10 != 48) {
                if (i10 != 80) {
                    f10 = 0.0f;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f10 + kVar.f16284c;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f10 = fCenterY - fCenterY2;
        return f10 + kVar.f16284c;
    }

    public final void C(@NonNull View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f20481f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b D(Context context, boolean z10);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean f(@NonNull View view, @NonNull View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void g(@NonNull CoordinatorLayout.f fVar) {
        if (fVar.f14543h == 0) {
            fVar.f14543h = 80;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x015b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0332  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    public final AnimatorSet x(@NonNull View view, @NonNull View view2, boolean z10, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        boolean z12;
        b bVar;
        AnimatorSet animatorSetA;
        ObjectAnimator objectAnimatorOfInt;
        b bVar2;
        int i10;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt2;
        b bVarD = D(view2.getContext(), z10);
        if (z10) {
            this.f20482g = view.getTranslationX();
            this.f20483h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        float fI = L.d.i(view2) - L.d.i(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fI);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fI);
        }
        bVarD.f20487a.f("elevation").a(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat);
        RectF rectF = this.f20479d;
        float fZ = z(view, view2, bVarD.f20488b);
        float fA = A(view, view2, bVarD.f20488b);
        Pair pairY = y(fZ, fA, z10, bVarD);
        j jVar = (j) pairY.first;
        j jVar2 = (j) pairY.second;
        RectF rectF2 = this.f20480e;
        Rect rect = this.f20478c;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-fZ);
                view2.setTranslationY(-fA);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float fB = B(bVarD, jVar, -fZ);
            float fB2 = B(bVarD, jVar2, -fA);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            C(view2, rectF2);
            rectF2.offset(fB, fB2);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fZ);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fA);
        }
        jVar.a(objectAnimatorOfFloat2);
        jVar2.a(objectAnimatorOfFloat3);
        arrayList2.add(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fZ2 = z(view, view2, bVarD.f20488b);
        float fA2 = A(view, view2, bVarD.f20488b);
        Pair pairY2 = y(fZ2, fA2, z10, bVarD);
        j jVar3 = (j) pairY2.first;
        j jVar4 = (j) pairY2.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fZ2 = this.f20482g;
        }
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fZ2);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, z10 ? fA2 : this.f20483h);
        jVar3.a(objectAnimatorOfFloat7);
        jVar4.a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z13 = view2 instanceof e;
        if (z13 && (view instanceof ImageView)) {
            e eVar = (e) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z10) {
                    if (!z11) {
                        drawable.setAlpha(C2606t1.f25309c);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, f.f16270a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, f.f16270a, C2606t1.f25309c);
                }
                objectAnimatorOfInt2.addUpdateListener(new com.google.android.material.transformation.a(this, view2));
                bVarD.f20487a.f("iconFade").a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                com.google.android.material.transformation.b bVar3 = new com.google.android.material.transformation.b(this, eVar, drawable);
                arrayList = arrayList3;
                arrayList.add(bVar3);
            }
        } else {
            arrayList = arrayList3;
        }
        if (z13) {
            e eVar2 = (e) view2;
            k kVar = bVarD.f20488b;
            C(view, rectF);
            rectF.offset(this.f20482g, this.f20483h);
            C(view2, rectF2);
            rectF2.offset(-z(view, view2, kVar), 0.0f);
            float fCenterX = rectF.centerX() - rectF2.left;
            k kVar2 = bVarD.f20488b;
            C(view, rectF);
            rectF.offset(this.f20482g, this.f20483h);
            C(view2, rectF2);
            rectF2.offset(0.0f, -A(view, view2, kVar2));
            float fCenterY = rectF.centerY() - rectF2.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (floatingActionButton.isLaidOut()) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.k(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            j jVarF = bVarD.f20487a.f("expansion");
            if (z10) {
                if (!z11) {
                    eVar2.setRevealInfo(new e.C0415e(fCenterX, fCenterY, fWidth2));
                }
                if (z11) {
                    fWidth2 = eVar2.getRevealInfo().f33057c;
                }
                animatorSetA = p182l6.b.a(eVar2, fCenterX, fCenterY, p324u6.a.b(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetA.addListener(new c(this, eVar2));
                long j10 = jVarF.f16277a;
                int i11 = (int) fCenterX;
                int i12 = (int) fCenterY;
                if (j10 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i11, i12, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j10);
                    arrayList2.add(animatorCreateCircularReveal);
                }
                z12 = z13;
                bVar = bVarD;
            } else {
                float f10 = eVar2.getRevealInfo().f33057c;
                AnimatorSet animatorSetA2 = p182l6.b.a(eVar2, fCenterX, fCenterY, fWidth2);
                long j11 = jVarF.f16277a;
                int i13 = (int) fCenterX;
                int i14 = (int) fCenterY;
                long jMax = 0;
                if (j11 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i13, i14, f10, f10);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j11);
                    arrayList2.add(animatorCreateCircularReveal2);
                }
                h<String, j> hVar = bVarD.f20487a.f16275a;
                int i15 = hVar.f27214c;
                int i16 = 0;
                while (i16 < i15) {
                    h<String, j> hVar2 = hVar;
                    j jVarJ = hVar.j(i16);
                    jMax = Math.max(jMax, jVarJ.f16277a + jVarJ.f16278b);
                    i16++;
                    animatorSetA2 = animatorSetA2;
                    hVar = hVar2;
                    i15 = i15;
                    bVarD = bVarD;
                    z13 = z13;
                }
                z12 = z13;
                bVar = bVarD;
                AnimatorSet animatorSet = animatorSetA2;
                long j12 = jVarF.f16277a + jVarF.f16278b;
                if (j12 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i13, i14, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j12);
                    animatorCreateCircularReveal3.setDuration(jMax - j12);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
                animatorSetA = animatorSet;
            }
            jVarF.a(animatorSetA);
            arrayList2.add(animatorSetA);
            arrayList.add(new p182l6.a(eVar2));
        } else {
            z12 = z13;
            bVar = bVarD;
        }
        if (z12) {
            e eVar3 = (e) view2;
            WeakHashMap<View, V> weakHashMap2 = L.f1469a;
            ColorStateList colorStateListG = L.d.g(view);
            int colorForState = colorStateListG != null ? colorStateListG.getColorForState(view.getDrawableState(), colorStateListG.getDefaultColor()) : 0;
            int i17 = 16777215 & colorForState;
            if (z10) {
                if (!z11) {
                    eVar3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, e.d.f33054a, i17);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, e.d.f33054a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(d.f16268a);
            bVar2 = bVar;
            bVar2.f20487a.f("color").a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        } else {
            bVar2 = bVar;
        }
        boolean z14 = view2 instanceof ViewGroup;
        if (z14) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if ((view2 instanceof I6.c) || (view2 instanceof I6.b)) {
                View childAt = ((ViewGroup) view2).getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup = (ViewGroup) childAt;
                }
            } else if (z14) {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup == null) {
                i10 = 0;
            } else {
                if (z10) {
                    if (!z11) {
                        p022b6.e.f16269a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    i10 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, p022b6.e.f16269a, 1.0f);
                } else {
                    i10 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, p022b6.e.f16269a, 0.0f);
                }
                bVar2.f20487a.f("contentFade").a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
        } else {
            i10 = 0;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        p022b6.c.a(animatorSet2, arrayList2);
        animatorSet2.addListener(new a(this, z10, view2, view));
        int size = arrayList.size();
        while (i10 < size) {
            animatorSet2.addListener((Animator.AnimatorListener) arrayList.get(i10));
            i10++;
        }
        return animatorSet2;
    }

    public final float z(@NonNull View view, @NonNull View view2, @NonNull k kVar) {
        float fCenterX;
        float fCenterX2;
        float f10;
        RectF rectF = this.f20479d;
        RectF rectF2 = this.f20480e;
        C(view, rectF);
        rectF.offset(this.f20482g, this.f20483h);
        C(view2, rectF2);
        int i10 = kVar.f16282a & 7;
        if (i10 == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i10 != 3) {
                if (i10 != 5) {
                    f10 = 0.0f;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f10 + kVar.f16283b;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f10 = fCenterX - fCenterX2;
        return f10 + kVar.f16283b;
    }
}
