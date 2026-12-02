package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class p extends s {

    /* renamed from: s, reason: collision with root package name */
    private static final boolean f10063s = true;

    /* renamed from: e, reason: collision with root package name */
    private final int f10064e;

    /* renamed from: f, reason: collision with root package name */
    private final int f10065f;

    /* renamed from: g, reason: collision with root package name */
    private final TimeInterpolator f10066g;

    /* renamed from: h, reason: collision with root package name */
    private AutoCompleteTextView f10067h;

    /* renamed from: i, reason: collision with root package name */
    private final View.OnClickListener f10068i;

    /* renamed from: j, reason: collision with root package name */
    private final View.OnFocusChangeListener f10069j;

    /* renamed from: k, reason: collision with root package name */
    private final AccessibilityManagerCompat.TouchExplorationStateChangeListener f10070k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f10071l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10072m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f10073n;

    /* renamed from: o, reason: collision with root package name */
    private long f10074o;

    /* renamed from: p, reason: collision with root package name */
    private AccessibilityManager f10075p;

    /* renamed from: q, reason: collision with root package name */
    private ValueAnimator f10076q;

    /* renamed from: r, reason: collision with root package name */
    private ValueAnimator f10077r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            p.this.r();
            p.this.f10077r.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(r rVar) {
        super(rVar);
        this.f10068i = new View.OnClickListener() { // from class: com.google.android.material.textfield.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                p.this.J();
            }
        };
        this.f10069j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z6) {
                p.y(p.this, view, z6);
            }
        };
        this.f10070k = new AccessibilityManagerCompat.TouchExplorationStateChangeListener() { // from class: com.google.android.material.textfield.n
            @Override // androidx.core.view.accessibility.AccessibilityManagerCompat.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z6) {
                p.w(p.this, z6);
            }
        };
        this.f10074o = Long.MAX_VALUE;
        Context context = rVar.getContext();
        int i6 = t2.b.F;
        this.f10065f = c3.a.f(context, i6, 67);
        this.f10064e = c3.a.f(rVar.getContext(), i6, 50);
        this.f10066g = c3.a.g(rVar.getContext(), t2.b.K, u2.a.f15237a);
    }

    public static /* synthetic */ void A(p pVar) {
        pVar.K();
        pVar.H(false);
    }

    private static AutoCompleteTextView D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator E(int i6, float... fArr) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        ofFloat.setInterpolator(this.f10066g);
        ofFloat.setDuration(i6);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                p.x(p.this, valueAnimator);
            }
        });
        return ofFloat;
    }

    private void F() {
        this.f10077r = E(this.f10065f, 0.0f, 1.0f);
        ValueAnimator E = E(this.f10064e, 1.0f, 0.0f);
        this.f10076q = E;
        E.addListener(new a());
    }

    private boolean G() {
        long currentTimeMillis = System.currentTimeMillis() - this.f10074o;
        if (currentTimeMillis >= 0 && currentTimeMillis <= 300) {
            return false;
        }
        return true;
    }

    private void H(boolean z6) {
        if (this.f10073n != z6) {
            this.f10073n = z6;
            this.f10077r.cancel();
            this.f10076q.start();
        }
    }

    private void I() {
        this.f10067h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return p.z(p.this, view, motionEvent);
            }
        });
        if (f10063s) {
            this.f10067h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.k
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    p.A(p.this);
                }
            });
        }
        this.f10067h.setThreshold(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        if (this.f10067h == null) {
            return;
        }
        if (G()) {
            this.f10072m = false;
        }
        if (!this.f10072m) {
            if (f10063s) {
                H(!this.f10073n);
            } else {
                this.f10073n = !this.f10073n;
                r();
            }
            if (this.f10073n) {
                this.f10067h.requestFocus();
                this.f10067h.showDropDown();
                return;
            } else {
                this.f10067h.dismissDropDown();
                return;
            }
        }
        this.f10072m = false;
    }

    private void K() {
        this.f10072m = true;
        this.f10074o = System.currentTimeMillis();
    }

    public static /* synthetic */ void v(p pVar) {
        boolean isPopupShowing = pVar.f10067h.isPopupShowing();
        pVar.H(isPopupShowing);
        pVar.f10072m = isPopupShowing;
    }

    public static /* synthetic */ void w(p pVar, boolean z6) {
        int i6;
        AutoCompleteTextView autoCompleteTextView = pVar.f10067h;
        if (autoCompleteTextView != null && !q.a(autoCompleteTextView)) {
            CheckableImageButton checkableImageButton = pVar.f10112d;
            if (z6) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            ViewCompat.z0(checkableImageButton, i6);
        }
    }

    public static /* synthetic */ void x(p pVar, ValueAnimator valueAnimator) {
        pVar.getClass();
        pVar.f10112d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void y(p pVar, View view, boolean z6) {
        pVar.f10071l = z6;
        pVar.r();
        if (!z6) {
            pVar.H(false);
            pVar.f10072m = false;
        }
    }

    public static /* synthetic */ boolean z(p pVar, View view, MotionEvent motionEvent) {
        pVar.getClass();
        if (motionEvent.getAction() == 1) {
            if (pVar.G()) {
                pVar.f10072m = false;
            }
            pVar.J();
            pVar.K();
        }
        return false;
    }

    @Override // com.google.android.material.textfield.s
    public void a(Editable editable) {
        if (this.f10075p.isTouchExplorationEnabled() && q.a(this.f10067h) && !this.f10112d.hasFocus()) {
            this.f10067h.dismissDropDown();
        }
        this.f10067h.post(new Runnable() { // from class: com.google.android.material.textfield.o
            @Override // java.lang.Runnable
            public final void run() {
                p.v(p.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public int c() {
        return t2.i.f14841g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public int d() {
        if (f10063s) {
            return t2.e.f14777g;
        }
        return t2.e.f14778h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public View.OnFocusChangeListener e() {
        return this.f10069j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public View.OnClickListener f() {
        return this.f10068i;
    }

    @Override // com.google.android.material.textfield.s
    public AccessibilityManagerCompat.TouchExplorationStateChangeListener h() {
        return this.f10070k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public boolean i(int i6) {
        if (i6 != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public boolean k() {
        return this.f10071l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public boolean l() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public boolean m() {
        return this.f10073n;
    }

    @Override // com.google.android.material.textfield.s
    public void n(EditText editText) {
        this.f10067h = D(editText);
        I();
        this.f10109a.setErrorIconDrawable((Drawable) null);
        if (!q.a(editText) && this.f10075p.isTouchExplorationEnabled()) {
            ViewCompat.z0(this.f10112d, 2);
        }
        this.f10109a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.s
    public void o(View view, androidx.core.view.accessibility.p pVar) {
        if (!q.a(this.f10067h)) {
            pVar.b0(Spinner.class.getName());
        }
        if (pVar.M()) {
            pVar.l0(null);
        }
    }

    @Override // com.google.android.material.textfield.s
    public void p(View view, AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 1 && this.f10075p.isEnabled() && !q.a(this.f10067h)) {
            J();
            K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public void s() {
        F();
        this.f10075p = (AccessibilityManager) this.f10111c.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public boolean t() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.textfield.s
    public void u() {
        AutoCompleteTextView autoCompleteTextView = this.f10067h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f10063s) {
                this.f10067h.setOnDismissListener(null);
            }
        }
    }
}
