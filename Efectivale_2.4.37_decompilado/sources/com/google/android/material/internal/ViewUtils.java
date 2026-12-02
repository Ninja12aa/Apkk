package com.google.android.material.internal;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ViewUtils {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnApplyWindowInsetsListener {
        WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, d dVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f9662b;

        a(View view) {
            this.f9662b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.f9662b.getContext().getSystemService("input_method")).showSoftInput(this.f9662b, 1);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements androidx.core.view.OnApplyWindowInsetsListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ OnApplyWindowInsetsListener f9663a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f9664b;

        b(OnApplyWindowInsetsListener onApplyWindowInsetsListener, d dVar) {
            this.f9663a = onApplyWindowInsetsListener;
            this.f9664b = dVar;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            return this.f9663a.a(view, windowInsetsCompat, new d(this.f9664b));
        }
    }

    public static void a(View view, OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        ViewCompat.C0(view, new b(onApplyWindowInsetsListener, new d(ViewCompat.G(view), view.getPaddingTop(), ViewCompat.F(view), view.getPaddingBottom())));
        j(view);
    }

    public static float b(Context context, int i6) {
        return TypedValue.applyDimension(1, i6, context.getResources().getDisplayMetrics());
    }

    public static Integer c(View view) {
        if (view.getBackground() instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) view.getBackground()).getColor());
        }
        return null;
    }

    private static InputMethodManager d(View view) {
        return (InputMethodManager) ContextCompat.h(view.getContext(), InputMethodManager.class);
    }

    public static float e(View view) {
        float f6 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f6 += ViewCompat.w((View) parent);
        }
        return f6;
    }

    public static void f(View view) {
        g(view, true);
    }

    public static void g(View view, boolean z6) {
        WindowInsetsControllerCompat L;
        if (z6 && (L = ViewCompat.L(view)) != null) {
            L.a(WindowInsetsCompat.Type.a());
            return;
        }
        InputMethodManager d6 = d(view);
        if (d6 != null) {
            d6.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean h(View view) {
        if (ViewCompat.B(view) == 1) {
            return true;
        }
        return false;
    }

    public static PorterDuff.Mode i(int i6, PorterDuff.Mode mode) {
        if (i6 != 3) {
            if (i6 != 5) {
                if (i6 != 9) {
                    switch (i6) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    public static void j(View view) {
        if (ViewCompat.T(view)) {
            ViewCompat.m0(view);
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void k(View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public int f9665a;

        /* renamed from: b, reason: collision with root package name */
        public int f9666b;

        /* renamed from: c, reason: collision with root package name */
        public int f9667c;

        /* renamed from: d, reason: collision with root package name */
        public int f9668d;

        public d(int i6, int i7, int i8, int i9) {
            this.f9665a = i6;
            this.f9666b = i7;
            this.f9667c = i8;
            this.f9668d = i9;
        }

        public d(d dVar) {
            this.f9665a = dVar.f9665a;
            this.f9666b = dVar.f9666b;
            this.f9667c = dVar.f9667c;
            this.f9668d = dVar.f9668d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            ViewCompat.m0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
