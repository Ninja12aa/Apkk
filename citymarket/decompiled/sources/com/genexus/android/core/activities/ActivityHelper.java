package com.genexus.android.core.activities;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.genexus.android.core.controls.GxToolbar;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ActivityHelper {

    /* renamed from: a, reason: collision with root package name */
    private static s4.o f6498a = null;

    /* renamed from: b, reason: collision with root package name */
    private static Activity f6499b = null;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f6500c = false;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f6501d = false;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f6502e = false;

    /* renamed from: f, reason: collision with root package name */
    private static List f6503f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private static HashSet f6504g = new HashSet();

    /* renamed from: h, reason: collision with root package name */
    private static boolean f6505h = false;

    /* renamed from: i, reason: collision with root package name */
    private static final androidx.lifecycle.d f6506i = new androidx.lifecycle.d() { // from class: com.genexus.android.core.activities.ActivityHelper.1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.d
        public void a(androidx.lifecycle.o oVar) {
            z zVar = (z) n5.d.a(z.class, ActivityHelper.j());
            if (zVar != 0) {
                if (ActivityHelper.W(ActivityHelper.j())) {
                    try {
                        zVar.n().I(d4.n.f26143c);
                    } catch (IllegalStateException e10) {
                        u3.g0.f34465j.d("MyLifecycleObserver OnResume Refresh failed " + e10.getMessage());
                    }
                }
                new l3.a(u3.g0.f34456a.get()).g((Context) zVar);
            }
        }

        @Override // androidx.lifecycle.d
        public /* synthetic */ void b(androidx.lifecycle.o oVar) {
            androidx.lifecycle.c.a(this, oVar);
        }

        @Override // androidx.lifecycle.d
        public /* synthetic */ void d(androidx.lifecycle.o oVar) {
            androidx.lifecycle.c.c(this, oVar);
        }

        @Override // androidx.lifecycle.d
        public /* synthetic */ void e(androidx.lifecycle.o oVar) {
            androidx.lifecycle.c.f(this, oVar);
        }

        @Override // androidx.lifecycle.d
        public /* synthetic */ void f(androidx.lifecycle.o oVar) {
            androidx.lifecycle.c.b(this, oVar);
        }

        @Override // androidx.lifecycle.d
        public /* synthetic */ void g(androidx.lifecycle.o oVar) {
            androidx.lifecycle.c.e(this, oVar);
        }
    };

    public interface a {
        void a();
    }

    public static void A(Activity activity) {
        if (f6498a == null && (activity instanceof s4.o)) {
            f6498a = (s4.o) activity;
            u();
        }
        i2.b.l(activity);
    }

    public static void B(Activity activity) {
        i2.b.m(activity);
    }

    public static void C(int i10) {
        f6504g.add(Integer.valueOf(i10));
    }

    public static void D(a aVar) {
        f6503f.remove(aVar);
    }

    public static void E(Activity activity) {
        c4.a.e(activity, 5);
        c4.a.e(activity, 2);
    }

    public static void F(Activity activity, e3.e0 e0Var, boolean z10) {
        I(activity, e0Var, z10);
        M(activity, false);
    }

    public static void G(Activity activity, e3.e0 e0Var, boolean z10) {
        L(activity, e0Var.h(), z10, true);
        M(activity, true);
    }

    public static void H(Activity activity) {
        c4.a.e(activity, 9);
    }

    public static void I(Activity activity, e3.e0 e0Var, boolean z10) {
        p3.j d10 = e0Var != null ? e0Var.d() : null;
        if (d10 == null) {
            d10 = u3.g0.f34475t.i("ApplicationBars");
        }
        K(activity, d10, z10);
    }

    public static void J(Activity activity, p3.j jVar) {
        K(activity, jVar, false);
    }

    public static void K(Activity activity, p3.j jVar, boolean z10) {
        L(activity, jVar, z10, false);
    }

    public static void L(Activity activity, p3.j jVar, boolean z10, boolean z11) {
        p3.j f10;
        androidx.appcompat.app.a a10 = c4.a.a(activity);
        if (a10 == null || jVar == null || (f10 = f(activity)) == jVar) {
            return;
        }
        if (f10 != null && jVar.w1()) {
            u3.g0.f34465j.g("setActionBarThemeClass not apply empty class " + jVar.getName());
            return;
        }
        n.b(activity, "ApplicationBarThemeClass", jVar);
        n5.t.y(activity, a10, jVar, z10, f10);
        n5.t.W(activity, jVar);
        n5.t.T(activity, jVar, z10, f10, z11);
        n5.t.x(activity, jVar);
        n5.t.D(a10, jVar);
        n5.t.E(activity, a10, jVar);
        n5.t.C(activity, a10, jVar);
    }

    private static void M(Activity activity, boolean z10) {
        GxToolbar gxToolbar = (GxToolbar) activity.findViewById(i2.t.f29118s);
        if (gxToolbar != null) {
            gxToolbar.setTransparentMode(z10);
        }
    }

    public static void N(Activity activity, boolean z10) {
        androidx.appcompat.app.a a10 = c4.a.a(activity);
        if (a10 != null) {
            if (z10) {
                a10.J();
            } else {
                a10.m();
            }
        }
    }

    public static void O(Activity activity, boolean z10) {
        if ((activity instanceof GenexusActivity) && (((GenexusActivity) activity).s() instanceof g5.c)) {
            return;
        }
        N(activity, z10);
    }

    public static boolean P(Activity activity) {
        f3.h e10 = x3.n.e();
        if (e10 != f3.h.UNDEFINED) {
            r2 = e10 != u3.g0.f34458c.e();
            Q(activity, e10);
        }
        return r2;
    }

    public static void Q(Activity activity, f3.h hVar) {
        if (hVar != f3.h.UNDEFINED) {
            activity.setRequestedOrientation(hVar == f3.h.PORTRAIT ? 7 : 6);
        }
    }

    public static void R(boolean z10) {
        f6505h = z10;
    }

    public static void S(Activity activity) {
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        T(activity);
    }

    private static void T(Activity activity) {
        activity.getWindow().getDecorView().setSystemUiVisibility(1280);
    }

    public static void U(androidx.appcompat.app.d dVar) {
        dVar.setSupportActionBar((Toolbar) dVar.findViewById(i2.t.f29118s));
    }

    public static void V(androidx.appcompat.app.d dVar) {
        U(dVar);
        View findViewById = dVar.findViewById(i2.t.f29125v0);
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean W(Activity activity) {
        if (activity instanceof z) {
            Iterator it = ((z) activity).F().iterator();
            while (it.hasNext()) {
                if (((s4.j) it.next()) instanceof s4.s) {
                    return false;
                }
            }
        }
        if (f6501d) {
            f6501d = false;
            return false;
        }
        if (f6502e) {
            f6502e = false;
            return false;
        }
        if (a3.a.f429a.b()) {
            return false;
        }
        return u3.g0.f34456a.getLifecycle().f();
    }

    private static void X(Activity activity) {
        try {
            View findViewById = activity.findViewById(R.id.content);
            if (findViewById != null) {
                Z(findViewById);
                if (findViewById instanceof ViewGroup) {
                    Y((ViewGroup) findViewById);
                }
            }
            System.gc();
        } catch (Throwable unused) {
        }
    }

    private static void Y(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof WebView) {
                viewGroup.removeViewAt(i10);
                childCount--;
                i10--;
            }
            Z(childAt);
            if (childAt instanceof ViewGroup) {
                Y((ViewGroup) childAt);
            }
            i10++;
        }
        try {
            viewGroup.removeAllViews();
        } catch (UnsupportedOperationException unused) {
        }
    }

    private static void Z(View view) {
        try {
            view.setOnClickListener(null);
            view.setOnCreateContextMenuListener(null);
            view.setOnFocusChangeListener(null);
            view.setOnKeyListener(null);
            view.setOnLongClickListener(null);
            view.setOnClickListener(null);
            view.setOnTouchListener(null);
            view.setTag(i2.t.f29107m0, null);
        } catch (Throwable unused) {
        }
        Drawable background = view.getBackground();
        if (background != null) {
            background.setCallback(null);
        }
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setCallback(null);
            }
            imageView.setImageDrawable(null);
            imageView.setBackground(null);
        }
        if (view instanceof WebView) {
            view.destroyDrawingCache();
            ((WebView) view).destroy();
        }
    }

    public static void b(Activity activity, List list) {
        if (c4.a.c(activity)) {
            com.genexus.android.core.controls.a aVar = new com.genexus.android.core.controls.a(activity);
            k3.w wVar = new k3.w(null);
            wVar.setName(aVar.getName());
            View b10 = aVar.b();
            b10.setTag(com.genexus.android.layout.s.f7720a, wVar);
            b10.setTag(com.genexus.android.layout.s.f7721b, aVar.getThemeClass());
            b10.setTag(com.genexus.android.layout.s.f7723d, Boolean.TRUE);
            list.add(aVar);
        }
    }

    public static void c(a aVar) {
        f6503f.add(aVar);
    }

    public static void d(Activity activity, e3.e0 e0Var) {
        p3.j j10;
        androidx.appcompat.app.a a10 = c4.a.a(activity);
        if (a10 != null && o(activity)) {
            e(activity, e0Var, a10);
        }
        if (activity.getParent() == null && (j10 = u3.g0.f34475t.j()) != null) {
            n5.t.F(activity, j10);
        }
        c4.a.f(activity, ModuleDescriptor.MODULE_VERSION);
    }

    private static void e(Activity activity, e3.e0 e0Var, androidx.appcompat.app.a aVar) {
        boolean z10 = true;
        aVar.F(true);
        aVar.z(true);
        c4.a.g(activity, false);
        if (activity instanceof s4.o) {
            s4.o oVar = (s4.o) activity;
            if (oVar.i0() != null && !oVar.i0().z()) {
                z10 = false;
            }
        }
        if (e0Var == null || !z10 || !e0Var.b() || e0Var.h() == null) {
            I(activity, e0Var, false);
        } else {
            G(activity, e0Var, false);
        }
    }

    public static p3.j f(Activity activity) {
        return (p3.j) n5.d.a(p3.j.class, n.a(activity, "ApplicationBarThemeClass"));
    }

    private static Point g(WindowManager windowManager) {
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        int navigationBars;
        int displayCutout;
        Insets insetsIgnoringVisibility;
        int i10;
        int i11;
        int i12;
        int i13;
        Rect bounds;
        currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        navigationBars = WindowInsets.Type.navigationBars();
        displayCutout = WindowInsets.Type.displayCutout();
        insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(navigationBars | displayCutout);
        i10 = insetsIgnoringVisibility.right;
        i11 = insetsIgnoringVisibility.left;
        int i14 = i10 + i11;
        i12 = insetsIgnoringVisibility.top;
        i13 = insetsIgnoringVisibility.bottom;
        bounds = currentWindowMetrics.getBounds();
        return new Point(bounds.width() - i14, bounds.height() - (i12 + i13));
    }

    private static Point h(WindowManager windowManager) {
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point;
    }

    public static Point i(WindowManager windowManager) {
        return Build.VERSION.SDK_INT >= 30 ? g(windowManager) : h(windowManager);
    }

    public static Activity j() {
        return f6499b;
    }

    public static View k(Context context, String str) {
        TextView textView = new TextView(context);
        textView.setText(str);
        return textView;
    }

    public static View l(Context context, String str) {
        if (str == null) {
            str = u3.g0.f34473r.q(i2.w.f29161a0);
        }
        return k(context, String.format(u3.g0.f34473r.q(i2.w.f29200u), str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View m(z zVar) {
        return l((Context) zVar, zVar.l().d());
    }

    public static Activity n() {
        return f6498a;
    }

    public static boolean o(Activity activity) {
        androidx.appcompat.app.a a10 = c4.a.a(activity);
        return a10 != null && a10.o();
    }

    public static boolean p() {
        return f6499b != null;
    }

    public static void q(Activity activity, Bundle bundle) {
        i2.b.f(activity, bundle);
    }

    public static boolean r(int i10) {
        return i10 == 20 || i10 == 30 || i10 == 31 || f6504g.contains(Integer.valueOf(i10));
    }

    public static void s(Activity activity, int i10, int i11, Intent intent) {
        f6501d = c6.a.g(i10);
        i2.b.e(activity, i10, i11, intent);
    }

    public static void t(Activity activity) {
        if (f6498a == activity) {
            f6498a = null;
        }
        i2.b.g(activity);
        X(activity);
    }

    private static void u() {
        Iterator it = new ArrayList(f6503f).iterator();
        while (it.hasNext()) {
            ((a) it.next()).a();
        }
        if (f6500c) {
            return;
        }
        androidx.lifecycle.x.l().getLifecycle().a(f6506i);
        f6500c = true;
    }

    public static void v(Activity activity, Intent intent) {
        i2.b.h(activity, intent);
    }

    public static void w(Activity activity) {
        d.m(activity);
        i2.b.i(activity);
        if (f6499b == activity) {
            s4.o oVar = (s4.o) n5.d.a(s4.o.class, activity);
            if (oVar != null) {
                oVar.e0();
            }
            f6499b = null;
        }
    }

    public static void x(int i10, String[] strArr, int[] iArr) {
        f6502e = true;
    }

    public static boolean y(Activity activity) {
        if (!d.n(activity)) {
            return false;
        }
        Activity activity2 = f6499b;
        if (activity == activity2) {
            return true;
        }
        if (activity2 != null) {
            w(activity2);
        }
        f6505h = false;
        f6499b = activity;
        i2.b.j(activity);
        return true;
    }

    public static void z(Activity activity, Bundle bundle) {
        i2.b.k(activity, bundle);
    }
}
