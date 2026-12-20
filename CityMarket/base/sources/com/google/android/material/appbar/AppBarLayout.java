package com.google.android.material.appbar;

import E0.C0580a;
import E0.InterfaceC0596q;
import E0.InterfaceC0600v;
import E0.L;
import E0.V;
import E0.a0;
import F0.h;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import p038c6.f;
import p038c6.g;
import p308t6.s;
import p340v6.i;

/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f19505y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a0 f19512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f19515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f19516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference<View> f19518m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f19519n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f19520o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f19521p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f19522q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f19523r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TimeInterpolator f19524s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f19525t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f19526u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f19527v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f19528w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Behavior f19529x;

    public static class BaseBehavior<T extends AppBarLayout> extends p038c6.c<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f19530j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f19531k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ValueAnimator f19532l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public b f19533m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public WeakReference<View> f19534n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f19535o;

        public class a extends C0580a {
            public a() {
            }

            @Override // E0.C0580a
            public final void d(View view, @NonNull h hVar) {
                View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
                AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setScrollable(BaseBehavior.this.f19535o);
                accessibilityNodeInfo.setClassName(ScrollView.class.getName());
            }
        }

        public static class b extends M0.a {
            public static final Parcelable.Creator<b> CREATOR = new a();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f19537c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f19538d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f19539e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public float f19540f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f19541g;

            public class a implements Parcelable.ClassLoaderCreator<b> {
                @Override // android.os.Parcelable.Creator
                public final Object createFromParcel(@NonNull Parcel parcel) {
                    return new b(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                @NonNull
                public final b createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                    return new b(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                @NonNull
                public final Object[] newArray(int i10) {
                    return new b[i10];
                }
            }

            public b(@NonNull Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f19537c = parcel.readByte() != 0;
                this.f19538d = parcel.readByte() != 0;
                this.f19539e = parcel.readInt();
                this.f19540f = parcel.readFloat();
                this.f19541g = parcel.readByte() != 0;
            }

            public b(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // M0.a, android.os.Parcelable
            public final void writeToParcel(@NonNull Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f19537c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f19538d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f19539e);
                parcel.writeFloat(this.f19540f);
                parcel.writeByte(this.f19541g ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public static View G(@NonNull CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof InterfaceC0596q) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005c  */
        public static void L(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i10, int i11, boolean z10) {
            View childAt;
            boolean zE;
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = appBarLayout.getChildAt(i12);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i12++;
                }
            }
            if (childAt != null) {
                int i13 = ((d) childAt.getLayoutParams()).f19545a;
                if ((i13 & 1) != 0) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    int minimumHeight = childAt.getMinimumHeight();
                    if (i11 <= 0 || (i13 & 12) == 0 ? (i13 & 2) == 0 || (-i10) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset() : (-i10) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        zE = false;
                    } else {
                        zE = true;
                    }
                } else {
                    zE = false;
                }
            } else {
                zE = false;
            }
            if (appBarLayout.f19516k) {
                zE = appBarLayout.e(G(coordinatorLayout));
            }
            boolean zD = appBarLayout.d(zE);
            if (!z10) {
                if (zD) {
                    ArrayList<View> arrayList = coordinatorLayout.f14516b.f33422b.get(appBarLayout);
                    ArrayList arrayList2 = coordinatorLayout.f14518d;
                    arrayList2.clear();
                    if (arrayList != null) {
                        arrayList2.addAll(arrayList);
                    }
                    int size = arrayList2.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        CoordinatorLayout.c cVar = ((CoordinatorLayout.f) ((View) arrayList2.get(i14)).getLayoutParams()).f14536a;
                        if (cVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) cVar).f16513f == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (appBarLayout.getBackground() != null) {
                appBarLayout.getBackground().jumpToCurrentState();
            }
            if (appBarLayout.getForeground() != null) {
                appBarLayout.getForeground().jumpToCurrentState();
            }
            if (appBarLayout.getStateListAnimator() != null) {
                appBarLayout.getStateListAnimator().jumpToCurrentState();
            }
        }

        @Override // p038c6.c
        public final int A(@NonNull View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            return appBarLayout.getTopInset() + (-appBarLayout.getDownNestedScrollRange());
        }

        @Override // p038c6.c
        public final int B(@NonNull View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        @Override // p038c6.c
        public final void C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            J(coordinatorLayout, appBarLayout);
            if (appBarLayout.f19516k) {
                appBarLayout.d(appBarLayout.e(G(coordinatorLayout)));
            }
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:59:0x0141  */
        /* JADX WARN: Code duplicated, block: B:61:0x0148  */
        @Override // p038c6.c
        public final int D(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
            int top;
            boolean z10;
            int i13;
            c cVar;
            int topInset;
            int i14 = 1;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iX = x();
            int i15 = 0;
            if (i11 == 0 || iX < i11 || iX > i12) {
                this.f19530j = 0;
            } else {
                int iB = p397z0.a.b(i10, i11, i12);
                if (iX != iB) {
                    if (!appBarLayout.f19510e) {
                        top = iB;
                        break;
                    }
                    int iAbs = Math.abs(iB);
                    int childCount = appBarLayout.getChildCount();
                    int i16 = 0;
                    while (true) {
                        if (i16 < childCount) {
                            View childAt = appBarLayout.getChildAt(i16);
                            d dVar = (d) childAt.getLayoutParams();
                            Interpolator interpolator = dVar.f19547c;
                            if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                                i16++;
                            } else if (interpolator != null) {
                                int i17 = dVar.f19545a;
                                if ((i17 & 1) != 0) {
                                    topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                                    if ((i17 & 2) != 0) {
                                        WeakHashMap<View, V> weakHashMap = L.f1469a;
                                        topInset -= childAt.getMinimumHeight();
                                    }
                                } else {
                                    topInset = 0;
                                }
                                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                                if (childAt.getFitsSystemWindows()) {
                                    topInset -= appBarLayout.getTopInset();
                                }
                                if (topInset > 0) {
                                    float f10 = topInset;
                                    top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f10) * f10)) * Integer.signum(iB);
                                    break;
                                }
                            }
                        }
                        top = iB;
                        break;
                    }
                    f fVar = this.f16514a;
                    if (fVar != null) {
                        if (fVar.f16519d != top) {
                            fVar.f16519d = top;
                            fVar.a();
                            z10 = true;
                        }
                        int i18 = iX - iB;
                        this.f19530j = iB - top;
                        if (z10) {
                            for (i13 = 0; i13 < appBarLayout.getChildCount(); i13 += i14) {
                                d dVar2 = (d) appBarLayout.getChildAt(i13).getLayoutParams();
                                cVar = dVar2.f19546b;
                                if (cVar == null && (dVar2.f19545a & i14) != 0) {
                                    View childAt2 = appBarLayout.getChildAt(i13);
                                    float fW = w();
                                    Rect rect = cVar.f19543a;
                                    childAt2.getDrawingRect(rect);
                                    appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect);
                                    rect.offset(0, -appBarLayout.getTopInset());
                                    float fAbs = rect.top - Math.abs(fW);
                                    if (fAbs <= 0.0f) {
                                        float fA = 1.0f - p397z0.a.a(Math.abs(fAbs / rect.height()), 0.0f, 1.0f);
                                        float fHeight = (-fAbs) - ((rect.height() * 0.3f) * (1.0f - (fA * fA)));
                                        childAt2.setTranslationY(fHeight);
                                        Rect rect2 = cVar.f19544b;
                                        childAt2.getDrawingRect(rect2);
                                        rect2.offset(0, (int) (-fHeight));
                                        WeakHashMap<View, V> weakHashMap3 = L.f1469a;
                                        childAt2.setClipBounds(rect2);
                                    } else {
                                        WeakHashMap<View, V> weakHashMap4 = L.f1469a;
                                        childAt2.setClipBounds(null);
                                        childAt2.setTranslationY(0.0f);
                                    }
                                    i14 = 1;
                                }
                            }
                        }
                        if (!z10 && appBarLayout.f19510e) {
                            coordinatorLayout.c(appBarLayout);
                        }
                        appBarLayout.f19506a = w();
                        if (!appBarLayout.willNotDraw()) {
                            WeakHashMap<View, V> weakHashMap5 = L.f1469a;
                            appBarLayout.postInvalidateOnAnimation();
                        }
                        if (iB < iX) {
                            i14 = -1;
                        }
                        L(coordinatorLayout, appBarLayout, iB, i14, false);
                        i15 = i18;
                    } else {
                        this.f16515b = top;
                    }
                    z10 = false;
                    int i19 = iX - iB;
                    this.f19530j = iB - top;
                    if (z10) {
                        while (i13 < appBarLayout.getChildCount()) {
                            d dVar3 = (d) appBarLayout.getChildAt(i13).getLayoutParams();
                            cVar = dVar3.f19546b;
                            if (cVar == null) {
                            }
                        }
                    }
                    if (!z10) {
                        coordinatorLayout.c(appBarLayout);
                    }
                    appBarLayout.f19506a = w();
                    if (!appBarLayout.willNotDraw()) {
                        WeakHashMap<View, V> weakHashMap6 = L.f1469a;
                        appBarLayout.postInvalidateOnAnimation();
                    }
                    if (iB < iX) {
                        i14 = -1;
                    }
                    L(coordinatorLayout, appBarLayout, iB, i14, false);
                    i15 = i19;
                }
            }
            K(coordinatorLayout, appBarLayout);
            return i15;
        }

        public final void F(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(x() - i10);
            float fAbs = Math.abs(0.0f);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iX = x();
            if (iX == i10) {
                ValueAnimator valueAnimator = this.f19532l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f19532l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f19532l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f19532l = valueAnimator3;
                valueAnimator3.setInterpolator(p022b6.b.f16267e);
                this.f19532l.addUpdateListener(new com.google.android.material.appbar.a(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f19532l.setDuration(Math.min(iRound, 600));
            this.f19532l.setIntValues(iX, i10);
            this.f19532l.start();
        }

        public final void H(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, View view, int i10, int[] iArr) {
            int i11;
            int downNestedPreScrollRange;
            if (i10 != 0) {
                if (i10 < 0) {
                    i11 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i11;
                } else {
                    i11 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i12 = i11;
                int i13 = downNestedPreScrollRange;
                if (i12 != i13) {
                    iArr[1] = D(coordinatorLayout, appBarLayout, x() - i10, i12, i13);
                }
            }
            if (appBarLayout.f19516k) {
                appBarLayout.d(appBarLayout.e(view));
            }
        }

        public final b I(Parcelable parcelable, @NonNull T t10) {
            int iW = w();
            int childCount = t10.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t10.getChildAt(i10);
                int bottom = childAt.getBottom() + iW;
                if (childAt.getTop() + iW <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = M0.a.f4647b;
                    }
                    b bVar = new b(parcelable);
                    boolean z10 = iW == 0;
                    bVar.f19538d = z10;
                    bVar.f19537c = !z10 && (-iW) >= t10.getTotalScrollRange();
                    bVar.f19539e = i10;
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    bVar.f19541g = bottom == t10.getTopInset() + childAt.getMinimumHeight();
                    bVar.f19540f = bottom / childAt.getHeight();
                    return bVar;
                }
            }
            return null;
        }

        public final void J(CoordinatorLayout coordinatorLayout, @NonNull T t10) {
            int paddingTop = t10.getPaddingTop() + t10.getTopInset();
            int iX = x() - paddingTop;
            int childCount = t10.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    i10 = -1;
                    break;
                }
                View childAt = t10.getChildAt(i10);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                d dVar = (d) childAt.getLayoutParams();
                if ((dVar.f19545a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) dVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) dVar).bottomMargin;
                }
                int i11 = -iX;
                if (top <= i11 && bottom >= i11) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 >= 0) {
                View childAt2 = t10.getChildAt(i10);
                d dVar2 = (d) childAt2.getLayoutParams();
                int i12 = dVar2.f19545a;
                if ((i12 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i10 == 0) {
                        WeakHashMap<View, V> weakHashMap = L.f1469a;
                        if (t10.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                            topInset -= t10.getTopInset();
                        }
                    }
                    if ((i12 & 2) == 2) {
                        WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else if ((i12 & 5) == 5) {
                        WeakHashMap<View, V> weakHashMap3 = L.f1469a;
                        int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                        if (iX < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if ((i12 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) dVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) dVar2).bottomMargin;
                    }
                    if (iX < (minimumHeight + topInset) / 2) {
                        topInset = minimumHeight;
                    }
                    F(coordinatorLayout, t10, p397z0.a.b(topInset + paddingTop, -t10.getTotalScrollRange(), 0));
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
        public final void K(CoordinatorLayout coordinatorLayout, @NonNull T t10) {
            View childAt;
            L.k(h.a.f1946f.a(), coordinatorLayout);
            boolean z10 = false;
            L.h(0, coordinatorLayout);
            L.k(h.a.f1947g.a(), coordinatorLayout);
            L.h(0, coordinatorLayout);
            if (t10.getTotalScrollRange() == 0) {
                return;
            }
            int childCount = coordinatorLayout.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).f14536a instanceof ScrollingViewBehavior) {
                    break;
                } else {
                    i10++;
                }
            }
            View view = childAt;
            if (view == null) {
                return;
            }
            int childCount2 = t10.getChildCount();
            for (int i11 = 0; i11 < childCount2; i11++) {
                if (((d) t10.getChildAt(i11).getLayoutParams()).f19545a != 0) {
                    if (L.c(coordinatorLayout) == null) {
                        L.n(coordinatorLayout, new a());
                    }
                    boolean z11 = true;
                    if (x() != (-t10.getTotalScrollRange())) {
                        L.l(coordinatorLayout, h.a.f1946f, new com.google.android.material.appbar.c(this, t10, false));
                        z10 = true;
                    }
                    if (x() == 0) {
                        z11 = z10;
                    } else if (view.canScrollVertically(-1)) {
                        int i12 = -t10.getDownNestedPreScrollRange();
                        if (i12 != 0) {
                            L.l(coordinatorLayout, h.a.f1947g, new com.google.android.material.appbar.b(this, coordinatorLayout, t10, view, i12));
                        } else {
                            z11 = z10;
                        }
                    } else {
                        L.l(coordinatorLayout, h.a.f1947g, new com.google.android.material.appbar.c(this, t10, true));
                    }
                    this.f19535o = z11;
                    return;
                }
            }
        }

        @Override // p038c6.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.l(coordinatorLayout, appBarLayout, i10);
            int pendingAction = appBarLayout.getPendingAction();
            b bVar = this.f19533m;
            if (bVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z10) {
                            F(coordinatorLayout, appBarLayout, i11);
                        } else {
                            E(coordinatorLayout, appBarLayout, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            F(coordinatorLayout, appBarLayout, 0);
                        } else {
                            E(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (bVar.f19537c) {
                E(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (bVar.f19538d) {
                E(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(bVar.f19539e);
                int i12 = -childAt.getBottom();
                if (this.f19533m.f19541g) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    iRound = appBarLayout.getTopInset() + childAt.getMinimumHeight() + i12;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f19533m.f19540f) + i12;
                }
                E(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.f19511f = 0;
            this.f19533m = null;
            int iB = p397z0.a.b(w(), -appBarLayout.getTotalScrollRange(), 0);
            f fVar = this.f16514a;
            if (fVar == null) {
                this.f16515b = iB;
            } else if (fVar.f16519d != iB) {
                fVar.f16519d = iB;
                fVar.a();
            }
            L(coordinatorLayout, appBarLayout, w(), 0, true);
            appBarLayout.f19506a = w();
            if (!appBarLayout.willNotDraw()) {
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                appBarLayout.postInvalidateOnAnimation();
            }
            K(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.s(appBarLayout, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ void o(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2, int i10, int i11, int[] iArr, int i12) {
            H(coordinatorLayout, (AppBarLayout) view, view2, i11, iArr);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void p(CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i12 < 0) {
                iArr[1] = D(coordinatorLayout, appBarLayout, x() - i12, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i12 == 0) {
                K(coordinatorLayout, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void r(@NonNull View view, Parcelable parcelable) {
            if (parcelable instanceof b) {
                this.f19533m = (b) parcelable;
            } else {
                this.f19533m = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final Parcelable s(@NonNull View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            b bVarI = I(absSavedState, (AppBarLayout) view);
            return bVarI == null ? absSavedState : bVarI;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, View view3, int i10, int i11) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z10 = (i10 & 2) != 0 && (appBarLayout.f19516k || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z10 && (valueAnimator = this.f19532l) != null) {
                valueAnimator.cancel();
            }
            this.f19534n = null;
            this.f19531k = i11;
            return z10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void u(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2, int i10) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f19531k == 0 || i10 == 1) {
                J(coordinatorLayout, appBarLayout);
                if (appBarLayout.f19516k) {
                    appBarLayout.d(appBarLayout.e(view2));
                }
            }
            this.f19534n = new WeakReference<>(view2);
        }

        @Override // p038c6.e
        public final int x() {
            return w() + this.f19530j;
        }

        @Override // p038c6.c
        public final boolean z(View view) {
            WeakReference<View> weakReference = this.f19534n;
            if (weakReference == null) {
                return true;
            }
            View view2 = weakReference.get();
            return (view2 == null || !view2.isShown() || view2.canScrollVertically(-1)) ? false : true;
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends p038c6.d {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10541E);
            this.f16513f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // p038c6.d
        public final float A(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f14536a;
                int iX = cVar instanceof BaseBehavior ? ((BaseBehavior) cVar).x() : 0;
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iX > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iX / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // p038c6.d
        public final int B(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : view.getMeasuredHeight();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean f(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            int iB;
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) view2.getLayoutParams()).f14536a;
            if (cVar instanceof BaseBehavior) {
                int bottom = (view2.getBottom() - view.getTop()) + ((BaseBehavior) cVar).f19530j + this.f16512e;
                if (this.f16513f == 0) {
                    iB = 0;
                } else {
                    float fA = A(view2);
                    int i10 = this.f16513f;
                    iB = p397z0.a.b((int) (fA * i10), 0, i10);
                }
                int i11 = bottom - iB;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                view.offsetTopAndBottom(i11);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f19516k) {
                    appBarLayout.d(appBarLayout.e(view));
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
            if (view instanceof AppBarLayout) {
                L.k(h.a.f1946f.a(), coordinatorLayout);
                L.h(0, coordinatorLayout);
                L.k(h.a.f1947g.a(), coordinatorLayout);
                L.h(0, coordinatorLayout);
                L.n(coordinatorLayout, null);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull Rect rect, boolean z10) {
            AppBarLayout appBarLayout;
            ArrayList arrayListE = coordinatorLayout.e(view);
            int size = arrayListE.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    appBarLayout = null;
                    break;
                }
                View view2 = (View) arrayListE.get(i10);
                if (view2 instanceof AppBarLayout) {
                    appBarLayout = (AppBarLayout) view2;
                    break;
                }
                i10++;
            }
            if (appBarLayout != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f16510c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayout.c(false, !z10, true);
                    return true;
                }
            }
            return false;
        }

        @Override // p038c6.d
        public final AppBarLayout z(@NonNull ArrayList arrayList) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) arrayList.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }
    }

    public class a implements InterfaceC0600v {
        public a() {
        }

        @Override // E0.InterfaceC0600v
        public final a0 onApplyWindowInsets(View view, a0 a0Var) {
            AppBarLayout appBarLayout = AppBarLayout.this;
            appBarLayout.getClass();
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            a0 a0Var2 = appBarLayout.getFitsSystemWindows() ? a0Var : null;
            if (!Objects.equals(appBarLayout.f19512g, a0Var2)) {
                appBarLayout.f19512g = a0Var2;
                appBarLayout.setWillNotDraw(!(appBarLayout.f19526u != null && appBarLayout.getTopInset() > 0));
                appBarLayout.requestLayout();
            }
            return a0Var;
        }
    }

    public static abstract class b {
    }

    public static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f19543a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f19544b = new Rect();
    }

    public static class d extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f19546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Interpolator f19547c;

        public d(int i10, int i11) {
            super(i10, i11);
            this.f19545a = 1;
        }

        public d(int i10, int i11, float f10) {
            super(i10, i11, f10);
            this.f19545a = 1;
        }

        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f19545a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p006a6.a.f10552b);
            this.f19545a = typedArrayObtainStyledAttributes.getInt(1, 0);
            this.f19546b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new c();
            if (typedArrayObtainStyledAttributes.hasValue(2)) {
                this.f19547c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f19545a = 1;
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f19545a = 1;
        }

        public d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f19545a = 1;
        }

        public d(@NonNull d dVar) {
            super((LinearLayout.LayoutParams) dVar);
            this.f19545a = 1;
            this.f19545a = dVar.f19545a;
            this.f19546b = dVar.f19546b;
            this.f19547c = dVar.f19547c;
        }
    }

    public interface e {
        void a();
    }

    public AppBarLayout(@NonNull Context context) {
        this(context, null);
    }

    public AppBarLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    public AppBarLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        Integer numValueOf;
        super(H6.a.a(context, attributeSet, i10, R.style.Widget_Design_AppBarLayout), attributeSet, i10);
        this.f19507b = -1;
        this.f19508c = -1;
        this.f19509d = -1;
        this.f19511f = 0;
        this.f19522q = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayD = s.d(context3, attributeSet, g.f16520a, i10, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayD.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayD.getResourceId(0, 0)));
            }
            typedArrayD.recycle();
            TypedArray typedArrayD2 = s.d(context2, attributeSet, p006a6.a.f10551a, i10, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayD2.getDrawable(0);
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            setBackground(drawable);
            final ColorStateList colorStateListA = p371x6.c.a(context2, typedArrayD2, 6);
            this.f19519n = colorStateListA != null;
            final ColorStateList colorStateListA2 = p244p6.b.a(getBackground());
            if (colorStateListA2 != null) {
                final B6.g gVar = new B6.g();
                gVar.n(colorStateListA2);
                if (colorStateListA != null) {
                    Context context4 = getContext();
                    TypedValue typedValueA = p371x6.b.a(context4, R.attr.colorSurface);
                    if (typedValueA != null) {
                        int i11 = typedValueA.resourceId;
                        numValueOf = Integer.valueOf(i11 != 0 ? r0.a.b.a(context4, i11) : typedValueA.data);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    this.f19521p = new ValueAnimator.AnimatorUpdateListener() { // from class: c6.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            int i12 = AppBarLayout.f19505y;
                            AppBarLayout appBarLayout = this.f16493a;
                            appBarLayout.getClass();
                            int iD = p212n6.a.d(colorStateListA2.getDefaultColor(), colorStateListA.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iD);
                            B6.g gVar2 = gVar;
                            gVar2.n(colorStateListValueOf);
                            if (appBarLayout.f19526u != null && (num2 = appBarLayout.f19527v) != null && num2.equals(num)) {
                                p334v0.a.C0478a.g(appBarLayout.f19526u, iD);
                            }
                            ArrayList<AppBarLayout.e> arrayList = appBarLayout.f19522q;
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            for (AppBarLayout.e eVar : arrayList) {
                                if (gVar2.f370a.f396c != null) {
                                    eVar.a();
                                }
                            }
                        }
                    };
                    setBackground(gVar);
                } else {
                    gVar.k(context2);
                    this.f19521p = new ValueAnimator.AnimatorUpdateListener() { // from class: c6.b
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i12 = AppBarLayout.f19505y;
                            AppBarLayout appBarLayout = this.f16498a;
                            appBarLayout.getClass();
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            gVar.m(fFloatValue);
                            Drawable drawable2 = appBarLayout.f19526u;
                            if (drawable2 instanceof B6.g) {
                                ((B6.g) drawable2).m(fFloatValue);
                            }
                            Iterator it = appBarLayout.f19522q.iterator();
                            while (it.hasNext()) {
                                ((AppBarLayout.e) it.next()).a();
                            }
                        }
                    };
                    setBackground(gVar);
                }
            }
            this.f19523r = i.c(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f19524s = i.d(context2, R.attr.motionEasingStandardInterpolator, p022b6.b.f16263a);
            if (typedArrayD2.hasValue(4)) {
                c(typedArrayD2.getBoolean(4, false), false, false);
            }
            if (typedArrayD2.hasValue(3)) {
                g.a(this, typedArrayD2.getDimensionPixelSize(3, 0));
            }
            if (typedArrayD2.hasValue(2)) {
                setKeyboardNavigationCluster(typedArrayD2.getBoolean(2, false));
            }
            if (typedArrayD2.hasValue(1)) {
                setTouchscreenBlocksFocus(typedArrayD2.getBoolean(1, false));
            }
            this.f19528w = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f19516k = typedArrayD2.getBoolean(5, false);
            this.f19517l = typedArrayD2.getResourceId(7, -1);
            setStatusBarForeground(typedArrayD2.getDrawable(8));
            typedArrayD2.recycle();
            L.d.u(this, new a());
        } catch (Throwable th) {
            typedArrayD.recycle();
            throw th;
        }
    }

    public static d a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new d((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new d((ViewGroup.MarginLayoutParams) layoutParams) : new d(layoutParams);
    }

    public final void b() {
        Behavior behavior = this.f19529x;
        BaseBehavior.b bVarI = (behavior == null || this.f19507b == -1 || this.f19511f != 0) ? null : behavior.I(M0.a.f4647b, this);
        this.f19507b = -1;
        this.f19508c = -1;
        this.f19509d = -1;
        if (bVarI != null) {
            Behavior behavior2 = this.f19529x;
            if (behavior2.f19533m != null) {
                return;
            }
            behavior2.f19533m = bVarI;
        }
    }

    public final void c(boolean z10, boolean z11, boolean z12) {
        this.f19511f = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    public final boolean d(boolean z10) {
        if (this.f19513h || this.f19515j == z10) {
            return false;
        }
        this.f19515j = z10;
        refreshDrawableState();
        if (getBackground() instanceof B6.g) {
            if (this.f19519n) {
                g(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            } else if (this.f19516k) {
                float f10 = this.f19528w;
                g(z10 ? 0.0f : f10, z10 ? f10 : 0.0f);
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.f19526u == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.f19506a);
        this.f19526u.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f19526u;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e(View view) {
        int i10;
        if (this.f19518m == null && (i10 = this.f19517l) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f19517l);
            }
            if (viewFindViewById != null) {
                this.f19518m = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f19518m;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    public final boolean f() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        return !childAt.getFitsSystemWindows();
    }

    public final void g(float f10, float f11) {
        ValueAnimator valueAnimator = this.f19520o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.f19520o = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f19523r);
        this.f19520o.setInterpolator(this.f19524s);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f19521p;
        if (animatorUpdateListener != null) {
            this.f19520o.addUpdateListener(animatorUpdateListener);
        }
        this.f19520o.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new d(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new d(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return a(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return a(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f19529x = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i10 = this.f19508c;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = dVar.f19545a;
                if ((i12 & 5) != 5) {
                    if (i11 > 0) {
                        break;
                    }
                } else {
                    int i13 = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    if ((i12 & 8) != 0) {
                        WeakHashMap<View, V> weakHashMap = L.f1469a;
                        minimumHeight = childAt.getMinimumHeight();
                    } else {
                        if ((i12 & 2) != 0) {
                            WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                            minimumHeight = measuredHeight - childAt.getMinimumHeight();
                        } else {
                            iMin = i13 + measuredHeight;
                        }
                        if (childCount == 0) {
                            WeakHashMap<View, V> weakHashMap3 = L.f1469a;
                            if (childAt.getFitsSystemWindows()) {
                                iMin = Math.min(iMin, measuredHeight - getTopInset());
                            }
                        }
                        i11 += iMin;
                    }
                    iMin = minimumHeight + i13;
                    if (childCount == 0) {
                        WeakHashMap<View, V> weakHashMap4 = L.f1469a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i11 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i11);
        this.f19508c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i10 = this.f19509d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + childAt.getMeasuredHeight();
                int i12 = dVar.f19545a;
                if ((i12 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i12 & 2) != 0) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f19509d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f19517l;
    }

    public B6.g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof B6.g) {
            return (B6.g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f19511f;
    }

    public Drawable getStatusBarForeground() {
        return this.f19526u;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        a0 a0Var = this.f19512g;
        if (a0Var != null) {
            return a0Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f19507b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = dVar.f19545a;
                if ((i12 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + minimumHeight;
                if (i11 == 0) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= getTopInset();
                    }
                }
                minimumHeight = topInset;
                if ((i12 & 2) != 0) {
                    WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                    minimumHeight -= childAt.getMinimumHeight();
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.f19507b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof B6.g) {
            B6.i.b(this, (B6.g) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        if (this.f19525t == null) {
            this.f19525t = new int[4];
        }
        int[] iArr = this.f19525t;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f19514i;
        iArr[0] = z10 ? R.attr.state_liftable : -2130969637;
        iArr[1] = (z10 && this.f19515j) ? R.attr.state_lifted : -2130969638;
        iArr[2] = z10 ? R.attr.state_collapsible : -2130969633;
        iArr[3] = (z10 && this.f19515j) ? R.attr.state_collapsed : -2130969632;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f19518m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f19518m = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11 = true;
        super.onLayout(z10, i10, i11, i12, i13);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (getFitsSystemWindows() && f()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        b();
        this.f19510e = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((d) getChildAt(i14).getLayoutParams()).f19547c != null) {
                this.f19510e = true;
                break;
            }
        }
        Drawable drawable = this.f19526u;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f19513h) {
            return;
        }
        if (!this.f19516k) {
            int childCount3 = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount3) {
                    z11 = false;
                    break;
                }
                int i16 = ((d) getChildAt(i15).getLayoutParams()).f19545a;
                if ((i16 & 1) == 1 && (i16 & 10) != 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        if (this.f19514i != z11) {
            this.f19514i = z11;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            if (getFitsSystemWindows() && f()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = p397z0.a.b(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i11));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        b();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        Drawable background = getBackground();
        if (background instanceof B6.g) {
            ((B6.g) background).m(f10);
        }
    }

    public void setExpanded(boolean z10) {
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        c(z10, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z10) {
        this.f19516k = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f19517l = -1;
        if (view != null) {
            this.f19518m = new WeakReference<>(view);
            return;
        }
        WeakReference<View> weakReference = this.f19518m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f19518m = null;
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f19517l = i10;
        WeakReference<View> weakReference = this.f19518m;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f19518m = null;
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f19513h = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f19526u;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f19526u = drawableMutate;
            if (drawableMutate instanceof B6.g) {
                numValueOf = Integer.valueOf(((B6.g) drawableMutate).f390u);
            } else {
                ColorStateList colorStateListA = p244p6.b.a(drawableMutate);
                if (colorStateListA != null) {
                    numValueOf = Integer.valueOf(colorStateListA.getDefaultColor());
                }
            }
            this.f19527v = numValueOf;
            Drawable drawable3 = this.f19526u;
            boolean z10 = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f19526u.setState(getDrawableState());
                }
                Drawable drawable4 = this.f19526u;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                v0.a.b.b(drawable4, getLayoutDirection());
                this.f19526u.setVisible(getVisibility() == 0, false);
                this.f19526u.setCallback(this);
            }
            if (this.f19526u != null && getTopInset() > 0) {
                z10 = true;
            }
            setWillNotDraw(!z10);
            WeakHashMap<View, V> weakHashMap2 = L.f1469a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(p175l.a.a(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        g.a(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f19526u;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f19526u;
    }
}
