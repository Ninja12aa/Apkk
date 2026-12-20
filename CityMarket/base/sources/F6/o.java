package F6;

import E0.L;
import E0.T;
import E0.V;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: DropdownMenuEndIconDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TimeInterpolator f2034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f2035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f2036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f2037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final B.r f2038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2039l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2040m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2041n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f2043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f2044q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f2045r;

    /* JADX WARN: Type inference failed for: r0v1, types: [F6.l] */
    public o(@NonNull com.google.android.material.textfield.a aVar) {
        super(aVar);
        this.f2036i = new k(this, 0);
        this.f2037j = new View.OnFocusChangeListener() { // from class: F6.l
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                o oVar = this.f2028a;
                oVar.f2039l = z10;
                oVar.q();
                if (z10) {
                    return;
                }
                oVar.t(false);
                oVar.f2040m = false;
            }
        };
        this.f2038k = new B.r(this, 1);
        this.f2042o = Long.MAX_VALUE;
        this.f2033f = p340v6.i.c(aVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f2032e = p340v6.i.c(aVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f2034g = p340v6.i.d(aVar.getContext(), R.attr.motionEasingLinearInterpolator, p022b6.b.f16263a);
    }

    @Override // F6.q
    public final void a() {
        if (this.f2043p.isTouchExplorationEnabled() && p.a(this.f2035h) && !this.f2049d.hasFocus()) {
            this.f2035h.dismissDropDown();
        }
        this.f2035h.post(new m(this, 0));
    }

    @Override // F6.q
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // F6.q
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // F6.q
    public final View.OnFocusChangeListener e() {
        return this.f2037j;
    }

    @Override // F6.q
    public final View.OnClickListener f() {
        return this.f2036i;
    }

    @Override // F6.q
    public final F0.b h() {
        return this.f2038k;
    }

    @Override // F6.q
    public final boolean i(int i10) {
        return i10 != 0;
    }

    @Override // F6.q
    public final boolean j() {
        return this.f2039l;
    }

    @Override // F6.q
    public final boolean l() {
        return this.f2041n;
    }

    @Override // F6.q
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f2035h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: F6.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                o oVar = this.f2024a;
                oVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - oVar.f2042o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        oVar.f2040m = false;
                    }
                    oVar.u();
                    oVar.f2040m = true;
                    oVar.f2042o = System.currentTimeMillis();
                }
                return false;
            }
        });
        this.f2035h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: F6.j
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                o oVar = this.f2025a;
                oVar.f2040m = true;
                oVar.f2042o = System.currentTimeMillis();
                oVar.t(false);
            }
        });
        this.f2035h.setThreshold(0);
        TextInputLayout textInputLayout = this.f2046a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!p.a(editText) && this.f2043p.isTouchExplorationEnabled()) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            this.f2049d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // F6.q
    public final void n(@NonNull F0.h hVar) {
        boolean zA = p.a(this.f2035h);
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
        if (!zA) {
            accessibilityNodeInfo.setClassName(Spinner.class.getName());
        }
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // F6.q
    @SuppressLint({"WrongConstant"})
    public final void o(@NonNull AccessibilityEvent accessibilityEvent) {
        if (!this.f2043p.isEnabled() || p.a(this.f2035h)) {
            return;
        }
        boolean z10 = accessibilityEvent.getEventType() == 32768 && this.f2041n && !this.f2035h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            u();
            this.f2040m = true;
            this.f2042o = System.currentTimeMillis();
        }
    }

    @Override // F6.q
    public final void r() {
        int i10 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f2034g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f2033f);
        valueAnimatorOfFloat.addUpdateListener(new T(this, i10));
        this.f2045r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f2032e);
        valueAnimatorOfFloat2.addUpdateListener(new T(this, i10));
        this.f2044q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new n(this));
        this.f2043p = (AccessibilityManager) this.f2048c.getSystemService("accessibility");
    }

    @Override // F6.q
    @SuppressLint({"ClickableViewAccessibility"})
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.f2035h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f2035h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z10) {
        if (this.f2041n != z10) {
            this.f2041n = z10;
            this.f2045r.cancel();
            this.f2044q.start();
        }
    }

    public final void u() {
        if (this.f2035h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f2042o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f2040m = false;
        }
        if (this.f2040m) {
            this.f2040m = false;
            return;
        }
        t(!this.f2041n);
        if (!this.f2041n) {
            this.f2035h.dismissDropDown();
        } else {
            this.f2035h.requestFocus();
            this.f2035h.showDropDown();
        }
    }
}
