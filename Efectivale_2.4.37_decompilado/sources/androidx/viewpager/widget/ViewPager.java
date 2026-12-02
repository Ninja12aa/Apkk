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
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.p;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ViewPager extends ViewGroup {

    /* renamed from: k0, reason: collision with root package name */
    static final int[] f4780k0 = {R.attr.layout_gravity};

    /* renamed from: l0, reason: collision with root package name */
    private static final Comparator f4781l0 = new a();

    /* renamed from: m0, reason: collision with root package name */
    private static final Interpolator f4782m0 = new b();

    /* renamed from: n0, reason: collision with root package name */
    private static final i f4783n0 = new i();
    private int A;
    private boolean B;
    private boolean C;
    private int D;
    private int E;
    private int F;
    private float G;
    private float H;
    private float I;
    private float J;
    private int K;
    private VelocityTracker L;
    private int M;
    private int N;
    private int O;
    private int P;
    private boolean Q;
    private EdgeEffect R;
    private EdgeEffect S;
    private boolean T;
    private boolean U;
    private boolean V;
    private int W;

    /* renamed from: a0, reason: collision with root package name */
    private List f4784a0;

    /* renamed from: b, reason: collision with root package name */
    private int f4785b;

    /* renamed from: b0, reason: collision with root package name */
    private OnPageChangeListener f4786b0;

    /* renamed from: c0, reason: collision with root package name */
    private OnPageChangeListener f4787c0;

    /* renamed from: d0, reason: collision with root package name */
    private List f4788d0;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList f4789e;

    /* renamed from: e0, reason: collision with root package name */
    private PageTransformer f4790e0;

    /* renamed from: f, reason: collision with root package name */
    private final e f4791f;

    /* renamed from: f0, reason: collision with root package name */
    private int f4792f0;

    /* renamed from: g, reason: collision with root package name */
    private final Rect f4793g;

    /* renamed from: g0, reason: collision with root package name */
    private int f4794g0;

    /* renamed from: h, reason: collision with root package name */
    androidx.viewpager.widget.a f4795h;

    /* renamed from: h0, reason: collision with root package name */
    private ArrayList f4796h0;

    /* renamed from: i, reason: collision with root package name */
    int f4797i;

    /* renamed from: i0, reason: collision with root package name */
    private final Runnable f4798i0;

    /* renamed from: j, reason: collision with root package name */
    private int f4799j;

    /* renamed from: j0, reason: collision with root package name */
    private int f4800j0;

    /* renamed from: k, reason: collision with root package name */
    private Parcelable f4801k;

    /* renamed from: l, reason: collision with root package name */
    private ClassLoader f4802l;

    /* renamed from: m, reason: collision with root package name */
    private Scroller f4803m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4804n;

    /* renamed from: o, reason: collision with root package name */
    private h f4805o;

    /* renamed from: p, reason: collision with root package name */
    private int f4806p;

    /* renamed from: q, reason: collision with root package name */
    private Drawable f4807q;

    /* renamed from: r, reason: collision with root package name */
    private int f4808r;

    /* renamed from: s, reason: collision with root package name */
    private int f4809s;

    /* renamed from: t, reason: collision with root package name */
    private float f4810t;

    /* renamed from: u, reason: collision with root package name */
    private float f4811u;

    /* renamed from: v, reason: collision with root package name */
    private int f4812v;

    /* renamed from: w, reason: collision with root package name */
    private int f4813w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f4814x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f4815y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f4816z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface DecorView {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnAdapterChangeListener {
        void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnPageChangeListener {
        void onPageScrollStateChanged(int i6);

        void onPageScrolled(int i6, float f6, int i7);

        void onPageSelected(int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface PageTransformer {
        void a(View view, float f6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        int f4817f;

        /* renamed from: g, reason: collision with root package name */
        Parcelable f4818g;

        /* renamed from: h, reason: collision with root package name */
        ClassLoader f4819h;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f4817f + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f4817f);
            parcel.writeParcelable(this.f4818g, i6);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f4817f = parcel.readInt();
            this.f4818g = parcel.readParcelable(classLoader);
            this.f4819h = classLoader;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e eVar, e eVar2) {
            return eVar.f4824b - eVar2.f4824b;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.D();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements OnApplyWindowInsetsListener {

        /* renamed from: a, reason: collision with root package name */
        private final Rect f4821a = new Rect();

        d() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            WindowInsetsCompat b02 = ViewCompat.b0(view, windowInsetsCompat);
            if (b02.q()) {
                return b02;
            }
            Rect rect = this.f4821a;
            rect.left = b02.k();
            rect.top = b02.m();
            rect.right = b02.l();
            rect.bottom = b02.j();
            int childCount = ViewPager.this.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                WindowInsetsCompat g6 = ViewCompat.g(ViewPager.this.getChildAt(i6), b02);
                rect.left = Math.min(g6.k(), rect.left);
                rect.top = Math.min(g6.m(), rect.top);
                rect.right = Math.min(g6.l(), rect.right);
                rect.bottom = Math.min(g6.j(), rect.bottom);
            }
            return b02.r(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        Object f4823a;

        /* renamed from: b, reason: collision with root package name */
        int f4824b;

        /* renamed from: c, reason: collision with root package name */
        boolean f4825c;

        /* renamed from: d, reason: collision with root package name */
        float f4826d;

        /* renamed from: e, reason: collision with root package name */
        float f4827e;

        e() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g extends androidx.core.view.a {
        g() {
        }

        private boolean n() {
            androidx.viewpager.widget.a aVar = ViewPager.this.f4795h;
            if (aVar != null && aVar.getCount() > 1) {
                return true;
            }
            return false;
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.a aVar;
            super.f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(n());
            if (accessibilityEvent.getEventType() == 4096 && (aVar = ViewPager.this.f4795h) != null) {
                accessibilityEvent.setItemCount(aVar.getCount());
                accessibilityEvent.setFromIndex(ViewPager.this.f4797i);
                accessibilityEvent.setToIndex(ViewPager.this.f4797i);
            }
        }

        @Override // androidx.core.view.a
        public void g(View view, p pVar) {
            super.g(view, pVar);
            pVar.b0(ViewPager.class.getName());
            pVar.t0(n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                pVar.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                pVar.a(8192);
            }
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i6, Bundle bundle) {
            if (super.j(view, i6, bundle)) {
                return true;
            }
            if (i6 != 4096) {
                if (i6 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f4797i - 1);
                return true;
            }
            if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f4797i + 1);
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class h extends DataSetObserver {
        h() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.g();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class i implements Comparator {
        i() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            f fVar = (f) view.getLayoutParams();
            f fVar2 = (f) view2.getLayoutParams();
            boolean z6 = fVar.f4828a;
            if (z6 != fVar2.f4828a) {
                if (z6) {
                    return 1;
                }
                return -1;
            }
            return fVar.f4832e - fVar2.f4832e;
        }
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4789e = new ArrayList();
        this.f4791f = new e();
        this.f4793g = new Rect();
        this.f4799j = -1;
        this.f4801k = null;
        this.f4802l = null;
        this.f4810t = -3.4028235E38f;
        this.f4811u = Float.MAX_VALUE;
        this.A = 1;
        this.K = -1;
        this.T = true;
        this.U = false;
        this.f4798i0 = new c();
        this.f4800j0 = 0;
        u();
    }

    private boolean B(int i6) {
        if (this.f4789e.size() == 0) {
            if (this.T) {
                return false;
            }
            this.V = false;
            x(0, 0.0f, 0);
            if (this.V) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e s6 = s();
        int clientWidth = getClientWidth();
        int i7 = this.f4806p;
        int i8 = clientWidth + i7;
        float f6 = clientWidth;
        int i9 = s6.f4824b;
        float f7 = ((i6 / f6) - s6.f4827e) / (s6.f4826d + (i7 / f6));
        this.V = false;
        x(i9, f7, (int) (i8 * f7));
        if (this.V) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean C(float f6) {
        boolean z6;
        boolean z7;
        float f7 = this.G - f6;
        this.G = f6;
        float scrollX = getScrollX() + f7;
        float clientWidth = getClientWidth();
        float f8 = this.f4810t * clientWidth;
        float f9 = this.f4811u * clientWidth;
        boolean z8 = false;
        e eVar = (e) this.f4789e.get(0);
        ArrayList arrayList = this.f4789e;
        e eVar2 = (e) arrayList.get(arrayList.size() - 1);
        if (eVar.f4824b != 0) {
            f8 = eVar.f4827e * clientWidth;
            z6 = false;
        } else {
            z6 = true;
        }
        if (eVar2.f4824b != this.f4795h.getCount() - 1) {
            f9 = eVar2.f4827e * clientWidth;
            z7 = false;
        } else {
            z7 = true;
        }
        if (scrollX < f8) {
            if (z6) {
                this.R.onPull(Math.abs(f8 - scrollX) / clientWidth);
                z8 = true;
            }
            scrollX = f8;
        } else if (scrollX > f9) {
            if (z7) {
                this.S.onPull(Math.abs(scrollX - f9) / clientWidth);
                z8 = true;
            }
            scrollX = f9;
        }
        int i6 = (int) scrollX;
        this.G += scrollX - i6;
        scrollTo(i6, getScrollY());
        B(i6);
        return z8;
    }

    private void F(int i6, int i7, int i8, int i9) {
        float f6;
        if (i7 > 0 && !this.f4789e.isEmpty()) {
            if (!this.f4803m.isFinished()) {
                this.f4803m.setFinalX(getCurrentItem() * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i7 - getPaddingLeft()) - getPaddingRight()) + i9)) * (((i6 - getPaddingLeft()) - getPaddingRight()) + i8)), getScrollY());
            return;
        }
        e t6 = t(this.f4797i);
        if (t6 != null) {
            f6 = Math.min(t6.f4827e, this.f4811u);
        } else {
            f6 = 0.0f;
        }
        int paddingLeft = (int) (f6 * ((i6 - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft != getScrollX()) {
            f(false);
            scrollTo(paddingLeft, getScrollY());
        }
    }

    private void G() {
        int i6 = 0;
        while (i6 < getChildCount()) {
            if (!((f) getChildAt(i6).getLayoutParams()).f4828a) {
                removeViewAt(i6);
                i6--;
            }
            i6++;
        }
    }

    private void H(boolean z6) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z6);
        }
    }

    private boolean I() {
        this.K = -1;
        n();
        this.R.onRelease();
        this.S.onRelease();
        if (!this.R.isFinished() && !this.S.isFinished()) {
            return false;
        }
        return true;
    }

    private void J(int i6, boolean z6, int i7, boolean z7) {
        int i8;
        e t6 = t(i6);
        if (t6 != null) {
            i8 = (int) (getClientWidth() * Math.max(this.f4810t, Math.min(t6.f4827e, this.f4811u)));
        } else {
            i8 = 0;
        }
        if (z6) {
            N(i8, 0, i7);
            if (z7) {
                j(i6);
                return;
            }
            return;
        }
        if (z7) {
            j(i6);
        }
        f(false);
        scrollTo(i8, 0);
        B(i8);
    }

    private void O() {
        if (this.f4794g0 != 0) {
            ArrayList arrayList = this.f4796h0;
            if (arrayList == null) {
                this.f4796h0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                this.f4796h0.add(getChildAt(i6));
            }
            Collections.sort(this.f4796h0, f4783n0);
        }
    }

    private void d(e eVar, int i6, e eVar2) {
        float f6;
        float f7;
        float f8;
        int i7;
        int i8;
        e eVar3;
        e eVar4;
        int count = this.f4795h.getCount();
        int clientWidth = getClientWidth();
        if (clientWidth > 0) {
            f6 = this.f4806p / clientWidth;
        } else {
            f6 = 0.0f;
        }
        if (eVar2 != null) {
            int i9 = eVar2.f4824b;
            int i10 = eVar.f4824b;
            if (i9 < i10) {
                float f9 = eVar2.f4827e + eVar2.f4826d + f6;
                int i11 = i9 + 1;
                int i12 = 0;
                while (i11 <= eVar.f4824b && i12 < this.f4789e.size()) {
                    Object obj = this.f4789e.get(i12);
                    while (true) {
                        eVar4 = (e) obj;
                        if (i11 <= eVar4.f4824b || i12 >= this.f4789e.size() - 1) {
                            break;
                        }
                        i12++;
                        obj = this.f4789e.get(i12);
                    }
                    while (i11 < eVar4.f4824b) {
                        f9 += this.f4795h.getPageWidth(i11) + f6;
                        i11++;
                    }
                    eVar4.f4827e = f9;
                    f9 += eVar4.f4826d + f6;
                    i11++;
                }
            } else if (i9 > i10) {
                int size = this.f4789e.size() - 1;
                float f10 = eVar2.f4827e;
                while (true) {
                    i9--;
                    if (i9 < eVar.f4824b || size < 0) {
                        break;
                    }
                    Object obj2 = this.f4789e.get(size);
                    while (true) {
                        eVar3 = (e) obj2;
                        if (i9 >= eVar3.f4824b || size <= 0) {
                            break;
                        }
                        size--;
                        obj2 = this.f4789e.get(size);
                    }
                    while (i9 > eVar3.f4824b) {
                        f10 -= this.f4795h.getPageWidth(i9) + f6;
                        i9--;
                    }
                    f10 -= eVar3.f4826d + f6;
                    eVar3.f4827e = f10;
                }
            }
        }
        int size2 = this.f4789e.size();
        float f11 = eVar.f4827e;
        int i13 = eVar.f4824b;
        int i14 = i13 - 1;
        if (i13 == 0) {
            f7 = f11;
        } else {
            f7 = -3.4028235E38f;
        }
        this.f4810t = f7;
        int i15 = count - 1;
        if (i13 == i15) {
            f8 = (eVar.f4826d + f11) - 1.0f;
        } else {
            f8 = Float.MAX_VALUE;
        }
        this.f4811u = f8;
        int i16 = i6 - 1;
        while (i16 >= 0) {
            e eVar5 = (e) this.f4789e.get(i16);
            while (true) {
                i8 = eVar5.f4824b;
                if (i14 <= i8) {
                    break;
                }
                f11 -= this.f4795h.getPageWidth(i14) + f6;
                i14--;
            }
            f11 -= eVar5.f4826d + f6;
            eVar5.f4827e = f11;
            if (i8 == 0) {
                this.f4810t = f11;
            }
            i16--;
            i14--;
        }
        float f12 = eVar.f4827e + eVar.f4826d + f6;
        int i17 = eVar.f4824b + 1;
        int i18 = i6 + 1;
        while (i18 < size2) {
            e eVar6 = (e) this.f4789e.get(i18);
            while (true) {
                i7 = eVar6.f4824b;
                if (i17 >= i7) {
                    break;
                }
                f12 += this.f4795h.getPageWidth(i17) + f6;
                i17++;
            }
            if (i7 == i15) {
                this.f4811u = (eVar6.f4826d + f12) - 1.0f;
            }
            eVar6.f4827e = f12;
            f12 += eVar6.f4826d + f6;
            i18++;
            i17++;
        }
        this.U = false;
    }

    private void f(boolean z6) {
        boolean z7;
        if (this.f4800j0 == 2) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            setScrollingCacheEnabled(false);
            if (!this.f4803m.isFinished()) {
                this.f4803m.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f4803m.getCurrX();
                int currY = this.f4803m.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        B(currX);
                    }
                }
            }
        }
        this.f4816z = false;
        for (int i6 = 0; i6 < this.f4789e.size(); i6++) {
            e eVar = (e) this.f4789e.get(i6);
            if (eVar.f4825c) {
                eVar.f4825c = false;
                z7 = true;
            }
        }
        if (z7) {
            if (z6) {
                ViewCompat.h0(this, this.f4798i0);
            } else {
                this.f4798i0.run();
            }
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int h(int i6, float f6, int i7, int i8) {
        float f7;
        if (Math.abs(i8) > this.O && Math.abs(i7) > this.M) {
            if (i7 <= 0) {
                i6++;
            }
        } else {
            if (i6 >= this.f4797i) {
                f7 = 0.4f;
            } else {
                f7 = 0.6f;
            }
            i6 += (int) (f6 + f7);
        }
        if (this.f4789e.size() > 0) {
            return Math.max(((e) this.f4789e.get(0)).f4824b, Math.min(i6, ((e) this.f4789e.get(r4.size() - 1)).f4824b));
        }
        return i6;
    }

    private void i(int i6, float f6, int i7) {
        OnPageChangeListener onPageChangeListener = this.f4786b0;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(i6, f6, i7);
        }
        List list = this.f4784a0;
        if (list != null) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f4784a0.get(i8);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrolled(i6, f6, i7);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f4787c0;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.onPageScrolled(i6, f6, i7);
        }
    }

    private void j(int i6) {
        OnPageChangeListener onPageChangeListener = this.f4786b0;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i6);
        }
        List list = this.f4784a0;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f4784a0.get(i7);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageSelected(i6);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f4787c0;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.onPageSelected(i6);
        }
    }

    private void k(int i6) {
        OnPageChangeListener onPageChangeListener = this.f4786b0;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i6);
        }
        List list = this.f4784a0;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f4784a0.get(i7);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.onPageScrollStateChanged(i6);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f4787c0;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.onPageScrollStateChanged(i6);
        }
    }

    private void m(boolean z6) {
        int i6;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            if (z6) {
                i6 = this.f4792f0;
            } else {
                i6 = 0;
            }
            getChildAt(i7).setLayerType(i6, null);
        }
    }

    private void n() {
        this.B = false;
        this.C = false;
        VelocityTracker velocityTracker = this.L;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.L = null;
        }
    }

    private Rect p(Rect rect, View view) {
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
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private e s() {
        float f6;
        float f7;
        int i6;
        int clientWidth = getClientWidth();
        float f8 = 0.0f;
        if (clientWidth > 0) {
            f6 = getScrollX() / clientWidth;
        } else {
            f6 = 0.0f;
        }
        if (clientWidth > 0) {
            f7 = this.f4806p / clientWidth;
        } else {
            f7 = 0.0f;
        }
        int i7 = 0;
        boolean z6 = true;
        e eVar = null;
        int i8 = -1;
        float f9 = 0.0f;
        while (i7 < this.f4789e.size()) {
            e eVar2 = (e) this.f4789e.get(i7);
            if (!z6 && eVar2.f4824b != (i6 = i8 + 1)) {
                eVar2 = this.f4791f;
                eVar2.f4827e = f8 + f9 + f7;
                eVar2.f4824b = i6;
                eVar2.f4826d = this.f4795h.getPageWidth(i6);
                i7--;
            }
            e eVar3 = eVar2;
            f8 = eVar3.f4827e;
            float f10 = eVar3.f4826d + f8 + f7;
            if (!z6 && f6 < f8) {
                break;
            }
            if (f6 >= f10 && i7 != this.f4789e.size() - 1) {
                int i9 = eVar3.f4824b;
                float f11 = eVar3.f4826d;
                i7++;
                i8 = i9;
                f9 = f11;
                eVar = eVar3;
                z6 = false;
            } else {
                return eVar3;
            }
        }
        return eVar;
    }

    private void setScrollingCacheEnabled(boolean z6) {
        if (this.f4815y != z6) {
            this.f4815y = z6;
        }
    }

    private static boolean v(View view) {
        if (view.getClass().getAnnotation(DecorView.class) != null) {
            return true;
        }
        return false;
    }

    private boolean w(float f6, float f7) {
        if (f6 >= this.E || f7 <= 0.0f) {
            if (f6 > getWidth() - this.E && f7 < 0.0f) {
                return true;
            }
            return false;
        }
        return true;
    }

    private void y(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.K) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.G = motionEvent.getX(i6);
            this.K = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.L;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    boolean A() {
        androidx.viewpager.widget.a aVar = this.f4795h;
        if (aVar != null && this.f4797i < aVar.getCount() - 1) {
            K(this.f4797i + 1, true);
            return true;
        }
        return false;
    }

    void D() {
        E(this.f4797i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r9 == r10) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        r8 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void E(int i6) {
        e eVar;
        String hexString;
        e eVar2;
        e eVar3;
        e r6;
        e eVar4;
        float paddingLeft;
        e eVar5;
        float paddingRight;
        e eVar6;
        int i7 = this.f4797i;
        if (i7 != i6) {
            eVar = t(i7);
            this.f4797i = i6;
        } else {
            eVar = null;
        }
        if (this.f4795h == null) {
            O();
            return;
        }
        if (this.f4816z) {
            O();
            return;
        }
        if (getWindowToken() != null) {
            this.f4795h.startUpdate((ViewGroup) this);
            int i8 = this.A;
            int max = Math.max(0, this.f4797i - i8);
            int count = this.f4795h.getCount();
            int min = Math.min(count - 1, this.f4797i + i8);
            if (count == this.f4785b) {
                int i9 = 0;
                while (true) {
                    if (i9 >= this.f4789e.size()) {
                        break;
                    }
                    eVar2 = (e) this.f4789e.get(i9);
                    int i10 = eVar2.f4824b;
                    int i11 = this.f4797i;
                    if (i10 < i11) {
                        i9++;
                    }
                }
                if (eVar2 == null && count > 0) {
                    eVar2 = a(this.f4797i, i9);
                }
                if (eVar2 != null) {
                    int i12 = i9 - 1;
                    if (i12 >= 0) {
                        eVar4 = (e) this.f4789e.get(i12);
                    } else {
                        eVar4 = null;
                    }
                    int clientWidth = getClientWidth();
                    if (clientWidth <= 0) {
                        paddingLeft = 0.0f;
                    } else {
                        paddingLeft = (2.0f - eVar2.f4826d) + (getPaddingLeft() / clientWidth);
                    }
                    float f6 = 0.0f;
                    for (int i13 = this.f4797i - 1; i13 >= 0; i13--) {
                        if (f6 >= paddingLeft && i13 < max) {
                            if (eVar4 == null) {
                                break;
                            }
                            if (i13 == eVar4.f4824b && !eVar4.f4825c) {
                                this.f4789e.remove(i12);
                                this.f4795h.destroyItem((ViewGroup) this, i13, eVar4.f4823a);
                                i12--;
                                i9--;
                                if (i12 >= 0) {
                                    eVar6 = (e) this.f4789e.get(i12);
                                    eVar4 = eVar6;
                                }
                                eVar6 = null;
                                eVar4 = eVar6;
                            }
                        } else if (eVar4 != null && i13 == eVar4.f4824b) {
                            f6 += eVar4.f4826d;
                            i12--;
                            if (i12 >= 0) {
                                eVar6 = (e) this.f4789e.get(i12);
                                eVar4 = eVar6;
                            }
                            eVar6 = null;
                            eVar4 = eVar6;
                        } else {
                            f6 += a(i13, i12 + 1).f4826d;
                            i9++;
                            if (i12 >= 0) {
                                eVar6 = (e) this.f4789e.get(i12);
                                eVar4 = eVar6;
                            }
                            eVar6 = null;
                            eVar4 = eVar6;
                        }
                    }
                    float f7 = eVar2.f4826d;
                    int i14 = i9 + 1;
                    if (f7 < 2.0f) {
                        if (i14 < this.f4789e.size()) {
                            eVar5 = (e) this.f4789e.get(i14);
                        } else {
                            eVar5 = null;
                        }
                        if (clientWidth <= 0) {
                            paddingRight = 0.0f;
                        } else {
                            paddingRight = (getPaddingRight() / clientWidth) + 2.0f;
                        }
                        int i15 = this.f4797i;
                        while (true) {
                            i15++;
                            if (i15 >= count) {
                                break;
                            }
                            if (f7 >= paddingRight && i15 > min) {
                                if (eVar5 == null) {
                                    break;
                                }
                                if (i15 == eVar5.f4824b && !eVar5.f4825c) {
                                    this.f4789e.remove(i14);
                                    this.f4795h.destroyItem((ViewGroup) this, i15, eVar5.f4823a);
                                    if (i14 < this.f4789e.size()) {
                                        eVar5 = (e) this.f4789e.get(i14);
                                    } else {
                                        eVar5 = null;
                                    }
                                }
                            } else if (eVar5 != null && i15 == eVar5.f4824b) {
                                f7 += eVar5.f4826d;
                                i14++;
                                if (i14 >= this.f4789e.size()) {
                                    eVar5 = null;
                                } else {
                                    eVar5 = (e) this.f4789e.get(i14);
                                }
                            } else {
                                e a7 = a(i15, i14);
                                i14++;
                                f7 += a7.f4826d;
                                if (i14 >= this.f4789e.size()) {
                                    eVar5 = null;
                                } else {
                                    eVar5 = (e) this.f4789e.get(i14);
                                }
                            }
                        }
                    }
                    d(eVar2, i9, eVar);
                    this.f4795h.setPrimaryItem((ViewGroup) this, this.f4797i, eVar2.f4823a);
                }
                this.f4795h.finishUpdate((ViewGroup) this);
                int childCount = getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    View childAt = getChildAt(i16);
                    f fVar = (f) childAt.getLayoutParams();
                    fVar.f4833f = i16;
                    if (!fVar.f4828a && fVar.f4830c == 0.0f && (r6 = r(childAt)) != null) {
                        fVar.f4830c = r6.f4826d;
                        fVar.f4832e = r6.f4824b;
                    }
                }
                O();
                if (hasFocus()) {
                    View findFocus = findFocus();
                    if (findFocus != null) {
                        eVar3 = q(findFocus);
                    } else {
                        eVar3 = null;
                    }
                    if (eVar3 == null || eVar3.f4824b != this.f4797i) {
                        for (int i17 = 0; i17 < getChildCount(); i17++) {
                            View childAt2 = getChildAt(i17);
                            e r7 = r(childAt2);
                            if (r7 != null && r7.f4824b == this.f4797i && childAt2.requestFocus(2)) {
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f4785b + ", found: " + count + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f4795h.getClass());
        }
    }

    public void K(int i6, boolean z6) {
        this.f4816z = false;
        L(i6, z6, false);
    }

    void L(int i6, boolean z6, boolean z7) {
        M(i6, z6, z7, 0);
    }

    void M(int i6, boolean z6, boolean z7, int i7) {
        androidx.viewpager.widget.a aVar = this.f4795h;
        boolean z8 = false;
        if (aVar != null && aVar.getCount() > 0) {
            if (!z7 && this.f4797i == i6 && this.f4789e.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i6 < 0) {
                i6 = 0;
            } else if (i6 >= this.f4795h.getCount()) {
                i6 = this.f4795h.getCount() - 1;
            }
            int i8 = this.A;
            int i9 = this.f4797i;
            if (i6 > i9 + i8 || i6 < i9 - i8) {
                for (int i10 = 0; i10 < this.f4789e.size(); i10++) {
                    ((e) this.f4789e.get(i10)).f4825c = true;
                }
            }
            if (this.f4797i != i6) {
                z8 = true;
            }
            if (this.T) {
                this.f4797i = i6;
                if (z8) {
                    j(i6);
                }
                requestLayout();
                return;
            }
            E(i6);
            J(i6, z6, i7, z8);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    void N(int i6, int i7, int i8) {
        int scrollX;
        int abs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f4803m;
        if (scroller != null && !scroller.isFinished()) {
            if (this.f4804n) {
                scrollX = this.f4803m.getCurrX();
            } else {
                scrollX = this.f4803m.getStartX();
            }
            this.f4803m.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i9 = scrollX;
        int scrollY = getScrollY();
        int i10 = i6 - i9;
        int i11 = i7 - scrollY;
        if (i10 == 0 && i11 == 0) {
            f(false);
            D();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i12 = clientWidth / 2;
        float f6 = clientWidth;
        float f7 = i12;
        float l6 = f7 + (l(Math.min(1.0f, (Math.abs(i10) * 1.0f) / f6)) * f7);
        int abs2 = Math.abs(i8);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(l6 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i10) / ((f6 * this.f4795h.getPageWidth(this.f4797i)) + this.f4806p)) + 1.0f) * 100.0f);
        }
        int min = Math.min(abs, 600);
        this.f4804n = false;
        this.f4803m.startScroll(i9, scrollY, i10, i11, min);
        ViewCompat.g0(this);
    }

    e a(int i6, int i7) {
        e eVar = new e();
        eVar.f4824b = i6;
        eVar.f4823a = this.f4795h.instantiateItem((ViewGroup) this, i6);
        eVar.f4826d = this.f4795h.getPageWidth(i6);
        if (i7 >= 0 && i7 < this.f4789e.size()) {
            this.f4789e.add(i7, eVar);
            return eVar;
        }
        this.f4789e.add(eVar);
        return eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i6, int i7) {
        e r6;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                View childAt = getChildAt(i8);
                if (childAt.getVisibility() == 0 && (r6 = r(childAt)) != null && r6.f4824b == this.f4797i) {
                    childAt.addFocusables(arrayList, i6, i7);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i7 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        e r6;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (r6 = r(childAt)) != null && r6.f4824b == this.f4797i) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        f fVar = (f) layoutParams;
        boolean v6 = fVar.f4828a | v(view);
        fVar.f4828a = v6;
        if (this.f4814x) {
            if (!v6) {
                fVar.f4831d = true;
                addViewInLayout(view, i6, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i6, layoutParams);
    }

    public void b(OnPageChangeListener onPageChangeListener) {
        if (this.f4784a0 == null) {
            this.f4784a0 = new ArrayList();
        }
        this.f4784a0.add(onPageChangeListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean c(int i6) {
        View findNextFocus;
        boolean z6;
        View findFocus = findFocus();
        if (findFocus != this) {
            if (findFocus != null) {
                for (ViewParent parent = findFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    if (parent == this) {
                        break;
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(findFocus.getClass().getSimpleName());
                for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i6);
            if (findNextFocus == null && findNextFocus != findFocus) {
                if (i6 == 17) {
                    int i7 = p(this.f4793g, findNextFocus).left;
                    int i8 = p(this.f4793g, findFocus).left;
                    if (findFocus != null && i7 >= i8) {
                        z6 = z();
                    } else {
                        z6 = findNextFocus.requestFocus();
                    }
                } else {
                    if (i6 == 66) {
                        int i9 = p(this.f4793g, findNextFocus).left;
                        int i10 = p(this.f4793g, findFocus).left;
                        if (findFocus != null && i9 <= i10) {
                            z6 = A();
                        } else {
                            z6 = findNextFocus.requestFocus();
                        }
                    }
                    z6 = false;
                }
            } else if (i6 == 17 && i6 != 1) {
                if (i6 == 66 || i6 == 2) {
                    z6 = A();
                }
                z6 = false;
            } else {
                z6 = z();
            }
            if (z6) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i6));
            }
            return z6;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i6);
        if (findNextFocus == null) {
        }
        if (i6 == 17) {
        }
        z6 = z();
        if (z6) {
        }
        return z6;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i6) {
        if (this.f4795h == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i6 < 0) {
            if (scrollX <= ((int) (clientWidth * this.f4810t))) {
                return false;
            }
            return true;
        }
        if (i6 <= 0 || scrollX >= ((int) (clientWidth * this.f4811u))) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof f) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f4804n = true;
        if (!this.f4803m.isFinished() && this.f4803m.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f4803m.getCurrX();
            int currY = this.f4803m.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!B(currX)) {
                    this.f4803m.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            ViewCompat.g0(this);
            return;
        }
        f(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !o(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e r6;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() == 0 && (r6 = r(childAt)) != null && r6.f4824b == this.f4797i && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z6 = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (aVar = this.f4795h) == null || aVar.getCount() <= 1)) {
            this.R.finish();
            this.S.finish();
        } else {
            if (!this.R.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f4810t * width);
                this.R.setSize(height, width);
                z6 = this.R.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.S.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f4811u + 1.0f)) * width2);
                this.S.setSize(height2, width2);
                z6 |= this.S.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z6) {
            ViewCompat.g0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f4807q;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    protected boolean e(View view, boolean z6, int i6, int i7, int i8) {
        int i9;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i10 = i7 + scrollX;
                if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && (i9 = i8 + scrollY) >= childAt.getTop() && i9 < childAt.getBottom() && e(childAt, true, i6, i10 - childAt.getLeft(), i9 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z6 && view.canScrollHorizontally(-i6)) {
            return true;
        }
        return false;
    }

    void g() {
        boolean z6;
        int count = this.f4795h.getCount();
        this.f4785b = count;
        if (this.f4789e.size() < (this.A * 2) + 1 && this.f4789e.size() < count) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i6 = this.f4797i;
        int i7 = 0;
        boolean z7 = false;
        while (i7 < this.f4789e.size()) {
            e eVar = (e) this.f4789e.get(i7);
            int itemPosition = this.f4795h.getItemPosition(eVar.f4823a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f4789e.remove(i7);
                    i7--;
                    if (!z7) {
                        this.f4795h.startUpdate((ViewGroup) this);
                        z7 = true;
                    }
                    this.f4795h.destroyItem((ViewGroup) this, eVar.f4824b, eVar.f4823a);
                    int i8 = this.f4797i;
                    if (i8 == eVar.f4824b) {
                        i6 = Math.max(0, Math.min(i8, count - 1));
                    }
                } else {
                    int i9 = eVar.f4824b;
                    if (i9 != itemPosition) {
                        if (i9 == this.f4797i) {
                            i6 = itemPosition;
                        }
                        eVar.f4824b = itemPosition;
                    }
                }
                z6 = true;
            }
            i7++;
        }
        if (z7) {
            this.f4795h.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.f4789e, f4781l0);
        if (z6) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                f fVar = (f) getChildAt(i10).getLayoutParams();
                if (!fVar.f4828a) {
                    fVar.f4830c = 0.0f;
                }
            }
            L(i6, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public androidx.viewpager.widget.a getAdapter() {
        return this.f4795h;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        if (this.f4794g0 == 2) {
            i7 = (i6 - 1) - i7;
        }
        return ((f) ((View) this.f4796h0.get(i7)).getLayoutParams()).f4833f;
    }

    public int getCurrentItem() {
        return this.f4797i;
    }

    public int getOffscreenPageLimit() {
        return this.A;
    }

    public int getPageMargin() {
        return this.f4806p;
    }

    float l(float f6) {
        return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
    }

    public boolean o(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return c(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return c(1);
                        }
                        return false;
                    }
                    return false;
                }
                if (keyEvent.hasModifiers(2)) {
                    return A();
                }
                return c(66);
            }
            if (keyEvent.hasModifiers(2)) {
                return z();
            }
            return c(17);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f4798i0);
        Scroller scroller = this.f4803m;
        if (scroller != null && !scroller.isFinished()) {
            this.f4803m.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i6;
        float f6;
        int i7;
        super.onDraw(canvas);
        if (this.f4806p > 0 && this.f4807q != null && this.f4789e.size() > 0 && this.f4795h != null) {
            int scrollX = getScrollX();
            float width = getWidth();
            float f7 = this.f4806p / width;
            int i8 = 0;
            e eVar = (e) this.f4789e.get(0);
            float f8 = eVar.f4827e;
            int size = this.f4789e.size();
            int i9 = eVar.f4824b;
            int i10 = ((e) this.f4789e.get(size - 1)).f4824b;
            while (i9 < i10) {
                while (true) {
                    i6 = eVar.f4824b;
                    if (i9 <= i6 || i8 >= size) {
                        break;
                    }
                    i8++;
                    eVar = (e) this.f4789e.get(i8);
                }
                if (i9 == i6) {
                    float f9 = eVar.f4827e;
                    float f10 = eVar.f4826d;
                    f6 = (f9 + f10) * width;
                    f8 = f9 + f10 + f7;
                } else {
                    float pageWidth = this.f4795h.getPageWidth(i9);
                    f6 = (f8 + pageWidth) * width;
                    f8 += pageWidth + f7;
                }
                if (this.f4806p + f6 > scrollX) {
                    i7 = scrollX;
                    this.f4807q.setBounds(Math.round(f6), this.f4808r, Math.round(this.f4806p + f6), this.f4809s);
                    this.f4807q.draw(canvas);
                } else {
                    i7 = scrollX;
                }
                if (f6 <= i7 + r2) {
                    i9++;
                    scrollX = i7;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f6;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.B) {
                    return true;
                }
                if (this.C) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        y(motionEvent);
                    }
                } else {
                    int i6 = this.K;
                    if (i6 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i6);
                        float x6 = motionEvent.getX(findPointerIndex);
                        float f7 = x6 - this.G;
                        float abs = Math.abs(f7);
                        float y6 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y6 - this.J);
                        if (f7 != 0.0f && !w(this.G, f7) && e(this, false, (int) f7, (int) x6, (int) y6)) {
                            this.G = x6;
                            this.H = y6;
                            this.C = true;
                            return false;
                        }
                        int i7 = this.F;
                        if (abs > i7 && abs * 0.5f > abs2) {
                            this.B = true;
                            H(true);
                            setScrollState(1);
                            float f8 = this.I;
                            float f9 = this.F;
                            if (f7 > 0.0f) {
                                f6 = f8 + f9;
                            } else {
                                f6 = f8 - f9;
                            }
                            this.G = f6;
                            this.H = y6;
                            setScrollingCacheEnabled(true);
                        } else if (abs2 > i7) {
                            this.C = true;
                        }
                        if (this.B && C(x6)) {
                            ViewCompat.g0(this);
                        }
                    }
                }
            } else {
                float x7 = motionEvent.getX();
                this.I = x7;
                this.G = x7;
                float y7 = motionEvent.getY();
                this.J = y7;
                this.H = y7;
                this.K = motionEvent.getPointerId(0);
                this.C = false;
                this.f4804n = true;
                this.f4803m.computeScrollOffset();
                if (this.f4800j0 == 2 && Math.abs(this.f4803m.getFinalX() - this.f4803m.getCurrX()) > this.P) {
                    this.f4803m.abortAnimation();
                    this.f4816z = false;
                    D();
                    this.B = true;
                    H(true);
                    setScrollState(1);
                } else {
                    f(false);
                    this.B = false;
                }
            }
            if (this.L == null) {
                this.L = VelocityTracker.obtain();
            }
            this.L.addMovement(motionEvent);
            return this.B;
        }
        I();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        boolean z7;
        e r6;
        int max;
        int i10;
        int max2;
        int i11;
        int childCount = getChildCount();
        int i12 = i8 - i6;
        int i13 = i9 - i7;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.f4828a) {
                    int i16 = fVar.f4829b;
                    int i17 = i16 & 7;
                    int i18 = i16 & 112;
                    if (i17 != 1) {
                        if (i17 != 3) {
                            if (i17 != 5) {
                                i10 = paddingLeft;
                            } else {
                                max = (i12 - paddingRight) - childAt.getMeasuredWidth();
                                paddingRight += childAt.getMeasuredWidth();
                            }
                        } else {
                            i10 = childAt.getMeasuredWidth() + paddingLeft;
                        }
                        if (i18 == 16) {
                            if (i18 != 48) {
                                if (i18 != 80) {
                                    i11 = paddingTop;
                                } else {
                                    max2 = (i13 - paddingBottom) - childAt.getMeasuredHeight();
                                    paddingBottom += childAt.getMeasuredHeight();
                                }
                            } else {
                                i11 = childAt.getMeasuredHeight() + paddingTop;
                            }
                            int i19 = paddingLeft + scrollX;
                            childAt.layout(i19, paddingTop, childAt.getMeasuredWidth() + i19, paddingTop + childAt.getMeasuredHeight());
                            i14++;
                            paddingTop = i11;
                            paddingLeft = i10;
                        } else {
                            max2 = Math.max((i13 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i20 = max2;
                        i11 = paddingTop;
                        paddingTop = i20;
                        int i192 = paddingLeft + scrollX;
                        childAt.layout(i192, paddingTop, childAt.getMeasuredWidth() + i192, paddingTop + childAt.getMeasuredHeight());
                        i14++;
                        paddingTop = i11;
                        paddingLeft = i10;
                    } else {
                        max = Math.max((i12 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i21 = max;
                    i10 = paddingLeft;
                    paddingLeft = i21;
                    if (i18 == 16) {
                    }
                    int i202 = max2;
                    i11 = paddingTop;
                    paddingTop = i202;
                    int i1922 = paddingLeft + scrollX;
                    childAt.layout(i1922, paddingTop, childAt.getMeasuredWidth() + i1922, paddingTop + childAt.getMeasuredHeight());
                    i14++;
                    paddingTop = i11;
                    paddingLeft = i10;
                }
            }
        }
        int i22 = (i12 - paddingLeft) - paddingRight;
        for (int i23 = 0; i23 < childCount; i23++) {
            View childAt2 = getChildAt(i23);
            if (childAt2.getVisibility() != 8) {
                f fVar2 = (f) childAt2.getLayoutParams();
                if (!fVar2.f4828a && (r6 = r(childAt2)) != null) {
                    float f6 = i22;
                    int i24 = ((int) (r6.f4827e * f6)) + paddingLeft;
                    if (fVar2.f4831d) {
                        fVar2.f4831d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f6 * fVar2.f4830c), 1073741824), View.MeasureSpec.makeMeasureSpec((i13 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i24, paddingTop, childAt2.getMeasuredWidth() + i24, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f4808r = paddingTop;
        this.f4809s = i13 - paddingBottom;
        this.W = i14;
        if (this.T) {
            z7 = false;
            J(this.f4797i, false, 0, false);
        } else {
            z7 = false;
        }
        this.T = z7;
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        f fVar;
        f fVar2;
        boolean z6;
        int i8;
        setMeasuredDimension(View.getDefaultSize(0, i6), View.getDefaultSize(0, i7));
        int measuredWidth = getMeasuredWidth();
        this.E = Math.min(measuredWidth / 10, this.D);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i9 = 0;
        while (true) {
            boolean z7 = true;
            int i10 = 1073741824;
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8 && (fVar2 = (f) childAt.getLayoutParams()) != null && fVar2.f4828a) {
                int i11 = fVar2.f4829b;
                int i12 = i11 & 7;
                int i13 = i11 & 112;
                if (i13 != 48 && i13 != 80) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (i12 != 3 && i12 != 5) {
                    z7 = false;
                }
                int i14 = Integer.MIN_VALUE;
                if (z6) {
                    i8 = Integer.MIN_VALUE;
                    i14 = 1073741824;
                } else if (z7) {
                    i8 = 1073741824;
                } else {
                    i8 = Integer.MIN_VALUE;
                }
                int i15 = ((ViewGroup.LayoutParams) fVar2).width;
                if (i15 != -2) {
                    if (i15 == -1) {
                        i15 = paddingLeft;
                    }
                    i14 = 1073741824;
                } else {
                    i15 = paddingLeft;
                }
                int i16 = ((ViewGroup.LayoutParams) fVar2).height;
                if (i16 != -2) {
                    if (i16 == -1) {
                        i16 = measuredHeight;
                    }
                } else {
                    i16 = measuredHeight;
                    i10 = i8;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15, i14), View.MeasureSpec.makeMeasureSpec(i16, i10));
                if (z6) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z7) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i9++;
        }
        this.f4812v = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f4813w = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f4814x = true;
        D();
        this.f4814x = false;
        int childCount2 = getChildCount();
        for (int i17 = 0; i17 < childCount2; i17++) {
            View childAt2 = getChildAt(i17);
            if (childAt2.getVisibility() != 8 && ((fVar = (f) childAt2.getLayoutParams()) == null || !fVar.f4828a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * fVar.f4830c), 1073741824), this.f4813w);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i6, Rect rect) {
        int i7;
        int i8;
        int i9;
        e r6;
        int childCount = getChildCount();
        if ((i6 & 2) != 0) {
            i8 = childCount;
            i7 = 0;
            i9 = 1;
        } else {
            i7 = childCount - 1;
            i8 = -1;
            i9 = -1;
        }
        while (i7 != i8) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 0 && (r6 = r(childAt)) != null && r6.f4824b == this.f4797i && childAt.requestFocus(i6, rect)) {
                return true;
            }
            i7 += i9;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        androidx.viewpager.widget.a aVar = this.f4795h;
        if (aVar != null) {
            aVar.restoreState(savedState.f4818g, savedState.f4819h);
            L(savedState.f4817f, false, true);
        } else {
            this.f4799j = savedState.f4817f;
            this.f4801k = savedState.f4818g;
            this.f4802l = savedState.f4819h;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4817f = this.f4797i;
        androidx.viewpager.widget.a aVar = this.f4795h;
        if (aVar != null) {
            savedState.f4818g = aVar.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 != i8) {
            int i10 = this.f4806p;
            F(i6, i8, i10, i10);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        float f6;
        if (this.Q) {
            return true;
        }
        boolean z6 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f4795h) == null || aVar.getCount() == 0) {
            return false;
        }
        if (this.L == null) {
            this.L = VelocityTracker.obtain();
        }
        this.L.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                y(motionEvent);
                                this.G = motionEvent.getX(motionEvent.findPointerIndex(this.K));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.G = motionEvent.getX(actionIndex);
                            this.K = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (this.B) {
                        J(this.f4797i, true, 0, false);
                        z6 = I();
                    }
                } else {
                    if (!this.B) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.K);
                        if (findPointerIndex == -1) {
                            z6 = I();
                        } else {
                            float x6 = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x6 - this.G);
                            float y6 = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y6 - this.H);
                            if (abs > this.F && abs > abs2) {
                                this.B = true;
                                H(true);
                                float f7 = this.I;
                                if (x6 - f7 > 0.0f) {
                                    f6 = f7 + this.F;
                                } else {
                                    f6 = f7 - this.F;
                                }
                                this.G = f6;
                                this.H = y6;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.B) {
                        z6 = C(motionEvent.getX(motionEvent.findPointerIndex(this.K)));
                    }
                }
            } else if (this.B) {
                VelocityTracker velocityTracker = this.L;
                velocityTracker.computeCurrentVelocity(1000, this.N);
                int xVelocity = (int) velocityTracker.getXVelocity(this.K);
                this.f4816z = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                e s6 = s();
                float f8 = clientWidth;
                M(h(s6.f4824b, ((scrollX / f8) - s6.f4827e) / (s6.f4826d + (this.f4806p / f8)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.K)) - this.I)), true, true, xVelocity);
                z6 = I();
            }
        } else {
            this.f4803m.abortAnimation();
            this.f4816z = false;
            D();
            float x7 = motionEvent.getX();
            this.I = x7;
            this.G = x7;
            float y7 = motionEvent.getY();
            this.J = y7;
            this.H = y7;
            this.K = motionEvent.getPointerId(0);
        }
        if (z6) {
            ViewCompat.g0(this);
        }
        return true;
    }

    e q(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent != null && (parent instanceof View)) {
                    view = (View) parent;
                } else {
                    return null;
                }
            } else {
                return r(view);
            }
        }
    }

    e r(View view) {
        for (int i6 = 0; i6 < this.f4789e.size(); i6++) {
            e eVar = (e) this.f4789e.get(i6);
            if (this.f4795h.isViewFromObject(view, eVar.f4823a)) {
                return eVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f4814x) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(@Nullable androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.f4795h;
        if (aVar2 != null) {
            aVar2.setViewPagerObserver(null);
            this.f4795h.startUpdate((ViewGroup) this);
            for (int i6 = 0; i6 < this.f4789e.size(); i6++) {
                e eVar = (e) this.f4789e.get(i6);
                this.f4795h.destroyItem((ViewGroup) this, eVar.f4824b, eVar.f4823a);
            }
            this.f4795h.finishUpdate((ViewGroup) this);
            this.f4789e.clear();
            G();
            this.f4797i = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.f4795h;
        this.f4795h = aVar;
        this.f4785b = 0;
        if (aVar != null) {
            if (this.f4805o == null) {
                this.f4805o = new h();
            }
            this.f4795h.setViewPagerObserver(this.f4805o);
            this.f4816z = false;
            boolean z6 = this.T;
            this.T = true;
            this.f4785b = this.f4795h.getCount();
            if (this.f4799j >= 0) {
                this.f4795h.restoreState(this.f4801k, this.f4802l);
                L(this.f4799j, false, true);
                this.f4799j = -1;
                this.f4801k = null;
                this.f4802l = null;
            } else if (!z6) {
                D();
            } else {
                requestLayout();
            }
        }
        List list = this.f4788d0;
        if (list != null && !list.isEmpty()) {
            int size = this.f4788d0.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((OnAdapterChangeListener) this.f4788d0.get(i7)).a(this, aVar3, aVar);
            }
        }
    }

    public void setCurrentItem(int i6) {
        this.f4816z = false;
        L(i6, !this.T, false);
    }

    public void setOffscreenPageLimit(int i6) {
        if (i6 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i6 + " too small; defaulting to 1");
            i6 = 1;
        }
        if (i6 != this.A) {
            this.A = i6;
            D();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.f4786b0 = onPageChangeListener;
    }

    public void setPageMargin(int i6) {
        int i7 = this.f4806p;
        this.f4806p = i6;
        int width = getWidth();
        F(width, width, i6, i7);
        requestLayout();
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f4807q = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i6) {
        boolean z6;
        if (this.f4800j0 == i6) {
            return;
        }
        this.f4800j0 = i6;
        if (this.f4790e0 != null) {
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            m(z6);
        }
        k(i6);
    }

    e t(int i6) {
        for (int i7 = 0; i7 < this.f4789e.size(); i7++) {
            e eVar = (e) this.f4789e.get(i7);
            if (eVar.f4824b == i6) {
                return eVar;
            }
        }
        return null;
    }

    void u() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f4803m = new Scroller(context, f4782m0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.F = viewConfiguration.getScaledPagingTouchSlop();
        this.M = (int) (400.0f * f6);
        this.N = viewConfiguration.getScaledMaximumFlingVelocity();
        this.R = new EdgeEffect(context);
        this.S = new EdgeEffect(context);
        this.O = (int) (25.0f * f6);
        this.P = (int) (2.0f * f6);
        this.D = (int) (f6 * 16.0f);
        ViewCompat.p0(this, new g());
        if (ViewCompat.z(this) == 0) {
            ViewCompat.z0(this, 1);
        }
        ViewCompat.C0(this, new d());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f4807q) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void x(int i6, float f6, int i7) {
        int max;
        int i8;
        int left;
        if (this.W > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.f4828a) {
                    int i10 = fVar.f4829b & 7;
                    if (i10 != 1) {
                        if (i10 != 3) {
                            if (i10 != 5) {
                                i8 = paddingLeft;
                            } else {
                                max = (width - paddingRight) - childAt.getMeasuredWidth();
                                paddingRight += childAt.getMeasuredWidth();
                            }
                        } else {
                            i8 = childAt.getWidth() + paddingLeft;
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i8;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i11 = max;
                    i8 = paddingLeft;
                    paddingLeft = i11;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i8;
                }
            }
        }
        i(i6, f6, i7);
        if (this.f4790e0 != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i12 = 0; i12 < childCount2; i12++) {
                View childAt2 = getChildAt(i12);
                if (!((f) childAt2.getLayoutParams()).f4828a) {
                    this.f4790e0.a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.V = true;
    }

    boolean z() {
        int i6 = this.f4797i;
        if (i6 > 0) {
            K(i6 - 1, true);
            return true;
        }
        return false;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class f extends ViewGroup.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public boolean f4828a;

        /* renamed from: b, reason: collision with root package name */
        public int f4829b;

        /* renamed from: c, reason: collision with root package name */
        float f4830c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4831d;

        /* renamed from: e, reason: collision with root package name */
        int f4832e;

        /* renamed from: f, reason: collision with root package name */
        int f4833f;

        public f() {
            super(-1, -1);
            this.f4830c = 0.0f;
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4830c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f4780k0);
            this.f4829b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(@DrawableRes int i6) {
        setPageMarginDrawable(ContextCompat.e(getContext(), i6));
    }
}
