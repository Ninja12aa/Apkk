package l4;

import J2.Q;
import U.L;
import U.O;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import com.linn.datcel.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class j extends o {

    /* renamed from: e, reason: collision with root package name */
    public final int f14057e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14058f;

    /* renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f14059g;

    /* renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f14060h;

    /* renamed from: i, reason: collision with root package name */
    public final Q f14061i;

    /* renamed from: j, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0976a f14062j;

    /* renamed from: k, reason: collision with root package name */
    public final e3.g f14063k;
    public boolean l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f14064n;

    /* renamed from: o, reason: collision with root package name */
    public long f14065o;

    /* renamed from: p, reason: collision with root package name */
    public AccessibilityManager f14066p;

    /* renamed from: q, reason: collision with root package name */
    public ValueAnimator f14067q;

    /* renamed from: r, reason: collision with root package name */
    public ValueAnimator f14068r;

    public j(n nVar) {
        super(nVar);
        this.f14061i = new Q(this, 4);
        this.f14062j = new ViewOnFocusChangeListenerC0976a(this, 1);
        this.f14063k = new e3.g(this, 5);
        this.f14065o = Long.MAX_VALUE;
        this.f14058f = p8.a.x(R.attr.motionDurationShort3, 67, nVar.getContext());
        this.f14057e = p8.a.x(R.attr.motionDurationShort3, 50, nVar.getContext());
        this.f14059g = p8.a.y(nVar.getContext(), R.attr.motionEasingLinearInterpolator, P3.a.f5305a);
    }

    @Override // l4.o
    public final void a() {
        if (this.f14066p.isTouchExplorationEnabled() && E2.e.s(this.f14060h) && !this.f14100d.hasFocus()) {
            this.f14060h.dismissDropDown();
        }
        this.f14060h.post(new com.google.android.material.timepicker.e(this, 11));
    }

    @Override // l4.o
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // l4.o
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // l4.o
    public final View.OnFocusChangeListener e() {
        return this.f14062j;
    }

    @Override // l4.o
    public final View.OnClickListener f() {
        return this.f14061i;
    }

    @Override // l4.o
    public final e3.g h() {
        return this.f14063k;
    }

    @Override // l4.o
    public final boolean i(int i9) {
        return i9 != 0;
    }

    @Override // l4.o
    public final boolean j() {
        return this.l;
    }

    @Override // l4.o
    public final boolean l() {
        return this.f14064n;
    }

    @Override // l4.o
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f14060h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: l4.h
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                j jVar = j.this;
                jVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long currentTimeMillis = System.currentTimeMillis() - jVar.f14065o;
                    if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                        jVar.m = false;
                    }
                    jVar.u();
                    jVar.m = true;
                    jVar.f14065o = System.currentTimeMillis();
                }
                return false;
            }
        });
        this.f14060h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: l4.i
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                j jVar = j.this;
                jVar.m = true;
                jVar.f14065o = System.currentTimeMillis();
                jVar.t(false);
            }
        });
        this.f14060h.setThreshold(0);
        TextInputLayout textInputLayout = this.f14097a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!E2.e.s(editText) && this.f14066p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = L.f6624a;
            this.f14100d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // l4.o
    public final void n(V.g gVar) {
        boolean s5 = E2.e.s(this.f14060h);
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6901a;
        if (!s5) {
            accessibilityNodeInfo.setClassName(Spinner.class.getName());
        }
        if (Build.VERSION.SDK_INT >= 26 ? accessibilityNodeInfo.isShowingHintText() : gVar.e(4)) {
            gVar.j(null);
        }
    }

    @Override // l4.o
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (!this.f14066p.isEnabled() || E2.e.s(this.f14060h)) {
            return;
        }
        boolean z8 = accessibilityEvent.getEventType() == 32768 && this.f14064n && !this.f14060h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z8) {
            u();
            this.m = true;
            this.f14065o = System.currentTimeMillis();
        }
    }

    @Override // l4.o
    public final void r() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f14059g;
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.setDuration(this.f14058f);
        ofFloat.addUpdateListener(new O(this));
        this.f14068r = ofFloat;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        ofFloat2.setInterpolator(timeInterpolator);
        ofFloat2.setDuration(this.f14057e);
        ofFloat2.addUpdateListener(new O(this));
        this.f14067q = ofFloat2;
        ofFloat2.addListener(new R3.a(this, 4));
        this.f14066p = (AccessibilityManager) this.f14099c.getSystemService("accessibility");
    }

    @Override // l4.o
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.f14060h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f14060h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z8) {
        if (this.f14064n != z8) {
            this.f14064n = z8;
            this.f14068r.cancel();
            this.f14067q.start();
        }
    }

    public final void u() {
        if (this.f14060h == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.f14065o;
        if (currentTimeMillis < 0 || currentTimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        t(!this.f14064n);
        if (!this.f14064n) {
            this.f14060h.dismissDropDown();
        } else {
            this.f14060h.requestFocus();
            this.f14060h.showDropDown();
        }
    }
}
