package com.medallia.digital.mobilesdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import androidx.core.view.u0;
import com.medallia.digital.mobilesdk.c3;
import com.medallia.digital.mobilesdk.i1;

/* loaded from: classes3.dex */
final class h4 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: o, reason: collision with root package name */
    private static final long f23542o = 300;

    /* renamed from: a, reason: collision with root package name */
    private final CharSequence f23543a;

    /* renamed from: b, reason: collision with root package name */
    private final i1 f23544b;

    /* renamed from: c, reason: collision with root package name */
    private final k4 f23545c;

    /* renamed from: d, reason: collision with root package name */
    private final h1 f23546d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f23547e;

    /* renamed from: f, reason: collision with root package name */
    private long f23548f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f23549g;

    /* renamed from: h, reason: collision with root package name */
    private Activity f23550h;

    /* renamed from: i, reason: collision with root package name */
    private ViewGroup f23551i = null;

    /* renamed from: j, reason: collision with root package name */
    private Animation f23552j;

    /* renamed from: k, reason: collision with root package name */
    private Animation f23553k;

    /* renamed from: l, reason: collision with root package name */
    private x f23554l;

    /* renamed from: m, reason: collision with root package name */
    private Handler f23555m;

    /* renamed from: n, reason: collision with root package name */
    private y f23556n;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23557a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23558b;

        static {
            int[] iArr = new int[l.values().length];
            f23558b = iArr;
            try {
                iArr[l.DISPLAY_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23558b[l.ADD_BANNER_TO_VIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23558b[l.REMOVE_BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[k.values().length];
            f23557a = iArr2;
            try {
                iArr2[k.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23557a[k.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23557a[k.DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23557a[k.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    class b extends t4 {
        b() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            if (h4.this.r() != null && h4.this.r().getParent() != null) {
                ((ViewGroup) h4.this.r().getParent()).removeView(h4.this.r());
            }
            h4.this.A();
        }
    }

    class c implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f23560a;

        c(x xVar) {
            this.f23560a = xVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h4 h4Var = h4.this;
            h4Var.a(this.f23560a, new c3(h4Var.p(), c3.a.buttonClicked, h4.this.r().b()));
        }
    }

    class d implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f23562a;

        d(x xVar) {
            this.f23562a = xVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h4.this.a(this.f23562a);
        }
    }

    class e extends y {

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ x f23564q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(i1 i1Var, boolean z10, k4 k4Var, x xVar) {
            super(i1Var, z10, k4Var);
            this.f23564q = xVar;
        }

        @Override // com.medallia.digital.mobilesdk.y
        public void c() {
            h4.this.a(this.f23564q);
        }

        @Override // com.medallia.digital.mobilesdk.y
        public void d() {
            h4.this.f23547e = true;
        }

        @Override // com.medallia.digital.mobilesdk.y
        public void e() {
            if (h4.this.j().f23612b == i1.c.BOTTOM) {
                x xVar = this.f23564q;
                if (xVar != null) {
                    xVar.a(new c3(h4.this.p(), c3.a.swipeDown, h4.this.r().b()));
                }
                h4.this.a(k.DOWN);
            }
        }

        @Override // com.medallia.digital.mobilesdk.y
        public void f() {
            x xVar = this.f23564q;
            if (xVar != null) {
                xVar.a(new c3(h4.this.p(), c3.a.swipeLeft, h4.this.r().b()));
            }
            h4.this.a(k.LEFT);
        }

        @Override // com.medallia.digital.mobilesdk.y
        public void g() {
            x xVar = this.f23564q;
            if (xVar != null) {
                xVar.a(new c3(h4.this.p(), c3.a.swipeRight, h4.this.r().b()));
            }
            h4.this.a(k.RIGHT);
        }

        @Override // com.medallia.digital.mobilesdk.y
        public void h() {
            if (h4.this.j().f23612b == i1.c.TOP) {
                x xVar = this.f23564q;
                if (xVar != null) {
                    xVar.a(new c3(h4.this.p(), c3.a.swipeUp, h4.this.r().b()));
                }
                h4.this.a(k.UP);
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h4.this.f23547e) {
                return;
            }
            h4.this.a(l.REMOVE_BANNER);
        }
    }

    class g extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f23567a;

        g(View view) {
            this.f23567a = view;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            this.f23567a.performAccessibilityAction(64, null);
        }
    }

    class h implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f23569a;

        h(View view) {
            this.f23569a = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        @TargetApi(16)
        public void onGlobalLayout() {
            long j10;
            this.f23569a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (h4.this.k() != null) {
                long j11 = 0;
                if (h4.this.f23548f == 0) {
                    this.f23569a.startAnimation(h4.this.k());
                    j10 = h4.this.k().getDuration();
                } else {
                    j10 = 0;
                }
                if (-1 != h4.this.j().f23611a) {
                    if (h4.this.f23548f == 0) {
                        h4.this.f23548f = System.currentTimeMillis();
                    } else {
                        j11 = System.currentTimeMillis() - h4.this.f23548f;
                    }
                    if (h4.this.r().c()) {
                        return;
                    }
                    h4 h4Var = h4.this;
                    h4Var.a((h4Var.j().f23611a - j11) + j10);
                }
            }
        }
    }

    class i implements androidx.core.view.d0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f23571a;

        i(View view) {
            this.f23571a = view;
        }

        @Override // androidx.core.view.d0
        public androidx.core.view.u0 onApplyWindowInsets(View view, androidx.core.view.u0 u0Var) {
            h4.this.a(this.f23571a, u0Var, false);
            return androidx.core.view.u0.f3110b;
        }
    }

    class j implements androidx.core.view.d0 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f23573a;

        j(View view) {
            this.f23573a = view;
        }

        @Override // androidx.core.view.d0
        public androidx.core.view.u0 onApplyWindowInsets(View view, androidx.core.view.u0 u0Var) {
            h4.this.a(this.f23573a, u0Var, true);
            return androidx.core.view.k0.e0(view, u0Var);
        }
    }

    enum k {
        UP,
        LEFT,
        RIGHT,
        DOWN;

        protected Animation a(h4 h4Var) {
            int i10 = a.f23557a[ordinal()];
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? h4Var.o() : h4Var.l() : h4Var.n() : h4Var.m();
        }
    }

    enum l {
        DISPLAY_BANNER,
        ADD_BANNER_TO_VIEW,
        REMOVE_BANNER
    }

    private h4(long j10, boolean z10, Activity activity, k4 k4Var, i1 i1Var, x xVar) {
        this.f23548f = j10;
        this.f23547e = z10;
        this.f23550h = activity;
        this.f23545c = k4Var;
        if (k4Var != null) {
            this.f23549g = k4Var.b();
        }
        this.f23544b = i1Var == null ? i1.f23610f : i1Var;
        this.f23543a = null;
        this.f23554l = xVar;
        this.f23546d = new h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        ViewGroup viewGroup;
        if (!x() || (viewGroup = (ViewGroup) r().getParent()) == null) {
            return;
        }
        viewGroup.removeView(r());
    }

    private Activity g() {
        return this.f23550h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i1 j() {
        return this.f23544b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation k() {
        if (this.f23552j == null && this.f23550h != null) {
            z();
            this.f23552j = this.f23544b.f23612b == i1.c.BOTTOM ? this.f23546d.d(r()) : this.f23546d.c(r());
        }
        return this.f23552j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation l() {
        if (this.f23553k == null && this.f23550h != null) {
            this.f23553k = this.f23546d.e(r());
        }
        return this.f23553k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation m() {
        if (this.f23550h != null) {
            this.f23553k = this.f23546d.f(r());
        }
        return this.f23553k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation n() {
        if (this.f23550h != null) {
            this.f23553k = this.f23546d.g(r());
        }
        return this.f23553k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animation o() {
        if (this.f23553k == null && this.f23550h != null) {
            this.f23553k = this.f23546d.h(r());
        }
        return this.f23553k;
    }

    private boolean v() {
        k4 k4Var = this.f23545c;
        return (k4Var == null || k4Var.getParent() == null) ? false : true;
    }

    private void z() {
        k4 r10 = r();
        View view = this.f23551i;
        if (view == null) {
            view = this.f23550h.getWindow().getDecorView();
        }
        r10.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    void B() {
        f();
    }

    long i() {
        return this.f23548f;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
    }

    c3.c p() {
        if (r() == null) {
            return null;
        }
        if (r().c()) {
            return c3.c.StickyByConfiguration;
        }
        if (w()) {
            return c3.c.StickyByGesture;
        }
        if (r().c()) {
            return null;
        }
        return c3.c.No;
    }

    CharSequence q() {
        return this.f23543a;
    }

    k4 r() {
        return this.f23545c;
    }

    ViewGroup s() {
        return this.f23551i;
    }

    void t() {
        a(j().f23612b == i1.c.BOTTOM ? k.DOWN : k.UP);
    }

    public String toString() {
        return "Banner{text=" + ((Object) this.f23543a) + ", configuration=" + this.f23544b + ", customView=" + this.f23545c + ", activity=" + this.f23550h + ", viewGroup=" + this.f23551i + ", inAnimation=" + this.f23552j + ", outAnimation=" + this.f23553k + ", bannerCallbacks=" + this.f23554l + '}';
    }

    boolean u() {
        return this.f23549g;
    }

    boolean w() {
        return this.f23547e;
    }

    boolean x() {
        return this.f23550h != null && v();
    }

    boolean y() {
        if (r() == null) {
            return false;
        }
        r().d();
        return false;
    }

    private void c() {
        this.f23550h = null;
    }

    private void d() {
        this.f23554l = null;
    }

    private void e() {
        this.f23551i = null;
    }

    private void f() {
        if (g() == null || r() == null || x()) {
            return;
        }
        x h10 = h();
        if (r().b() && r().e() != null) {
            r().e().setOnClickListener(new c(h10));
        }
        if (r().b() && r().f() != null) {
            r().f().setOnClickListener(new d(h10));
        }
        this.f23556n = new e(j(), !r().b(), this.f23545c, h10);
        r().setOnTouchListener(this.f23556n);
        a(l.ADD_BANNER_TO_VIEW);
        if (h() != null) {
            h().a();
        }
    }

    private x h() {
        return this.f23554l;
    }

    protected void b() {
        try {
            Activity g10 = g();
            if (g10 == null) {
                g10 = (Activity) g4.c().d().getBaseContext();
            }
            g10.runOnUiThread(new b());
            Handler handler = this.f23555m;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f23555m = null;
            }
            this.f23554l = null;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    static h4 a(long j10, boolean z10, Activity activity, k4 k4Var, i1 i1Var, x xVar) {
        return new h4(j10, z10, activity, k4Var, i1Var, xVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a() {
        int i10;
        if (x()) {
            return;
        }
        k4 r10 = r();
        if (r10.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) r10.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -2);
            }
            Activity g10 = g();
            if (g10 == null || g10.isFinishing()) {
                return;
            }
            if (j().f23612b != i1.c.TOP) {
                i10 = j().f23612b == i1.c.BOTTOM ? 80 : 48;
                if (g10.getWindow() != null) {
                    new Handler(Looper.getMainLooper()).postDelayed(new g(r10), f23542o);
                    a(g10.getWindow(), r10);
                    g10.getWindow().addContentView(r10, layoutParams);
                }
            }
            layoutParams.gravity = i10;
            if (g10.getWindow() != null) {
            }
        }
        r10.requestLayout();
        ViewTreeObserver viewTreeObserver = r10.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new h(r10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j10) {
        Handler handler = new Handler();
        this.f23555m = handler;
        handler.postDelayed(new f(), j10);
    }

    protected static void a(Activity activity, k4 k4Var, i1 i1Var, x xVar) {
        a(0L, false, activity, k4Var, i1Var, xVar).B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, androidx.core.view.u0 u0Var, boolean z10) {
        String str;
        try {
            Rect rect = new Rect(0, 0, 0, 0);
            androidx.core.graphics.e f10 = u0Var.f(u0.m.b());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (z10) {
                Activity activity = this.f23550h;
                if (activity != null && activity.getWindow() != null) {
                    if (v6.b(this.f23550h.getWindow())) {
                        rect.top = f10.f2853b;
                        z3.b("insetsMarginState updated with top margin API < 30");
                    }
                    if (v6.a(this.f23550h.getWindow())) {
                        rect.bottom = f10.f2855d;
                        rect.left = f10.f2852a;
                        rect.right = f10.f2854c;
                        str = "insetsMarginState updated with bottom, right, left margins API < 30";
                    }
                }
                marginLayoutParams.topMargin = rect.top;
                marginLayoutParams.bottomMargin = rect.bottom;
                marginLayoutParams.leftMargin = rect.left;
                marginLayoutParams.rightMargin = rect.right;
                view.setLayoutParams(marginLayoutParams);
                z3.b("banner view marginParams was updated");
                this.f23556n.a(rect);
            }
            rect.top = f10.f2853b;
            rect.bottom = f10.f2855d;
            rect.left = f10.f2852a;
            rect.right = f10.f2854c;
            str = "insetsMarginState updated with margins API >= 30";
            z3.b(str);
            marginLayoutParams.topMargin = rect.top;
            marginLayoutParams.bottomMargin = rect.bottom;
            marginLayoutParams.leftMargin = rect.left;
            marginLayoutParams.rightMargin = rect.right;
            view.setLayoutParams(marginLayoutParams);
            z3.b("banner view marginParams was updated");
            this.f23556n.a(rect);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private void a(Window window, View view) {
        String str;
        if (Build.VERSION.SDK_INT >= 30) {
            androidx.core.view.k0.F0(view, new i(view));
            str = "Adding insets listener to API >= 30";
        } else {
            androidx.core.view.k0.F0(window.getDecorView(), new j(view));
            str = "Adding insets listener to API < 30";
        }
        z3.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(k kVar) {
        k4 r10 = r();
        if (r10 == null) {
            return;
        }
        r10.startAnimation(kVar.a(this));
        ViewGroup viewGroup = (ViewGroup) r10.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(r10);
        }
        c();
        e();
        d();
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(l lVar) {
        int i10 = a.f23558b[lVar.ordinal()];
        if (i10 == 1) {
            f();
            return;
        }
        if (i10 == 2) {
            a();
        } else {
            if (i10 != 3) {
                return;
            }
            if (h() != null) {
                h().b(new c3(p(), c3.b.timeoutPassed, r().b()));
            }
            a(j().f23612b == i1.c.BOTTOM ? k.DOWN : k.UP);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(x xVar) {
        if (xVar != null) {
            xVar.c(new c3(p(), r().b()));
        }
        a(j().f23612b == i1.c.BOTTOM ? k.DOWN : k.UP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(x xVar, c3 c3Var) {
        if (xVar != null) {
            xVar.a(c3Var);
        }
        a(j().f23612b == i1.c.BOTTOM ? k.DOWN : k.UP);
    }
}
