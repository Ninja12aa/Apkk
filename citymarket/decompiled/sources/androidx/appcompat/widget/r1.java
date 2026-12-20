package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;

/* loaded from: classes.dex */
class r1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: k, reason: collision with root package name */
    private static r1 f1931k;

    /* renamed from: l, reason: collision with root package name */
    private static r1 f1932l;

    /* renamed from: a, reason: collision with root package name */
    private final View f1933a;

    /* renamed from: b, reason: collision with root package name */
    private final CharSequence f1934b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1935c;

    /* renamed from: d, reason: collision with root package name */
    private final Runnable f1936d = new Runnable() { // from class: androidx.appcompat.widget.p1
        @Override // java.lang.Runnable
        public final void run() {
            r1.this.e();
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private final Runnable f1937e = new Runnable() { // from class: androidx.appcompat.widget.q1
        @Override // java.lang.Runnable
        public final void run() {
            r1.this.d();
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private int f1938f;

    /* renamed from: g, reason: collision with root package name */
    private int f1939g;

    /* renamed from: h, reason: collision with root package name */
    private s1 f1940h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f1941i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1942j;

    private r1(View view, CharSequence charSequence) {
        this.f1933a = view;
        this.f1934b = charSequence;
        this.f1935c = androidx.core.view.m0.c(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f1933a.removeCallbacks(this.f1936d);
    }

    private void c() {
        this.f1942j = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        i(false);
    }

    private void f() {
        this.f1933a.postDelayed(this.f1936d, ViewConfiguration.getLongPressTimeout());
    }

    private static void g(r1 r1Var) {
        r1 r1Var2 = f1931k;
        if (r1Var2 != null) {
            r1Var2.b();
        }
        f1931k = r1Var;
        if (r1Var != null) {
            r1Var.f();
        }
    }

    public static void h(View view, CharSequence charSequence) {
        r1 r1Var = f1931k;
        if (r1Var != null && r1Var.f1933a == view) {
            g(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new r1(view, charSequence);
            return;
        }
        r1 r1Var2 = f1932l;
        if (r1Var2 != null && r1Var2.f1933a == view) {
            r1Var2.d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    private boolean j(MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (!this.f1942j && Math.abs(x10 - this.f1938f) <= this.f1935c && Math.abs(y10 - this.f1939g) <= this.f1935c) {
            return false;
        }
        this.f1938f = x10;
        this.f1939g = y10;
        this.f1942j = false;
        return true;
    }

    void d() {
        if (f1932l == this) {
            f1932l = null;
            s1 s1Var = this.f1940h;
            if (s1Var != null) {
                s1Var.c();
                this.f1940h = null;
                c();
                this.f1933a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1931k == this) {
            g(null);
        }
        this.f1933a.removeCallbacks(this.f1937e);
    }

    void i(boolean z10) {
        long longPressTimeout;
        long j10;
        long j11;
        if (androidx.core.view.k0.V(this.f1933a)) {
            g(null);
            r1 r1Var = f1932l;
            if (r1Var != null) {
                r1Var.d();
            }
            f1932l = this;
            this.f1941i = z10;
            s1 s1Var = new s1(this.f1933a.getContext());
            this.f1940h = s1Var;
            s1Var.e(this.f1933a, this.f1938f, this.f1939g, this.f1941i, this.f1934b);
            this.f1933a.addOnAttachStateChangeListener(this);
            if (this.f1941i) {
                j11 = 2500;
            } else {
                if ((androidx.core.view.k0.P(this.f1933a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j10 = 15000;
                }
                j11 = j10 - longPressTimeout;
            }
            this.f1933a.removeCallbacks(this.f1937e);
            this.f1933a.postDelayed(this.f1937e, j11);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1940h != null && this.f1941i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1933a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f1933a.isEnabled() && this.f1940h == null && j(motionEvent)) {
            g(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1938f = view.getWidth() / 2;
        this.f1939g = view.getHeight() / 2;
        i(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }
}
