package androidx.viewpager2.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.accessibility.p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.StatefulAdapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: x, reason: collision with root package name */
    static boolean f4838x = true;

    /* renamed from: b, reason: collision with root package name */
    private final Rect f4839b;

    /* renamed from: e, reason: collision with root package name */
    private final Rect f4840e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.viewpager2.widget.b f4841f;

    /* renamed from: g, reason: collision with root package name */
    int f4842g;

    /* renamed from: h, reason: collision with root package name */
    boolean f4843h;

    /* renamed from: i, reason: collision with root package name */
    private RecyclerView.i f4844i;

    /* renamed from: j, reason: collision with root package name */
    private LinearLayoutManager f4845j;

    /* renamed from: k, reason: collision with root package name */
    private int f4846k;

    /* renamed from: l, reason: collision with root package name */
    private Parcelable f4847l;

    /* renamed from: m, reason: collision with root package name */
    RecyclerView f4848m;

    /* renamed from: n, reason: collision with root package name */
    private androidx.recyclerview.widget.g f4849n;

    /* renamed from: o, reason: collision with root package name */
    androidx.viewpager2.widget.e f4850o;

    /* renamed from: p, reason: collision with root package name */
    private androidx.viewpager2.widget.b f4851p;

    /* renamed from: q, reason: collision with root package name */
    private androidx.viewpager2.widget.c f4852q;

    /* renamed from: r, reason: collision with root package name */
    private androidx.viewpager2.widget.d f4853r;

    /* renamed from: s, reason: collision with root package name */
    private RecyclerView.ItemAnimator f4854s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f4855t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f4856u;

    /* renamed from: v, reason: collision with root package name */
    private int f4857v;

    /* renamed from: w, reason: collision with root package name */
    e f4858w;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @IntRange
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface OffscreenPageLimit {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface Orientation {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface PageTransformer {
        void a(View view, float f6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ScrollState {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends g {
        a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f4843h = true;
            viewPager2.f4850o.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends i {
        b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrollStateChanged(int i6) {
            if (i6 == 0) {
                ViewPager2.this.n();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i6) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f4842g != i6) {
                viewPager2.f4842g = i6;
                viewPager2.f4858w.q();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c extends i {
        c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i6) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f4848m.requestFocus(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public abstract class e {
        private e() {
        }

        boolean a() {
            return false;
        }

        boolean b(int i6) {
            return false;
        }

        boolean c(int i6, Bundle bundle) {
            return false;
        }

        boolean d() {
            return false;
        }

        String g() {
            throw new IllegalStateException("Not implemented.");
        }

        boolean k(int i6) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean l(int i6, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        CharSequence n() {
            throw new IllegalStateException("Not implemented.");
        }

        /* synthetic */ e(ViewPager2 viewPager2, a aVar) {
            this();
        }

        void m() {
        }

        void p() {
        }

        void q() {
        }

        void r() {
        }

        void s() {
        }

        void e(RecyclerView.g gVar) {
        }

        void f(RecyclerView.g gVar) {
        }

        void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        void j(p pVar) {
        }

        void o(AccessibilityEvent accessibilityEvent) {
        }

        void h(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f extends e {
        f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean b(int i6) {
            if ((i6 == 8192 || i6 == 4096) && !ViewPager2.this.e()) {
                return true;
            }
            return false;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void j(p pVar) {
            if (!ViewPager2.this.e()) {
                pVar.T(p.a.f3003r);
                pVar.T(p.a.f3002q);
                pVar.t0(false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean k(int i6) {
            if (b(i6)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public CharSequence n() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static abstract class g extends RecyclerView.i {
        private g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b(int i6, int i7) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i6, int i7, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void d(int i6, int i7) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void e(int i6, int i7, int i8) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void f(int i6, int i7) {
            a();
        }

        /* synthetic */ g(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h extends LinearLayoutManager {
        h(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void M1(RecyclerView.r rVar, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.M1(rVar, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void N0(RecyclerView.p pVar, RecyclerView.r rVar, p pVar2) {
            super.N0(pVar, rVar, pVar2);
            ViewPager2.this.f4858w.j(pVar2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean h1(RecyclerView.p pVar, RecyclerView.r rVar, int i6, Bundle bundle) {
            if (ViewPager2.this.f4858w.b(i6)) {
                return ViewPager2.this.f4858w.k(i6);
            }
            return super.h1(pVar, rVar, i6, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z6, boolean z7) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class j extends e {

        /* renamed from: b, reason: collision with root package name */
        private final AccessibilityViewCommand f4868b;

        /* renamed from: c, reason: collision with root package name */
        private final AccessibilityViewCommand f4869c;

        /* renamed from: d, reason: collision with root package name */
        private RecyclerView.i f4870d;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements AccessibilityViewCommand {
            a() {
            }

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public boolean a(View view, AccessibilityViewCommand.a aVar) {
                j.this.v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class b implements AccessibilityViewCommand {
            b() {
            }

            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            public boolean a(View view, AccessibilityViewCommand.a aVar) {
                j.this.v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class c extends g {
            c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.i
            public void a() {
                j.this.w();
            }
        }

        j() {
            super(ViewPager2.this, null);
            this.f4868b = new a();
            this.f4869c = new b();
        }

        private void t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i6;
            int i7;
            if (ViewPager2.this.getAdapter() != null) {
                if (ViewPager2.this.getOrientation() == 1) {
                    i6 = ViewPager2.this.getAdapter().getItemCount();
                    i7 = 0;
                } else {
                    i7 = ViewPager2.this.getAdapter().getItemCount();
                    i6 = 0;
                }
            } else {
                i6 = 0;
                i7 = 0;
            }
            p.D0(accessibilityNodeInfo).d0(p.b.b(i6, i7, false, 0));
        }

        private void u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int itemCount;
            RecyclerView.g adapter = ViewPager2.this.getAdapter();
            if (adapter != null && (itemCount = adapter.getItemCount()) != 0 && ViewPager2.this.e()) {
                if (ViewPager2.this.f4842g > 0) {
                    accessibilityNodeInfo.addAction(8192);
                }
                if (ViewPager2.this.f4842g < itemCount - 1) {
                    accessibilityNodeInfo.addAction(4096);
                }
                accessibilityNodeInfo.setScrollable(true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean c(int i6, Bundle bundle) {
            if (i6 != 8192 && i6 != 4096) {
                return false;
            }
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void e(RecyclerView.g gVar) {
            w();
            if (gVar != null) {
                gVar.registerAdapterDataObserver(this.f4870d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void f(RecyclerView.g gVar) {
            if (gVar != null) {
                gVar.unregisterAdapterDataObserver(this.f4870d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void h(androidx.viewpager2.widget.b bVar, RecyclerView recyclerView) {
            ViewCompat.z0(recyclerView, 2);
            this.f4870d = new c();
            if (ViewCompat.z(ViewPager2.this) == 0) {
                ViewCompat.z0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            t(accessibilityNodeInfo);
            u(accessibilityNodeInfo);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean l(int i6, Bundle bundle) {
            int currentItem;
            if (c(i6, bundle)) {
                if (i6 == 8192) {
                    currentItem = ViewPager2.this.getCurrentItem() - 1;
                } else {
                    currentItem = ViewPager2.this.getCurrentItem() + 1;
                }
                v(currentItem);
                return true;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void m() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void p() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void q() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void r() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void s() {
            w();
        }

        void v(int i6) {
            if (ViewPager2.this.e()) {
                ViewPager2.this.k(i6, true);
            }
        }

        void w() {
            int itemCount;
            int i6;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i7 = R.id.accessibilityActionPageLeft;
            ViewCompat.j0(viewPager2, R.id.accessibilityActionPageLeft);
            ViewCompat.j0(viewPager2, R.id.accessibilityActionPageRight);
            ViewCompat.j0(viewPager2, R.id.accessibilityActionPageUp);
            ViewCompat.j0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() != null && (itemCount = ViewPager2.this.getAdapter().getItemCount()) != 0 && ViewPager2.this.e()) {
                if (ViewPager2.this.getOrientation() == 0) {
                    boolean d6 = ViewPager2.this.d();
                    if (d6) {
                        i6 = 16908360;
                    } else {
                        i6 = 16908361;
                    }
                    if (d6) {
                        i7 = 16908361;
                    }
                    if (ViewPager2.this.f4842g < itemCount - 1) {
                        ViewCompat.l0(viewPager2, new p.a(i6, null), null, this.f4868b);
                    }
                    if (ViewPager2.this.f4842g > 0) {
                        ViewCompat.l0(viewPager2, new p.a(i7, null), null, this.f4869c);
                        return;
                    }
                    return;
                }
                if (ViewPager2.this.f4842g < itemCount - 1) {
                    ViewCompat.l0(viewPager2, new p.a(R.id.accessibilityActionPageDown, null), null, this.f4868b);
                }
                if (ViewPager2.this.f4842g > 0) {
                    ViewCompat.l0(viewPager2, new p.a(R.id.accessibilityActionPageUp, null), null, this.f4869c);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class k extends androidx.recyclerview.widget.g {
        k() {
        }

        @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.k
        public View g(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.c()) {
                return null;
            }
            return super.g(layoutManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class l extends RecyclerView {
        l(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            if (ViewPager2.this.f4858w.d()) {
                return ViewPager2.this.f4858w.n();
            }
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f4842g);
            accessibilityEvent.setToIndex(ViewPager2.this.f4842g);
            ViewPager2.this.f4858w.o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (ViewPager2.this.e() && super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (ViewPager2.this.e() && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class m implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final int f4876b;

        /* renamed from: e, reason: collision with root package name */
        private final RecyclerView f4877e;

        m(int i6, RecyclerView recyclerView) {
            this.f4876b = i6;
            this.f4877e = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4877e.p1(this.f4876b);
        }
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4839b = new Rect();
        this.f4840e = new Rect();
        this.f4841f = new androidx.viewpager2.widget.b(3);
        this.f4843h = false;
        this.f4844i = new a();
        this.f4846k = -1;
        this.f4854s = null;
        this.f4855t = false;
        this.f4856u = true;
        this.f4857v = -1;
        b(context, attributeSet);
    }

    private RecyclerView.OnChildAttachStateChangeListener a() {
        return new d();
    }

    private void b(Context context, AttributeSet attributeSet) {
        e fVar;
        if (f4838x) {
            fVar = new j();
        } else {
            fVar = new f();
        }
        this.f4858w = fVar;
        l lVar = new l(context);
        this.f4848m = lVar;
        lVar.setId(ViewCompat.k());
        this.f4848m.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f4845j = hVar;
        this.f4848m.setLayoutManager(hVar);
        this.f4848m.setScrollingTouchSlop(1);
        l(context, attributeSet);
        this.f4848m.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f4848m.j(a());
        androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
        this.f4850o = eVar;
        this.f4852q = new androidx.viewpager2.widget.c(this, eVar, this.f4848m);
        k kVar = new k();
        this.f4849n = kVar;
        kVar.b(this.f4848m);
        this.f4848m.l(this.f4850o);
        androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(3);
        this.f4851p = bVar;
        this.f4850o.o(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.f4851p.a(bVar2);
        this.f4851p.a(cVar);
        this.f4858w.h(this.f4851p, this.f4848m);
        this.f4851p.a(this.f4841f);
        androidx.viewpager2.widget.d dVar = new androidx.viewpager2.widget.d(this.f4845j);
        this.f4853r = dVar;
        this.f4851p.a(dVar);
        RecyclerView recyclerView = this.f4848m;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void f(RecyclerView.g gVar) {
        if (gVar != null) {
            gVar.registerAdapterDataObserver(this.f4844i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i() {
        RecyclerView.g adapter;
        if (this.f4846k == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f4847l;
        if (parcelable != null) {
            if (adapter instanceof StatefulAdapter) {
                ((StatefulAdapter) adapter).b(parcelable);
            }
            this.f4847l = null;
        }
        int max = Math.max(0, Math.min(this.f4846k, adapter.getItemCount() - 1));
        this.f4842g = max;
        this.f4846k = -1;
        this.f4848m.h1(max);
        this.f4858w.m();
    }

    private void l(Context context, AttributeSet attributeSet) {
        int[] iArr = j0.a.f12985g;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(j0.a.f12986h, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void m(RecyclerView.g gVar) {
        if (gVar != null) {
            gVar.unregisterAdapterDataObserver(this.f4844i);
        }
    }

    public boolean c() {
        return this.f4852q.a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i6) {
        return this.f4848m.canScrollHorizontally(i6);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i6) {
        return this.f4848m.canScrollVertically(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        if (this.f4845j.Z() == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i6 = ((SavedState) parcelable).f4859b;
            sparseArray.put(this.f4848m.getId(), sparseArray.get(i6));
            sparseArray.remove(i6);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        i();
    }

    public boolean e() {
        return this.f4856u;
    }

    public void g(i iVar) {
        this.f4841f.a(iVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi
    public CharSequence getAccessibilityClassName() {
        if (this.f4858w.a()) {
            return this.f4858w.g();
        }
        return super.getAccessibilityClassName();
    }

    @Nullable
    public RecyclerView.g getAdapter() {
        return this.f4848m.getAdapter();
    }

    public int getCurrentItem() {
        return this.f4842g;
    }

    public int getItemDecorationCount() {
        return this.f4848m.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f4857v;
    }

    public int getOrientation() {
        return this.f4845j.p2();
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f4848m;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f4850o.h();
    }

    public void h() {
        if (this.f4853r.a() == null) {
            return;
        }
        double g6 = this.f4850o.g();
        int i6 = (int) g6;
        float f6 = (float) (g6 - i6);
        this.f4853r.onPageScrolled(i6, f6, Math.round(getPageSize() * f6));
    }

    public void j(int i6, boolean z6) {
        if (!c()) {
            k(i6, z6);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    void k(int i6, boolean z6) {
        int i7;
        RecyclerView.g adapter = getAdapter();
        if (adapter == null) {
            if (this.f4846k != -1) {
                this.f4846k = Math.max(i6, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() > 0) {
            int min = Math.min(Math.max(i6, 0), adapter.getItemCount() - 1);
            if (min != this.f4842g || !this.f4850o.j()) {
                int i8 = this.f4842g;
                if (min == i8 && z6) {
                    return;
                }
                double d6 = i8;
                this.f4842g = min;
                this.f4858w.q();
                if (!this.f4850o.j()) {
                    d6 = this.f4850o.g();
                }
                this.f4850o.m(min, z6);
                if (!z6) {
                    this.f4848m.h1(min);
                    return;
                }
                double d7 = min;
                if (Math.abs(d7 - d6) > 3.0d) {
                    RecyclerView recyclerView = this.f4848m;
                    if (d7 > d6) {
                        i7 = min - 3;
                    } else {
                        i7 = min + 3;
                    }
                    recyclerView.h1(i7);
                    RecyclerView recyclerView2 = this.f4848m;
                    recyclerView2.post(new m(min, recyclerView2));
                    return;
                }
                this.f4848m.p1(min);
            }
        }
    }

    void n() {
        androidx.recyclerview.widget.g gVar = this.f4849n;
        if (gVar != null) {
            View g6 = gVar.g(this.f4845j);
            if (g6 == null) {
                return;
            }
            int h02 = this.f4845j.h0(g6);
            if (h02 != this.f4842g && getScrollState() == 0) {
                this.f4851p.onPageSelected(h02);
            }
            this.f4843h = false;
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f4858w.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int measuredWidth = this.f4848m.getMeasuredWidth();
        int measuredHeight = this.f4848m.getMeasuredHeight();
        this.f4839b.left = getPaddingLeft();
        this.f4839b.right = (i8 - i6) - getPaddingRight();
        this.f4839b.top = getPaddingTop();
        this.f4839b.bottom = (i9 - i7) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f4839b, this.f4840e);
        RecyclerView recyclerView = this.f4848m;
        Rect rect = this.f4840e;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f4843h) {
            n();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        measureChild(this.f4848m, i6, i7);
        int measuredWidth = this.f4848m.getMeasuredWidth();
        int measuredHeight = this.f4848m.getMeasuredHeight();
        int measuredState = this.f4848m.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i6, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i7, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f4846k = savedState.f4860e;
        this.f4847l = savedState.f4861f;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4859b = this.f4848m.getId();
        int i6 = this.f4846k;
        if (i6 == -1) {
            i6 = this.f4842g;
        }
        savedState.f4860e = i6;
        Parcelable parcelable = this.f4847l;
        if (parcelable != null) {
            savedState.f4861f = parcelable;
            return savedState;
        }
        Object adapter = this.f4848m.getAdapter();
        if (adapter instanceof StatefulAdapter) {
            savedState.f4861f = ((StatefulAdapter) adapter).a();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i6, Bundle bundle) {
        if (this.f4858w.c(i6, bundle)) {
            return this.f4858w.l(i6, bundle);
        }
        return super.performAccessibilityAction(i6, bundle);
    }

    public void setAdapter(@Nullable RecyclerView.g gVar) {
        RecyclerView.g adapter = this.f4848m.getAdapter();
        this.f4858w.f(adapter);
        m(adapter);
        this.f4848m.setAdapter(gVar);
        this.f4842g = 0;
        i();
        this.f4858w.e(gVar);
        f(gVar);
    }

    public void setCurrentItem(int i6) {
        j(i6, true);
    }

    @Override // android.view.View
    @RequiresApi
    public void setLayoutDirection(int i6) {
        super.setLayoutDirection(i6);
        this.f4858w.p();
    }

    public void setOffscreenPageLimit(int i6) {
        if (i6 < 1 && i6 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f4857v = i6;
        this.f4848m.requestLayout();
    }

    public void setOrientation(int i6) {
        this.f4845j.C2(i6);
        this.f4858w.r();
    }

    public void setPageTransformer(@Nullable PageTransformer pageTransformer) {
        if (pageTransformer != null) {
            if (!this.f4855t) {
                this.f4854s = this.f4848m.getItemAnimator();
                this.f4855t = true;
            }
            this.f4848m.setItemAnimator(null);
        } else if (this.f4855t) {
            this.f4848m.setItemAnimator(this.f4854s);
            this.f4854s = null;
            this.f4855t = false;
        }
        if (pageTransformer == this.f4853r.a()) {
            return;
        }
        this.f4853r.b(pageTransformer);
        h();
    }

    public void setUserInputEnabled(boolean z6) {
        this.f4856u = z6;
        this.f4858w.s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        int f4859b;

        /* renamed from: e, reason: collision with root package name */
        int f4860e;

        /* renamed from: f, reason: collision with root package name */
        Parcelable f4861f;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                if (Build.VERSION.SDK_INT >= 24) {
                    return new SavedState(parcel, classLoader);
                }
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader);
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.f4859b = parcel.readInt();
            this.f4860e = parcel.readInt();
            this.f4861f = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f4859b);
            parcel.writeInt(this.f4860e);
            parcel.writeParcelable(this.f4861f, i6);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            a(parcel, null);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements RecyclerView.OnChildAttachStateChangeListener {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void b(View view) {
            RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) lVar).width == -1 && ((ViewGroup.MarginLayoutParams) lVar).height == -1) {
            } else {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void a(View view) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class i {
        public void onPageScrollStateChanged(int i6) {
        }

        public void onPageSelected(int i6) {
        }

        public void onPageScrolled(int i6, float f6, @Px int i7) {
        }
    }
}
