package L0;

import B.AbstractC0025m0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public C1567k f1850a;

    /* renamed from: b, reason: collision with root package name */
    public RecyclerView f1851b;

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f1852c;

    /* renamed from: d, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f1853d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1854e;

    /* renamed from: f, reason: collision with root package name */
    public int f1855f;

    /* renamed from: g, reason: collision with root package name */
    public int f1856g;

    public s() {
        A2.f fVar = new A2.f(9, this);
        A.j jVar = new A.j(10, this);
        this.f1852c = new io.sentry.internal.debugmeta.b(fVar);
        this.f1853d = new io.sentry.internal.debugmeta.b(jVar);
        this.f1854e = false;
    }

    public static int e(int i6, int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 1073741824) {
                return Math.max(i7, i8);
            }
            return size;
        }
        return Math.min(size, Math.max(i7, i8));
    }

    public static void v(View view) {
        ((t) view.getLayoutParams()).getClass();
        throw null;
    }

    public static C0124k w(Context context, AttributeSet attributeSet, int i6, int i7) {
        C0124k c0124k = new C0124k(1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, K0.a.f1625a, i6, i7);
        c0124k.f1838b = obtainStyledAttributes.getInt(0, 1);
        c0124k.f1839c = obtainStyledAttributes.getInt(9, 1);
        c0124k.f1840d = obtainStyledAttributes.getBoolean(8, false);
        c0124k.f1841e = obtainStyledAttributes.getBoolean(10, false);
        obtainStyledAttributes.recycle();
        return c0124k;
    }

    public void A(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f1851b;
        y yVar = recyclerView.f6108H;
        C c6 = recyclerView.f6121Q0;
        if (recyclerView != null && accessibilityEvent != null) {
            boolean z3 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f1851b.canScrollVertically(-1) && !this.f1851b.canScrollHorizontally(-1) && !this.f1851b.canScrollHorizontally(1)) {
                z3 = false;
            }
            accessibilityEvent.setScrollable(z3);
            this.f1851b.getClass();
        }
    }

    public abstract void B(Parcelable parcelable);

    public abstract Parcelable C();

    public final void E() {
        int p6 = p() - 1;
        if (p6 < 0) {
            return;
        }
        RecyclerView.j(o(p6));
        throw null;
    }

    public final void F(y yVar) {
        ArrayList arrayList = yVar.f1861a;
        int size = arrayList.size();
        int i6 = size - 1;
        if (i6 < 0) {
            arrayList.clear();
            if (size > 0) {
                this.f1851b.invalidate();
                return;
            }
            return;
        }
        throw AbstractC0025m0.g(arrayList, i6);
    }

    public final boolean G(RecyclerView recyclerView, View view, Rect rect, boolean z3, boolean z4) {
        boolean z6;
        boolean z7;
        int s6 = s();
        int u6 = u();
        int t6 = this.f1855f - t();
        int r6 = this.f1856g - r();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i6 = left - s6;
        int min = Math.min(0, i6);
        int i7 = top - u6;
        int min2 = Math.min(0, i7);
        int i8 = width - t6;
        int max = Math.max(0, i8);
        int max2 = Math.max(0, height - r6);
        RecyclerView recyclerView2 = this.f1851b;
        Field field = n0.z.f12105a;
        if (recyclerView2.getLayoutDirection() == 1) {
            if (max == 0) {
                max = Math.max(min, i8);
            }
        } else {
            if (min == 0) {
                min = Math.min(i6, max);
            }
            max = min;
        }
        if (min2 == 0) {
            min2 = Math.min(i7, max2);
        }
        int[] iArr = {max, min2};
        int i9 = iArr[0];
        int i10 = iArr[1];
        if (z4) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int s7 = s();
            int u7 = u();
            int t7 = this.f1855f - t();
            int r7 = this.f1856g - r();
            Rect rect2 = this.f1851b.f6132c0;
            int[] iArr2 = RecyclerView.f6098a1;
            t tVar = (t) focusedChild.getLayoutParams();
            Rect rect3 = tVar.f1857a;
            z6 = false;
            z7 = true;
            rect2.set((focusedChild.getLeft() - rect3.left) - ((ViewGroup.MarginLayoutParams) tVar).leftMargin, (focusedChild.getTop() - rect3.top) - ((ViewGroup.MarginLayoutParams) tVar).topMargin, focusedChild.getRight() + rect3.right + ((ViewGroup.MarginLayoutParams) tVar).rightMargin, focusedChild.getBottom() + rect3.bottom + ((ViewGroup.MarginLayoutParams) tVar).bottomMargin);
            if (rect2.left - i9 >= t7 || rect2.right - i9 <= s7 || rect2.top - i10 >= r7 || rect2.bottom - i10 <= u7) {
                return false;
            }
        } else {
            z6 = false;
            z7 = true;
        }
        if (i9 == 0 && i10 == 0) {
            return z6;
        }
        if (z3) {
            recyclerView.scrollBy(i9, i10);
            return z7;
        }
        recyclerView.r(i9, i10);
        return z7;
    }

    public final void H() {
        RecyclerView recyclerView = this.f1851b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public final void I(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f1851b = null;
            this.f1850a = null;
            this.f1855f = 0;
            this.f1856g = 0;
            return;
        }
        this.f1851b = recyclerView;
        this.f1850a = recyclerView.f6120Q;
        this.f1855f = recyclerView.getWidth();
        this.f1856g = recyclerView.getHeight();
    }

    public abstract void a(String str);

    public abstract boolean b();

    public abstract boolean c();

    public boolean d(t tVar) {
        if (tVar != null) {
            return true;
        }
        return false;
    }

    public abstract int f(C c6);

    public abstract void g(C c6);

    public abstract int h(C c6);

    public abstract int i(C c6);

    public abstract void j(C c6);

    public abstract int k(C c6);

    public abstract t l();

    public t m(Context context, AttributeSet attributeSet) {
        return new t(context, attributeSet);
    }

    public t n(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof t) {
            return new t((t) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new t((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new t(layoutParams);
    }

    public final View o(int i6) {
        C1567k c1567k = this.f1850a;
        if (c1567k != null) {
            C0115b c0115b = (C0115b) c1567k.f12439M;
            int i7 = -1;
            if (i6 >= 0) {
                int childCount = ((RecyclerView) ((Q3.c) c1567k.f12438L).f3867L).getChildCount();
                int i8 = i6;
                while (true) {
                    if (i8 >= childCount) {
                        break;
                    }
                    int b6 = i6 - (i8 - c0115b.b(i8));
                    if (b6 == 0) {
                        i7 = i8;
                        while (c0115b.c(i7)) {
                            i7++;
                        }
                    } else {
                        i8 += b6;
                    }
                }
            }
            return ((RecyclerView) ((Q3.c) c1567k.f12438L).f3867L).getChildAt(i7);
        }
        return null;
    }

    public final int p() {
        C1567k c1567k = this.f1850a;
        if (c1567k != null) {
            return ((RecyclerView) ((Q3.c) c1567k.f12438L).f3867L).getChildCount() - ((ArrayList) c1567k.f12440Q).size();
        }
        return 0;
    }

    public int q(y yVar, C c6) {
        RecyclerView recyclerView = this.f1851b;
        if (recyclerView != null) {
            recyclerView.getClass();
            return 1;
        }
        return 1;
    }

    public final int r() {
        RecyclerView recyclerView = this.f1851b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int s() {
        RecyclerView recyclerView = this.f1851b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int t() {
        RecyclerView recyclerView = this.f1851b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int u() {
        RecyclerView recyclerView = this.f1851b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int x(y yVar, C c6) {
        RecyclerView recyclerView = this.f1851b;
        if (recyclerView != null) {
            recyclerView.getClass();
            return 1;
        }
        return 1;
    }

    public abstract boolean y();

    public abstract void z(RecyclerView recyclerView);

    public void D(int i6) {
    }
}
