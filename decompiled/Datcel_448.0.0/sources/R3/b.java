package R3;

import I.RunnableC0054c;
import U.L;
import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class b extends AbstractC1198l {

    /* renamed from: b, reason: collision with root package name */
    public int f5841b;

    /* renamed from: c, reason: collision with root package name */
    public int f5842c = -1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f5843d;

    public b(SwipeDismissBehavior swipeDismissBehavior) {
        this.f5843d = swipeDismissBehavior;
    }

    @Override // r2.AbstractC1198l
    public final boolean D(View view, int i9) {
        int i10 = this.f5842c;
        return (i10 == -1 || i10 == i9) && this.f5843d.r(view);
    }

    @Override // r2.AbstractC1198l
    public final int b(View view, int i9) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = L.f6624a;
        boolean z8 = view.getLayoutDirection() == 1;
        int i10 = this.f5843d.f10255d;
        if (i10 == 0) {
            if (z8) {
                width = this.f5841b - view.getWidth();
                width2 = this.f5841b;
            } else {
                width = this.f5841b;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i10 != 1) {
            width = this.f5841b - view.getWidth();
            width2 = view.getWidth() + this.f5841b;
        } else if (z8) {
            width = this.f5841b;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f5841b - view.getWidth();
            width2 = this.f5841b;
        }
        return Math.min(Math.max(width, i9), width2);
    }

    @Override // r2.AbstractC1198l
    public final int c(View view, int i9) {
        return view.getTop();
    }

    @Override // r2.AbstractC1198l
    public final int i(View view) {
        return view.getWidth();
    }

    @Override // r2.AbstractC1198l
    public final void q(View view, int i9) {
        this.f5842c = i9;
        this.f5841b = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f5843d;
            swipeDismissBehavior.f10254c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f10254c = false;
        }
    }

    @Override // r2.AbstractC1198l
    public final void s(View view, int i9, int i10) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f5843d;
        float f9 = width * swipeDismissBehavior.f10256e;
        float width2 = view.getWidth() * swipeDismissBehavior.f10257f;
        float abs = Math.abs(i9 - this.f5841b);
        if (abs <= f9) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((abs - f9) / (width2 - f9))), 1.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (java.lang.Math.abs(r9.getLeft() - r8.f5841b) >= java.lang.Math.round(r9.getWidth() * 0.5f)) goto L27;
     */
    @Override // r2.AbstractC1198l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(View view, float f9, float f10) {
        int i9;
        this.f5842c = -1;
        int width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f5843d;
        boolean z8 = true;
        if (f9 != 0.0f) {
            WeakHashMap weakHashMap = L.f6624a;
            boolean z9 = view.getLayoutDirection() == 1;
            int i10 = swipeDismissBehavior.f10255d;
            if (i10 != 2) {
                if (i10 == 0) {
                    i9 = this.f5841b;
                    z8 = false;
                } else {
                    i9 = this.f5841b;
                    z8 = false;
                }
            }
            if (f9 >= 0.0f) {
                int left = view.getLeft();
                int i11 = this.f5841b;
                if (left >= i11) {
                    i9 = i11 + width;
                }
            }
            i9 = this.f5841b - width;
        }
        if (swipeDismissBehavior.f10252a.o(i9, view.getTop())) {
            RunnableC0054c runnableC0054c = new RunnableC0054c(swipeDismissBehavior, view, z8);
            WeakHashMap weakHashMap2 = L.f6624a;
            view.postOnAnimation(runnableC0054c);
        }
    }

    @Override // r2.AbstractC1198l
    public final void r(int i9) {
    }
}
