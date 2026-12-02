package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.util.f;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.ArrayList;
import t2.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b extends FloatingActionButtonImpl {
    private StateListAnimator O;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends MaterialShapeDrawable {
        a(ShapeAppearanceModel shapeAppearanceModel) {
            super(shapeAppearanceModel);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(FloatingActionButton floatingActionButton, ShadowViewDelegate shadowViewDelegate) {
        super(floatingActionButton, shadowViewDelegate);
    }

    private StateListAnimator f0(float f6, float f7, float f8) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(FloatingActionButtonImpl.I, g0(f6, f8));
        stateListAnimator.addState(FloatingActionButtonImpl.J, g0(f6, f7));
        stateListAnimator.addState(FloatingActionButtonImpl.K, g0(f6, f7));
        stateListAnimator.addState(FloatingActionButtonImpl.L, g0(f6, f7));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f9558w, "elevation", f6).setDuration(0L));
        if (Build.VERSION.SDK_INT <= 24) {
            FloatingActionButton floatingActionButton = this.f9558w;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f9558w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(FloatingActionButtonImpl.D);
        stateListAnimator.addState(FloatingActionButtonImpl.M, animatorSet);
        stateListAnimator.addState(FloatingActionButtonImpl.N, g0(0.0f, 0.0f));
        return stateListAnimator;
    }

    private Animator g0(float f6, float f7) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f9558w, "elevation", f6).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f9558w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f7).setDuration(100L));
        animatorSet.setInterpolator(FloatingActionButtonImpl.D);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void B(float f6, float f7, float f8) {
        if (this.f9558w.getStateListAnimator() == this.O) {
            StateListAnimator f02 = f0(f6, f7, f8);
            this.O = f02;
            this.f9558w.setStateListAnimator(f02);
        }
        if (V()) {
            b0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    boolean G() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    public void R(ColorStateList colorStateList) {
        Drawable drawable = this.f9538c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(f3.b.a(colorStateList));
        } else {
            super.R(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    boolean V() {
        if (!this.f9559x.c() && X()) {
            return false;
        }
        return true;
    }

    com.google.android.material.floatingactionbutton.a e0(int i6, ColorStateList colorStateList) {
        Context context = this.f9558w.getContext();
        com.google.android.material.floatingactionbutton.a aVar = new com.google.android.material.floatingactionbutton.a((ShapeAppearanceModel) f.f(this.f9536a));
        aVar.e(ContextCompat.c(context, c.f14739e), ContextCompat.c(context, c.f14738d), ContextCompat.c(context, c.f14736b), ContextCompat.c(context, c.f14737c));
        aVar.d(i6);
        aVar.c(colorStateList);
        return aVar;
    }

    MaterialShapeDrawable h0() {
        return new a((ShapeAppearanceModel) f.f(this.f9536a));
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    public float j() {
        return this.f9558w.getElevation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    public void o(Rect rect) {
        if (this.f9559x.c()) {
            super.o(rect);
        } else if (!X()) {
            int sizeDimension = (this.f9546k - this.f9558w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        } else {
            rect.set(0, 0, 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    public void t(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i6) {
        Drawable drawable;
        MaterialShapeDrawable h02 = h0();
        this.f9537b = h02;
        h02.setTintList(colorStateList);
        if (mode != null) {
            this.f9537b.setTintMode(mode);
        }
        this.f9537b.J(this.f9558w.getContext());
        if (i6 > 0) {
            this.f9539d = e0(i6, colorStateList);
            drawable = new LayerDrawable(new Drawable[]{(Drawable) f.f(this.f9539d), (Drawable) f.f(this.f9537b)});
        } else {
            this.f9539d = null;
            drawable = this.f9537b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(f3.b.a(colorStateList2), drawable, null);
        this.f9538c = rippleDrawable;
        this.f9540e = rippleDrawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    public void y() {
        b0();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void Z() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    public void w() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    public void A(int[] iArr) {
    }
}
