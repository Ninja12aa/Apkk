package androidx.core.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.a;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.p;
import j$.util.Objects;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ViewCompat {

    /* renamed from: c, reason: collision with root package name */
    private static Field f2920c;

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f2918a = new AtomicInteger(1);

    /* renamed from: b, reason: collision with root package name */
    private static WeakHashMap f2919b = null;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f2921d = false;

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f2922e = {p.c.f14274b, p.c.f14275c, p.c.f14286n, p.c.f14297y, p.c.B, p.c.C, p.c.D, p.c.E, p.c.F, p.c.G, p.c.f14276d, p.c.f14277e, p.c.f14278f, p.c.f14279g, p.c.f14280h, p.c.f14281i, p.c.f14282j, p.c.f14283k, p.c.f14284l, p.c.f14285m, p.c.f14287o, p.c.f14288p, p.c.f14289q, p.c.f14290r, p.c.f14291s, p.c.f14292t, p.c.f14293u, p.c.f14294v, p.c.f14295w, p.c.f14296x, p.c.f14298z, p.c.A};

    /* renamed from: f, reason: collision with root package name */
    private static final OnReceiveContentViewBehavior f2923f = new OnReceiveContentViewBehavior() { // from class: androidx.core.view.o
        @Override // androidx.core.view.OnReceiveContentViewBehavior
        public final ContentInfoCompat a(ContentInfoCompat contentInfoCompat) {
            return ViewCompat.a(contentInfoCompat);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private static final e f2924g = new e();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface FocusDirection {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface FocusRealDirection {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface FocusRelativeDirection {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface NestedScrollType {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnUnhandledKeyEventListenerCompat {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ScrollAxis {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ScrollIndicators {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends f {
        a(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean d(View view) {
            return Boolean.valueOf(p.d(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void e(View view, Boolean bool) {
            p.i(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends f {
        b(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public CharSequence d(View view) {
            return p.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void e(View view, CharSequence charSequence) {
            p.h(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c extends f {
        c(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public CharSequence d(View view) {
            return r.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void e(View view, CharSequence charSequence) {
            r.c(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d extends f {
        d(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean d(View view) {
            return Boolean.valueOf(p.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void e(View view, Boolean bool) {
            p.g(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.ViewCompat.f
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        private final int f2926a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f2927b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2928c;

        /* renamed from: d, reason: collision with root package name */
        private final int f2929d;

        f(int i6, Class cls, int i7) {
            this(i6, cls, 0, i7);
        }

        private boolean b() {
            return true;
        }

        private boolean c() {
            if (Build.VERSION.SDK_INT >= this.f2928c) {
                return true;
            }
            return false;
        }

        boolean a(Boolean bool, Boolean bool2) {
            boolean z6;
            boolean z7;
            if (bool != null && bool.booleanValue()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (bool2 != null && bool2.booleanValue()) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6 != z7) {
                return false;
            }
            return true;
        }

        abstract Object d(View view);

        abstract void e(View view, Object obj);

        Object f(View view) {
            if (c()) {
                return d(view);
            }
            if (b()) {
                Object tag = view.getTag(this.f2926a);
                if (this.f2927b.isInstance(tag)) {
                    return tag;
                }
                return null;
            }
            return null;
        }

        void g(View view, Object obj) {
            if (c()) {
                e(view, obj);
            } else if (b() && h(f(view), obj)) {
                ViewCompat.j(view);
                view.setTag(this.f2926a, obj);
                ViewCompat.Y(view, this.f2929d);
            }
        }

        abstract boolean h(Object obj, Object obj2);

        f(int i6, Class cls, int i7, int i8) {
            this.f2926a = i6;
            this.f2927b = cls;
            this.f2929d = i7;
            this.f2928c = i8;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class g {
        @DoNotInline
        static boolean a(@NonNull View view) {
            return view.hasOnClickListeners();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class h {
        @DoNotInline
        static AccessibilityNodeProvider a(View view) {
            return view.getAccessibilityNodeProvider();
        }

        @DoNotInline
        static boolean b(View view) {
            return view.getFitsSystemWindows();
        }

        @DoNotInline
        static int c(View view) {
            return view.getImportantForAccessibility();
        }

        @DoNotInline
        static int d(View view) {
            return view.getMinimumHeight();
        }

        @DoNotInline
        static int e(View view) {
            return view.getMinimumWidth();
        }

        @DoNotInline
        static ViewParent f(View view) {
            return view.getParentForAccessibility();
        }

        @DoNotInline
        static int g(View view) {
            return view.getWindowSystemUiVisibility();
        }

        @DoNotInline
        static boolean h(View view) {
            return view.hasOverlappingRendering();
        }

        @DoNotInline
        static boolean i(View view) {
            return view.hasTransientState();
        }

        @DoNotInline
        static boolean j(View view, int i6, Bundle bundle) {
            return view.performAccessibilityAction(i6, bundle);
        }

        @DoNotInline
        static void k(View view) {
            view.postInvalidateOnAnimation();
        }

        @DoNotInline
        static void l(View view, int i6, int i7, int i8, int i9) {
            view.postInvalidateOnAnimation(i6, i7, i8, i9);
        }

        @DoNotInline
        static void m(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        @DoNotInline
        static void n(View view, Runnable runnable, long j6) {
            view.postOnAnimationDelayed(runnable, j6);
        }

        @DoNotInline
        static void o(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }

        @DoNotInline
        static void p(View view) {
            view.requestFitSystemWindows();
        }

        @DoNotInline
        static void q(View view, Drawable drawable) {
            view.setBackground(drawable);
        }

        @DoNotInline
        static void r(View view, boolean z6) {
            view.setHasTransientState(z6);
        }

        @DoNotInline
        static void s(View view, int i6) {
            view.setImportantForAccessibility(i6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class i {
        @DoNotInline
        static int a() {
            return View.generateViewId();
        }

        @DoNotInline
        static Display b(@NonNull View view) {
            return view.getDisplay();
        }

        @DoNotInline
        static int c(View view) {
            return view.getLabelFor();
        }

        @DoNotInline
        static int d(View view) {
            return view.getLayoutDirection();
        }

        @DoNotInline
        static int e(View view) {
            return view.getPaddingEnd();
        }

        @DoNotInline
        static int f(View view) {
            return view.getPaddingStart();
        }

        @DoNotInline
        static boolean g(View view) {
            return view.isPaddingRelative();
        }

        @DoNotInline
        static void h(View view, int i6) {
            view.setLabelFor(i6);
        }

        @DoNotInline
        static void i(View view, Paint paint) {
            view.setLayerPaint(paint);
        }

        @DoNotInline
        static void j(View view, int i6) {
            view.setLayoutDirection(i6);
        }

        @DoNotInline
        static void k(View view, int i6, int i7, int i8, int i9) {
            view.setPaddingRelative(i6, i7, i8, i9);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class j {
        @DoNotInline
        static Rect a(@NonNull View view) {
            return view.getClipBounds();
        }

        @DoNotInline
        static boolean b(@NonNull View view) {
            return view.isInLayout();
        }

        @DoNotInline
        static void c(@NonNull View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class k {
        @DoNotInline
        static int a(View view) {
            return view.getAccessibilityLiveRegion();
        }

        @DoNotInline
        static boolean b(@NonNull View view) {
            return view.isAttachedToWindow();
        }

        @DoNotInline
        static boolean c(@NonNull View view) {
            return view.isLaidOut();
        }

        @DoNotInline
        static boolean d(@NonNull View view) {
            return view.isLayoutDirectionResolved();
        }

        @DoNotInline
        static void e(ViewParent viewParent, View view, View view2, int i6) {
            viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i6);
        }

        @DoNotInline
        static void f(View view, int i6) {
            view.setAccessibilityLiveRegion(i6);
        }

        @DoNotInline
        static void g(AccessibilityEvent accessibilityEvent, int i6) {
            accessibilityEvent.setContentChangeTypes(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class l {
        @DoNotInline
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        @DoNotInline
        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class m {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            WindowInsetsCompat f2930a = null;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f2931b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ OnApplyWindowInsetsListener f2932c;

            a(View view, OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
                this.f2931b = view;
                this.f2932c = onApplyWindowInsetsListener;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsetsCompat y6 = WindowInsetsCompat.y(windowInsets, view);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 30) {
                    m.a(windowInsets, this.f2931b);
                    if (y6.equals(this.f2930a)) {
                        return this.f2932c.a(view, y6).w();
                    }
                }
                this.f2930a = y6;
                WindowInsetsCompat a7 = this.f2932c.a(view, y6);
                if (i6 >= 30) {
                    return a7.w();
                }
                ViewCompat.m0(view);
                return a7.w();
            }
        }

        @DoNotInline
        static void a(@NonNull WindowInsets windowInsets, @NonNull View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(p.c.S);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        @DoNotInline
        static WindowInsetsCompat b(@NonNull View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull Rect rect) {
            WindowInsets w6 = windowInsetsCompat.w();
            if (w6 != null) {
                return WindowInsetsCompat.y(view.computeSystemWindowInsets(w6, rect), view);
            }
            rect.setEmpty();
            return windowInsetsCompat;
        }

        @DoNotInline
        static boolean c(@NonNull View view, float f6, float f7, boolean z6) {
            return view.dispatchNestedFling(f6, f7, z6);
        }

        @DoNotInline
        static boolean d(@NonNull View view, float f6, float f7) {
            return view.dispatchNestedPreFling(f6, f7);
        }

        @DoNotInline
        static boolean e(View view, int i6, int i7, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i6, i7, iArr, iArr2);
        }

        @DoNotInline
        static boolean f(View view, int i6, int i7, int i8, int i9, int[] iArr) {
            return view.dispatchNestedScroll(i6, i7, i8, i9, iArr);
        }

        @DoNotInline
        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        @DoNotInline
        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        @DoNotInline
        static float i(View view) {
            return view.getElevation();
        }

        @Nullable
        @DoNotInline
        public static WindowInsetsCompat j(@NonNull View view) {
            return WindowInsetsCompat.a.a(view);
        }

        @DoNotInline
        static String k(View view) {
            return view.getTransitionName();
        }

        @DoNotInline
        static float l(View view) {
            return view.getTranslationZ();
        }

        @DoNotInline
        static float m(@NonNull View view) {
            return view.getZ();
        }

        @DoNotInline
        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        @DoNotInline
        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        @DoNotInline
        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        @DoNotInline
        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        @DoNotInline
        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        @DoNotInline
        static void s(View view, float f6) {
            view.setElevation(f6);
        }

        @DoNotInline
        static void t(View view, boolean z6) {
            view.setNestedScrollingEnabled(z6);
        }

        @DoNotInline
        static void u(@NonNull View view, @Nullable OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(p.c.L, onApplyWindowInsetsListener);
            }
            if (onApplyWindowInsetsListener == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(p.c.S));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, onApplyWindowInsetsListener));
            }
        }

        @DoNotInline
        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        @DoNotInline
        static void w(View view, float f6) {
            view.setTranslationZ(f6);
        }

        @DoNotInline
        static void x(@NonNull View view, float f6) {
            view.setZ(f6);
        }

        @DoNotInline
        static boolean y(View view, int i6) {
            return view.startNestedScroll(i6);
        }

        @DoNotInline
        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class n {
        @Nullable
        public static WindowInsetsCompat a(@NonNull View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            WindowInsetsCompat x6 = WindowInsetsCompat.x(rootWindowInsets);
            x6.u(x6);
            x6.d(view.getRootView());
            return x6;
        }

        @DoNotInline
        static int b(@NonNull View view) {
            return view.getScrollIndicators();
        }

        @DoNotInline
        static void c(@NonNull View view, int i6) {
            view.setScrollIndicators(i6);
        }

        @DoNotInline
        static void d(@NonNull View view, int i6, int i7) {
            view.setScrollIndicators(i6, i7);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class o {
        @DoNotInline
        static void a(@NonNull View view, Collection<View> collection, int i6) {
            view.addKeyboardNavigationClusters(collection, i6);
        }

        @DoNotInline
        static int b(View view) {
            return view.getImportantForAutofill();
        }

        @DoNotInline
        static int c(@NonNull View view) {
            return view.getNextClusterForwardId();
        }

        @DoNotInline
        static boolean d(@NonNull View view) {
            return view.hasExplicitFocusable();
        }

        @DoNotInline
        static boolean e(@NonNull View view) {
            return view.isFocusedByDefault();
        }

        @DoNotInline
        static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        @DoNotInline
        static boolean g(@NonNull View view) {
            return view.isKeyboardNavigationCluster();
        }

        @DoNotInline
        static View h(@NonNull View view, View view2, int i6) {
            return view.keyboardNavigationClusterSearch(view2, i6);
        }

        @DoNotInline
        static boolean i(@NonNull View view) {
            return view.restoreDefaultFocus();
        }

        @DoNotInline
        static void j(@NonNull View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        @DoNotInline
        static void k(@NonNull View view, boolean z6) {
            view.setFocusedByDefault(z6);
        }

        @DoNotInline
        static void l(View view, int i6) {
            view.setImportantForAutofill(i6);
        }

        @DoNotInline
        static void m(@NonNull View view, boolean z6) {
            view.setKeyboardNavigationCluster(z6);
        }

        @DoNotInline
        static void n(View view, int i6) {
            view.setNextClusterForwardId(i6);
        }

        @DoNotInline
        static void o(@NonNull View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class p {
        @DoNotInline
        static void a(@NonNull View view, @NonNull final OnUnhandledKeyEventListenerCompat onUnhandledKeyEventListenerCompat) {
            int i6 = p.c.R;
            k.g gVar = (k.g) view.getTag(i6);
            if (gVar == null) {
                gVar = new k.g();
                view.setTag(i6, gVar);
            }
            Objects.requireNonNull(onUnhandledKeyEventListenerCompat);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.p
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return ViewCompat.OnUnhandledKeyEventListenerCompat.this.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            gVar.put(onUnhandledKeyEventListenerCompat, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        @DoNotInline
        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @DoNotInline
        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        @DoNotInline
        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        @DoNotInline
        static void e(@NonNull View view, @NonNull OnUnhandledKeyEventListenerCompat onUnhandledKeyEventListenerCompat) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            k.g gVar = (k.g) view.getTag(p.c.R);
            if (gVar != null && (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) gVar.get(onUnhandledKeyEventListenerCompat)) != null) {
                view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
            }
        }

        @DoNotInline
        static <T> T f(View view, int i6) {
            return (T) view.requireViewById(i6);
        }

        @DoNotInline
        static void g(View view, boolean z6) {
            view.setAccessibilityHeading(z6);
        }

        @DoNotInline
        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @DoNotInline
        static void i(View view, boolean z6) {
            view.setScreenReaderFocusable(z6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class q {
        @DoNotInline
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        @DoNotInline
        static List<Rect> b(View view) {
            return view.getSystemGestureExclusionRects();
        }

        @DoNotInline
        static void c(@NonNull View view, @NonNull Context context, @NonNull int[] iArr, @Nullable AttributeSet attributeSet, @NonNull TypedArray typedArray, int i6, int i7) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i6, i7);
        }

        @DoNotInline
        static void d(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class r {
        @DoNotInline
        static CharSequence a(View view) {
            return view.getStateDescription();
        }

        @Nullable
        public static WindowInsetsControllerCompat b(@NonNull View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return WindowInsetsControllerCompat.d(windowInsetsController);
            }
            return null;
        }

        @DoNotInline
        static void c(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class s {
        @Nullable
        @DoNotInline
        public static String[] a(@NonNull View view) {
            return view.getReceiveContentMimeTypes();
        }

        @Nullable
        @DoNotInline
        public static ContentInfoCompat b(@NonNull View view, @NonNull ContentInfoCompat contentInfoCompat) {
            ContentInfo f6 = contentInfoCompat.f();
            ContentInfo performReceiveContent = view.performReceiveContent(f6);
            if (performReceiveContent == null) {
                return null;
            }
            if (performReceiveContent == f6) {
                return contentInfoCompat;
            }
            return ContentInfoCompat.g(performReceiveContent);
        }

        @DoNotInline
        public static void c(@NonNull View view, @Nullable String[] strArr, @Nullable OnReceiveContentListener onReceiveContentListener) {
            if (onReceiveContentListener == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new t(onReceiveContentListener));
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class t implements android.view.OnReceiveContentListener {

        /* renamed from: a, reason: collision with root package name */
        private final OnReceiveContentListener f2933a;

        t(OnReceiveContentListener onReceiveContentListener) {
            this.f2933a = onReceiveContentListener;
        }

        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            ContentInfoCompat g6 = ContentInfoCompat.g(contentInfo);
            ContentInfoCompat a7 = this.f2933a.a(view, g6);
            if (a7 == null) {
                return null;
            }
            if (a7 == g6) {
                return contentInfo;
            }
            return a7.f();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class u {

        /* renamed from: d, reason: collision with root package name */
        private static final ArrayList f2934d = new ArrayList();

        /* renamed from: a, reason: collision with root package name */
        private WeakHashMap f2935a = null;

        /* renamed from: b, reason: collision with root package name */
        private SparseArray f2936b = null;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference f2937c = null;

        u() {
        }

        static u a(View view) {
            int i6 = p.c.Q;
            u uVar = (u) view.getTag(i6);
            if (uVar == null) {
                u uVar2 = new u();
                view.setTag(i6, uVar2);
                return uVar2;
            }
            return uVar;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f2935a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View c7 = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c7 != null) {
                            return c7;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray d() {
            if (this.f2936b == null) {
                this.f2936b = new SparseArray();
            }
            return this.f2936b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(p.c.R);
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((OnUnhandledKeyEventListenerCompat) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }

        private void g() {
            WeakHashMap weakHashMap = this.f2935a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f2934d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f2935a == null) {
                        this.f2935a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f2934d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f2935a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f2935a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View c7 = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c7 != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(c7));
                }
            }
            if (c7 != null) {
                return true;
            }
            return false;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int indexOfKey;
            WeakReference weakReference2 = this.f2937c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f2937c = new WeakReference(keyEvent);
            SparseArray d6 = d();
            if (keyEvent.getAction() == 1 && (indexOfKey = d6.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                weakReference = (WeakReference) d6.valueAt(indexOfKey);
                d6.removeAt(indexOfKey);
            } else {
                weakReference = null;
            }
            if (weakReference == null) {
                weakReference = (WeakReference) d6.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && ViewCompat.T(view)) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static int A(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return o.b(view);
        }
        return 0;
    }

    public static void A0(View view, int i6) {
        if (Build.VERSION.SDK_INT >= 26) {
            o.l(view, i6);
        }
    }

    public static int B(View view) {
        return i.d(view);
    }

    public static void B0(View view, int i6) {
        i.h(view, i6);
    }

    public static int C(View view) {
        return h.d(view);
    }

    public static void C0(View view, OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        m.u(view, onApplyWindowInsetsListener);
    }

    public static int D(View view) {
        return h.e(view);
    }

    public static void D0(View view, int i6, int i7, int i8, int i9) {
        i.k(view, i6, i7, i8, i9);
    }

    public static String[] E(View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            return s.a(view);
        }
        return (String[]) view.getTag(p.c.N);
    }

    public static void E0(View view, boolean z6) {
        o0().g(view, Boolean.valueOf(z6));
    }

    public static int F(View view) {
        return i.e(view);
    }

    public static void F0(View view, int i6, int i7) {
        n.d(view, i6, i7);
    }

    public static int G(View view) {
        return i.f(view);
    }

    public static void G0(View view, String str) {
        m.v(view, str);
    }

    public static ViewParent H(View view) {
        return h.f(view);
    }

    private static void H0(View view) {
        if (z(view) == 0) {
            z0(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (z((View) parent) == 4) {
                z0(view, 2);
                return;
            }
        }
    }

    public static WindowInsetsCompat I(View view) {
        return n.a(view);
    }

    private static f I0() {
        return new c(p.c.P, CharSequence.class, 64, 30);
    }

    public static CharSequence J(View view) {
        return (CharSequence) I0().f(view);
    }

    public static void J0(View view) {
        m.z(view);
    }

    public static String K(View view) {
        return m.k(view);
    }

    public static WindowInsetsControllerCompat L(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return r.b(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window == null) {
                    return null;
                }
                return w.a(window, view);
            }
        }
        return null;
    }

    public static int M(View view) {
        return h.g(view);
    }

    public static float N(View view) {
        return m.m(view);
    }

    public static boolean O(View view) {
        if (m(view) != null) {
            return true;
        }
        return false;
    }

    public static boolean P(View view) {
        return g.a(view);
    }

    public static boolean Q(View view) {
        return h.h(view);
    }

    public static boolean R(View view) {
        return h.i(view);
    }

    public static boolean S(View view) {
        Boolean bool = (Boolean) b().f(view);
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean T(View view) {
        return k.b(view);
    }

    public static boolean U(View view) {
        return k.c(view);
    }

    public static boolean V(View view) {
        return m.p(view);
    }

    public static boolean W(View view) {
        return i.g(view);
    }

    public static boolean X(View view) {
        Boolean bool = (Boolean) o0().f(view);
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    static void Y(View view, int i6) {
        boolean z6;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            if (p(view) != null && view.isShown() && view.getWindowVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            int i7 = 32;
            if (o(view) == 0 && !z6) {
                if (i6 == 32) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    view.onInitializeAccessibilityEvent(obtain);
                    obtain.setEventType(32);
                    k.g(obtain, i6);
                    obtain.setSource(view);
                    view.onPopulateAccessibilityEvent(obtain);
                    obtain.getText().add(p(view));
                    accessibilityManager.sendAccessibilityEvent(obtain);
                    return;
                }
                if (view.getParent() != null) {
                    try {
                        k.e(view.getParent(), view, view, i6);
                        return;
                    } catch (AbstractMethodError e6) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e6);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            if (!z6) {
                i7 = 2048;
            }
            obtain2.setEventType(i7);
            k.g(obtain2, i6);
            if (z6) {
                obtain2.getText().add(p(view));
                H0(view);
            }
            view.sendAccessibilityEventUnchecked(obtain2);
        }
    }

    public static void Z(View view, int i6) {
        view.offsetLeftAndRight(i6);
    }

    public static void a0(View view, int i6) {
        view.offsetTopAndBottom(i6);
    }

    private static f b() {
        return new d(p.c.J, Boolean.class, 28);
    }

    public static WindowInsetsCompat b0(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets w6 = windowInsetsCompat.w();
        if (w6 != null) {
            WindowInsets b7 = l.b(view, w6);
            if (!b7.equals(w6)) {
                return WindowInsetsCompat.y(b7, view);
            }
        }
        return windowInsetsCompat;
    }

    public static int c(View view, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        int r6 = r(view, charSequence);
        if (r6 != -1) {
            d(view, new p.a(r6, charSequence, accessibilityViewCommand));
        }
        return r6;
    }

    public static void c0(View view, androidx.core.view.accessibility.p pVar) {
        view.onInitializeAccessibilityNodeInfo(pVar.C0());
    }

    private static void d(View view, p.a aVar) {
        j(view);
        k0(aVar.b(), view);
        q(view).add(aVar);
        Y(view, 0);
    }

    private static f d0() {
        return new b(p.c.K, CharSequence.class, 8, 28);
    }

    public static androidx.core.view.u e(View view) {
        if (f2919b == null) {
            f2919b = new WeakHashMap();
        }
        androidx.core.view.u uVar = (androidx.core.view.u) f2919b.get(view);
        if (uVar == null) {
            androidx.core.view.u uVar2 = new androidx.core.view.u(view);
            f2919b.put(view, uVar2);
            return uVar2;
        }
        return uVar;
    }

    public static boolean e0(View view, int i6, Bundle bundle) {
        return h.j(view, i6, bundle);
    }

    public static WindowInsetsCompat f(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        return m.b(view, windowInsetsCompat, rect);
    }

    public static ContentInfoCompat f0(View view, ContentInfoCompat contentInfoCompat) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(contentInfoCompat);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return s.b(view, contentInfoCompat);
        }
        OnReceiveContentListener onReceiveContentListener = (OnReceiveContentListener) view.getTag(p.c.M);
        if (onReceiveContentListener != null) {
            ContentInfoCompat a7 = onReceiveContentListener.a(view, contentInfoCompat);
            if (a7 == null) {
                return null;
            }
            return x(view).a(a7);
        }
        return x(view).a(contentInfoCompat);
    }

    public static WindowInsetsCompat g(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsets w6 = windowInsetsCompat.w();
        if (w6 != null) {
            WindowInsets a7 = l.a(view, w6);
            if (!a7.equals(w6)) {
                return WindowInsetsCompat.y(a7, view);
            }
        }
        return windowInsetsCompat;
    }

    public static void g0(View view) {
        h.k(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean h(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return u.a(view).b(view, keyEvent);
    }

    public static void h0(View view, Runnable runnable) {
        h.m(view, runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return u.a(view).f(keyEvent);
    }

    public static void i0(View view, Runnable runnable, long j6) {
        h.n(view, runnable, j6);
    }

    static void j(View view) {
        androidx.core.view.a l6 = l(view);
        if (l6 == null) {
            l6 = new androidx.core.view.a();
        }
        p0(view, l6);
    }

    public static void j0(View view, int i6) {
        k0(i6, view);
        Y(view, 0);
    }

    public static int k() {
        return i.a();
    }

    private static void k0(int i6, View view) {
        List q6 = q(view);
        for (int i7 = 0; i7 < q6.size(); i7++) {
            if (((p.a) q6.get(i7)).b() == i6) {
                q6.remove(i7);
                return;
            }
        }
    }

    public static androidx.core.view.a l(View view) {
        View.AccessibilityDelegate m6 = m(view);
        if (m6 == null) {
            return null;
        }
        if (m6 instanceof a.C0029a) {
            return ((a.C0029a) m6).f2981a;
        }
        return new androidx.core.view.a(m6);
    }

    public static void l0(View view, p.a aVar, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
        if (accessibilityViewCommand == null && charSequence == null) {
            j0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, accessibilityViewCommand));
        }
    }

    private static View.AccessibilityDelegate m(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return q.a(view);
        }
        return n(view);
    }

    public static void m0(View view) {
        l.c(view);
    }

    private static View.AccessibilityDelegate n(View view) {
        if (f2921d) {
            return null;
        }
        if (f2920c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f2920c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f2921d = true;
                return null;
            }
        }
        try {
            Object obj = f2920c.get(view);
            if (!(obj instanceof View.AccessibilityDelegate)) {
                return null;
            }
            return (View.AccessibilityDelegate) obj;
        } catch (Throwable unused2) {
            f2921d = true;
            return null;
        }
    }

    public static void n0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
        if (Build.VERSION.SDK_INT >= 29) {
            q.c(view, context, iArr, attributeSet, typedArray, i6, i7);
        }
    }

    public static int o(View view) {
        return k.a(view);
    }

    private static f o0() {
        return new a(p.c.O, Boolean.class, 28);
    }

    public static CharSequence p(View view) {
        return (CharSequence) d0().f(view);
    }

    public static void p0(View view, androidx.core.view.a aVar) {
        View.AccessibilityDelegate d6;
        if (aVar == null && (m(view) instanceof a.C0029a)) {
            aVar = new androidx.core.view.a();
        }
        if (aVar == null) {
            d6 = null;
        } else {
            d6 = aVar.d();
        }
        view.setAccessibilityDelegate(d6);
    }

    private static List q(View view) {
        int i6 = p.c.H;
        ArrayList arrayList = (ArrayList) view.getTag(i6);
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            view.setTag(i6, arrayList2);
            return arrayList2;
        }
        return arrayList;
    }

    public static void q0(View view, boolean z6) {
        b().g(view, Boolean.valueOf(z6));
    }

    private static int r(View view, CharSequence charSequence) {
        boolean z6;
        List q6 = q(view);
        for (int i6 = 0; i6 < q6.size(); i6++) {
            if (TextUtils.equals(charSequence, ((p.a) q6.get(i6)).c())) {
                return ((p.a) q6.get(i6)).b();
            }
        }
        int i7 = -1;
        int i8 = 0;
        while (true) {
            int[] iArr = f2922e;
            if (i8 >= iArr.length || i7 != -1) {
                break;
            }
            int i9 = iArr[i8];
            boolean z7 = true;
            for (int i10 = 0; i10 < q6.size(); i10++) {
                if (((p.a) q6.get(i10)).b() != i9) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 &= z6;
            }
            if (z7) {
                i7 = i9;
            }
            i8++;
        }
        return i7;
    }

    public static void r0(View view, int i6) {
        k.f(view, i6);
    }

    public static ColorStateList s(View view) {
        return m.g(view);
    }

    public static void s0(View view, CharSequence charSequence) {
        d0().g(view, charSequence);
        if (charSequence != null) {
            f2924g.a(view);
        } else {
            f2924g.d(view);
        }
    }

    public static PorterDuff.Mode t(View view) {
        return m.h(view);
    }

    public static void t0(View view, Drawable drawable) {
        h.q(view, drawable);
    }

    public static Rect u(View view) {
        return j.a(view);
    }

    public static void u0(View view, ColorStateList colorStateList) {
        m.q(view, colorStateList);
    }

    public static Display v(View view) {
        return i.b(view);
    }

    public static void v0(View view, PorterDuff.Mode mode) {
        m.r(view, mode);
    }

    public static float w(View view) {
        return m.i(view);
    }

    public static void w0(View view, Rect rect) {
        j.c(view, rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static OnReceiveContentViewBehavior x(View view) {
        if (view instanceof OnReceiveContentViewBehavior) {
            return (OnReceiveContentViewBehavior) view;
        }
        return f2923f;
    }

    public static void x0(View view, float f6) {
        m.s(view, f6);
    }

    public static boolean y(View view) {
        return h.b(view);
    }

    public static void y0(View view, boolean z6) {
        h.r(view, z6);
    }

    public static int z(View view) {
        return h.c(view);
    }

    public static void z0(View view, int i6) {
        h.s(view, i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        private final WeakHashMap f2925b = new WeakHashMap();

        e() {
        }

        private void b(View view, boolean z6) {
            boolean z7;
            int i6;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6 != z7) {
                if (z7) {
                    i6 = 16;
                } else {
                    i6 = 32;
                }
                ViewCompat.Y(view, i6);
                this.f2925b.put(view, Boolean.valueOf(z7));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            h.o(view.getViewTreeObserver(), this);
        }

        void a(View view) {
            boolean z6;
            WeakHashMap weakHashMap = this.f2925b;
            if (view.isShown() && view.getWindowVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            weakHashMap.put(view, Boolean.valueOf(z6));
            view.addOnAttachStateChangeListener(this);
            if (k.b(view)) {
                c(view);
            }
        }

        void d(View view) {
            this.f2925b.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry entry : this.f2925b.entrySet()) {
                    b((View) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ ContentInfoCompat a(ContentInfoCompat contentInfoCompat) {
        return contentInfoCompat;
    }
}
