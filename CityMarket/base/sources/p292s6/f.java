package p292s6;

import A6.b;
import B6.g;
import B6.l;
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
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.floatingactionbutton.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: FloatingActionButtonImplLollipop.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends h {

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public StateListAnimator f35817O;

    /* JADX INFO: compiled from: FloatingActionButtonImplLollipop.java */
    public static class a extends g {
        public a(l lVar) {
            super(lVar);
        }

        @Override // B6.g, android.graphics.drawable.Drawable
        public final boolean isStateful() {
            return true;
        }
    }

    public f(FloatingActionButton floatingActionButton, b bVar) {
        super(floatingActionButton, bVar);
    }

    @Override // com.google.android.material.floatingactionbutton.h
    @NonNull
    public final g e() {
        l lVar = this.f20085a;
        lVar.getClass();
        return new a(lVar);
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final float f() {
        return this.f20107w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void g(@NonNull Rect rect) {
        if (FloatingActionButton.this.f20044k) {
            super.g(rect);
            return;
        }
        if (this.f20090f) {
            FloatingActionButton floatingActionButton = this.f20107w;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i10 = this.f20095k;
            if (sizeDimension < i10) {
                int sizeDimension2 = (i10 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void h(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        g gVarE = e();
        this.f20086b = gVarE;
        gVarE.setTintList(colorStateList);
        if (mode != null) {
            this.f20086b.setTintMode(mode);
        }
        g gVar = this.f20086b;
        FloatingActionButton floatingActionButton = this.f20107w;
        gVar.k(floatingActionButton.getContext());
        if (i10 > 0) {
            Context context = floatingActionButton.getContext();
            l lVar = this.f20085a;
            lVar.getClass();
            c cVar = new c(lVar);
            int iA = r0.a.b.a(context, R.color.design_fab_stroke_top_outer_color);
            int iA2 = r0.a.b.a(context, R.color.design_fab_stroke_top_inner_color);
            int iA3 = r0.a.b.a(context, R.color.design_fab_stroke_end_inner_color);
            int iA4 = r0.a.b.a(context, R.color.design_fab_stroke_end_outer_color);
            cVar.f35806i = iA;
            cVar.f35807j = iA2;
            cVar.f35808k = iA3;
            cVar.f35809l = iA4;
            float f10 = i10;
            if (cVar.f35805h != f10) {
                cVar.f35805h = f10;
                cVar.f35799b.setStrokeWidth(f10 * 1.3333f);
                cVar.f35811n = true;
                cVar.invalidateSelf();
            }
            if (colorStateList != null) {
                cVar.f35810m = colorStateList.getColorForState(cVar.getState(), cVar.f35810m);
            }
            cVar.f35813p = colorStateList;
            cVar.f35811n = true;
            cVar.invalidateSelf();
            this.f20088d = cVar;
            c cVar2 = this.f20088d;
            cVar2.getClass();
            g gVar2 = this.f20086b;
            gVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{cVar2, gVar2});
        } else {
            this.f20088d = null;
            layerDrawable = this.f20086b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(p387y6.b.a(colorStateList2), layerDrawable, null);
        this.f20087c = rippleDrawable;
        this.f20089e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void i() {
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void j() {
        r();
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void k(int[] iArr) {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.material.floatingactionbutton.h
    public final void l(float f10, float f11, float f12) {
        FloatingActionButton floatingActionButton = this.f20107w;
        if (floatingActionButton.getStateListAnimator() == this.f35817O) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(h.f20076I, s(f10, f12));
            stateListAnimator.addState(h.f20077J, s(f10, f11));
            stateListAnimator.addState(h.f20078K, s(f10, f11));
            stateListAnimator.addState(h.f20079L, s(f10, f11));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L));
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(h.f20071D);
            stateListAnimator.addState(h.f20080M, animatorSet);
            stateListAnimator.addState(h.f20081N, s(0.0f, 0.0f));
            this.f35817O = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (p()) {
            r();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void n(ColorStateList colorStateList) {
        Drawable drawable = this.f20087c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(p387y6.b.a(colorStateList));
        } else {
            super.n(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final boolean p() {
        return FloatingActionButton.this.f20044k || (this.f20090f && this.f20107w.getSizeDimension() < this.f20095k);
    }

    @Override // com.google.android.material.floatingactionbutton.h
    public final void q() {
    }

    @NonNull
    public final AnimatorSet s(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f10};
        FloatingActionButton floatingActionButton = this.f20107w;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(h.f20071D);
        return animatorSet;
    }
}
