package com.genexus.android.layout;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import u3.g0;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: e, reason: collision with root package name */
    public static final a f7739e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final View f7740a;

    /* renamed from: b, reason: collision with root package name */
    private final NestedScrollView f7741b;

    /* renamed from: c, reason: collision with root package name */
    private final CustomScrollView f7742c;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f7743d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public y(View view) {
        aa.k.f(view, "view");
        this.f7740a = view;
        NestedScrollView c10 = c(view);
        this.f7741b = c10;
        NestedScrollView c11 = c(c10);
        this.f7742c = c11 instanceof CustomScrollView ? (CustomScrollView) c11 : null;
        u3.f fVar = g0.f34458c;
        int f10 = fVar.f(fVar.i());
        u3.f fVar2 = g0.f34458c;
        this.f7743d = new Rect(0, 0, f10, fVar2.f(fVar2.a()));
    }

    private final NestedScrollView c(View view) {
        NestedScrollView nestedScrollView;
        if (view == null) {
            return null;
        }
        do {
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
            nestedScrollView = view instanceof NestedScrollView ? (NestedScrollView) view : null;
            if (nestedScrollView != null) {
                break;
            }
        } while (view != null);
        return nestedScrollView;
    }

    private final void d(ViewGroup viewGroup, ViewParent viewParent, View view, Point point) {
        ViewGroup viewGroup2 = viewParent instanceof ViewGroup ? (ViewGroup) viewParent : null;
        point.x += view.getLeft();
        point.y += view.getTop();
        if (viewGroup2 == null || aa.k.a(viewGroup2, viewGroup)) {
            return;
        }
        ViewParent parent = viewGroup2.getParent();
        aa.k.e(parent, "parentGroup.parent");
        d(viewGroup, parent, viewGroup2, point);
    }

    private final int e(View view, int i10, int i11, String str) {
        int width = (i10 - i11) + view.getWidth();
        return str == null ? i10 : ha.q.n(str, "center", true) ? width + view.getWidth() : ha.q.n(str, "right", true) ? width : i10;
    }

    private final int f(View view, int i10, int i11, String str, boolean z10) {
        int height = (i10 - i11) + view.getHeight();
        return z10 ? ((i10 + view.getHeight()) / 3) * 2 : str == null ? i10 : ha.q.n(str, "middle", true) ? height + view.getHeight() : ha.q.n(str, "bottom", true) ? height : i10;
    }

    private final boolean g(View view) {
        u3.q qVar;
        String str;
        if (view.isShown()) {
            Rect rect = new Rect();
            NestedScrollView nestedScrollView = this.f7741b;
            if (nestedScrollView != null) {
                nestedScrollView.getGlobalVisibleRect(rect);
            }
            if (Rect.intersects(this.f7743d, rect)) {
                return true;
            }
            qVar = g0.f34465j;
            str = "Target view isn't currently on screen";
        } else {
            qVar = g0.f34465j;
            str = "Target view isn't currently visible";
        }
        qVar.d(str);
        return false;
    }

    private final boolean h(String str) {
        return str != null && ha.q.n(str, "middle", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(y yVar, int i10, int i11) {
        aa.k.f(yVar, "this$0");
        yVar.f7741b.V(i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(y yVar, int i10, int i11) {
        aa.k.f(yVar, "this$0");
        yVar.f7742c.V(i10, i11);
    }

    public final void i(String str, String str2) {
        if (this.f7741b == null) {
            g0.f34465j.c("Scrollable View wasn't found in layout");
            return;
        }
        if (g(this.f7740a)) {
            CustomScrollView customScrollView = this.f7742c;
            boolean z10 = (customScrollView == null || customScrollView.b0() || !h(str)) ? false : true;
            Point point = new Point();
            NestedScrollView nestedScrollView = this.f7741b;
            ViewParent parent = this.f7740a.getParent();
            aa.k.e(parent, "view.parent");
            d(nestedScrollView, parent, this.f7740a, point);
            final int e10 = e(this.f7740a, point.x, this.f7741b.getWidth(), str2);
            final int f10 = f(this.f7740a, point.y, this.f7741b.getHeight(), str, z10);
            this.f7741b.post(new Runnable() { // from class: com.genexus.android.layout.w
                @Override // java.lang.Runnable
                public final void run() {
                    y.j(y.this, e10, f10);
                }
            });
            if (this.f7742c != null) {
                Point point2 = new Point();
                CustomScrollView customScrollView2 = this.f7742c;
                ViewParent parent2 = this.f7741b.getParent();
                aa.k.e(parent2, "scrollView.parent");
                d(customScrollView2, parent2, this.f7741b, point2);
                final int e11 = e(this.f7741b, point2.x, this.f7742c.getWidth(), str2);
                final int f11 = f(this.f7741b, point2.y, this.f7742c.getHeight(), str, false);
                this.f7742c.post(new Runnable() { // from class: com.genexus.android.layout.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        y.k(y.this, e11, f11);
                    }
                });
            }
        }
    }
}
