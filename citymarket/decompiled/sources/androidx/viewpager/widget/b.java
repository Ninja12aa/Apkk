package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.accessibility.g0;
import androidx.core.view.d0;
import androidx.core.view.k0;
import androidx.core.view.u0;
import com.google.common.primitives.Ints;
import com.medallia.digital.mobilesdk.j3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class b extends ViewGroup {

    /* renamed from: g0, reason: collision with root package name */
    static final int[] f4905g0 = {R.attr.layout_gravity};

    /* renamed from: h0, reason: collision with root package name */
    private static final Comparator f4906h0 = new a();

    /* renamed from: i0, reason: collision with root package name */
    private static final Interpolator f4907i0 = new InterpolatorC0083b();

    /* renamed from: j0, reason: collision with root package name */
    private static final n f4908j0 = new n();
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private float F;
    private float G;
    private int H;
    private VelocityTracker I;
    private int J;
    private int K;
    private int L;
    private int M;
    private boolean N;
    private long O;
    private EdgeEffect P;
    private EdgeEffect Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private int U;
    private List V;
    private j W;

    /* renamed from: a, reason: collision with root package name */
    private int f4909a;

    /* renamed from: a0, reason: collision with root package name */
    private j f4910a0;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f4911b;

    /* renamed from: b0, reason: collision with root package name */
    private List f4912b0;

    /* renamed from: c, reason: collision with root package name */
    private final f f4913c;

    /* renamed from: c0, reason: collision with root package name */
    private int f4914c0;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f4915d;

    /* renamed from: d0, reason: collision with root package name */
    private ArrayList f4916d0;

    /* renamed from: e, reason: collision with root package name */
    androidx.viewpager.widget.a f4917e;

    /* renamed from: e0, reason: collision with root package name */
    private final Runnable f4918e0;

    /* renamed from: f, reason: collision with root package name */
    int f4919f;

    /* renamed from: f0, reason: collision with root package name */
    private int f4920f0;

    /* renamed from: g, reason: collision with root package name */
    private int f4921g;

    /* renamed from: h, reason: collision with root package name */
    private Parcelable f4922h;

    /* renamed from: i, reason: collision with root package name */
    private ClassLoader f4923i;

    /* renamed from: j, reason: collision with root package name */
    private Scroller f4924j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4925k;

    /* renamed from: l, reason: collision with root package name */
    private k f4926l;

    /* renamed from: m, reason: collision with root package name */
    private int f4927m;

    /* renamed from: n, reason: collision with root package name */
    private Drawable f4928n;

    /* renamed from: o, reason: collision with root package name */
    private int f4929o;

    /* renamed from: p, reason: collision with root package name */
    private int f4930p;

    /* renamed from: q, reason: collision with root package name */
    private float f4931q;

    /* renamed from: r, reason: collision with root package name */
    private float f4932r;

    /* renamed from: s, reason: collision with root package name */
    private int f4933s;

    /* renamed from: t, reason: collision with root package name */
    private int f4934t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f4935u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4936v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f4937w;

    /* renamed from: x, reason: collision with root package name */
    private int f4938x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f4939y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f4940z;

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(f fVar, f fVar2) {
            return fVar.f4945b - fVar2.f4945b;
        }
    }

    /* renamed from: androidx.viewpager.widget.b$b, reason: collision with other inner class name */
    static class InterpolatorC0083b implements Interpolator {
        InterpolatorC0083b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.setScrollState(0);
            b.this.H();
        }
    }

    class d implements d0 {

        /* renamed from: a, reason: collision with root package name */
        private final Rect f4942a = new Rect();

        d() {
        }

        @Override // androidx.core.view.d0
        public u0 onApplyWindowInsets(View view, u0 u0Var) {
            u0 e02 = k0.e0(view, u0Var);
            if (e02.p()) {
                return e02;
            }
            Rect rect = this.f4942a;
            rect.left = e02.j();
            rect.top = e02.l();
            rect.right = e02.k();
            rect.bottom = e02.i();
            int childCount = b.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                u0 i11 = k0.i(b.this.getChildAt(i10), e02);
                rect.left = Math.min(i11.j(), rect.left);
                rect.top = Math.min(i11.l(), rect.top);
                rect.right = Math.min(i11.k(), rect.right);
                rect.bottom = Math.min(i11.i(), rect.bottom);
            }
            return e02.q(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface e {
    }

    static class f {

        /* renamed from: a, reason: collision with root package name */
        Object f4944a;

        /* renamed from: b, reason: collision with root package name */
        int f4945b;

        /* renamed from: c, reason: collision with root package name */
        boolean f4946c;

        /* renamed from: d, reason: collision with root package name */
        float f4947d;

        /* renamed from: e, reason: collision with root package name */
        float f4948e;

        f() {
        }
    }

    public static class g extends ViewGroup.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public boolean f4949a;

        /* renamed from: b, reason: collision with root package name */
        public int f4950b;

        /* renamed from: c, reason: collision with root package name */
        float f4951c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4952d;

        /* renamed from: e, reason: collision with root package name */
        int f4953e;

        /* renamed from: f, reason: collision with root package name */
        int f4954f;

        public g() {
            super(-1, -1);
            this.f4951c = 0.0f;
        }

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4951c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.f4905g0);
            this.f4950b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    class h extends androidx.core.view.a {
        h() {
        }

        private boolean c() {
            androidx.viewpager.widget.a aVar = b.this.f4917e;
            return aVar != null && aVar.f() > 1;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.a aVar;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(b.class.getName());
            accessibilityEvent.setScrollable(c());
            if (accessibilityEvent.getEventType() != 4096 || (aVar = b.this.f4917e) == null) {
                return;
            }
            accessibilityEvent.setItemCount(aVar.f());
            accessibilityEvent.setFromIndex(b.this.f4919f);
            accessibilityEvent.setToIndex(b.this.f4919f);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, g0 g0Var) {
            super.onInitializeAccessibilityNodeInfo(view, g0Var);
            g0Var.c0(b.class.getName());
            g0Var.x0(c());
            if (b.this.canScrollHorizontally(1)) {
                g0Var.a(4096);
            }
            if (b.this.canScrollHorizontally(-1)) {
                g0Var.a(8192);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            b bVar;
            int i11;
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            if (i10 != 4096) {
                if (i10 != 8192 || !b.this.canScrollHorizontally(-1)) {
                    return false;
                }
                bVar = b.this;
                i11 = bVar.f4919f - 1;
            } else {
                if (!b.this.canScrollHorizontally(1)) {
                    return false;
                }
                bVar = b.this;
                i11 = bVar.f4919f + 1;
            }
            bVar.setCurrentItem(i11);
            return true;
        }
    }

    public interface i {
        void onAdapterChanged(b bVar, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2);
    }

    public interface j {
        void onPageScrollStateChanged(int i10);

        void onPageScrolled(int i10, float f10, int i11);

        void onPageSelected(int i10);
    }

    private class k extends DataSetObserver {
        k() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            b.this.i();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            b.this.i();
        }
    }

    public static class l extends b0.a {
        public static final Parcelable.Creator<l> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f4957a;

        /* renamed from: b, reason: collision with root package name */
        Parcelable f4958b;

        /* renamed from: c, reason: collision with root package name */
        ClassLoader f4959c;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel) {
                return new l(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public l createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new l(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public l[] newArray(int i10) {
                return new l[i10];
            }
        }

        l(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f4957a = parcel.readInt();
            this.f4958b = parcel.readParcelable(classLoader);
            this.f4959c = classLoader;
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f4957a + "}";
        }

        @Override // b0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f4957a);
            parcel.writeParcelable(this.f4958b, i10);
        }

        public l(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class m implements j {
        @Override // androidx.viewpager.widget.b.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }

    static class n implements Comparator {
        n() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            g gVar = (g) view.getLayoutParams();
            g gVar2 = (g) view2.getLayoutParams();
            boolean z10 = gVar.f4949a;
            return z10 != gVar2.f4949a ? z10 ? 1 : -1 : gVar.f4953e - gVar2.f4953e;
        }
    }

    public b(Context context) {
        super(context);
        this.f4911b = new ArrayList();
        this.f4913c = new f();
        this.f4915d = new Rect();
        this.f4921g = -1;
        this.f4922h = null;
        this.f4923i = null;
        this.f4931q = -3.4028235E38f;
        this.f4932r = Float.MAX_VALUE;
        this.f4938x = 1;
        this.H = -1;
        this.R = true;
        this.S = false;
        this.f4918e0 = new c();
        this.f4920f0 = 0;
        x();
    }

    private boolean A(float f10, float f11) {
        return (f10 < ((float) this.B) && f11 > 0.0f) || (f10 > ((float) (getWidth() - this.B)) && f11 < 0.0f);
    }

    private void C(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.H) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.D = motionEvent.getX(i10);
            this.H = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean F(int i10) {
        if (this.f4911b.size() == 0) {
            if (this.R) {
                return false;
            }
            this.T = false;
            B(0, 0.0f, 0);
            if (this.T) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        f v10 = v();
        int clientWidth = getClientWidth();
        int i11 = this.f4927m;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = v10.f4945b;
        float f11 = ((i10 / f10) - v10.f4948e) / (v10.f4947d + (i11 / f10));
        this.T = false;
        B(i13, f11, (int) (i12 * f11));
        if (this.T) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean G(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.D - f10;
        this.D = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.f4931q * clientWidth;
        float f13 = this.f4932r * clientWidth;
        boolean z12 = false;
        f fVar = (f) this.f4911b.get(0);
        ArrayList arrayList = this.f4911b;
        f fVar2 = (f) arrayList.get(arrayList.size() - 1);
        if (fVar.f4945b != 0) {
            f12 = fVar.f4948e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (fVar2.f4945b != this.f4917e.f() - 1) {
            f13 = fVar2.f4948e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.P.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.Q.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.D += scrollX - i10;
        scrollTo(i10, getScrollY());
        F(i10);
        return z12;
    }

    private void J(int i10, int i11, int i12, int i13) {
        int min;
        if (i11 <= 0 || this.f4911b.isEmpty()) {
            f w10 = w(this.f4919f);
            min = (int) ((w10 != null ? Math.min(w10.f4948e, this.f4932r) : 0.0f) * ((i10 - getPaddingLeft()) - getPaddingRight()));
            if (min == getScrollX()) {
                return;
            } else {
                h(false);
            }
        } else if (!this.f4924j.isFinished()) {
            this.f4924j.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12));
        }
        scrollTo(min, getScrollY());
    }

    private void K() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((g) getChildAt(i10).getLayoutParams()).f4949a) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    private void N(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    private boolean O() {
        this.H = -1;
        o();
        this.P.onRelease();
        this.Q.onRelease();
        return this.P.isFinished() || this.Q.isFinished();
    }

    private void P(int i10, boolean z10, int i11, boolean z11) {
        f w10 = w(i10);
        int clientWidth = w10 != null ? (int) (getClientWidth() * Math.max(this.f4931q, Math.min(w10.f4948e, this.f4932r))) : 0;
        if (z10) {
            T(clientWidth, 0, i11);
            if (z11) {
                l(i10);
                return;
            }
            return;
        }
        if (z11) {
            l(i10);
        }
        h(false);
        scrollTo(clientWidth, 0);
        F(clientWidth);
    }

    private void U() {
        if (this.f4914c0 != 0) {
            ArrayList arrayList = this.f4916d0;
            if (arrayList == null) {
                this.f4916d0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.f4916d0.add(getChildAt(i10));
            }
            Collections.sort(this.f4916d0, f4908j0);
        }
    }

    private void f(f fVar, int i10, f fVar2) {
        int i11;
        int i12;
        f fVar3;
        f fVar4;
        int f10 = this.f4917e.f();
        int clientWidth = getClientWidth();
        float f11 = clientWidth > 0 ? this.f4927m / clientWidth : 0.0f;
        if (fVar2 != null) {
            int i13 = fVar2.f4945b;
            int i14 = fVar.f4945b;
            if (i13 < i14) {
                float f12 = fVar2.f4948e + fVar2.f4947d + f11;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= fVar.f4945b && i16 < this.f4911b.size()) {
                    while (true) {
                        fVar4 = (f) this.f4911b.get(i16);
                        if (i15 <= fVar4.f4945b || i16 >= this.f4911b.size() - 1) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    while (i15 < fVar4.f4945b) {
                        f12 += this.f4917e.i(i15) + f11;
                        i15++;
                    }
                    fVar4.f4948e = f12;
                    f12 += fVar4.f4947d + f11;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.f4911b.size() - 1;
                float f13 = fVar2.f4948e;
                while (true) {
                    i13--;
                    if (i13 < fVar.f4945b || size < 0) {
                        break;
                    }
                    while (true) {
                        fVar3 = (f) this.f4911b.get(size);
                        if (i13 >= fVar3.f4945b || size <= 0) {
                            break;
                        } else {
                            size--;
                        }
                    }
                    while (i13 > fVar3.f4945b) {
                        f13 -= this.f4917e.i(i13) + f11;
                        i13--;
                    }
                    f13 -= fVar3.f4947d + f11;
                    fVar3.f4948e = f13;
                }
            }
        }
        int size2 = this.f4911b.size();
        float f14 = fVar.f4948e;
        int i17 = fVar.f4945b;
        int i18 = i17 - 1;
        this.f4931q = i17 == 0 ? f14 : -3.4028235E38f;
        int i19 = f10 - 1;
        this.f4932r = i17 == i19 ? (fVar.f4947d + f14) - 1.0f : Float.MAX_VALUE;
        int i20 = i10 - 1;
        while (i20 >= 0) {
            f fVar5 = (f) this.f4911b.get(i20);
            while (true) {
                i12 = fVar5.f4945b;
                if (i18 <= i12) {
                    break;
                }
                f14 -= this.f4917e.i(i18) + f11;
                i18--;
            }
            f14 -= fVar5.f4947d + f11;
            fVar5.f4948e = f14;
            if (i12 == 0) {
                this.f4931q = f14;
            }
            i20--;
            i18--;
        }
        float f15 = fVar.f4948e + fVar.f4947d + f11;
        int i21 = fVar.f4945b + 1;
        int i22 = i10 + 1;
        while (i22 < size2) {
            f fVar6 = (f) this.f4911b.get(i22);
            while (true) {
                i11 = fVar6.f4945b;
                if (i21 >= i11) {
                    break;
                }
                f15 += this.f4917e.i(i21) + f11;
                i21++;
            }
            if (i11 == i19) {
                this.f4932r = (fVar6.f4947d + f15) - 1.0f;
            }
            fVar6.f4948e = f15;
            f15 += fVar6.f4947d + f11;
            i22++;
            i21++;
        }
        this.S = false;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void h(boolean z10) {
        boolean z11 = this.f4920f0 == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f4924j.isFinished()) {
                this.f4924j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f4924j.getCurrX();
                int currY = this.f4924j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        F(currX);
                    }
                }
            }
        }
        this.f4937w = false;
        for (int i10 = 0; i10 < this.f4911b.size(); i10++) {
            f fVar = (f) this.f4911b.get(i10);
            if (fVar.f4946c) {
                fVar.f4946c = false;
                z11 = true;
            }
        }
        if (z11) {
            if (z10) {
                k0.k0(this, this.f4918e0);
            } else {
                this.f4918e0.run();
            }
        }
    }

    private int j(int i10, float f10, int i11, int i12) {
        if (Math.abs(i12) <= this.L || Math.abs(i11) <= this.J) {
            i10 += (int) (f10 + (i10 >= this.f4919f ? 0.4f : 0.6f));
        } else if (i11 <= 0) {
            i10++;
        }
        if (this.f4911b.size() <= 0) {
            return i10;
        }
        return Math.max(((f) this.f4911b.get(0)).f4945b, Math.min(i10, ((f) this.f4911b.get(r4.size() - 1)).f4945b));
    }

    private void k(int i10, float f10, int i11) {
        j jVar = this.W;
        if (jVar != null) {
            jVar.onPageScrolled(i10, f10, i11);
        }
        List list = this.V;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                j jVar2 = (j) this.V.get(i12);
                if (jVar2 != null) {
                    jVar2.onPageScrolled(i10, f10, i11);
                }
            }
        }
        j jVar3 = this.f4910a0;
        if (jVar3 != null) {
            jVar3.onPageScrolled(i10, f10, i11);
        }
    }

    private void l(int i10) {
        j jVar = this.W;
        if (jVar != null) {
            jVar.onPageSelected(i10);
        }
        List list = this.V;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = (j) this.V.get(i11);
                if (jVar2 != null) {
                    jVar2.onPageSelected(i10);
                }
            }
        }
        j jVar3 = this.f4910a0;
        if (jVar3 != null) {
            jVar3.onPageSelected(i10);
        }
    }

    private void m(int i10) {
        j jVar = this.W;
        if (jVar != null) {
            jVar.onPageScrollStateChanged(i10);
        }
        List list = this.V;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                j jVar2 = (j) this.V.get(i11);
                if (jVar2 != null) {
                    jVar2.onPageScrollStateChanged(i10);
                }
            }
        }
        j jVar3 = this.f4910a0;
        if (jVar3 != null) {
            jVar3.onPageScrollStateChanged(i10);
        }
    }

    private void o() {
        this.f4939y = false;
        this.f4940z = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
    }

    private Rect s(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        int bottom = view.getBottom();
        while (true) {
            rect.bottom = bottom;
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup) || parent == this) {
                break;
            }
            view = (ViewGroup) parent;
            rect.left += view.getLeft();
            rect.right += view.getRight();
            rect.top += view.getTop();
            bottom = rect.bottom + view.getBottom();
        }
        return rect;
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.f4936v != z10) {
            this.f4936v = z10;
        }
    }

    private f v() {
        int i10;
        int clientWidth = getClientWidth();
        float f10 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f11 = clientWidth > 0 ? this.f4927m / clientWidth : 0.0f;
        f fVar = null;
        float f12 = 0.0f;
        int i11 = -1;
        int i12 = 0;
        boolean z10 = true;
        while (i12 < this.f4911b.size()) {
            f fVar2 = (f) this.f4911b.get(i12);
            if (!z10 && fVar2.f4945b != (i10 = i11 + 1)) {
                fVar2 = this.f4913c;
                fVar2.f4948e = f10 + f12 + f11;
                fVar2.f4945b = i10;
                fVar2.f4947d = this.f4917e.i(i10);
                i12--;
            }
            f fVar3 = fVar2;
            f10 = fVar3.f4948e;
            float f13 = fVar3.f4947d + f10 + f11;
            if (!z10 && scrollX < f10) {
                return fVar;
            }
            if (scrollX < f13 || i12 == this.f4911b.size() - 1) {
                return fVar3;
            }
            int i13 = fVar3.f4945b;
            float f14 = fVar3.f4947d;
            i12++;
            z10 = false;
            i11 = i13;
            f12 = f14;
            fVar = fVar3;
        }
        return fVar;
    }

    private static boolean y(View view) {
        return view.getClass().getAnnotation(e.class) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void B(int i10, float f10, int i11) {
        int max;
        int i12;
        int left;
        if (this.U > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f4949a) {
                    int i14 = gVar.f4950b & 7;
                    if (i14 != 1) {
                        if (i14 == 3) {
                            i12 = childAt.getWidth() + paddingLeft;
                        } else if (i14 != 5) {
                            i12 = paddingLeft;
                        } else {
                            max = (width - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i12;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i15 = max;
                    i12 = paddingLeft;
                    paddingLeft = i15;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i12;
                }
            }
        }
        k(i10, f10, i11);
        this.T = true;
    }

    boolean D() {
        int i10 = this.f4919f;
        if (i10 <= 0) {
            return false;
        }
        Q(i10 - 1, true);
        return true;
    }

    boolean E() {
        androidx.viewpager.widget.a aVar = this.f4917e;
        if (aVar == null || this.f4919f >= aVar.f() - 1) {
            return false;
        }
        Q(this.f4919f + 1, true);
        return true;
    }

    void H() {
        I(this.f4919f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x00d9, code lost:
    
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00e7, code lost:
    
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        if (r9 == r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c0, code lost:
    
        if (r10 >= 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c2, code lost:
    
        r5 = (androidx.viewpager.widget.b.f) r17.f4911b.get(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cb, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void I(int i10) {
        f fVar;
        String hexString;
        f fVar2;
        f u10;
        f fVar3;
        int i11 = this.f4919f;
        if (i11 != i10) {
            fVar = w(i11);
            this.f4919f = i10;
        } else {
            fVar = null;
        }
        if (this.f4917e == null) {
            U();
            return;
        }
        if (this.f4937w) {
            U();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f4917e.u(this);
        int i12 = this.f4938x;
        int max = Math.max(0, this.f4919f - i12);
        int f10 = this.f4917e.f();
        int min = Math.min(f10 - 1, this.f4919f + i12);
        if (f10 != this.f4909a) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f4909a + ", found: " + f10 + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f4917e.getClass());
        }
        int i13 = 0;
        while (true) {
            if (i13 >= this.f4911b.size()) {
                break;
            }
            fVar2 = (f) this.f4911b.get(i13);
            int i14 = fVar2.f4945b;
            int i15 = this.f4919f;
            if (i14 < i15) {
                i13++;
            }
        }
        if (fVar2 == null && f10 > 0) {
            fVar2 = a(this.f4919f, i13);
        }
        if (fVar2 != null) {
            int i16 = i13 - 1;
            f fVar4 = i16 >= 0 ? (f) this.f4911b.get(i16) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - fVar2.f4947d) + (getPaddingLeft() / clientWidth);
            float f11 = 0.0f;
            for (int i17 = this.f4919f - 1; i17 >= 0; i17--) {
                if (f11 >= paddingLeft && i17 < max) {
                    if (fVar4 == null) {
                        break;
                    }
                    if (i17 == fVar4.f4945b && !fVar4.f4946c) {
                        this.f4911b.remove(i16);
                        this.f4917e.c(this, i17, fVar4.f4944a);
                        i16--;
                        i13--;
                    }
                } else if (fVar4 == null || i17 != fVar4.f4945b) {
                    f11 += a(i17, i16 + 1).f4947d;
                    i13++;
                } else {
                    f11 += fVar4.f4947d;
                    i16--;
                }
                fVar4 = fVar3;
            }
            float f12 = fVar2.f4947d;
            int i18 = i13 + 1;
            if (f12 < 2.0f) {
                f fVar5 = i18 < this.f4911b.size() ? (f) this.f4911b.get(i18) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i19 = this.f4919f;
                while (true) {
                    i19++;
                    if (i19 >= f10) {
                        break;
                    }
                    if (f12 >= paddingRight && i19 > min) {
                        if (fVar5 == null) {
                            break;
                        }
                        if (i19 == fVar5.f4945b && !fVar5.f4946c) {
                            this.f4911b.remove(i18);
                            this.f4917e.c(this, i19, fVar5.f4944a);
                            if (i18 < this.f4911b.size()) {
                            }
                        }
                    } else if (fVar5 == null || i19 != fVar5.f4945b) {
                        f a10 = a(i19, i18);
                        i18++;
                        f12 += a10.f4947d;
                        fVar5 = i18 < this.f4911b.size() ? (f) this.f4911b.get(i18) : null;
                    } else {
                        f12 += fVar5.f4947d;
                        i18++;
                        if (i18 < this.f4911b.size()) {
                        }
                    }
                }
            }
            f(fVar2, i13, fVar);
            this.f4917e.r(this, this.f4919f, fVar2.f4944a);
        }
        this.f4917e.e(this);
        int childCount = getChildCount();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            g gVar = (g) childAt.getLayoutParams();
            gVar.f4954f = i20;
            if (!gVar.f4949a && gVar.f4951c == 0.0f && (u10 = u(childAt)) != null) {
                gVar.f4951c = u10.f4947d;
                gVar.f4953e = u10.f4945b;
            }
        }
        U();
        if (hasFocus()) {
            View findFocus = findFocus();
            f t10 = findFocus != null ? t(findFocus) : null;
            if (t10 == null || t10.f4945b != this.f4919f) {
                for (int i21 = 0; i21 < getChildCount(); i21++) {
                    View childAt2 = getChildAt(i21);
                    f u11 = u(childAt2);
                    if (u11 != null && u11.f4945b == this.f4919f && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void L(i iVar) {
        List list = this.f4912b0;
        if (list != null) {
            list.remove(iVar);
        }
    }

    public void M(j jVar) {
        List list = this.V;
        if (list != null) {
            list.remove(jVar);
        }
    }

    public void Q(int i10, boolean z10) {
        this.f4937w = false;
        R(i10, z10, false);
    }

    void R(int i10, boolean z10, boolean z11) {
        S(i10, z10, z11, 0);
    }

    void S(int i10, boolean z10, boolean z11, int i11) {
        androidx.viewpager.widget.a aVar = this.f4917e;
        if (aVar == null || aVar.f() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z11 && this.f4919f == i10 && this.f4911b.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 >= this.f4917e.f()) {
            i10 = this.f4917e.f() - 1;
        }
        int i12 = this.f4938x;
        int i13 = this.f4919f;
        if (i10 > i13 + i12 || i10 < i13 - i12) {
            for (int i14 = 0; i14 < this.f4911b.size(); i14++) {
                ((f) this.f4911b.get(i14)).f4946c = true;
            }
        }
        boolean z12 = this.f4919f != i10;
        if (!this.R) {
            I(i10);
            P(i10, z10, i11, z12);
        } else {
            this.f4919f = i10;
            if (z12) {
                l(i10);
            }
            requestLayout();
        }
    }

    void T(int i10, int i11, int i12) {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f4924j;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f4925k ? this.f4924j.getCurrX() : this.f4924j.getStartX();
            this.f4924j.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i13 = scrollX;
        int scrollY = getScrollY();
        int i14 = i10 - i13;
        int i15 = i11 - scrollY;
        if (i14 == 0 && i15 == 0) {
            h(false);
            H();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i16 = clientWidth / 2;
        float f10 = clientWidth;
        float f11 = i16;
        float n10 = f11 + (n(Math.min(1.0f, (Math.abs(i14) * 1.0f) / f10)) * f11);
        int abs = Math.abs(i12);
        int min = Math.min(abs > 0 ? Math.round(Math.abs(n10 / abs) * 1000.0f) * 4 : (int) (((Math.abs(i14) / ((f10 * this.f4917e.i(this.f4919f)) + this.f4927m)) + 1.0f) * 100.0f), 600);
        this.f4925k = false;
        this.f4924j.startScroll(i13, scrollY, i14, i15, min);
        k0.j0(this);
    }

    f a(int i10, int i11) {
        f fVar = new f();
        fVar.f4945b = i10;
        fVar.f4944a = this.f4917e.k(this, i10);
        fVar.f4947d = this.f4917e.i(i10);
        if (i11 < 0 || i11 >= this.f4911b.size()) {
            this.f4911b.add(fVar);
        } else {
            this.f4911b.add(i11, fVar);
        }
        return fVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        f u10;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (u10 = u(childAt)) != null && u10.f4945b == this.f4919f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        f u10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (u10 = u(childAt)) != null && u10.f4945b == this.f4919f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        g gVar = (g) layoutParams;
        boolean y10 = gVar.f4949a | y(view);
        gVar.f4949a = y10;
        if (!this.f4935u) {
            super.addView(view, i10, layoutParams);
        } else {
            if (y10) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            gVar.f4952d = true;
            addViewInLayout(view, i10, layoutParams);
        }
    }

    public void b(i iVar) {
        if (this.f4912b0 == null) {
            this.f4912b0 = new ArrayList();
        }
        this.f4912b0.add(iVar);
    }

    public void c(j jVar) {
        if (this.V == null) {
            this.V = new ArrayList();
        }
        this.V.add(jVar);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        if (this.f4917e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i10 < 0 ? scrollX > ((int) (((float) clientWidth) * this.f4931q)) : i10 > 0 && scrollX < ((int) (((float) clientWidth) * this.f4932r));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof g) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f4925k = true;
        if (this.f4924j.isFinished() || !this.f4924j.computeScrollOffset()) {
            h(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f4924j.getCurrX();
        int currY = this.f4924j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!F(currX)) {
                this.f4924j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        k0.j0(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0087, code lost:
    
        if (r2 >= r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a3, code lost:
    
        if (r2 <= r3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00af, code lost:
    
        if (r5 != 2) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(int i10) {
        View findNextFocus;
        boolean z10;
        View findFocus = findFocus();
        if (findFocus != this) {
            if (findFocus != null) {
                for (ViewParent parent = findFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    if (parent == this) {
                        break;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(findFocus.getClass().getSimpleName());
                for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb2.append(" => ");
                    sb2.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb2.toString());
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
            if (findNextFocus != null || findNextFocus == findFocus) {
                if (i10 != 17 && i10 != 1) {
                    if (i10 != 66) {
                    }
                    z10 = E();
                }
                z10 = D();
            } else {
                if (i10 == 17) {
                    int i11 = s(this.f4915d, findNextFocus).left;
                    int i12 = s(this.f4915d, findFocus).left;
                    if (findFocus != null) {
                    }
                } else {
                    if (i10 == 66) {
                        int i13 = s(this.f4915d, findNextFocus).left;
                        int i14 = s(this.f4915d, findFocus).left;
                        if (findFocus != null) {
                        }
                    }
                    z10 = false;
                }
                z10 = findNextFocus.requestFocus();
            }
            if (z10) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
            }
            return z10;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
        if (findNextFocus != null) {
        }
        if (i10 != 17) {
            if (i10 != 66) {
            }
            z10 = E();
            if (z10) {
            }
            return z10;
        }
        z10 = D();
        if (z10) {
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || q(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        f u10;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (u10 = u(childAt)) != null && u10.f4945b == this.f4919f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0 && (overScrollMode != 1 || (aVar = this.f4917e) == null || aVar.f() <= 1)) {
            this.P.finish();
            this.Q.finish();
            return;
        }
        if (this.P.isFinished()) {
            z10 = false;
        } else {
            int save = canvas.save();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int width = getWidth();
            canvas.rotate(270.0f);
            canvas.translate((-height) + getPaddingTop(), this.f4931q * width);
            this.P.setSize(height, width);
            z10 = this.P.draw(canvas);
            canvas.restoreToCount(save);
        }
        if (!this.Q.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            canvas.rotate(90.0f);
            canvas.translate(-getPaddingTop(), (-(this.f4932r + 1.0f)) * width2);
            this.Q.setSize(height2, width2);
            z10 |= this.Q.draw(canvas);
            canvas.restoreToCount(save2);
        }
        if (z10) {
            k0.j0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f4928n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public boolean e() {
        if (this.f4939y) {
            return false;
        }
        this.N = true;
        setScrollState(1);
        this.D = 0.0f;
        this.F = 0.0f;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker == null) {
            this.I = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.I.addMovement(obtain);
        obtain.recycle();
        this.O = uptimeMillis;
        return true;
    }

    protected boolean g(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && g(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i10);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    public androidx.viewpager.widget.a getAdapter() {
        return this.f4917e;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        if (this.f4914c0 == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((g) ((View) this.f4916d0.get(i11)).getLayoutParams()).f4954f;
    }

    public int getCurrentItem() {
        return this.f4919f;
    }

    public int getOffscreenPageLimit() {
        return this.f4938x;
    }

    public int getPageMargin() {
        return this.f4927m;
    }

    void i() {
        int f10 = this.f4917e.f();
        this.f4909a = f10;
        boolean z10 = this.f4911b.size() < (this.f4938x * 2) + 1 && this.f4911b.size() < f10;
        int i10 = this.f4919f;
        int i11 = 0;
        boolean z11 = false;
        while (i11 < this.f4911b.size()) {
            f fVar = (f) this.f4911b.get(i11);
            int g10 = this.f4917e.g(fVar.f4944a);
            if (g10 != -1) {
                if (g10 == -2) {
                    this.f4911b.remove(i11);
                    i11--;
                    if (!z11) {
                        this.f4917e.u(this);
                        z11 = true;
                    }
                    this.f4917e.c(this, fVar.f4945b, fVar.f4944a);
                    int i12 = this.f4919f;
                    if (i12 == fVar.f4945b) {
                        i10 = Math.max(0, Math.min(i12, f10 - 1));
                    }
                } else {
                    int i13 = fVar.f4945b;
                    if (i13 != g10) {
                        if (i13 == this.f4919f) {
                            i10 = g10;
                        }
                        fVar.f4945b = g10;
                    }
                }
                z10 = true;
            }
            i11++;
        }
        if (z11) {
            this.f4917e.e(this);
        }
        Collections.sort(this.f4911b, f4906h0);
        if (z10) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                g gVar = (g) getChildAt(i14).getLayoutParams();
                if (!gVar.f4949a) {
                    gVar.f4951c = 0.0f;
                }
            }
            R(i10, false, true);
            requestLayout();
        }
    }

    float n(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f4918e0);
        Scroller scroller = this.f4924j;
        if (scroller != null && !scroller.isFinished()) {
            this.f4924j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i10;
        float f10;
        float f11;
        super.onDraw(canvas);
        if (this.f4927m <= 0 || this.f4928n == null || this.f4911b.size() <= 0 || this.f4917e == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f12 = this.f4927m / width;
        int i11 = 0;
        f fVar = (f) this.f4911b.get(0);
        float f13 = fVar.f4948e;
        int size = this.f4911b.size();
        int i12 = fVar.f4945b;
        int i13 = ((f) this.f4911b.get(size - 1)).f4945b;
        while (i12 < i13) {
            while (true) {
                i10 = fVar.f4945b;
                if (i12 <= i10 || i11 >= size) {
                    break;
                }
                i11++;
                fVar = (f) this.f4911b.get(i11);
            }
            if (i12 == i10) {
                float f14 = fVar.f4948e;
                float f15 = fVar.f4947d;
                f10 = (f14 + f15) * width;
                f13 = f14 + f15 + f12;
            } else {
                float i14 = this.f4917e.i(i12);
                f10 = (f13 + i14) * width;
                f13 += i14 + f12;
            }
            if (this.f4927m + f10 > scrollX) {
                f11 = f12;
                this.f4928n.setBounds(Math.round(f10), this.f4929o, Math.round(this.f4927m + f10), this.f4930p);
                this.f4928n.draw(canvas);
            } else {
                f11 = f12;
            }
            if (f10 > scrollX + r2) {
                return;
            }
            i12++;
            f12 = f11;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & j3.f23711c;
        if (action == 3 || action == 1) {
            O();
            return false;
        }
        if (action != 0) {
            if (this.f4939y) {
                return true;
            }
            if (this.f4940z) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.F = x10;
            this.D = x10;
            float y10 = motionEvent.getY();
            this.G = y10;
            this.E = y10;
            this.H = motionEvent.getPointerId(0);
            this.f4940z = false;
            this.f4925k = true;
            this.f4924j.computeScrollOffset();
            if (this.f4920f0 != 2 || Math.abs(this.f4924j.getFinalX() - this.f4924j.getCurrX()) <= this.M) {
                h(false);
                this.f4939y = false;
            } else {
                this.f4924j.abortAnimation();
                this.f4937w = false;
                H();
                this.f4939y = true;
                N(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.H;
            if (i10 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i10);
                float x11 = motionEvent.getX(findPointerIndex);
                float f10 = x11 - this.D;
                float abs = Math.abs(f10);
                float y11 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y11 - this.G);
                if (f10 != 0.0f && !A(this.D, f10) && g(this, false, (int) f10, (int) x11, (int) y11)) {
                    this.D = x11;
                    this.E = y11;
                    this.f4940z = true;
                    return false;
                }
                int i11 = this.C;
                if (abs > i11 && abs * 0.5f > abs2) {
                    this.f4939y = true;
                    N(true);
                    setScrollState(1);
                    float f11 = this.F;
                    float f12 = this.C;
                    this.D = f10 > 0.0f ? f11 + f12 : f11 - f12;
                    this.E = y11;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > i11) {
                    this.f4940z = true;
                }
                if (this.f4939y && G(x11)) {
                    k0.j0(this);
                }
            }
        } else if (action == 6) {
            C(motionEvent);
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        return this.f4939y;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        f u10;
        int max;
        int i14;
        int max2;
        int i15;
        int childCount = getChildCount();
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f4949a) {
                    int i20 = gVar.f4950b;
                    int i21 = i20 & 7;
                    int i22 = i20 & 112;
                    if (i21 != 1) {
                        if (i21 == 3) {
                            i14 = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i21 != 5) {
                            i14 = paddingLeft;
                        } else {
                            max = (i16 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i22 == 16) {
                            if (i22 == 48) {
                                i15 = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i22 != 80) {
                                i15 = paddingTop;
                            } else {
                                max2 = (i17 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i23 = paddingLeft + scrollX;
                            childAt.layout(i23, paddingTop, childAt.getMeasuredWidth() + i23, paddingTop + childAt.getMeasuredHeight());
                            i18++;
                            paddingTop = i15;
                            paddingLeft = i14;
                        } else {
                            max2 = Math.max((i17 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i24 = max2;
                        i15 = paddingTop;
                        paddingTop = i24;
                        int i232 = paddingLeft + scrollX;
                        childAt.layout(i232, paddingTop, childAt.getMeasuredWidth() + i232, paddingTop + childAt.getMeasuredHeight());
                        i18++;
                        paddingTop = i15;
                        paddingLeft = i14;
                    } else {
                        max = Math.max((i16 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i25 = max;
                    i14 = paddingLeft;
                    paddingLeft = i25;
                    if (i22 == 16) {
                    }
                    int i242 = max2;
                    i15 = paddingTop;
                    paddingTop = i242;
                    int i2322 = paddingLeft + scrollX;
                    childAt.layout(i2322, paddingTop, childAt.getMeasuredWidth() + i2322, paddingTop + childAt.getMeasuredHeight());
                    i18++;
                    paddingTop = i15;
                    paddingLeft = i14;
                }
            }
        }
        int i26 = (i16 - paddingLeft) - paddingRight;
        for (int i27 = 0; i27 < childCount; i27++) {
            View childAt2 = getChildAt(i27);
            if (childAt2.getVisibility() != 8) {
                g gVar2 = (g) childAt2.getLayoutParams();
                if (!gVar2.f4949a && (u10 = u(childAt2)) != null) {
                    float f10 = i26;
                    int i28 = ((int) (u10.f4948e * f10)) + paddingLeft;
                    if (gVar2.f4952d) {
                        gVar2.f4952d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * gVar2.f4951c), Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec((i17 - paddingTop) - paddingBottom, Ints.MAX_POWER_OF_TWO));
                    }
                    childAt2.layout(i28, paddingTop, childAt2.getMeasuredWidth() + i28, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f4929o = paddingTop;
        this.f4930p = i17 - paddingBottom;
        this.U = i18;
        if (this.R) {
            z11 = false;
            P(this.f4919f, false, 0, false);
        } else {
            z11 = false;
        }
        this.R = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i10, int i11) {
        g gVar;
        g gVar2;
        int i12;
        int i13;
        int i14;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.B = Math.min(measuredWidth / 10, this.A);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i15 = 0;
        while (true) {
            boolean z10 = true;
            int i16 = Ints.MAX_POWER_OF_TWO;
            if (i15 >= childCount) {
                break;
            }
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8 && (gVar2 = (g) childAt.getLayoutParams()) != null && gVar2.f4949a) {
                int i17 = gVar2.f4950b;
                int i18 = i17 & 7;
                int i19 = i17 & 112;
                boolean z11 = i19 == 48 || i19 == 80;
                if (i18 != 3 && i18 != 5) {
                    z10 = false;
                }
                int i20 = Integer.MIN_VALUE;
                if (z11) {
                    i20 = Ints.MAX_POWER_OF_TWO;
                } else if (z10) {
                    i12 = Ints.MAX_POWER_OF_TWO;
                    i13 = ((ViewGroup.LayoutParams) gVar2).width;
                    if (i13 == -2) {
                        if (i13 == -1) {
                            i13 = paddingLeft;
                        }
                        i20 = Ints.MAX_POWER_OF_TWO;
                    } else {
                        i13 = paddingLeft;
                    }
                    i14 = ((ViewGroup.LayoutParams) gVar2).height;
                    if (i14 != -2) {
                        i14 = measuredHeight;
                        i16 = i12;
                    } else if (i14 == -1) {
                        i14 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i13, i20), View.MeasureSpec.makeMeasureSpec(i14, i16));
                    if (!z11) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z10) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i12 = Integer.MIN_VALUE;
                i13 = ((ViewGroup.LayoutParams) gVar2).width;
                if (i13 == -2) {
                }
                i14 = ((ViewGroup.LayoutParams) gVar2).height;
                if (i14 != -2) {
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i13, i20), View.MeasureSpec.makeMeasureSpec(i14, i16));
                if (!z11) {
                }
            }
            i15++;
        }
        this.f4933s = View.MeasureSpec.makeMeasureSpec(paddingLeft, Ints.MAX_POWER_OF_TWO);
        this.f4934t = View.MeasureSpec.makeMeasureSpec(measuredHeight, Ints.MAX_POWER_OF_TWO);
        this.f4935u = true;
        H();
        this.f4935u = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((gVar = (g) childAt2.getLayoutParams()) == null || !gVar.f4949a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * gVar.f4951c), Ints.MAX_POWER_OF_TWO), this.f4934t);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        f u10;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (u10 = u(childAt)) != null && u10.f4945b == this.f4919f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.getSuperState());
        androidx.viewpager.widget.a aVar = this.f4917e;
        if (aVar != null) {
            aVar.o(lVar.f4958b, lVar.f4959c);
            R(lVar.f4957a, false, true);
        } else {
            this.f4921g = lVar.f4957a;
            this.f4922h = lVar.f4958b;
            this.f4923i = lVar.f4959c;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        l lVar = new l(super.onSaveInstanceState());
        lVar.f4957a = this.f4919f;
        androidx.viewpager.widget.a aVar = this.f4917e;
        if (aVar != null) {
            lVar.f4958b = aVar.p();
        }
        return lVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.f4927m;
            J(i10, i12, i14, i14);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        int pointerId;
        boolean z10;
        if (this.N) {
            return true;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f4917e) == null || aVar.f() == 0) {
            return false;
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        int action = motionEvent.getAction() & j3.f23711c;
        if (action != 0) {
            if (action == 1) {
                if (this.f4939y) {
                    VelocityTracker velocityTracker = this.I;
                    velocityTracker.computeCurrentVelocity(1000, this.K);
                    int xVelocity = (int) velocityTracker.getXVelocity(this.H);
                    this.f4937w = true;
                    int clientWidth = getClientWidth();
                    int scrollX = getScrollX();
                    f v10 = v();
                    float f10 = clientWidth;
                    S(j(v10.f4945b, ((scrollX / f10) - v10.f4948e) / (v10.f4947d + (this.f4927m / f10)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.H)) - this.F)), true, true, xVelocity);
                    z10 = O();
                }
                return true;
            }
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.D = motionEvent.getX(actionIndex);
                        pointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        C(motionEvent);
                        this.D = motionEvent.getX(motionEvent.findPointerIndex(this.H));
                    }
                } else if (this.f4939y) {
                    P(this.f4919f, true, 0, false);
                    z10 = O();
                }
                return true;
            }
            if (!this.f4939y) {
                int findPointerIndex = motionEvent.findPointerIndex(this.H);
                if (findPointerIndex != -1) {
                    float x10 = motionEvent.getX(findPointerIndex);
                    float abs = Math.abs(x10 - this.D);
                    float y10 = motionEvent.getY(findPointerIndex);
                    float abs2 = Math.abs(y10 - this.E);
                    if (abs > this.C && abs > abs2) {
                        this.f4939y = true;
                        N(true);
                        float f11 = this.F;
                        this.D = x10 - f11 > 0.0f ? f11 + this.C : f11 - this.C;
                        this.E = y10;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                z10 = O();
            }
            if (this.f4939y) {
                z10 = G(motionEvent.getX(motionEvent.findPointerIndex(this.H)));
            }
            return true;
            if (z10) {
                k0.j0(this);
            }
            return true;
        }
        this.f4924j.abortAnimation();
        this.f4937w = false;
        H();
        float x11 = motionEvent.getX();
        this.F = x11;
        this.D = x11;
        float y11 = motionEvent.getY();
        this.G = y11;
        this.E = y11;
        pointerId = motionEvent.getPointerId(0);
        this.H = pointerId;
        return true;
    }

    public void p() {
        if (!this.N) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.f4917e != null) {
            VelocityTracker velocityTracker = this.I;
            velocityTracker.computeCurrentVelocity(1000, this.K);
            int xVelocity = (int) velocityTracker.getXVelocity(this.H);
            this.f4937w = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            f v10 = v();
            S(j(v10.f4945b, ((scrollX / clientWidth) - v10.f4948e) / v10.f4947d, xVelocity, (int) (this.D - this.F)), true, true, xVelocity);
        }
        o();
        this.N = false;
    }

    public boolean q(KeyEvent keyEvent) {
        int i10;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return d(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return d(1);
                        }
                    }
                } else {
                    if (keyEvent.hasModifiers(2)) {
                        return E();
                    }
                    i10 = 66;
                }
            } else {
                if (keyEvent.hasModifiers(2)) {
                    return D();
                }
                i10 = 17;
            }
            return d(i10);
        }
        return false;
    }

    public void r(float f10) {
        if (!this.N) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.f4917e == null) {
            return;
        }
        this.D += f10;
        float scrollX = getScrollX() - f10;
        float clientWidth = getClientWidth();
        float f11 = this.f4931q * clientWidth;
        float f12 = this.f4932r * clientWidth;
        f fVar = (f) this.f4911b.get(0);
        f fVar2 = (f) this.f4911b.get(r4.size() - 1);
        if (fVar.f4945b != 0) {
            f11 = fVar.f4948e * clientWidth;
        }
        if (fVar2.f4945b != this.f4917e.f() - 1) {
            f12 = fVar2.f4948e * clientWidth;
        }
        if (scrollX < f11) {
            scrollX = f11;
        } else if (scrollX > f12) {
            scrollX = f12;
        }
        int i10 = (int) scrollX;
        this.D += scrollX - i10;
        scrollTo(i10, getScrollY());
        F(i10);
        MotionEvent obtain = MotionEvent.obtain(this.O, SystemClock.uptimeMillis(), 2, this.D, 0.0f, 0);
        this.I.addMovement(obtain);
        obtain.recycle();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f4935u) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.f4917e;
        if (aVar2 != null) {
            aVar2.s(null);
            this.f4917e.u(this);
            for (int i10 = 0; i10 < this.f4911b.size(); i10++) {
                f fVar = (f) this.f4911b.get(i10);
                this.f4917e.c(this, fVar.f4945b, fVar.f4944a);
            }
            this.f4917e.e(this);
            this.f4911b.clear();
            K();
            this.f4919f = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.f4917e;
        this.f4917e = aVar;
        this.f4909a = 0;
        if (aVar != null) {
            if (this.f4926l == null) {
                this.f4926l = new k();
            }
            this.f4917e.s(this.f4926l);
            this.f4937w = false;
            boolean z10 = this.R;
            this.R = true;
            this.f4909a = this.f4917e.f();
            if (this.f4921g >= 0) {
                this.f4917e.o(this.f4922h, this.f4923i);
                R(this.f4921g, false, true);
                this.f4921g = -1;
                this.f4922h = null;
                this.f4923i = null;
            } else if (z10) {
                requestLayout();
            } else {
                H();
            }
        }
        List list = this.f4912b0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f4912b0.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((i) this.f4912b0.get(i11)).onAdapterChanged(this, aVar3, aVar);
        }
    }

    public void setCurrentItem(int i10) {
        this.f4937w = false;
        R(i10, !this.R, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i10 + " too small; defaulting to 1");
            i10 = 1;
        }
        if (i10 != this.f4938x) {
            this.f4938x = i10;
            H();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(j jVar) {
        this.W = jVar;
    }

    public void setPageMargin(int i10) {
        int i11 = this.f4927m;
        this.f4927m = i10;
        int width = getWidth();
        J(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(androidx.core.content.a.getDrawable(getContext(), i10));
    }

    void setScrollState(int i10) {
        if (this.f4920f0 == i10) {
            return;
        }
        this.f4920f0 = i10;
        m(i10);
    }

    f t(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return u(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    f u(View view) {
        for (int i10 = 0; i10 < this.f4911b.size(); i10++) {
            f fVar = (f) this.f4911b.get(i10);
            if (this.f4917e.l(view, fVar.f4944a)) {
                return fVar;
            }
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f4928n;
    }

    f w(int i10) {
        for (int i11 = 0; i11 < this.f4911b.size(); i11++) {
            f fVar = (f) this.f4911b.get(i11);
            if (fVar.f4945b == i10) {
                return fVar;
            }
        }
        return null;
    }

    void x() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f4924j = new Scroller(context, f4907i0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.C = viewConfiguration.getScaledPagingTouchSlop();
        this.J = (int) (400.0f * f10);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.P = new EdgeEffect(context);
        this.Q = new EdgeEffect(context);
        this.L = (int) (25.0f * f10);
        this.M = (int) (2.0f * f10);
        this.A = (int) (f10 * 16.0f);
        k0.s0(this, new h());
        if (k0.C(this) == 0) {
            k0.D0(this, 1);
        }
        k0.F0(this, new d());
    }

    public boolean z() {
        return this.N;
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4911b = new ArrayList();
        this.f4913c = new f();
        this.f4915d = new Rect();
        this.f4921g = -1;
        this.f4922h = null;
        this.f4923i = null;
        this.f4931q = -3.4028235E38f;
        this.f4932r = Float.MAX_VALUE;
        this.f4938x = 1;
        this.H = -1;
        this.R = true;
        this.S = false;
        this.f4918e0 = new c();
        this.f4920f0 = 0;
        x();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f4928n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }
}
