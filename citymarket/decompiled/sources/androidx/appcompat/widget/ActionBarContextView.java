package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.common.primitives.Ints;

/* loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* renamed from: i, reason: collision with root package name */
    private CharSequence f1490i;

    /* renamed from: j, reason: collision with root package name */
    private CharSequence f1491j;

    /* renamed from: k, reason: collision with root package name */
    private View f1492k;

    /* renamed from: l, reason: collision with root package name */
    private View f1493l;

    /* renamed from: m, reason: collision with root package name */
    private View f1494m;

    /* renamed from: n, reason: collision with root package name */
    private LinearLayout f1495n;

    /* renamed from: o, reason: collision with root package name */
    private TextView f1496o;

    /* renamed from: p, reason: collision with root package name */
    private TextView f1497p;

    /* renamed from: q, reason: collision with root package name */
    private int f1498q;

    /* renamed from: r, reason: collision with root package name */
    private int f1499r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1500s;

    /* renamed from: t, reason: collision with root package name */
    private int f1501t;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f1502a;

        a(androidx.appcompat.view.b bVar) {
            this.f1502a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1502a.a();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f1495n == null) {
            LayoutInflater.from(getContext()).inflate(f.g.f27552a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1495n = linearLayout;
            this.f1496o = (TextView) linearLayout.findViewById(f.f.f27530e);
            this.f1497p = (TextView) this.f1495n.findViewById(f.f.f27529d);
            if (this.f1498q != 0) {
                this.f1496o.setTextAppearance(getContext(), this.f1498q);
            }
            if (this.f1499r != 0) {
                this.f1497p.setTextAppearance(getContext(), this.f1499r);
            }
        }
        this.f1496o.setText(this.f1490i);
        this.f1497p.setText(this.f1491j);
        boolean z10 = !TextUtils.isEmpty(this.f1490i);
        boolean z11 = !TextUtils.isEmpty(this.f1491j);
        this.f1497p.setVisibility(z11 ? 0 : 8);
        this.f1495n.setVisibility((z10 || z11) ? 0 : 8);
        if (this.f1495n.getParent() == null) {
            addView(this.f1495n);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ androidx.core.view.q0 f(int i10, long j10) {
        return super.f(i10, j10);
    }

    public void g() {
        if (this.f1492k == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f1491j;
    }

    public CharSequence getTitle() {
        return this.f1490i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(androidx.appcompat.view.b bVar) {
        View view;
        c cVar;
        View view2 = this.f1492k;
        if (view2 != null) {
            if (view2.getParent() == null) {
                view = this.f1492k;
            }
            View findViewById = this.f1492k.findViewById(f.f.f27534i);
            this.f1493l = findViewById;
            findViewById.setOnClickListener(new a(bVar));
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) bVar.c();
            cVar = this.f1667d;
            if (cVar != null) {
                cVar.r();
            }
            c cVar2 = new c(getContext());
            this.f1667d = cVar2;
            cVar2.C(true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            gVar.addMenuPresenter(this.f1667d, this.f1665b);
            ActionMenuView actionMenuView = (ActionMenuView) this.f1667d.h(this);
            this.f1666c = actionMenuView;
            androidx.core.view.k0.w0(actionMenuView, null);
            addView(this.f1666c, layoutParams);
        }
        view = LayoutInflater.from(getContext()).inflate(this.f1501t, (ViewGroup) this, false);
        this.f1492k = view;
        addView(view);
        View findViewById2 = this.f1492k.findViewById(f.f.f27534i);
        this.f1493l = findViewById2;
        findViewById2.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) bVar.c();
        cVar = this.f1667d;
        if (cVar != null) {
        }
        c cVar22 = new c(getContext());
        this.f1667d = cVar22;
        cVar22.C(true);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        gVar2.addMenuPresenter(this.f1667d, this.f1665b);
        ActionMenuView actionMenuView2 = (ActionMenuView) this.f1667d.h(this);
        this.f1666c = actionMenuView2;
        androidx.core.view.k0.w0(actionMenuView2, null);
        addView(this.f1666c, layoutParams2);
    }

    public boolean j() {
        return this.f1500s;
    }

    public void k() {
        removeAllViews();
        this.f1494m = null;
        this.f1666c = null;
        this.f1667d = null;
        View view = this.f1493l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        c cVar = this.f1667d;
        if (cVar != null) {
            return cVar.D();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f1667d;
        if (cVar != null) {
            cVar.u();
            this.f1667d.v();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean b10 = u1.b(this);
        int paddingRight = b10 ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1492k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1492k.getLayoutParams();
            int i14 = b10 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = b10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int d10 = androidx.appcompat.widget.a.d(paddingRight, i14, b10);
            paddingRight = androidx.appcompat.widget.a.d(d10 + e(this.f1492k, d10, paddingTop, paddingTop2, b10), i15, b10);
        }
        int i16 = paddingRight;
        LinearLayout linearLayout = this.f1495n;
        if (linearLayout != null && this.f1494m == null && linearLayout.getVisibility() != 8) {
            i16 += e(this.f1495n, i16, paddingTop, paddingTop2, b10);
        }
        int i17 = i16;
        View view2 = this.f1494m;
        if (view2 != null) {
            e(view2, i17, paddingTop, paddingTop2, b10);
        }
        int paddingLeft = b10 ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f1666c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !b10);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int i12 = Ints.MAX_POWER_OF_TWO;
        if (mode != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i10);
        int i13 = this.f1668e;
        if (i13 <= 0) {
            i13 = View.MeasureSpec.getSize(i11);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i14 = i13 - paddingTop;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE);
        View view = this.f1492k;
        if (view != null) {
            int c10 = c(view, paddingLeft, makeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1492k.getLayoutParams();
            paddingLeft = c10 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f1666c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f1666c, paddingLeft, makeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f1495n;
        if (linearLayout != null && this.f1494m == null) {
            if (this.f1500s) {
                this.f1495n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f1495n.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f1495n.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
            }
        }
        View view2 = this.f1494m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i15 = layoutParams.width;
            int i16 = i15 != -2 ? Ints.MAX_POWER_OF_TWO : Integer.MIN_VALUE;
            if (i15 >= 0) {
                paddingLeft = Math.min(i15, paddingLeft);
            }
            int i17 = layoutParams.height;
            if (i17 == -2) {
                i12 = Integer.MIN_VALUE;
            }
            if (i17 >= 0) {
                i14 = Math.min(i17, i14);
            }
            this.f1494m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i16), View.MeasureSpec.makeMeasureSpec(i14, i12));
        }
        if (this.f1668e > 0) {
            setMeasuredDimension(size, i13);
            return;
        }
        int childCount = getChildCount();
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            int measuredHeight = getChildAt(i19).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i18) {
                i18 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i18);
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i10) {
        this.f1668e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1494m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1494m = view;
        if (view != null && (linearLayout = this.f1495n) != null) {
            removeView(linearLayout);
            this.f1495n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1491j = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1490i = charSequence;
        i();
        androidx.core.view.k0.v0(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f1500s) {
            requestLayout();
        }
        this.f1500s = z10;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, f.a.f27459h);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        k1 v10 = k1.v(context, attributeSet, f.j.f27722y, i10, 0);
        androidx.core.view.k0.w0(this, v10.g(f.j.f27727z));
        this.f1498q = v10.n(f.j.D, 0);
        this.f1499r = v10.n(f.j.C, 0);
        this.f1668e = v10.m(f.j.B, 0);
        this.f1501t = v10.n(f.j.A, f.g.f27555d);
        v10.w();
    }
}
