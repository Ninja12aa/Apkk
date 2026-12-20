package n5;

import android.R;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.genexus.android.core.controls.w;
import com.genexus.android.core.ui.navigation.CustomInsetsRelativeLayout;
import com.genexus.android.layout.GxLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.medallia.digital.mobilesdk.j3;
import j4.a;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import k3.d0;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final HashMap f31594a = new a();

    class a extends LinkedHashMap {
        a() {
            put("#FFFFFF00", 0);
        }
    }

    class b extends a4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f31595a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ p3.j f31596b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ n5.a f31597c;

        b(View view, p3.j jVar, n5.a aVar) {
            this.f31595a = view;
            this.f31596b = jVar;
            this.f31597c = aVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // y3.k0
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(Drawable drawable) {
            t.I(drawable, this.f31595a, this.f31596b, this.f31597c);
        }
    }

    class c extends ViewOutlineProvider {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f31598a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f31599b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f31600c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f31601d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f31602e;

        c(int i10, int i11, int i12, int i13, int i14) {
            this.f31598a = i10;
            this.f31599b = i11;
            this.f31600c = i12;
            this.f31601d = i13;
            this.f31602e = i14;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(this.f31598a, this.f31599b, this.f31600c + view.getWidth(), view.getHeight() + this.f31601d, this.f31602e);
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ DrawerLayout f31603a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ FrameLayout f31604b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Window f31605c;

        d(DrawerLayout drawerLayout, FrameLayout frameLayout, Window window) {
            this.f31603a = drawerLayout;
            this.f31604b = frameLayout;
            this.f31605c = window;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DrawerLayout drawerLayout = this.f31603a;
            if (drawerLayout == null) {
                this.f31605c.setStatusBarColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            }
            drawerLayout.setStatusBarBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            this.f31604b.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            this.f31605c.setStatusBarColor(0);
        }
    }

    class e implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Toolbar f31606a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f31607b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f31608c;

        e(Toolbar toolbar, TextView textView, String str) {
            this.f31606a = toolbar;
            this.f31607b = textView;
            this.f31608c = str;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            t.e(this.f31606a, this.f31607b, this.f31608c);
            this.f31607b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    class f extends a4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f31609a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ p3.j f31610b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ n5.a f31611c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ a4.h f31612d;

        f(w wVar, p3.j jVar, n5.a aVar, a4.h hVar) {
            this.f31609a = wVar;
            this.f31610b = jVar;
            this.f31611c = aVar;
            this.f31612d = hVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // y3.k0
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(Drawable drawable) {
            Drawable m10 = t.m(drawable, this.f31609a, this.f31610b, this.f31611c);
            a4.h hVar = this.f31612d;
            if (hVar != null) {
                hVar.a(m10);
            }
        }
    }

    class g extends a4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f31613a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ p3.j f31614b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f31615c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ a4.h f31616d;

        g(Context context, p3.j jVar, boolean z10, a4.h hVar) {
            this.f31613a = context;
            this.f31614b = jVar;
            this.f31615c = z10;
            this.f31616d = hVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // y3.k0
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void c(Drawable drawable) {
            t.w(this.f31613a, this.f31614b, drawable, this.f31615c, this.f31616d);
        }
    }

    static /* synthetic */ class h {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f31617a;

        static {
            int[] iArr = new int[a.EnumC0238a.values().length];
            f31617a = iArr;
            try {
                iArr[a.EnumC0238a.Point.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31617a[a.EnumC0238a.Polyline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31617a[a.EnumC0238a.Polygon.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void A(p3.j jVar, AlertDialog alertDialog) {
        try {
            TextView textView = (TextView) x3.q.d(alertDialog, "mMessageView");
            if (textView != null) {
                N(textView, jVar);
            }
        } catch (IllegalAccessException | NoSuchFieldException e10) {
            g0.f34465j.e("Exception trying to reflect dialog message view", e10);
        }
    }

    public static void B(p3.j jVar, AlertDialog alertDialog) {
        p3.j Q1 = jVar.Q1();
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        if (Q1 == null || textView == null) {
            return;
        }
        N(textView, Q1);
    }

    public static void C(Activity activity, androidx.appcompat.app.a aVar, p3.j jVar) {
        n(aVar.l(), p3.a.a(jVar), p3.a.b(jVar), true, new a4.b(activity, aVar));
    }

    public static void D(androidx.appcompat.app.a aVar, p3.j jVar) {
        n(aVar.l(), jVar, p3.a.d(jVar), false, new a4.c(aVar));
    }

    public static void E(Activity activity, androidx.appcompat.app.a aVar, p3.j jVar) {
        n(activity, jVar, p3.a.f(jVar), false, new a4.d(activity, aVar, jVar));
    }

    public static void F(Activity activity, p3.j jVar) {
        Drawable k10 = k(activity, jVar, n5.a.f31544d);
        if (k10 != null) {
            activity.getWindow().setBackgroundDrawable(k10);
        }
    }

    private static void G(String str, ViewGroup viewGroup, p3.j jVar) {
        g0.f34462g.h(viewGroup, jVar, l3.i.g(str));
    }

    public static void H(k3.g0 g0Var, ViewGroup viewGroup, p3.j jVar) {
        if (v.d(g0Var.T1())) {
            G(g0Var.T1(), viewGroup, jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void I(Drawable drawable, View view, p3.j jVar, n5.a aVar) {
        Drawable g10 = g(drawable, view, jVar, aVar);
        if (g10 != null) {
            f(view, jVar);
        }
        if (g10 != null) {
            view.setBackground(g10);
        } else {
            r.e(view);
        }
        L(view, jVar.h1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void J(View view, p3.j jVar, n5.a aVar) {
        GxLayout.a aVar2;
        int i10;
        int i11;
        if (jVar == null) {
            r.e(view);
            return;
        }
        d0 d0Var = null;
        p3.r themeOverrideProperties = view instanceof d3.l ? ((d3.l) view).getThemeOverrideProperties() : null;
        r.a(view);
        GxLayout.b bVar = (GxLayout.b) n5.d.a(GxLayout.b.class, view.getLayoutParams());
        if (bVar != null && (i10 = (aVar2 = bVar.f7675c).f7665a) > 0 && (i11 = aVar2.f7666b) > 0) {
            d0Var = new d0(i10, i11);
        }
        I(l(view.getContext(), jVar, aVar, d0Var, themeOverrideProperties, new b(view, jVar, aVar)), view, jVar, aVar);
    }

    public static void K(View view, Integer num) {
        r.a(view);
        if (num != null) {
            view.setBackgroundColor(num.intValue());
        } else {
            r.e(view);
        }
    }

    public static void L(View view, Integer num) {
        r.a(view);
        if (num == null) {
            r.f(view);
            return;
        }
        view.setElevation(num.intValue());
        if (view instanceof Button) {
            view.setStateListAnimator(null);
        }
    }

    private static void M(TextView textView, p3.j jVar) {
        float c10;
        p3.p e10 = jVar.k1().e();
        if (e10.a() > 0.0d) {
            c10 = (float) e10.a();
        } else if (e10.b() > 0) {
            textView.setLineSpacing(e10.b(), 0.0f);
            return;
        } else if (e10.c() <= 0.0f) {
            return;
        } else {
            c10 = e10.c() / 100.0f;
        }
        textView.setLineSpacing(0.0f, c10);
    }

    public static void N(TextView textView, p3.j jVar) {
        O(textView, jVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void O(TextView textView, p3.j jVar, boolean z10) {
        Integer a10;
        Integer t10;
        if (jVar == null) {
            r.g(textView);
            r.h(textView);
            r.i(textView);
            textView.setPaintFlags(textView.getPaintFlags() & (-17));
            return;
        }
        p3.r themeOverrideProperties = textView instanceof d3.l ? ((d3.l) textView).getThemeOverrideProperties() : null;
        r.a(textView);
        Integer t11 = t(jVar.c1());
        if (themeOverrideProperties != null && v.d(themeOverrideProperties.c())) {
            t11 = t(themeOverrideProperties.c());
        }
        Integer t12 = t(jVar.p1());
        if (t11 == null && t12 == null) {
            r.g(textView);
        } else {
            V(textView, t11, t12, z10);
        }
        if (jVar.k1().f() != null) {
            textView.setTextSize(0, r11.intValue());
        } else {
            r.h(textView);
        }
        String b10 = jVar.k1().b();
        Typeface a11 = v.d(b10) ? g0.f34460e.a(jVar.Z1(), b10, jVar.k1().h().intValue(), jVar.k1().c(), new z3.c(textView)) : null;
        Integer g10 = jVar.k1().g();
        if (g10 == null) {
            g10 = 0;
        }
        if (a11 == null) {
            if (g10.intValue() == 0) {
                r.i(textView);
                textView.setPaintFlags(!jVar.k1().k() ? textView.getPaintFlags() | 16 : textView.getPaintFlags() & (-17));
                M(textView, jVar);
                a10 = p3.c.a(jVar);
                t10 = jVar.A1() != null ? t(jVar.A1().c1()) : null;
                if (a10 == null || t10 != null) {
                    if (a10 != null) {
                        textView.setHintTextColor(a10.intValue());
                    }
                    if (t11 == null) {
                        t11 = Integer.valueOf(textView.getCurrentTextColor());
                    }
                    Q(textView, t11, a10, t10);
                }
                return;
            }
            a11 = textView.getTypeface();
        }
        textView.setTypeface(a11, g10.intValue());
        textView.setPaintFlags(!jVar.k1().k() ? textView.getPaintFlags() | 16 : textView.getPaintFlags() & (-17));
        M(textView, jVar);
        a10 = p3.c.a(jVar);
        if (jVar.A1() != null) {
        }
        if (a10 == null) {
        }
        if (a10 != null) {
        }
        if (t11 == null) {
        }
        Q(textView, t11, a10, t10);
    }

    public static void P(TextView textView, p3.j jVar) {
        if (jVar == null) {
            return;
        }
        r.a(textView);
        Integer t10 = t(jVar.t1());
        if (t10 != null) {
            textView.setTextColor(t10.intValue());
        } else {
            r.g(textView);
        }
    }

    private static void Q(TextView textView, Integer num, Integer num2, Integer num3) {
        TextInputLayout textInputLayout = (textView.getParent() == null || !(textView.getParent() instanceof TextInputLayout)) ? null : (TextInputLayout) textView.getParent();
        if (textView.getParent() != null && textView.getParent().getParent() != null && (textView.getParent().getParent() instanceof TextInputLayout)) {
            textInputLayout = (TextInputLayout) textView.getParent().getParent();
        }
        if (textInputLayout != null) {
            if (num2 != null) {
                try {
                    Field declaredField = TextInputLayout.class.getDeclaredField("defaultHintTextColor");
                    declaredField.setAccessible(true);
                    declaredField.set(textInputLayout, new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}, new int[]{R.attr.state_pressed}, new int[0]}, new int[]{num2.intValue(), num.intValue(), num.intValue()}));
                } catch (IllegalAccessException | NoSuchFieldException unused) {
                    g0.f34465j.c("Error getting TextInputLayout inner fields");
                    return;
                }
            }
            if (num3 != null) {
                Field declaredField2 = TextInputLayout.class.getDeclaredField("focusedTextColor");
                declaredField2.setAccessible(true);
                declaredField2.set(textInputLayout, new ColorStateList(new int[][]{new int[]{0}}, new int[]{num3.intValue()}));
            }
        }
    }

    public static void R(View view, p3.j jVar) {
        p3.f H1 = jVar.H1();
        view.setPadding(H1.f32564a, H1.f32565b, H1.f32566c, H1.f32567d);
    }

    private static void S(Activity activity, Integer num) {
        Window window;
        int intValue;
        DrawerLayout drawerLayout = (DrawerLayout) activity.findViewById(i2.t.f29129y);
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(i2.t.f29089d0);
        if (drawerLayout != null) {
            drawerLayout.setStatusBarBackgroundColor(num.intValue());
            frameLayout.setBackgroundColor(num.intValue());
            window = activity.getWindow();
            intValue = 0;
        } else {
            window = activity.getWindow();
            intValue = num.intValue();
        }
        window.setStatusBarColor(intValue);
    }

    public static void T(Activity activity, p3.j jVar, boolean z10, p3.j jVar2, boolean z11) {
        Integer e10;
        WindowInsetsController insetsController;
        Integer e11 = p3.a.e(jVar);
        if (e11 == null) {
            e11 = u(activity);
        }
        if (e11 != null) {
            if (v(e11) && !z11) {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 23) {
                    e11 = j(e11);
                } else if (i10 >= 30) {
                    insetsController = activity.getWindow().getInsetsController();
                    insetsController.setSystemBarsAppearance(8, 8);
                } else {
                    U(activity);
                }
            }
            if (z10) {
                if (jVar2 == null) {
                    g0.f34465j.b("no previous theme class");
                    e10 = null;
                } else {
                    e10 = p3.a.e(jVar2);
                }
                if (e10 == null) {
                    e10 = u(activity);
                }
                if (e10 != null) {
                    ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), e10, e11);
                    ofObject.addUpdateListener(new d((DrawerLayout) activity.findViewById(i2.t.f29129y), (FrameLayout) activity.findViewById(i2.t.f29089d0), activity.getWindow()));
                    ofObject.setDuration(activity.getResources().getInteger(R.integer.config_mediumAnimTime));
                    ofObject.start();
                    return;
                }
            }
            S(activity, e11);
        }
    }

    private static void U(Activity activity) {
        activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 8192);
    }

    private static void V(TextView textView, Integer num, Integer num2, boolean z10) {
        if (num2 != null) {
            if (num == null) {
                num = Integer.valueOf(r.d(textView));
            }
            ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]}, new int[]{num2.intValue(), num2.intValue(), num.intValue()});
            if (z10) {
                colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[]{-16842910}, new int[0]}, new int[]{num2.intValue(), num2.intValue(), Color.argb(Color.alpha(num.intValue()) / 2, Color.red(num.intValue()), Color.green(num.intValue()), Color.blue(num.intValue())), num.intValue()});
            }
            textView.setTextColor(colorStateList);
            return;
        }
        if (num != null) {
            if (!z10) {
                textView.setTextColor(num.intValue());
            } else {
                textView.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{Color.argb(Color.alpha(num.intValue()) / 2, Color.red(num.intValue()), Color.green(num.intValue()), Color.blue(num.intValue())), num.intValue()}));
            }
        }
    }

    public static void W(Activity activity, p3.j jVar) {
        Toolbar toolbar = (Toolbar) activity.findViewById(i2.t.f29118s);
        if (toolbar != null) {
            try {
                TextView textView = (TextView) x3.q.d(toolbar, "mTitleTextView");
                if (textView == null && TextUtils.isEmpty(toolbar.getTitle())) {
                    toolbar.setTitle(" ");
                    toolbar.setTitle("");
                    textView = (TextView) x3.q.d(toolbar, "mTitleTextView");
                }
                if (textView != null) {
                    N(textView, jVar);
                }
            } catch (IllegalAccessException e10) {
                e = e10;
                g0.f34465j.e("Exception trying to reflect title view", e);
            } catch (NoSuchFieldException e11) {
                e = e11;
                g0.f34465j.e("Exception trying to reflect title view", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Toolbar toolbar, TextView textView, String str) {
        int width = toolbar.getWidth();
        int x10 = (int) textView.getX();
        int i10 = 0;
        for (int i11 = 0; i11 < toolbar.getChildCount(); i11++) {
            View childAt = toolbar.getChildAt(i11);
            float f10 = x10;
            if (childAt.getX() < f10 && ((int) childAt.getX()) + childAt.getWidth() > i10) {
                i10 = ((int) childAt.getX()) + childAt.getWidth();
            }
            if (childAt.getX() > f10 && ((int) childAt.getX()) < width) {
                width = (int) childAt.getX();
            }
        }
        boolean z10 = androidx.core.text.q.a(Locale.getDefault()) == 1;
        if (str.equalsIgnoreCase("center-screen")) {
            if (z10) {
                i10 = toolbar.getWidth() - width;
            }
            toolbar.setTitleMarginStart(((toolbar.getWidth() - textView.getWidth()) / 2) - i10);
        } else {
            int width2 = z10 ? x10 - i10 : (width - x10) - textView.getWidth();
            if (!str.equalsIgnoreCase("right")) {
                toolbar.setTitleMarginStart(width2 / 2);
            } else {
                toolbar.setTitleMarginStart(width2);
                toolbar.setTitleMarginEnd(0);
            }
        }
    }

    private static void f(View view, p3.j jVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int E1 = jVar.E1();
        if (E1 != 0 && (view instanceof ViewGroup)) {
            Integer[] e12 = jVar.e1();
            if (e12[0].intValue() != E1 || e12[1].intValue() != E1 || e12[2].intValue() != E1 || e12[3].intValue() != E1) {
                if (e12[0].intValue() != E1 || e12[1].intValue() != E1 || e12[2].intValue() != 0 || e12[3].intValue() != 0) {
                    if (e12[0].intValue() != 0 || e12[1].intValue() != 0 || e12[2].intValue() != E1 || e12[3].intValue() != E1) {
                        if (e12[0].intValue() == E1 && e12[1].intValue() == 0 && e12[2].intValue() == 0 && e12[3].intValue() == E1) {
                            i11 = E1;
                            i12 = 0;
                            i10 = 0;
                        } else if (e12[0].intValue() == 0 && e12[1].intValue() == E1 && e12[2].intValue() == E1 && e12[3].intValue() == 0) {
                            i12 = -E1;
                        } else {
                            if (e12[0].intValue() == E1 && e12[1].intValue() == 0 && e12[2].intValue() == 0 && e12[3].intValue() == 0) {
                                i11 = E1;
                                i13 = i11;
                                i12 = 0;
                                i10 = 0;
                                view.setOutlineProvider(new c(i12, i10, i11, i13, E1));
                                view.setClipToOutline(true);
                            }
                            if (e12[0].intValue() == 0 && e12[1].intValue() == E1 && e12[2].intValue() == 0 && e12[3].intValue() == 0) {
                                i12 = -E1;
                                i13 = E1;
                            } else if (e12[0].intValue() == 0 && e12[1].intValue() == 0 && e12[2].intValue() == E1 && e12[3].intValue() == 0) {
                                i12 = -E1;
                                i10 = i12;
                            } else {
                                if (e12[0].intValue() != 0 || e12[1].intValue() != 0 || e12[2].intValue() != 0 || e12[3].intValue() != E1) {
                                    return;
                                }
                                i10 = -E1;
                                i11 = E1;
                                i12 = 0;
                            }
                        }
                        i13 = 0;
                        view.setOutlineProvider(new c(i12, i10, i11, i13, E1));
                        view.setClipToOutline(true);
                    }
                    i10 = -E1;
                    i12 = 0;
                    i11 = 0;
                    i13 = 0;
                    view.setOutlineProvider(new c(i12, i10, i11, i13, E1));
                    view.setClipToOutline(true);
                }
                i13 = E1;
                i12 = 0;
                i10 = 0;
                i11 = 0;
                view.setOutlineProvider(new c(i12, i10, i11, i13, E1));
                view.setClipToOutline(true);
            }
            i12 = 0;
            i10 = 0;
            i11 = 0;
            i13 = 0;
            view.setOutlineProvider(new c(i12, i10, i11, i13, E1));
            view.setClipToOutline(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Drawable g(Drawable drawable, View view, p3.j jVar, n5.a aVar) {
        ColorDrawable colorDrawable;
        if (!v.d(jVar.o1()) && aVar != null && aVar.f()) {
            Integer t10 = t(jVar.n1());
            boolean z10 = aVar.e() && drawable == null && t10 == null;
            if (t10 == null) {
                t10 = r(view.getContext(), i2.q.f29049f);
            }
            if (t10 != null && !z10) {
                ColorStateList colorStateList = new ColorStateList(new int[][]{new int[0]}, new int[]{t10.intValue()});
                if (drawable != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    if (jVar.E1() > 0) {
                        Integer[] e12 = jVar.e1();
                        gradientDrawable.setCornerRadii(new float[]{e12[0].intValue(), e12[0].intValue(), e12[1].intValue(), e12[1].intValue(), e12[2].intValue(), e12[2].intValue(), e12[3].intValue(), e12[3].intValue()});
                    }
                    if (jVar.p2()) {
                        gradientDrawable.setStroke(jVar.a1() * 2, 0);
                    }
                    gradientDrawable.setColor(-1);
                    colorDrawable = gradientDrawable;
                } else {
                    colorDrawable = new ColorDrawable(-1);
                }
                return new RippleDrawable(colorStateList, drawable, colorDrawable);
            }
        }
        Drawable k10 = (v.d(jVar.n1()) || v.d(jVar.o1())) ? k(view.getContext(), jVar, n5.a.a(aVar).g(true)) : null;
        if (k10 == null) {
            if (drawable != null) {
                return drawable;
            }
            return null;
        }
        if (drawable == null) {
            drawable = r.b(view);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, k10);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, k10);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    public static void h(j4.a aVar, p3.j jVar) {
        if (jVar == null || aVar == null) {
            return;
        }
        int i10 = h.f31617a[aVar.f29515a.ordinal()];
        if (i10 == 2) {
            j4.e eVar = (j4.e) aVar;
            if (jVar.C1() > 0) {
                eVar.f29550i = Float.valueOf(jVar.C1());
            }
            eVar.f29549h = t(jVar.Y1());
            eVar.f29551j = jVar.f1();
            return;
        }
        if (i10 != 3) {
            return;
        }
        j4.d dVar = (j4.d) aVar;
        if (jVar.C1() > 0) {
            dVar.f29540j = Float.valueOf(jVar.C1());
        }
        dVar.f29539i = t(jVar.Y1());
        dVar.f29541k = t(jVar.i1());
        dVar.f29542l = jVar.f1();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Drawable i(Context context, Drawable drawable, p3.j jVar, boolean z10) {
        Object obj;
        BitmapDrawable bitmapDrawable = null;
        if (drawable == null) {
            return null;
        }
        if (z10 && jVar != null) {
            Integer v12 = jVar.v1();
            Integer s12 = jVar.s1();
            if (v12 != null && v12.intValue() > 0 && s12 != null && s12.intValue() > 0) {
                obj = n5.d.a(BitmapDrawable.class, new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(((BitmapDrawable) drawable).getBitmap(), v12.intValue(), s12.intValue(), true)));
            }
            return bitmapDrawable == null ? o(bitmapDrawable, jVar == null ? jVar.X0() : p3.d.SCALE_TO_FILL, true) : drawable;
        }
        obj = n5.d.a(BitmapDrawable.class, drawable);
        bitmapDrawable = (BitmapDrawable) obj;
        if (bitmapDrawable == null) {
        }
    }

    private static Integer j(Integer num) {
        return Integer.valueOf(androidx.core.graphics.d.c(num.intValue(), -16777216, 0.2f));
    }

    public static Drawable k(Context context, p3.j jVar, n5.a aVar) {
        return l(context, jVar, aVar, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Drawable l(Context context, p3.j jVar, n5.a aVar, d0 d0Var, p3.r rVar, a4.h hVar) {
        boolean c10;
        p3.r rVar2;
        w wVar;
        Context context2;
        p3.j jVar2;
        d0 d0Var2;
        String W0;
        w wVar2 = null;
        if (jVar == null) {
            return null;
        }
        if (rVar == null || !v.d(rVar.a())) {
            if (jVar.o2(aVar.c()) || jVar.p2()) {
                wVar2 = new w();
                c10 = aVar.c();
                rVar2 = null;
                wVar = wVar2;
                context2 = context;
                jVar2 = jVar;
                d0Var2 = d0Var;
            }
            W0 = jVar.W0();
            if (rVar != null && v.d(rVar.b())) {
                W0 = rVar.b();
            }
            if (aVar.c() && v.d(jVar.o1())) {
                W0 = jVar.o1();
            }
            if (!W0.isEmpty()) {
                return wVar2;
            }
            return m(g0.f34462g.e(context, W0, false, new f(wVar2, jVar, aVar, hVar)), wVar2, jVar, aVar);
        }
        wVar2 = new w();
        c10 = aVar.c();
        wVar = wVar2;
        context2 = context;
        jVar2 = jVar;
        d0Var2 = d0Var;
        rVar2 = rVar;
        wVar.c(context2, jVar2, c10, d0Var2, rVar2);
        W0 = jVar.W0();
        if (rVar != null) {
            W0 = rVar.b();
        }
        if (aVar.c()) {
            W0 = jVar.o1();
        }
        if (!W0.isEmpty()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Drawable m(Drawable drawable, w wVar, p3.j jVar, n5.a aVar) {
        if (drawable != null) {
            if (wVar == null) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) n5.d.a(BitmapDrawable.class, drawable);
                return bitmapDrawable != null ? o(bitmapDrawable, jVar.X0(), aVar.d()) : drawable;
            }
            if (aVar.d() && (drawable instanceof BitmapDrawable)) {
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) drawable;
                wVar.setSize(bitmapDrawable2.getIntrinsicWidth(), bitmapDrawable2.getIntrinsicHeight());
            }
            wVar.a(drawable);
        }
        return wVar;
    }

    private static void n(Context context, p3.j jVar, String str, boolean z10, a4.h hVar) {
        w(context, jVar, str.length() != 0 ? g0.f34462g.e(context, str, false, new g(context, jVar, z10, hVar)) : null, z10, hVar);
    }

    private static w o(BitmapDrawable bitmapDrawable, p3.d dVar, boolean z10) {
        w wVar = new w();
        if (z10) {
            wVar.setSize(bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
        }
        wVar.setColor(0);
        wVar.a(bitmapDrawable);
        wVar.b(dVar);
        return wVar;
    }

    private static Drawable p(Activity activity) {
        Integer r10 = r(activity, i2.q.f29050g);
        if (r10 == null) {
            r10 = 0;
        }
        return new ColorDrawable(r10.intValue());
    }

    public static String q(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        try {
            return "#" + Integer.toHexString(androidx.core.content.a.getColor(context, typedValue.resourceId)).substring(2);
        } catch (Resources.NotFoundException unused) {
            if (typedValue.coerceToString().toString().length() != 9) {
                return "#ffffff";
            }
            return "#" + typedValue.coerceToString().toString().substring(3);
        }
    }

    public static Integer r(Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{i10});
        try {
            return obtainStyledAttributes.hasValue(0) ? Integer.valueOf(obtainStyledAttributes.getColor(0, 0)) : null;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int s(String str, int i10) {
        Integer t10 = t(str);
        if (t10 == null) {
            t10 = Integer.valueOf(i10);
        }
        return t10.intValue();
    }

    public static Integer t(String str) {
        if (!v.d(str)) {
            return null;
        }
        HashMap hashMap = f31594a;
        if (hashMap.containsKey(str)) {
            return (Integer) hashMap.get(str);
        }
        String trim = str.trim();
        if (trim.startsWith("#") && trim.length() >= 9) {
            trim = "#" + trim.substring(7, 9) + trim.substring(1, 7);
        }
        int parseColor = Color.parseColor(trim);
        hashMap.put(str, Integer.valueOf(parseColor));
        return Integer.valueOf(parseColor);
    }

    private static Integer u(Activity activity) {
        return r(activity, i2.q.f29051h);
    }

    private static boolean v(Integer num) {
        return androidx.core.graphics.d.d(num.intValue()) > 0.7d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(Context context, p3.j jVar, Drawable drawable, boolean z10, a4.h hVar) {
        Drawable i10 = i(context, drawable, jVar, z10);
        if (hVar != null) {
            hVar.a(i10);
        }
    }

    public static void x(Activity activity, p3.j jVar) {
        Toolbar toolbar;
        String k10 = jVar.k("application_bar_alignment");
        if ((k10.equalsIgnoreCase("right") || k10.equalsIgnoreCase("center-space") || k10.equalsIgnoreCase("center-screen")) && (toolbar = (Toolbar) activity.findViewById(i2.t.f29118s)) != null) {
            try {
                TextView textView = (TextView) x3.q.d(toolbar, "mTitleTextView");
                if (textView != null) {
                    textView.getViewTreeObserver().addOnGlobalLayoutListener(new e(toolbar, textView, k10));
                }
            } catch (IllegalAccessException | NoSuchFieldException e10) {
                g0.f34465j.e("Exception trying to reflect title view", e10);
            }
        }
    }

    public static void y(Activity activity, androidx.appcompat.app.a aVar, p3.j jVar, boolean z10, p3.j jVar2) {
        n5.a aVar2 = n5.a.f31544d;
        Drawable k10 = k(activity, jVar, aVar2);
        if (k10 == null) {
            k10 = p(activity);
        }
        Integer h12 = jVar.h1();
        if (z10) {
            Drawable k11 = k(activity, jVar2, aVar2);
            if (k11 == null) {
                k11 = p(activity);
            }
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{k11, k10});
            transitionDrawable.setCrossFadeEnabled(true);
            aVar.u(transitionDrawable);
            transitionDrawable.startTransition(activity.getResources().getInteger(R.integer.config_mediumAnimTime));
        } else {
            aVar.u(k10);
        }
        z(activity, aVar, h12);
        Integer t10 = t(jVar.V0());
        if (t10 != null) {
            activity.setTaskDescription(new ActivityManager.TaskDescription((String) null, (Bitmap) null, androidx.core.graphics.d.k(t10.intValue(), j3.f23711c)));
        }
    }

    private static void z(Activity activity, androidx.appcompat.app.a aVar, Integer num) {
        if (num == null) {
            num = Integer.valueOf((int) activity.getResources().getDimension(i2.r.f29054a));
        }
        View findViewById = activity.findViewById(i2.t.f29125v0);
        CustomInsetsRelativeLayout customInsetsRelativeLayout = (CustomInsetsRelativeLayout) activity.findViewById(i2.t.S);
        if (findViewById != null && findViewById.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            layoutParams.height = num.intValue();
            findViewById.setLayoutParams(layoutParams);
        } else if (customInsetsRelativeLayout == null || !customInsetsRelativeLayout.getDrawShadow()) {
            aVar.B(num.intValue());
        } else {
            customInsetsRelativeLayout.setElevation(num.intValue());
        }
    }
}
