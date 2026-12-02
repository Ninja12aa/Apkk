package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class x0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: n, reason: collision with root package name */
    private static x0 f1644n;

    /* renamed from: o, reason: collision with root package name */
    private static x0 f1645o;

    /* renamed from: b, reason: collision with root package name */
    private final View f1646b;

    /* renamed from: e, reason: collision with root package name */
    private final CharSequence f1647e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1648f;

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f1649g = new Runnable() { // from class: androidx.appcompat.widget.v0
        @Override // java.lang.Runnable
        public final void run() {
            x0.this.h(false);
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f1650h = new Runnable() { // from class: androidx.appcompat.widget.w0
        @Override // java.lang.Runnable
        public final void run() {
            x0.this.d();
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private int f1651i;

    /* renamed from: j, reason: collision with root package name */
    private int f1652j;

    /* renamed from: k, reason: collision with root package name */
    private y0 f1653k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f1654l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1655m;

    private x0(View view, CharSequence charSequence) {
        this.f1646b = view;
        this.f1647e = charSequence;
        this.f1648f = androidx.core.view.q.c(ViewConfiguration.get(view.getContext()));
        c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    private void b() {
        this.f1646b.removeCallbacks(this.f1649g);
    }

    private void c() {
        this.f1655m = true;
    }

    private void e() {
        this.f1646b.postDelayed(this.f1649g, ViewConfiguration.getLongPressTimeout());
    }

    private static void f(x0 x0Var) {
        x0 x0Var2 = f1644n;
        if (x0Var2 != null) {
            x0Var2.b();
        }
        f1644n = x0Var;
        if (x0Var != null) {
            x0Var.e();
        }
    }

    public static void g(View view, CharSequence charSequence) {
        x0 x0Var = f1644n;
        if (x0Var != null && x0Var.f1646b == view) {
            f(null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            x0 x0Var2 = f1645o;
            if (x0Var2 != null && x0Var2.f1646b == view) {
                x0Var2.d();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new x0(view, charSequence);
    }

    private boolean i(MotionEvent motionEvent) {
        int x6 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        if (!this.f1655m && Math.abs(x6 - this.f1651i) <= this.f1648f && Math.abs(y6 - this.f1652j) <= this.f1648f) {
            return false;
        }
        this.f1651i = x6;
        this.f1652j = y6;
        this.f1655m = false;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d() {
        if (f1645o == this) {
            f1645o = null;
            y0 y0Var = this.f1653k;
            if (y0Var != null) {
                y0Var.c();
                this.f1653k = null;
                c();
                this.f1646b.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f1644n == this) {
            f(null);
        }
        this.f1646b.removeCallbacks(this.f1650h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z6) {
        long longPressTimeout;
        long j6;
        long j7;
        if (!ViewCompat.T(this.f1646b)) {
            return;
        }
        f(null);
        x0 x0Var = f1645o;
        if (x0Var != null) {
            x0Var.d();
        }
        f1645o = this;
        this.f1654l = z6;
        y0 y0Var = new y0(this.f1646b.getContext());
        this.f1653k = y0Var;
        y0Var.e(this.f1646b, this.f1651i, this.f1652j, this.f1654l, this.f1647e);
        this.f1646b.addOnAttachStateChangeListener(this);
        if (this.f1654l) {
            j7 = 2500;
        } else {
            if ((ViewCompat.M(this.f1646b) & 1) == 1) {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j6 = 3000;
            } else {
                longPressTimeout = ViewConfiguration.getLongPressTimeout();
                j6 = 15000;
            }
            j7 = j6 - longPressTimeout;
        }
        this.f1646b.removeCallbacks(this.f1650h);
        this.f1646b.postDelayed(this.f1650h, j7);
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f1653k != null && this.f1654l) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f1646b.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                c();
                d();
            }
        } else if (this.f1646b.isEnabled() && this.f1653k == null && i(motionEvent)) {
            f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f1651i = view.getWidth() / 2;
        this.f1652j = view.getHeight() / 2;
        h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        d();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
