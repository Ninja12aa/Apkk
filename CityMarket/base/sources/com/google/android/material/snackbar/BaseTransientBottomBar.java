package com.google.android.material.snackbar;

import B6.l;
import E0.C0580a;
import E0.InterfaceC0600v;
import E0.L;
import E0.V;
import E0.a0;
import F0.h;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.List;
import java.util.WeakHashMap;
import p308t6.s;
import p308t6.v;
import p340v6.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f20261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f20262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f20263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ViewGroup f20264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f20265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final g f20266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final D6.e f20267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f20268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20270m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f20271n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f20272o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f20273p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f20274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AccessibilityManager f20275r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final e f20276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p001a1.b f20252t = p022b6.b.f16264b;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final LinearInterpolator f20253u = p022b6.b.f16263a;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p001a1.c f20254v = p022b6.b.f16266d;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f20256x = {R.attr.snackbarStyle};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f20257y = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public static final Handler f20255w = new Handler(Looper.getMainLooper(), new a());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @NonNull
        public final f f20277j = new f(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            f fVar = this.f20277j;
            fVar.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    com.google.android.material.snackbar.g.a().c(fVar.f20282a);
                }
            } else if (coordinatorLayout.p(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                com.google.android.material.snackbar.g.a().b(fVar.f20282a);
            }
            return super.k(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public final boolean w(View view) {
            this.f20277j.getClass();
            return view instanceof g;
        }
    }

    public class a implements Handler.Callback {
        /* JADX WARN: Code duplicated, block: B:22:0x0093  */
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NonNull Message message) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
            int i10 = message.what;
            if (i10 == 0) {
                BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) message.obj;
                g gVar = baseTransientBottomBar.f20266i;
                if (gVar.getParent() == null) {
                    ViewGroup.LayoutParams layoutParams = gVar.getLayoutParams();
                    if (layoutParams instanceof CoordinatorLayout.f) {
                        CoordinatorLayout.f fVar = (CoordinatorLayout.f) layoutParams;
                        Behavior behavior = new Behavior();
                        f fVar2 = behavior.f20277j;
                        fVar2.getClass();
                        fVar2.f20282a = baseTransientBottomBar.f20276s;
                        behavior.f19574b = new com.google.android.material.snackbar.e(baseTransientBottomBar);
                        fVar.b(behavior);
                        fVar.f14542g = 80;
                    }
                    gVar.f20294k = true;
                    baseTransientBottomBar.f20264g.addView(gVar);
                    gVar.f20294k = false;
                    baseTransientBottomBar.e();
                    gVar.setVisibility(4);
                }
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                if (gVar.isLaidOut()) {
                    baseTransientBottomBar.d();
                } else {
                    baseTransientBottomBar.f20274q = true;
                }
                return true;
            }
            if (i10 != 1) {
                return false;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
            int i11 = message.arg1;
            AccessibilityManager accessibilityManager = baseTransientBottomBar2.f20275r;
            if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
                baseTransientBottomBar2.b();
            } else {
                g gVar2 = baseTransientBottomBar2.f20266i;
                if (gVar2.getVisibility() != 0) {
                    baseTransientBottomBar2.b();
                } else if (gVar2.getAnimationMode() == 1) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(baseTransientBottomBar2.f20261d);
                    valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.snackbar.a(baseTransientBottomBar2));
                    valueAnimatorOfFloat.setDuration(baseTransientBottomBar2.f20259b);
                    valueAnimatorOfFloat.addListener(new D6.a(baseTransientBottomBar2, i11));
                    valueAnimatorOfFloat.start();
                } else {
                    ValueAnimator valueAnimator = new ValueAnimator();
                    int height = gVar2.getHeight();
                    ViewGroup.LayoutParams layoutParams2 = gVar2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    }
                    valueAnimator.setIntValues(0, height);
                    valueAnimator.setInterpolator(baseTransientBottomBar2.f20262e);
                    valueAnimator.setDuration(baseTransientBottomBar2.f20260c);
                    valueAnimator.addListener(new D6.c(baseTransientBottomBar2, i11));
                    valueAnimator.addUpdateListener(new com.google.android.material.snackbar.d(baseTransientBottomBar2));
                    valueAnimator.start();
                }
            }
            return true;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            Rect rect;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f20266i == null || (context = baseTransientBottomBar.f20265h) == null) {
                return;
            }
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (Build.VERSION.SDK_INT >= 30) {
                rect = windowManager.getCurrentWindowMetrics().getBounds();
            } else {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                rect = new Rect();
                rect.right = point.x;
                rect.bottom = point.y;
            }
            int iHeight = rect.height();
            int[] iArr = new int[2];
            g gVar = baseTransientBottomBar.f20266i;
            gVar.getLocationInWindow(iArr);
            int height = (iHeight - (gVar.getHeight() + iArr[1])) + ((int) gVar.getTranslationY());
            int i10 = baseTransientBottomBar.f20272o;
            if (height >= i10) {
                baseTransientBottomBar.f20273p = i10;
                return;
            }
            ViewGroup.LayoutParams layoutParams = gVar.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f20257y, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            int i11 = baseTransientBottomBar.f20272o;
            baseTransientBottomBar.f20273p = i11;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (i11 - height) + marginLayoutParams.bottomMargin;
            gVar.requestLayout();
        }
    }

    public class c implements InterfaceC0600v {
        public c() {
        }

        @Override // E0.InterfaceC0600v
        @NonNull
        public final a0 onApplyWindowInsets(View view, @NonNull a0 a0Var) {
            int iA = a0Var.a();
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            baseTransientBottomBar.f20269l = iA;
            baseTransientBottomBar.f20270m = a0Var.b();
            baseTransientBottomBar.f20271n = a0Var.c();
            baseTransientBottomBar.e();
            return a0Var;
        }
    }

    public class d extends C0580a {
        public d() {
        }

        @Override // E0.C0580a
        public final void d(View view, @NonNull h hVar) {
            View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
            AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            hVar.a(1048576);
            accessibilityNodeInfo.setDismissable(true);
        }

        @Override // E0.C0580a
        public final boolean g(View view, int i10, Bundle bundle) {
            if (i10 != 1048576) {
                return super.g(view, i10, bundle);
            }
            BaseTransientBottomBar.this.a(3);
            return true;
        }
    }

    public class e implements com.google.android.material.snackbar.g.b {
        public e() {
        }

        @Override // com.google.android.material.snackbar.g.b
        public final void a(int i10) {
            Handler handler = BaseTransientBottomBar.f20255w;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f20282a;

        public f(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.getClass();
            swipeDismissBehavior.f19579g = Math.min(Math.max(0.0f, 0.1f), 1.0f);
            swipeDismissBehavior.f19580h = Math.min(Math.max(0.0f, 0.6f), 1.0f);
            swipeDismissBehavior.f19577e = 0;
        }
    }

    public static class g extends FrameLayout {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f20283l = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BaseTransientBottomBar<?> f20284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final l f20285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f20287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f20288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f20289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f20290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ColorStateList f20291h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public PorterDuff.Mode f20292i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Rect f20293j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f20294k;

        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public g(@NonNull Context context) {
            this(context, null);
        }

        public g(@NonNull Context context, AttributeSet attributeSet) {
            Drawable drawable;
            super(H6.a.a(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, p006a6.a.f10546J);
            if (typedArrayObtainStyledAttributes.hasValue(6)) {
                float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                L.d.s(this, dimensionPixelSize);
            }
            this.f20286c = typedArrayObtainStyledAttributes.getInt(2, 0);
            if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
                this.f20285b = l.b(context2, attributeSet, 0, 0).a();
            }
            this.f20287d = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            setBackgroundTintList(p371x6.c.a(context2, typedArrayObtainStyledAttributes, 4));
            setBackgroundTintMode(v.d(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
            this.f20288e = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
            this.f20289f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
            this.f20290g = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f20283l);
            setFocusable(true);
            if (getBackground() == null) {
                int iD = p212n6.a.d(p212n6.a.a(R.attr.colorSurface, this), p212n6.a.a(R.attr.colorOnSurface, this), getBackgroundOverlayColorAlpha());
                l lVar = this.f20285b;
                if (lVar != null) {
                    p001a1.b bVar = BaseTransientBottomBar.f20252t;
                    B6.g gVar = new B6.g(lVar);
                    gVar.n(ColorStateList.valueOf(iD));
                    drawable = gVar;
                } else {
                    Resources resources = getResources();
                    p001a1.b bVar2 = BaseTransientBottomBar.f20252t;
                    float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(dimension);
                    gradientDrawable.setColor(iD);
                    drawable = gradientDrawable;
                }
                ColorStateList colorStateList = this.f20291h;
                if (colorStateList != null) {
                    p334v0.a.C0478a.h(drawable, colorStateList);
                }
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                setBackground(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f20284a = baseTransientBottomBar;
        }

        public float getActionTextColorAlpha() {
            return this.f20288e;
        }

        public int getAnimationMode() {
            return this.f20286c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f20287d;
        }

        public int getMaxInlineActionWidth() {
            return this.f20290g;
        }

        public int getMaxWidth() {
            return this.f20289f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            WindowInsets rootWindowInsets;
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f20284a;
            if (baseTransientBottomBar != null && Build.VERSION.SDK_INT >= 29 && (rootWindowInsets = baseTransientBottomBar.f20266i.getRootWindowInsets()) != null) {
                baseTransientBottomBar.f20272o = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
                baseTransientBottomBar.e();
            }
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            L.c.c(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            if (this.f20284a != null) {
                synchronized (com.google.android.material.snackbar.g.a().f20306a) {
                }
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f20284a;
            if (baseTransientBottomBar == null || !baseTransientBottomBar.f20274q) {
                return;
            }
            baseTransientBottomBar.d();
            baseTransientBottomBar.f20274q = false;
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int i12 = this.f20289f;
            if (i12 <= 0 || getMeasuredWidth() <= i12) {
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
        }

        public void setAnimationMode(int i10) {
            this.f20286c = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f20291h != null) {
                drawable = drawable.mutate();
                p334v0.a.C0478a.h(drawable, this.f20291h);
                p334v0.a.C0478a.i(drawable, this.f20292i);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f20291h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                p334v0.a.C0478a.h(drawableMutate, colorStateList);
                p334v0.a.C0478a.i(drawableMutate, this.f20292i);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f20292i = mode;
            if (getBackground() != null) {
                Drawable drawableMutate = getBackground().mutate();
                p334v0.a.C0478a.i(drawableMutate, mode);
                if (drawableMutate != getBackground()) {
                    super.setBackgroundDrawable(drawableMutate);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f20294k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.f20293j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f20284a;
            if (baseTransientBottomBar != null) {
                p001a1.b bVar = BaseTransientBottomBar.f20252t;
                baseTransientBottomBar.e();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f20283l);
            super.setOnClickListener(onClickListener);
        }
    }

    public BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull View view, @NonNull D6.e eVar) {
        this.f20268k = new b();
        this.f20276s = new e();
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (eVar == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f20264g = viewGroup;
        this.f20267j = eVar;
        this.f20265h = context;
        s.c(context, s.f36169a, "Theme.AppCompat");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f20256x);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        g gVar = (g) layoutInflaterFrom.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.f20266i = gVar;
        gVar.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            float actionTextColorAlpha = gVar.getActionTextColorAlpha();
            if (actionTextColorAlpha != 1.0f) {
                snackbarContentLayout.f20296b.setTextColor(p212n6.a.d(p212n6.a.a(R.attr.colorSurface, snackbarContentLayout), snackbarContentLayout.f20296b.getCurrentTextColor(), actionTextColorAlpha));
            }
            snackbarContentLayout.setMaxInlineActionWidth(gVar.getMaxInlineActionWidth());
        }
        gVar.addView(view);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        gVar.setAccessibilityLiveRegion(1);
        gVar.setImportantForAccessibility(1);
        gVar.setFitsSystemWindows(true);
        L.d.u(gVar, new c());
        L.n(gVar, new d());
        this.f20275r = (AccessibilityManager) context.getSystemService("accessibility");
        this.f20260c = i.c(context, R.attr.motionDurationLong2, 250);
        this.f20258a = i.c(context, R.attr.motionDurationLong2, 150);
        this.f20259b = i.c(context, R.attr.motionDurationMedium1, 75);
        this.f20261d = i.d(context, R.attr.motionEasingEmphasizedInterpolator, f20253u);
        this.f20263f = i.d(context, R.attr.motionEasingEmphasizedInterpolator, f20254v);
        this.f20262e = i.d(context, R.attr.motionEasingEmphasizedInterpolator, f20252t);
    }

    public BaseTransientBottomBar(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull D6.e eVar) {
        this(viewGroup.getContext(), viewGroup, view, eVar);
    }

    public final void a(int i10) {
        synchronized (com.google.android.material.snackbar.g.a().f20306a) {
        }
    }

    public final void b() {
        synchronized (com.google.android.material.snackbar.g.a().f20306a) {
        }
        ViewParent parent = this.f20266i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f20266i);
        }
    }

    public final void c() {
        synchronized (com.google.android.material.snackbar.g.a().f20306a) {
        }
    }

    public final void d() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z10 = true;
        AccessibilityManager accessibilityManager = this.f20275r;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z10 = false;
        }
        g gVar = this.f20266i;
        if (z10) {
            gVar.post(new com.google.android.material.snackbar.f(this));
            return;
        }
        if (gVar.getParent() != null) {
            gVar.setVisibility(0);
        }
        c();
    }

    public final void e() {
        g gVar = this.f20266i;
        ViewGroup.LayoutParams layoutParams = gVar.getLayoutParams();
        boolean z10 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = f20257y;
        if (!z10) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (gVar.f20293j == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (gVar.getParent() == null) {
            return;
        }
        int i10 = this.f20269l;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = gVar.f20293j;
        int i11 = rect.bottom + i10;
        int i12 = rect.left + this.f20270m;
        int i13 = rect.right + this.f20271n;
        int i14 = rect.top;
        boolean z11 = (marginLayoutParams.bottomMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13 && marginLayoutParams.topMargin == i14) ? false : true;
        if (z11) {
            marginLayoutParams.bottomMargin = i11;
            marginLayoutParams.leftMargin = i12;
            marginLayoutParams.rightMargin = i13;
            marginLayoutParams.topMargin = i14;
            gVar.requestLayout();
        }
        if ((z11 || this.f20273p != this.f20272o) && Build.VERSION.SDK_INT >= 29 && this.f20272o > 0) {
            ViewGroup.LayoutParams layoutParams2 = gVar.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams2).f14536a instanceof SwipeDismissBehavior)) {
                b bVar = this.f20268k;
                gVar.removeCallbacks(bVar);
                gVar.post(bVar);
            }
        }
    }
}
