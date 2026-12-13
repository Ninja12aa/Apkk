package q;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.linn.datcel.R;
import p.ViewTreeObserverOnGlobalLayoutListenerC1052d;

/* loaded from: classes.dex */
public final class L extends F0 implements N {
    public CharSequence P;

    /* renamed from: Q, reason: collision with root package name */
    public J f15168Q;

    /* renamed from: R, reason: collision with root package name */
    public final Rect f15169R;

    /* renamed from: S, reason: collision with root package name */
    public int f15170S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ O f15171T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(O o8, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.f15171T = o8;
        this.f15169R = new Rect();
        this.f15128B = o8;
        this.f15138L = true;
        this.f15139M.setFocusable(true);
        this.f15129C = new l4.s(this, 1);
    }

    @Override // q.N
    public final void g(CharSequence charSequence) {
        this.P = charSequence;
    }

    @Override // q.N
    public final void j(int i9) {
        this.f15170S = i9;
    }

    @Override // q.N
    public final void l(int i9, int i10) {
        ViewTreeObserver viewTreeObserver;
        C1149z c1149z = this.f15139M;
        boolean isShowing = c1149z.isShowing();
        s();
        this.f15139M.setInputMethodMode(2);
        c();
        C1136s0 c1136s0 = this.f15142c;
        c1136s0.setChoiceMode(1);
        c1136s0.setTextDirection(i9);
        c1136s0.setTextAlignment(i10);
        O o8 = this.f15171T;
        int selectedItemPosition = o8.getSelectedItemPosition();
        C1136s0 c1136s02 = this.f15142c;
        if (c1149z.isShowing() && c1136s02 != null) {
            c1136s02.setListSelectionHidden(false);
            c1136s02.setSelection(selectedItemPosition);
            if (c1136s02.getChoiceMode() != 0) {
                c1136s02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = o8.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1052d viewTreeObserverOnGlobalLayoutListenerC1052d = new ViewTreeObserverOnGlobalLayoutListenerC1052d(this, 3);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1052d);
        this.f15139M.setOnDismissListener(new K(this, viewTreeObserverOnGlobalLayoutListenerC1052d));
    }

    @Override // q.N
    public final CharSequence n() {
        return this.P;
    }

    @Override // q.F0, q.N
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.f15168Q = (J) listAdapter;
    }

    public final void s() {
        int i9;
        C1149z c1149z = this.f15139M;
        Drawable background = c1149z.getBackground();
        O o8 = this.f15171T;
        if (background != null) {
            background.getPadding(o8.f15189u);
            boolean z8 = j1.f15300a;
            int layoutDirection = o8.getLayoutDirection();
            Rect rect = o8.f15189u;
            i9 = layoutDirection == 1 ? rect.right : -rect.left;
        } else {
            Rect rect2 = o8.f15189u;
            rect2.right = 0;
            rect2.left = 0;
            i9 = 0;
        }
        int paddingLeft = o8.getPaddingLeft();
        int paddingRight = o8.getPaddingRight();
        int width = o8.getWidth();
        int i10 = o8.f15188t;
        if (i10 == -2) {
            int a2 = o8.a(this.f15168Q, c1149z.getBackground());
            int i11 = o8.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = o8.f15189u;
            int i12 = (i11 - rect3.left) - rect3.right;
            if (a2 > i12) {
                a2 = i12;
            }
            r(Math.max(a2, (width - paddingLeft) - paddingRight));
        } else if (i10 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i10);
        }
        boolean z9 = j1.f15300a;
        this.f15145f = o8.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f15144e) - this.f15170S) + i9 : paddingLeft + this.f15170S + i9;
    }
}
