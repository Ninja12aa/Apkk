package a1;

import B.B0;
import U2.C0184d;
import Y2.U7;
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

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public B0 f5225a;

    /* renamed from: b, reason: collision with root package name */
    public RecyclerView f5226b;

    /* renamed from: c, reason: collision with root package name */
    public final U.g f5227c;

    /* renamed from: d, reason: collision with root package name */
    public final U.g f5228d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5229e;

    /* renamed from: f, reason: collision with root package name */
    public int f5230f;

    /* renamed from: g, reason: collision with root package name */
    public int f5231g;

    public t() {
        s sVar = new s(this, 0);
        s sVar2 = new s(this, 1);
        this.f5227c = new U.g(sVar);
        this.f5228d = new U.g(sVar2);
        this.f5229e = false;
    }

    public static int e(int i5, int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i6, i7) : size : Math.min(size, Math.max(i6, i7));
    }

    public static void v(View view) {
        ((u) view.getLayoutParams()).getClass();
        throw null;
    }

    public static C0612k w(Context context, AttributeSet attributeSet, int i5, int i6) {
        C0612k c0612k = new C0612k(1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Z0.a.f5061a, i5, i6);
        c0612k.f5211b = obtainStyledAttributes.getInt(0, 1);
        c0612k.f5212c = obtainStyledAttributes.getInt(9, 1);
        c0612k.f5213d = obtainStyledAttributes.getBoolean(8, false);
        c0612k.f5214e = obtainStyledAttributes.getBoolean(10, false);
        obtainStyledAttributes.recycle();
        return c0612k;
    }

    public void A(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f5226b;
        z zVar = recyclerView.f6257S;
        C c6 = recyclerView.f6254P0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z2 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f5226b.canScrollVertically(-1) && !this.f5226b.canScrollHorizontally(-1) && !this.f5226b.canScrollHorizontally(1)) {
            z2 = false;
        }
        accessibilityEvent.setScrollable(z2);
        this.f5226b.getClass();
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

    public final void F(z zVar) {
        int size = zVar.f5236a.size();
        int i5 = size - 1;
        ArrayList arrayList = zVar.f5236a;
        if (i5 >= 0) {
            arrayList.get(i5).getClass();
            throw new ClassCastException();
        }
        arrayList.clear();
        if (size > 0) {
            this.f5226b.invalidate();
        }
    }

    public final boolean G(RecyclerView recyclerView, View view, Rect rect, boolean z2, boolean z6) {
        boolean z7;
        boolean z8;
        int s6 = s();
        int u3 = u();
        int t3 = this.f5230f - t();
        int r6 = this.f5231g - r();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int width = rect.width() + left;
        int height = rect.height() + top;
        int i5 = left - s6;
        int min = Math.min(0, i5);
        int i6 = top - u3;
        int min2 = Math.min(0, i6);
        int i7 = width - t3;
        int max = Math.max(0, i7);
        int max2 = Math.max(0, height - r6);
        RecyclerView recyclerView2 = this.f5226b;
        Field field = w0.I.f12291a;
        if (recyclerView2.getLayoutDirection() != 1) {
            if (min == 0) {
                min = Math.min(i5, max);
            }
            max = min;
        } else if (max == 0) {
            max = Math.max(min, i7);
        }
        if (min2 == 0) {
            min2 = Math.min(i6, max2);
        }
        int[] iArr = {max, min2};
        int i8 = iArr[0];
        int i9 = iArr[1];
        if (z6) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int s7 = s();
            int u5 = u();
            int t6 = this.f5230f - t();
            int r7 = this.f5231g - r();
            Rect rect2 = this.f5226b.f6269b0;
            int[] iArr2 = RecyclerView.f6236Z0;
            u uVar = (u) focusedChild.getLayoutParams();
            Rect rect3 = uVar.f5232a;
            z7 = false;
            z8 = true;
            rect2.set((focusedChild.getLeft() - rect3.left) - ((ViewGroup.MarginLayoutParams) uVar).leftMargin, (focusedChild.getTop() - rect3.top) - ((ViewGroup.MarginLayoutParams) uVar).topMargin, focusedChild.getRight() + rect3.right + ((ViewGroup.MarginLayoutParams) uVar).rightMargin, focusedChild.getBottom() + rect3.bottom + ((ViewGroup.MarginLayoutParams) uVar).bottomMargin);
            if (rect2.left - i8 >= t6 || rect2.right - i8 <= s7 || rect2.top - i9 >= r7 || rect2.bottom - i9 <= u5) {
                return false;
            }
        } else {
            z7 = false;
            z8 = true;
        }
        if (i8 == 0 && i9 == 0) {
            return z7;
        }
        if (z2) {
            recyclerView.scrollBy(i8, i9);
            return z8;
        }
        recyclerView.r(i8, i9);
        return z8;
    }

    public final void H() {
        RecyclerView recyclerView = this.f5226b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public final void I(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f5226b = null;
            this.f5225a = null;
            this.f5230f = 0;
            this.f5231g = 0;
            return;
        }
        this.f5226b = recyclerView;
        this.f5225a = recyclerView.f6263V;
        this.f5230f = recyclerView.getWidth();
        this.f5231g = recyclerView.getHeight();
    }

    public abstract void a(String str);

    public abstract boolean b();

    public abstract boolean c();

    public boolean d(u uVar) {
        return uVar != null;
    }

    public abstract int f(C c6);

    public abstract void g(C c6);

    public abstract int h(C c6);

    public abstract int i(C c6);

    public abstract void j(C c6);

    public abstract int k(C c6);

    public abstract u l();

    public u m(Context context, AttributeSet attributeSet) {
        return new u(context, attributeSet);
    }

    public u n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof u ? new u((u) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new u((ViewGroup.MarginLayoutParams) layoutParams) : new u(layoutParams);
    }

    public final View o(int i5) {
        B0 b02 = this.f5225a;
        if (b02 == null) {
            return null;
        }
        int i6 = -1;
        if (i5 >= 0) {
            int childCount = ((RecyclerView) ((C0184d) b02.f63T).f3142T).getChildCount();
            int i7 = i5;
            while (true) {
                if (i7 >= childCount) {
                    break;
                }
                U7 u7 = (U7) b02.f64U;
                int a3 = i5 - (i7 - u7.a(i7));
                if (a3 == 0) {
                    i6 = i7;
                    while (u7.b(i6)) {
                        i6++;
                    }
                } else {
                    i7 += a3;
                }
            }
        }
        return ((RecyclerView) ((C0184d) b02.f63T).f3142T).getChildAt(i6);
    }

    public final int p() {
        B0 b02 = this.f5225a;
        if (b02 != null) {
            return ((RecyclerView) ((C0184d) b02.f63T).f3142T).getChildCount() - ((ArrayList) b02.f65V).size();
        }
        return 0;
    }

    public int q(z zVar, C c6) {
        RecyclerView recyclerView = this.f5226b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    public final int r() {
        RecyclerView recyclerView = this.f5226b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int s() {
        RecyclerView recyclerView = this.f5226b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int t() {
        RecyclerView recyclerView = this.f5226b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int u() {
        RecyclerView recyclerView = this.f5226b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int x(z zVar, C c6) {
        RecyclerView recyclerView = this.f5226b;
        if (recyclerView == null) {
            return 1;
        }
        recyclerView.getClass();
        return 1;
    }

    public abstract boolean y();

    public abstract void z(RecyclerView recyclerView);

    public void D(int i5) {
    }
}
