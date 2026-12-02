package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.p;
import androidx.core.view.accessibility.q;
import androidx.core.view.accessibility.r;
import androidx.customview.widget.FocusStrategy;
import java.util.ArrayList;
import java.util.List;
import k.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a extends androidx.core.view.a {

    /* renamed from: n, reason: collision with root package name */
    private static final Rect f3142n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o, reason: collision with root package name */
    private static final FocusStrategy.BoundsAdapter f3143o = new C0034a();

    /* renamed from: p, reason: collision with root package name */
    private static final FocusStrategy.CollectionAdapter f3144p = new b();

    /* renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f3149h;

    /* renamed from: i, reason: collision with root package name */
    private final View f3150i;

    /* renamed from: j, reason: collision with root package name */
    private c f3151j;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f3145d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    private final Rect f3146e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    private final Rect f3147f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    private final int[] f3148g = new int[2];

    /* renamed from: k, reason: collision with root package name */
    int f3152k = Integer.MIN_VALUE;

    /* renamed from: l, reason: collision with root package name */
    int f3153l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    private int f3154m = Integer.MIN_VALUE;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.customview.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0034a implements FocusStrategy.BoundsAdapter {
        C0034a() {
        }

        @Override // androidx.customview.widget.FocusStrategy.BoundsAdapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p pVar, Rect rect) {
            pVar.m(rect);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements FocusStrategy.CollectionAdapter {
        b() {
        }

        @Override // androidx.customview.widget.FocusStrategy.CollectionAdapter
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public p a(h hVar, int i6) {
            return (p) hVar.k(i6);
        }

        @Override // androidx.customview.widget.FocusStrategy.CollectionAdapter
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(h hVar) {
            return hVar.j();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class c extends q {
        c() {
        }

        @Override // androidx.core.view.accessibility.q
        public p b(int i6) {
            return p.Q(a.this.H(i6));
        }

        @Override // androidx.core.view.accessibility.q
        public p d(int i6) {
            int i7;
            if (i6 == 2) {
                i7 = a.this.f3152k;
            } else {
                i7 = a.this.f3153l;
            }
            if (i7 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i7);
        }

        @Override // androidx.core.view.accessibility.q
        public boolean f(int i6, int i7, Bundle bundle) {
            return a.this.P(i6, i7, bundle);
        }
    }

    public a(View view) {
        if (view != null) {
            this.f3150i = view;
            this.f3149h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
            view.setFocusable(true);
            if (ViewCompat.z(view) == 0) {
                ViewCompat.z0(view, 1);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("View may not be null");
    }

    private static Rect D(View view, int i6, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 == 130) {
                        rect.set(0, -1, width, -1);
                        return rect;
                    }
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                rect.set(-1, 0, -1, height);
                return rect;
            }
            rect.set(0, height, width, height);
            return rect;
        }
        rect.set(width, 0, width, height);
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f3150i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f3150i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        if (parent == null) {
            return false;
        }
        return true;
    }

    private static int F(int i6) {
        if (i6 != 19) {
            if (i6 != 21) {
                if (i6 != 22) {
                    return 130;
                }
                return 66;
            }
            return 17;
        }
        return 33;
    }

    private boolean G(int i6, Rect rect) {
        p pVar;
        p pVar2;
        h y6 = y();
        int i7 = this.f3153l;
        int i8 = Integer.MIN_VALUE;
        if (i7 == Integer.MIN_VALUE) {
            pVar = null;
        } else {
            pVar = (p) y6.e(i7);
        }
        p pVar3 = pVar;
        boolean z6 = true;
        if (i6 != 1 && i6 != 2) {
            if (i6 != 17 && i6 != 33 && i6 != 66 && i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i9 = this.f3153l;
            if (i9 != Integer.MIN_VALUE) {
                z(i9, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f3150i, i6, rect2);
            }
            pVar2 = (p) FocusStrategy.c(y6, f3144p, f3143o, pVar3, rect2, i6);
        } else {
            if (ViewCompat.B(this.f3150i) != 1) {
                z6 = false;
            }
            pVar2 = (p) FocusStrategy.d(y6, f3144p, f3143o, pVar3, i6, z6, false);
        }
        if (pVar2 != null) {
            i8 = y6.h(y6.g(pVar2));
        }
        return T(i8);
    }

    private boolean Q(int i6, int i7, Bundle bundle) {
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 64) {
                    if (i7 != 128) {
                        return J(i6, i7, bundle);
                    }
                    return n(i6);
                }
                return S(i6);
            }
            return o(i6);
        }
        return T(i6);
    }

    private boolean R(int i6, Bundle bundle) {
        return ViewCompat.e0(this.f3150i, i6, bundle);
    }

    private boolean S(int i6) {
        int i7;
        if (!this.f3149h.isEnabled() || !this.f3149h.isTouchExplorationEnabled() || (i7 = this.f3152k) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            n(i7);
        }
        this.f3152k = i6;
        this.f3150i.invalidate();
        U(i6, 32768);
        return true;
    }

    private void V(int i6) {
        int i7 = this.f3154m;
        if (i7 == i6) {
            return;
        }
        this.f3154m = i6;
        U(i6, 128);
        U(i7, 256);
    }

    private boolean n(int i6) {
        if (this.f3152k == i6) {
            this.f3152k = Integer.MIN_VALUE;
            this.f3150i.invalidate();
            U(i6, 65536);
            return true;
        }
        return false;
    }

    private boolean p() {
        int i6 = this.f3153l;
        if (i6 != Integer.MIN_VALUE && J(i6, 16, null)) {
            return true;
        }
        return false;
    }

    private AccessibilityEvent q(int i6, int i7) {
        if (i6 != -1) {
            return r(i6, i7);
        }
        return s(i7);
    }

    private AccessibilityEvent r(int i6, int i7) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i7);
        p H = H(i6);
        obtain.getText().add(H.w());
        obtain.setContentDescription(H.r());
        obtain.setScrollable(H.K());
        obtain.setPassword(H.J());
        obtain.setEnabled(H.F());
        obtain.setChecked(H.D());
        L(i6, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        obtain.setClassName(H.p());
        r.c(obtain, this.f3150i, i6);
        obtain.setPackageName(this.f3150i.getContext().getPackageName());
        return obtain;
    }

    private AccessibilityEvent s(int i6) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i6);
        this.f3150i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    private p t(int i6) {
        boolean z6;
        p O = p.O();
        O.g0(true);
        O.i0(true);
        O.b0("android.view.View");
        Rect rect = f3142n;
        O.X(rect);
        O.Y(rect);
        O.q0(this.f3150i);
        N(i6, O);
        if (O.w() == null && O.r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        O.m(this.f3146e);
        if (!this.f3146e.equals(rect)) {
            int k6 = O.k();
            if ((k6 & 64) == 0) {
                if ((k6 & 128) == 0) {
                    O.o0(this.f3150i.getContext().getPackageName());
                    O.x0(this.f3150i, i6);
                    if (this.f3152k == i6) {
                        O.V(true);
                        O.a(128);
                    } else {
                        O.V(false);
                        O.a(64);
                    }
                    if (this.f3153l == i6) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        O.a(2);
                    } else if (O.G()) {
                        O.a(1);
                    }
                    O.j0(z6);
                    this.f3150i.getLocationOnScreen(this.f3148g);
                    O.n(this.f3145d);
                    if (this.f3145d.equals(rect)) {
                        O.m(this.f3145d);
                        if (O.f2988b != -1) {
                            p O2 = p.O();
                            for (int i7 = O.f2988b; i7 != -1; i7 = O2.f2988b) {
                                O2.r0(this.f3150i, -1);
                                O2.X(f3142n);
                                N(i7, O2);
                                O2.m(this.f3146e);
                                Rect rect2 = this.f3145d;
                                Rect rect3 = this.f3146e;
                                rect2.offset(rect3.left, rect3.top);
                            }
                            O2.S();
                        }
                        this.f3145d.offset(this.f3148g[0] - this.f3150i.getScrollX(), this.f3148g[1] - this.f3150i.getScrollY());
                    }
                    if (this.f3150i.getLocalVisibleRect(this.f3147f)) {
                        this.f3147f.offset(this.f3148g[0] - this.f3150i.getScrollX(), this.f3148g[1] - this.f3150i.getScrollY());
                        if (this.f3145d.intersect(this.f3147f)) {
                            O.Y(this.f3145d);
                            if (E(this.f3145d)) {
                                O.B0(true);
                            }
                        }
                    }
                    return O;
                }
                throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            }
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
    }

    private p u() {
        p P = p.P(this.f3150i);
        ViewCompat.c0(this.f3150i, P);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (P.o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            P.d(this.f3150i, ((Integer) arrayList.get(i6)).intValue());
        }
        return P;
    }

    private h y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        h hVar = new h();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            hVar.i(((Integer) arrayList.get(i6)).intValue(), t(((Integer) arrayList.get(i6)).intValue()));
        }
        return hVar;
    }

    private void z(int i6, Rect rect) {
        H(i6).m(rect);
    }

    public final int A() {
        return this.f3153l;
    }

    protected abstract int B(float f6, float f7);

    protected abstract void C(List list);

    p H(int i6) {
        if (i6 == -1) {
            return u();
        }
        return t(i6);
    }

    public final void I(boolean z6, int i6, Rect rect) {
        int i7 = this.f3153l;
        if (i7 != Integer.MIN_VALUE) {
            o(i7);
        }
        if (z6) {
            G(i6, rect);
        }
    }

    protected abstract boolean J(int i6, int i7, Bundle bundle);

    protected abstract void M(p pVar);

    protected abstract void N(int i6, p pVar);

    protected abstract void O(int i6, boolean z6);

    boolean P(int i6, int i7, Bundle bundle) {
        if (i6 != -1) {
            return Q(i6, i7, bundle);
        }
        return R(i7, bundle);
    }

    public final boolean T(int i6) {
        int i7;
        if ((!this.f3150i.isFocused() && !this.f3150i.requestFocus()) || (i7 = this.f3153l) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            o(i7);
        }
        if (i6 == Integer.MIN_VALUE) {
            return false;
        }
        this.f3153l = i6;
        O(i6, true);
        U(i6, 8);
        return true;
    }

    public final boolean U(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.f3149h.isEnabled() || (parent = this.f3150i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f3150i, q(i6, i7));
    }

    @Override // androidx.core.view.a
    public q b(View view) {
        if (this.f3151j == null) {
            this.f3151j = new c();
        }
        return this.f3151j;
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void g(View view, p pVar) {
        super.g(view, pVar);
        M(pVar);
    }

    public final boolean o(int i6) {
        if (this.f3153l != i6) {
            return false;
        }
        this.f3153l = Integer.MIN_VALUE;
        O(i6, false);
        U(i6, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.f3149h.isEnabled() && this.f3149h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f3154m == Integer.MIN_VALUE) {
                    return false;
                }
                V(Integer.MIN_VALUE);
                return true;
            }
            int B = B(motionEvent.getX(), motionEvent.getY());
            V(B);
            if (B != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean w(KeyEvent keyEvent) {
        int i6 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int F = F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z6 = false;
                                while (i6 < repeatCount && G(F, null)) {
                                    i6++;
                                    z6 = true;
                                }
                                return z6;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return G(1, null);
                }
            }
        }
        return false;
    }

    public final int x() {
        return this.f3152k;
    }

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void L(int i6, AccessibilityEvent accessibilityEvent) {
    }
}
