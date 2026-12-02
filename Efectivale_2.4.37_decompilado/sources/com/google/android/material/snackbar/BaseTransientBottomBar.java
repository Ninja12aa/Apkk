package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.snackbar.SnackbarManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import t2.d;
import t2.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class BaseTransientBottomBar {

    /* renamed from: a, reason: collision with root package name */
    private static final TimeInterpolator f9953a = u2.a.f15238b;

    /* renamed from: b, reason: collision with root package name */
    private static final TimeInterpolator f9954b = u2.a.f15237a;

    /* renamed from: c, reason: collision with root package name */
    private static final TimeInterpolator f9955c = u2.a.f15240d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f9957e = false;

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f9958f = {t2.b.P};

    /* renamed from: g, reason: collision with root package name */
    private static final String f9959g = BaseTransientBottomBar.class.getSimpleName();

    /* renamed from: d, reason: collision with root package name */
    static final Handler f9956d = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface AnimationMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: l, reason: collision with root package name */
        private final b f9960l = new b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(View view) {
            return this.f9960l.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f9960l.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Deprecated
    /* loaded from: classes.dex */
    public interface ContentViewCallback extends com.google.android.material.snackbar.ContentViewCallback {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @IntRange
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i6 = message.what;
            if (i6 != 0) {
                if (i6 != 1) {
                    return false;
                }
                android.support.v4.media.session.a.a(message.obj);
                throw null;
            }
            android.support.v4.media.session.a.a(message.obj);
            throw null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private SnackbarManager.Callback f9961a;

        public b(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.L(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.M(0);
        }

        public boolean a(View view) {
            return view instanceof c;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    SnackbarManager.b().f(this.f9961a);
                    return;
                }
                return;
            }
            if (coordinatorLayout.C(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                SnackbarManager.b().e(this.f9961a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable c(int i6, Resources resources) {
        float dimension = resources.getDimension(d.R);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i6);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MaterialShapeDrawable d(int i6, ShapeAppearanceModel shapeAppearanceModel) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(shapeAppearanceModel);
        materialShapeDrawable.T(ColorStateList.valueOf(i6));
        return materialShapeDrawable;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends FrameLayout {

        /* renamed from: n, reason: collision with root package name */
        private static final View.OnTouchListener f9962n = new a();

        /* renamed from: b, reason: collision with root package name */
        ShapeAppearanceModel f9963b;

        /* renamed from: e, reason: collision with root package name */
        private int f9964e;

        /* renamed from: f, reason: collision with root package name */
        private final float f9965f;

        /* renamed from: g, reason: collision with root package name */
        private final float f9966g;

        /* renamed from: h, reason: collision with root package name */
        private final int f9967h;

        /* renamed from: i, reason: collision with root package name */
        private final int f9968i;

        /* renamed from: j, reason: collision with root package name */
        private ColorStateList f9969j;

        /* renamed from: k, reason: collision with root package name */
        private PorterDuff.Mode f9970k;

        /* renamed from: l, reason: collision with root package name */
        private Rect f9971l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f9972m;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public c(Context context, AttributeSet attributeSet) {
            super(j3.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, k.G5);
            if (obtainStyledAttributes.hasValue(k.N5)) {
                ViewCompat.x0(this, obtainStyledAttributes.getDimensionPixelSize(r2, 0));
            }
            this.f9964e = obtainStyledAttributes.getInt(k.J5, 0);
            if (obtainStyledAttributes.hasValue(k.P5) || obtainStyledAttributes.hasValue(k.Q5)) {
                this.f9963b = ShapeAppearanceModel.e(context2, attributeSet, 0, 0).m();
            }
            this.f9965f = obtainStyledAttributes.getFloat(k.K5, 1.0f);
            setBackgroundTintList(e3.b.a(context2, obtainStyledAttributes, k.L5));
            setBackgroundTintMode(ViewUtils.i(obtainStyledAttributes.getInt(k.M5, -1), PorterDuff.Mode.SRC_IN));
            this.f9966g = obtainStyledAttributes.getFloat(k.I5, 1.0f);
            this.f9967h = obtainStyledAttributes.getDimensionPixelSize(k.H5, -1);
            this.f9968i = obtainStyledAttributes.getDimensionPixelSize(k.O5, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f9962n);
            setFocusable(true);
            if (getBackground() == null) {
                ViewCompat.t0(this, a());
            }
        }

        private Drawable a() {
            int j6 = com.google.android.material.color.a.j(this, t2.b.f14720l, t2.b.f14717i, getBackgroundOverlayColorAlpha());
            ShapeAppearanceModel shapeAppearanceModel = this.f9963b;
            Drawable d6 = shapeAppearanceModel != null ? BaseTransientBottomBar.d(j6, shapeAppearanceModel) : BaseTransientBottomBar.c(j6, getResources());
            if (this.f9969j != null) {
                Drawable r6 = androidx.core.graphics.drawable.a.r(d6);
                androidx.core.graphics.drawable.a.o(r6, this.f9969j);
                return r6;
            }
            return androidx.core.graphics.drawable.a.r(d6);
        }

        private void b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f9971l = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        float getActionTextColorAlpha() {
            return this.f9966g;
        }

        int getAnimationMode() {
            return this.f9964e;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f9965f;
        }

        int getMaxInlineActionWidth() {
            return this.f9968i;
        }

        int getMaxWidth() {
            return this.f9967h;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            ViewCompat.m0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
            super.onLayout(z6, i6, i7, i8, i9);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i6, int i7) {
            super.onMeasure(i6, i7);
            if (this.f9967h > 0) {
                int measuredWidth = getMeasuredWidth();
                int i8 = this.f9967h;
                if (measuredWidth > i8) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
                }
            }
        }

        void setAnimationMode(int i6) {
            this.f9964e = i6;
        }

        @Override // android.view.View
        public void setBackground(@Nullable Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@Nullable Drawable drawable) {
            if (drawable != null && this.f9969j != null) {
                drawable = androidx.core.graphics.drawable.a.r(drawable.mutate());
                androidx.core.graphics.drawable.a.o(drawable, this.f9969j);
                androidx.core.graphics.drawable.a.p(drawable, this.f9970k);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            this.f9969j = colorStateList;
            if (getBackground() != null) {
                Drawable r6 = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.o(r6, colorStateList);
                androidx.core.graphics.drawable.a.p(r6, this.f9970k);
                if (r6 != getBackground()) {
                    super.setBackgroundDrawable(r6);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            this.f9970k = mode;
            if (getBackground() != null) {
                Drawable r6 = androidx.core.graphics.drawable.a.r(getBackground().mutate());
                androidx.core.graphics.drawable.a.p(r6, mode);
                if (r6 != getBackground()) {
                    super.setBackgroundDrawable(r6);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (!this.f9972m && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                b((ViewGroup.MarginLayoutParams) layoutParams);
            }
        }

        @Override // android.view.View
        public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            View.OnTouchListener onTouchListener;
            if (onClickListener != null) {
                onTouchListener = null;
            } else {
                onTouchListener = f9962n;
            }
            setOnTouchListener(onTouchListener);
            super.setOnClickListener(onClickListener);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }
    }
}
