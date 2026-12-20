package com.google.android.material.floatingactionbutton;

import B6.l;
import B6.q;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Property;
import android.util.StateSet;
import android.view.View;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import java.util.Iterator;
import p308t6.o;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final p001a1.a f20071D = p022b6.b.f16265c;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int f20072E = R.attr.motionDurationLong2;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int f20073F = R.attr.motionEasingEmphasizedInterpolator;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final int f20074G = R.attr.motionDurationMedium1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final int f20075H = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final int[] f20076I = {android.R.attr.state_pressed, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final int[] f20077J = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final int[] f20078K = {android.R.attr.state_focused, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final int[] f20079L = {android.R.attr.state_hovered, android.R.attr.state_enabled};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final int[] f20080M = {android.R.attr.state_enabled};

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final int[] f20081N = new int[0];

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public p292s6.e f20084C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f20085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B6.g f20086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f20087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p292s6.c f20088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f20089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f20090f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f20092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f20093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f20094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f20095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final o f20096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Animator f20097m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p022b6.i f20098n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p022b6.i f20099o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f20100p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f20102r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f20104t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<Animator.AnimatorListener> f20105u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList<f> f20106v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FloatingActionButton f20107w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final A6.b f20108x;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20091g = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f20101q = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f20103s = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f20109y = new Rect();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f20110z = new RectF();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final RectF f20082A = new RectF();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Matrix f20083B = new Matrix();

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class a extends p022b6.h {
        public a() {
        }

        @Override // p022b6.h, android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a */
        public final Matrix evaluate(float f10, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
            h.this.f20101q = f10;
            return super.evaluate(f10, matrix, matrix2);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f20112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f20113b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f20114c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f20115d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f20116e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f20117f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ float f20118g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Matrix f20119h;

        public b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, Matrix matrix) {
            this.f20112a = f10;
            this.f20113b = f11;
            this.f20114c = f12;
            this.f20115d = f13;
            this.f20116e = f14;
            this.f20117f = f15;
            this.f20118g = f16;
            this.f20119h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            h hVar = h.this;
            hVar.f20107w.setAlpha(p022b6.b.b(this.f20112a, this.f20113b, 0.0f, 0.2f, fFloatValue));
            FloatingActionButton floatingActionButton = hVar.f20107w;
            float f10 = this.f20114c;
            float f11 = this.f20115d;
            floatingActionButton.setScaleX(p022b6.b.a(f10, f11, fFloatValue));
            hVar.f20107w.setScaleY(p022b6.b.a(this.f20116e, f11, fFloatValue));
            float f12 = this.f20117f;
            float f13 = this.f20118g;
            hVar.f20101q = p022b6.b.a(f12, f13, fFloatValue);
            float fA = p022b6.b.a(f12, f13, fFloatValue);
            Matrix matrix = this.f20119h;
            hVar.a(fA, matrix);
            hVar.f20107w.setImageMatrix(matrix);
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class c extends i {
        public c(h hVar) {
            super(hVar, null);
        }

        @Override // com.google.android.material.floatingactionbutton.h.i
        public final float a() {
            return 0.0f;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class d extends i {
        public d() {
            super(h.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.h.i
        public final float a() {
            h hVar = h.this;
            return hVar.f20092h + hVar.f20093i;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class e extends i {
        public e() {
            super(h.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.h.i
        public final float a() {
            h hVar = h.this;
            return hVar.f20092h + hVar.f20094j;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public interface f {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public interface g {
    }

    /* JADX INFO: renamed from: com.google.android.material.floatingactionbutton.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public class C0228h extends i {
        public C0228h() {
            super(h.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.h.i
        public final float a() {
            return h.this.f20092h;
        }
    }

    /* JADX INFO: compiled from: FloatingActionButtonImpl.java */
    public abstract class i extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f20124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f20125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f20126c;

        private i() {
        }

        public /* synthetic */ i(h hVar, com.google.android.material.floatingactionbutton.f fVar) {
            this();
        }

        public abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            float f10 = (int) this.f20126c;
            B6.g gVar = h.this.f20086b;
            if (gVar != null) {
                gVar.m(f10);
            }
            this.f20124a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            boolean z10 = this.f20124a;
            h hVar = h.this;
            if (!z10) {
                B6.g gVar = hVar.f20086b;
                this.f20125b = gVar == null ? 0.0f : gVar.f370a.f406m;
                this.f20126c = a();
                this.f20124a = true;
            }
            float f10 = this.f20125b;
            float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f20126c - f10)) + f10);
            B6.g gVar2 = hVar.f20086b;
            if (gVar2 != null) {
                gVar2.m(animatedFraction);
            }
        }
    }

    public h(FloatingActionButton floatingActionButton, A6.b bVar) {
        this.f20107w = floatingActionButton;
        this.f20108x = bVar;
        o oVar = new o();
        this.f20096l = oVar;
        oVar.a(f20076I, d(new e()));
        oVar.a(f20077J, d(new d()));
        oVar.a(f20078K, d(new d()));
        oVar.a(f20079L, d(new d()));
        oVar.a(f20080M, d(new C0228h()));
        oVar.a(f20081N, d(new c(this)));
        this.f20100p = floatingActionButton.getRotation();
    }

    @NonNull
    public static ValueAnimator d(@NonNull i iVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f20071D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(iVar);
        valueAnimator.addUpdateListener(iVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f10, @NonNull Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f20107w.getDrawable();
        if (drawable == null || this.f20102r == 0) {
            return;
        }
        RectF rectF = this.f20110z;
        RectF rectF2 = this.f20082A;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        int i10 = this.f20102r;
        rectF2.set(0.0f, 0.0f, i10, i10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        int i11 = this.f20102r;
        matrix.postScale(f10, f10, i11 / 2.0f, i11 / 2.0f);
    }

    @NonNull
    public final AnimatorSet b(@NonNull p022b6.i iVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f10};
        FloatingActionButton floatingActionButton = this.f20107w;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        iVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        iVar.f("scale").a(objectAnimatorOfFloat2);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 == 26) {
            objectAnimatorOfFloat2.setEvaluator(new p292s6.d(this));
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        iVar.f("scale").a(objectAnimatorOfFloat3);
        if (i10 == 26) {
            objectAnimatorOfFloat3.setEvaluator(new p292s6.d(this));
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.f20083B;
        a(f12, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new p022b6.g(), new a(), new Matrix(matrix));
        iVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        p022b6.c.a(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f10, float f11, float f12, int i10, int i11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f20107w;
        valueAnimatorOfFloat.addUpdateListener(new b(floatingActionButton.getAlpha(), f10, floatingActionButton.getScaleX(), f11, floatingActionButton.getScaleY(), this.f20101q, f12, new Matrix(this.f20083B)));
        arrayList.add(valueAnimatorOfFloat);
        p022b6.c.a(animatorSet, arrayList);
        animatorSet.setDuration(p340v6.i.c(floatingActionButton.getContext(), i10, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(p340v6.i.d(floatingActionButton.getContext(), i11, p022b6.b.f16264b));
        return animatorSet;
    }

    public B6.g e() {
        l lVar = this.f20085a;
        lVar.getClass();
        return new B6.g(lVar);
    }

    public float f() {
        return this.f20092h;
    }

    public void g(@NonNull Rect rect) {
        int iMax = this.f20090f ? Math.max((this.f20095k - this.f20107w.getSizeDimension()) / 2, 0) : 0;
        float f10 = this.f20091g ? f() + this.f20094j : 0.0f;
        int iMax2 = Math.max(iMax, (int) Math.ceil(f10));
        int iMax3 = Math.max(iMax, (int) Math.ceil(f10 * 1.5f));
        rect.set(iMax2, iMax3, iMax2, iMax3);
    }

    public void h(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        B6.g gVarE = e();
        this.f20086b = gVarE;
        gVarE.setTintList(colorStateList);
        if (mode != null) {
            this.f20086b.setTintMode(mode);
        }
        this.f20086b.q();
        this.f20086b.k(this.f20107w.getContext());
        p387y6.a aVar = new p387y6.a(this.f20086b.f370a.f394a);
        aVar.setTintList(p387y6.b.a(colorStateList2));
        this.f20087c = aVar;
        B6.g gVar = this.f20086b;
        gVar.getClass();
        this.f20089e = new LayerDrawable(new Drawable[]{gVar, aVar});
    }

    public void i() {
        o oVar = this.f20096l;
        ValueAnimator valueAnimator = oVar.f36146c;
        if (valueAnimator != null) {
            valueAnimator.end();
            oVar.f36146c = null;
        }
    }

    public void j() {
    }

    public void k(int[] iArr) {
        o.b bVar;
        ValueAnimator valueAnimator;
        o oVar = this.f20096l;
        ArrayList<o.b> arrayList = oVar.f36144a;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                bVar = null;
                break;
            }
            bVar = arrayList.get(i10);
            if (StateSet.stateSetMatches(bVar.f36149a, iArr)) {
                break;
            } else {
                i10++;
            }
        }
        o.b bVar2 = oVar.f36145b;
        if (bVar == bVar2) {
            return;
        }
        if (bVar2 != null && (valueAnimator = oVar.f36146c) != null) {
            valueAnimator.cancel();
            oVar.f36146c = null;
        }
        oVar.f36145b = bVar;
        if (bVar != null) {
            ValueAnimator valueAnimator2 = bVar.f36150b;
            oVar.f36146c = valueAnimator2;
            valueAnimator2.start();
        }
    }

    public void l(float f10, float f11, float f12) {
        i();
        r();
        B6.g gVar = this.f20086b;
        if (gVar != null) {
            gVar.m(f10);
        }
    }

    public final void m() {
        ArrayList<f> arrayList = this.f20106v;
        if (arrayList != null) {
            Iterator<f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void n(ColorStateList colorStateList) {
        Drawable drawable = this.f20087c;
        if (drawable != null) {
            p334v0.a.C0478a.h(drawable, p387y6.b.a(colorStateList));
        }
    }

    public final void o(@NonNull l lVar) {
        this.f20085a = lVar;
        B6.g gVar = this.f20086b;
        if (gVar != null) {
            gVar.setShapeAppearanceModel(lVar);
        }
        Object obj = this.f20087c;
        if (obj instanceof q) {
            ((q) obj).setShapeAppearanceModel(lVar);
        }
        p292s6.c cVar = this.f20088d;
        if (cVar != null) {
            cVar.f35812o = lVar;
            cVar.invalidateSelf();
        }
    }

    public boolean p() {
        return true;
    }

    public void q() {
        B6.g gVar = this.f20086b;
        if (gVar != null) {
            gVar.r((int) this.f20100p);
        }
    }

    public final void r() {
        Rect rect = this.f20109y;
        g(rect);
        D0.f.f(this.f20089e, "Didn't initialize content background");
        boolean zP = p();
        A6.b bVar = this.f20108x;
        if (zP) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f20089e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f20089e;
            FloatingActionButton.b bVar2 = (FloatingActionButton.b) bVar;
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            } else {
                bVar2.getClass();
            }
        }
        int i10 = rect.left;
        int i11 = rect.top;
        int i12 = rect.right;
        int i13 = rect.bottom;
        FloatingActionButton floatingActionButton = FloatingActionButton.this;
        floatingActionButton.f20045l.set(i10, i11, i12, i13);
        int i14 = floatingActionButton.f20042i;
        floatingActionButton.setPadding(i10 + i14, i11 + i14, i12 + i14, i13 + i14);
    }
}
