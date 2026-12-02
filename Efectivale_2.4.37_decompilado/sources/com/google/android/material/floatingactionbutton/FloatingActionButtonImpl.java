package com.google.android.material.floatingactionbutton;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class FloatingActionButtonImpl {
    static final TimeInterpolator D = u2.a.f15239c;
    private static final int E = t2.b.A;
    private static final int F = t2.b.J;
    private static final int G = t2.b.B;
    private static final int H = t2.b.H;
    static final int[] I = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] J = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    static final int[] K = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] L = {R.attr.state_hovered, R.attr.state_enabled};
    static final int[] M = {R.attr.state_enabled};
    static final int[] N = new int[0];
    private ViewTreeObserver.OnPreDrawListener C;

    /* renamed from: a, reason: collision with root package name */
    ShapeAppearanceModel f9536a;

    /* renamed from: b, reason: collision with root package name */
    MaterialShapeDrawable f9537b;

    /* renamed from: c, reason: collision with root package name */
    Drawable f9538c;

    /* renamed from: d, reason: collision with root package name */
    com.google.android.material.floatingactionbutton.a f9539d;

    /* renamed from: e, reason: collision with root package name */
    Drawable f9540e;

    /* renamed from: f, reason: collision with root package name */
    boolean f9541f;

    /* renamed from: h, reason: collision with root package name */
    float f9543h;

    /* renamed from: i, reason: collision with root package name */
    float f9544i;

    /* renamed from: j, reason: collision with root package name */
    float f9545j;

    /* renamed from: k, reason: collision with root package name */
    int f9546k;

    /* renamed from: l, reason: collision with root package name */
    private final com.google.android.material.internal.j f9547l;

    /* renamed from: m, reason: collision with root package name */
    private Animator f9548m;

    /* renamed from: n, reason: collision with root package name */
    private u2.h f9549n;

    /* renamed from: o, reason: collision with root package name */
    private u2.h f9550o;

    /* renamed from: p, reason: collision with root package name */
    private float f9551p;

    /* renamed from: r, reason: collision with root package name */
    private int f9553r;

    /* renamed from: t, reason: collision with root package name */
    private ArrayList f9555t;

    /* renamed from: u, reason: collision with root package name */
    private ArrayList f9556u;

    /* renamed from: v, reason: collision with root package name */
    private ArrayList f9557v;

    /* renamed from: w, reason: collision with root package name */
    final FloatingActionButton f9558w;

    /* renamed from: x, reason: collision with root package name */
    final ShadowViewDelegate f9559x;

    /* renamed from: g, reason: collision with root package name */
    boolean f9542g = true;

    /* renamed from: q, reason: collision with root package name */
    private float f9552q = 1.0f;

    /* renamed from: s, reason: collision with root package name */
    private int f9554s = 0;

    /* renamed from: y, reason: collision with root package name */
    private final Rect f9560y = new Rect();

    /* renamed from: z, reason: collision with root package name */
    private final RectF f9561z = new RectF();
    private final RectF A = new RectF();
    private final Matrix B = new Matrix();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface InternalTransformationCallback {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface InternalVisibilityChangedListener {
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private boolean f9562a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9563b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InternalVisibilityChangedListener f9564c;

        a(boolean z6, InternalVisibilityChangedListener internalVisibilityChangedListener) {
            this.f9563b = z6;
            this.f9564c = internalVisibilityChangedListener;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f9562a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            int i6;
            FloatingActionButtonImpl.this.f9554s = 0;
            FloatingActionButtonImpl.this.f9548m = null;
            if (!this.f9562a) {
                FloatingActionButton floatingActionButton = FloatingActionButtonImpl.this.f9558w;
                boolean z6 = this.f9563b;
                if (z6) {
                    i6 = 8;
                } else {
                    i6 = 4;
                }
                floatingActionButton.b(i6, z6);
                InternalVisibilityChangedListener internalVisibilityChangedListener = this.f9564c;
                if (internalVisibilityChangedListener != null) {
                    internalVisibilityChangedListener.b();
                }
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FloatingActionButtonImpl.this.f9558w.b(0, this.f9563b);
            FloatingActionButtonImpl.this.f9554s = 1;
            FloatingActionButtonImpl.this.f9548m = animator;
            this.f9562a = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f9566a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InternalVisibilityChangedListener f9567b;

        b(boolean z6, InternalVisibilityChangedListener internalVisibilityChangedListener) {
            this.f9566a = z6;
            this.f9567b = internalVisibilityChangedListener;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FloatingActionButtonImpl.this.f9554s = 0;
            FloatingActionButtonImpl.this.f9548m = null;
            InternalVisibilityChangedListener internalVisibilityChangedListener = this.f9567b;
            if (internalVisibilityChangedListener != null) {
                internalVisibilityChangedListener.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            FloatingActionButtonImpl.this.f9558w.b(0, this.f9566a);
            FloatingActionButtonImpl.this.f9554s = 2;
            FloatingActionButtonImpl.this.f9548m = animator;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c extends u2.g {
        c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f6, Matrix matrix, Matrix matrix2) {
            FloatingActionButtonImpl.this.f9552q = f6;
            return super.evaluate(f6, matrix, matrix2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f9570a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f9571b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f9572c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f9573d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f9574e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f9575f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ float f9576g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Matrix f9577h;

        d(float f6, float f7, float f8, float f9, float f10, float f11, float f12, Matrix matrix) {
            this.f9570a = f6;
            this.f9571b = f7;
            this.f9572c = f8;
            this.f9573d = f9;
            this.f9574e = f10;
            this.f9575f = f11;
            this.f9576g = f12;
            this.f9577h = matrix;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            FloatingActionButtonImpl.this.f9558w.setAlpha(u2.a.b(this.f9570a, this.f9571b, 0.0f, 0.2f, floatValue));
            FloatingActionButtonImpl.this.f9558w.setScaleX(u2.a.a(this.f9572c, this.f9573d, floatValue));
            FloatingActionButtonImpl.this.f9558w.setScaleY(u2.a.a(this.f9574e, this.f9573d, floatValue));
            FloatingActionButtonImpl.this.f9552q = u2.a.a(this.f9575f, this.f9576g, floatValue);
            FloatingActionButtonImpl.this.e(u2.a.a(this.f9575f, this.f9576g, floatValue), this.f9577h);
            FloatingActionButtonImpl.this.f9558w.setImageMatrix(this.f9577h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e implements TypeEvaluator {

        /* renamed from: a, reason: collision with root package name */
        FloatEvaluator f9579a = new FloatEvaluator();

        e() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float evaluate(float f6, Float f7, Float f8) {
            float floatValue = this.f9579a.evaluate(f6, (Number) f7, (Number) f8).floatValue();
            if (floatValue < 0.1f) {
                floatValue = 0.0f;
            }
            return Float.valueOf(floatValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f implements ViewTreeObserver.OnPreDrawListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            FloatingActionButtonImpl.this.D();
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class g extends k {
        g() {
            super(FloatingActionButtonImpl.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.k
        protected float a() {
            return 0.0f;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class h extends k {
        h() {
            super(FloatingActionButtonImpl.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.k
        protected float a() {
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            return floatingActionButtonImpl.f9543h + floatingActionButtonImpl.f9544i;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class i extends k {
        i() {
            super(FloatingActionButtonImpl.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.k
        protected float a() {
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            return floatingActionButtonImpl.f9543h + floatingActionButtonImpl.f9545j;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class j extends k {
        j() {
            super(FloatingActionButtonImpl.this, null);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.k
        protected float a() {
            return FloatingActionButtonImpl.this.f9543h;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private abstract class k extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        private boolean f9586a;

        /* renamed from: b, reason: collision with root package name */
        private float f9587b;

        /* renamed from: c, reason: collision with root package name */
        private float f9588c;

        private k() {
        }

        protected abstract float a();

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            FloatingActionButtonImpl.this.c0((int) this.f9588c);
            this.f9586a = false;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float u6;
            if (!this.f9586a) {
                MaterialShapeDrawable materialShapeDrawable = FloatingActionButtonImpl.this.f9537b;
                if (materialShapeDrawable == null) {
                    u6 = 0.0f;
                } else {
                    u6 = materialShapeDrawable.u();
                }
                this.f9587b = u6;
                this.f9588c = a();
                this.f9586a = true;
            }
            FloatingActionButtonImpl floatingActionButtonImpl = FloatingActionButtonImpl.this;
            float f6 = this.f9587b;
            floatingActionButtonImpl.c0((int) (f6 + ((this.f9588c - f6) * valueAnimator.getAnimatedFraction())));
        }

        /* synthetic */ k(FloatingActionButtonImpl floatingActionButtonImpl, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FloatingActionButtonImpl(FloatingActionButton floatingActionButton, ShadowViewDelegate shadowViewDelegate) {
        this.f9558w = floatingActionButton;
        this.f9559x = shadowViewDelegate;
        com.google.android.material.internal.j jVar = new com.google.android.material.internal.j();
        this.f9547l = jVar;
        jVar.a(I, h(new i()));
        jVar.a(J, h(new h()));
        jVar.a(K, h(new h()));
        jVar.a(L, h(new h()));
        jVar.a(M, h(new j()));
        jVar.a(N, h(new g()));
        this.f9551p = floatingActionButton.getRotation();
    }

    private boolean W() {
        if (ViewCompat.U(this.f9558w) && !this.f9558w.isInEditMode()) {
            return true;
        }
        return false;
    }

    private void d0(ObjectAnimator objectAnimator) {
        if (Build.VERSION.SDK_INT != 26) {
            return;
        }
        objectAnimator.setEvaluator(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(float f6, Matrix matrix) {
        matrix.reset();
        if (this.f9558w.getDrawable() != null && this.f9553r != 0) {
            RectF rectF = this.f9561z;
            RectF rectF2 = this.A;
            rectF.set(0.0f, 0.0f, r0.getIntrinsicWidth(), r0.getIntrinsicHeight());
            int i6 = this.f9553r;
            rectF2.set(0.0f, 0.0f, i6, i6);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            int i7 = this.f9553r;
            matrix.postScale(f6, f6, i7 / 2.0f, i7 / 2.0f);
        }
    }

    private AnimatorSet f(u2.h hVar, float f6, float f7, float f8) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f9558w, (Property<FloatingActionButton, Float>) View.ALPHA, f6);
        hVar.e("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f9558w, (Property<FloatingActionButton, Float>) View.SCALE_X, f7);
        hVar.e("scale").a(ofFloat2);
        d0(ofFloat2);
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f9558w, (Property<FloatingActionButton, Float>) View.SCALE_Y, f7);
        hVar.e("scale").a(ofFloat3);
        d0(ofFloat3);
        arrayList.add(ofFloat3);
        e(f8, this.B);
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.f9558w, new u2.f(), new c(), new Matrix(this.B));
        hVar.e("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        u2.b.a(animatorSet, arrayList);
        return animatorSet;
    }

    private AnimatorSet g(float f6, float f7, float f8, int i6, int i7) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new d(this.f9558w.getAlpha(), f6, this.f9558w.getScaleX(), f7, this.f9558w.getScaleY(), this.f9552q, f8, new Matrix(this.B)));
        arrayList.add(ofFloat);
        u2.b.a(animatorSet, arrayList);
        animatorSet.setDuration(c3.a.f(this.f9558w.getContext(), i6, this.f9558w.getContext().getResources().getInteger(t2.g.f14808b)));
        animatorSet.setInterpolator(c3.a.g(this.f9558w.getContext(), i7, u2.a.f15238b));
        return animatorSet;
    }

    private ValueAnimator h(k kVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(D);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(kVar);
        valueAnimator.addUpdateListener(kVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private ViewTreeObserver.OnPreDrawListener n() {
        if (this.C == null) {
            this.C = new f();
        }
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void A(int[] iArr);

    abstract void B(float f6, float f7, float f8);

    void C(Rect rect) {
        androidx.core.util.f.g(this.f9540e, "Didn't initialize content background");
        if (V()) {
            this.f9559x.b(new InsetDrawable(this.f9540e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            this.f9559x.b(this.f9540e);
        }
    }

    void D() {
        float rotation = this.f9558w.getRotation();
        if (this.f9551p != rotation) {
            this.f9551p = rotation;
            Z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E() {
        ArrayList arrayList = this.f9557v;
        if (arrayList != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((InternalTransformationCallback) obj).b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F() {
        ArrayList arrayList = this.f9557v;
        if (arrayList != null) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((InternalTransformationCallback) obj).a();
            }
        }
    }

    abstract boolean G();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f9537b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintList(colorStateList);
        }
        com.google.android.material.floatingactionbutton.a aVar = this.f9539d;
        if (aVar != null) {
            aVar.c(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I(PorterDuff.Mode mode) {
        MaterialShapeDrawable materialShapeDrawable = this.f9537b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTintMode(mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void J(float f6) {
        if (this.f9543h != f6) {
            this.f9543h = f6;
            B(f6, this.f9544i, this.f9545j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z6) {
        this.f9541f = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void L(u2.h hVar) {
        this.f9550o = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void M(float f6) {
        if (this.f9544i != f6) {
            this.f9544i = f6;
            B(this.f9543h, f6, this.f9545j);
        }
    }

    final void N(float f6) {
        this.f9552q = f6;
        Matrix matrix = this.B;
        e(f6, matrix);
        this.f9558w.setImageMatrix(matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void O(int i6) {
        if (this.f9553r != i6) {
            this.f9553r = i6;
            a0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void P(int i6) {
        this.f9546k = i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void Q(float f6) {
        if (this.f9545j != f6) {
            this.f9545j = f6;
            B(this.f9543h, this.f9544i, f6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(ColorStateList colorStateList) {
        Drawable drawable = this.f9538c;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, f3.b.a(colorStateList));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void S(boolean z6) {
        this.f9542g = z6;
        b0();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void T(ShapeAppearanceModel shapeAppearanceModel) {
        this.f9536a = shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = this.f9537b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        Object obj = this.f9538c;
        if (obj instanceof Shapeable) {
            ((Shapeable) obj).setShapeAppearanceModel(shapeAppearanceModel);
        }
        com.google.android.material.floatingactionbutton.a aVar = this.f9539d;
        if (aVar != null) {
            aVar.f(shapeAppearanceModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void U(u2.h hVar) {
        this.f9549n = hVar;
    }

    abstract boolean V();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean X() {
        if (this.f9541f && this.f9558w.getSizeDimension() < this.f9546k) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Y(InternalVisibilityChangedListener internalVisibilityChangedListener, boolean z6) {
        boolean z7;
        FloatingActionButtonImpl floatingActionButtonImpl;
        AnimatorSet g6;
        float f6;
        float f7;
        if (!v()) {
            Animator animator = this.f9548m;
            if (animator != null) {
                animator.cancel();
            }
            int i6 = 0;
            if (this.f9549n == null) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (W()) {
                if (this.f9558w.getVisibility() != 0) {
                    float f8 = 0.0f;
                    this.f9558w.setAlpha(0.0f);
                    FloatingActionButton floatingActionButton = this.f9558w;
                    if (z7) {
                        f6 = 0.4f;
                    } else {
                        f6 = 0.0f;
                    }
                    floatingActionButton.setScaleY(f6);
                    FloatingActionButton floatingActionButton2 = this.f9558w;
                    if (z7) {
                        f7 = 0.4f;
                    } else {
                        f7 = 0.0f;
                    }
                    floatingActionButton2.setScaleX(f7);
                    if (z7) {
                        f8 = 0.4f;
                    }
                    N(f8);
                }
                u2.h hVar = this.f9549n;
                if (hVar != null) {
                    g6 = f(hVar, 1.0f, 1.0f, 1.0f);
                    floatingActionButtonImpl = this;
                } else {
                    floatingActionButtonImpl = this;
                    g6 = floatingActionButtonImpl.g(1.0f, 1.0f, 1.0f, E, F);
                }
                g6.addListener(new b(z6, internalVisibilityChangedListener));
                ArrayList arrayList = floatingActionButtonImpl.f9555t;
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        g6.addListener((Animator.AnimatorListener) obj);
                    }
                }
                g6.start();
                return;
            }
            this.f9558w.b(0, z6);
            this.f9558w.setAlpha(1.0f);
            this.f9558w.setScaleY(1.0f);
            this.f9558w.setScaleX(1.0f);
            N(1.0f);
            if (internalVisibilityChangedListener != null) {
                internalVisibilityChangedListener.a();
            }
        }
    }

    abstract void Z();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a0() {
        N(this.f9552q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b0() {
        Rect rect = this.f9560y;
        o(rect);
        C(rect);
        this.f9559x.a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0(float f6) {
        MaterialShapeDrawable materialShapeDrawable = this.f9537b;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.S(f6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Drawable i() {
        return this.f9540e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract float j();

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k() {
        return this.f9541f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final u2.h l() {
        return this.f9550o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float m() {
        return this.f9544i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(Rect rect) {
        int i6;
        float f6;
        if (this.f9541f) {
            i6 = (this.f9546k - this.f9558w.getSizeDimension()) / 2;
        } else {
            i6 = 0;
        }
        if (this.f9542g) {
            f6 = j() + this.f9545j;
        } else {
            f6 = 0.0f;
        }
        int max = Math.max(i6, (int) Math.ceil(f6));
        int max2 = Math.max(i6, (int) Math.ceil(f6 * 1.5f));
        rect.set(max, max2, max, max2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float p() {
        return this.f9545j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ShapeAppearanceModel q() {
        return this.f9536a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final u2.h r() {
        return this.f9549n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(InternalVisibilityChangedListener internalVisibilityChangedListener, boolean z6) {
        int i6;
        FloatingActionButtonImpl floatingActionButtonImpl;
        AnimatorSet g6;
        if (!u()) {
            Animator animator = this.f9548m;
            if (animator != null) {
                animator.cancel();
            }
            if (W()) {
                u2.h hVar = this.f9550o;
                if (hVar != null) {
                    g6 = f(hVar, 0.0f, 0.0f, 0.0f);
                    floatingActionButtonImpl = this;
                } else {
                    floatingActionButtonImpl = this;
                    g6 = floatingActionButtonImpl.g(0.0f, 0.4f, 0.4f, G, H);
                }
                g6.addListener(new a(z6, internalVisibilityChangedListener));
                ArrayList arrayList = floatingActionButtonImpl.f9556u;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        g6.addListener((Animator.AnimatorListener) obj);
                    }
                }
                g6.start();
                return;
            }
            FloatingActionButton floatingActionButton = this.f9558w;
            if (z6) {
                i6 = 8;
            } else {
                i6 = 4;
            }
            floatingActionButton.b(i6, z6);
            if (internalVisibilityChangedListener != null) {
                internalVisibilityChangedListener.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void t(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i6);

    boolean u() {
        if (this.f9558w.getVisibility() == 0) {
            if (this.f9554s != 1) {
                return false;
            }
            return true;
        }
        if (this.f9554s == 2) {
            return false;
        }
        return true;
    }

    boolean v() {
        if (this.f9558w.getVisibility() != 0) {
            if (this.f9554s != 2) {
                return false;
            }
            return true;
        }
        if (this.f9554s == 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void w();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x() {
        MaterialShapeDrawable materialShapeDrawable = this.f9537b;
        if (materialShapeDrawable != null) {
            com.google.android.material.shape.c.f(this.f9558w, materialShapeDrawable);
        }
        if (G()) {
            this.f9558w.getViewTreeObserver().addOnPreDrawListener(n());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void y();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        ViewTreeObserver viewTreeObserver = this.f9558w.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.C;
        if (onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            this.C = null;
        }
    }
}
