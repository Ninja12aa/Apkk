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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* renamed from: l, reason: collision with root package name */
    private CharSequence f1144l;

    /* renamed from: m, reason: collision with root package name */
    private CharSequence f1145m;

    /* renamed from: n, reason: collision with root package name */
    private View f1146n;

    /* renamed from: o, reason: collision with root package name */
    private View f1147o;

    /* renamed from: p, reason: collision with root package name */
    private View f1148p;

    /* renamed from: q, reason: collision with root package name */
    private LinearLayout f1149q;

    /* renamed from: r, reason: collision with root package name */
    private TextView f1150r;

    /* renamed from: s, reason: collision with root package name */
    private TextView f1151s;

    /* renamed from: t, reason: collision with root package name */
    private int f1152t;

    /* renamed from: u, reason: collision with root package name */
    private int f1153u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1154v;

    /* renamed from: w, reason: collision with root package name */
    private int f1155w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionMode f1156b;

        a(ActionMode actionMode) {
            this.f1156b = actionMode;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f1156b.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        int i6;
        if (this.f1149q == null) {
            LayoutInflater.from(getContext()).inflate(c.g.f5524a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f1149q = linearLayout;
            this.f1150r = (TextView) linearLayout.findViewById(c.f.f5502e);
            this.f1151s = (TextView) this.f1149q.findViewById(c.f.f5501d);
            if (this.f1152t != 0) {
                this.f1150r.setTextAppearance(getContext(), this.f1152t);
            }
            if (this.f1153u != 0) {
                this.f1151s.setTextAppearance(getContext(), this.f1153u);
            }
        }
        this.f1150r.setText(this.f1144l);
        this.f1151s.setText(this.f1145m);
        boolean isEmpty = TextUtils.isEmpty(this.f1144l);
        boolean isEmpty2 = TextUtils.isEmpty(this.f1145m);
        TextView textView = this.f1151s;
        int i7 = 8;
        if (!isEmpty2) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        textView.setVisibility(i6);
        LinearLayout linearLayout2 = this.f1149q;
        if (!isEmpty || !isEmpty2) {
            i7 = 0;
        }
        linearLayout2.setVisibility(i7);
        if (this.f1149q.getParent() == null) {
            addView(this.f1149q);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ androidx.core.view.u f(int i6, long j6) {
        return super.f(i6, j6);
    }

    public void g() {
        if (this.f1146n == null) {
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
        return this.f1145m;
    }

    public CharSequence getTitle() {
        return this.f1144l;
    }

    public void h(ActionMode actionMode) {
        View view = this.f1146n;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f1155w, (ViewGroup) this, false);
            this.f1146n = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f1146n);
        }
        View findViewById = this.f1146n.findViewById(c.f.f5506i);
        this.f1147o = findViewById;
        findViewById.setOnClickListener(new a(actionMode));
        MenuBuilder menuBuilder = (MenuBuilder) actionMode.e();
        ActionMenuPresenter actionMenuPresenter = this.f1391g;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.A();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f1391g = actionMenuPresenter2;
        actionMenuPresenter2.L(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuBuilder.c(this.f1391g, this.f1389e);
        ActionMenuView actionMenuView = (ActionMenuView) this.f1391g.q(this);
        this.f1390f = actionMenuView;
        ViewCompat.t0(actionMenuView, null);
        addView(this.f1390f, layoutParams);
    }

    public boolean j() {
        return this.f1154v;
    }

    public void k() {
        removeAllViews();
        this.f1148p = null;
        this.f1390f = null;
        this.f1391g = null;
        View view = this.f1147o;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public boolean l() {
        ActionMenuPresenter actionMenuPresenter = this.f1391g;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.M();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f1391g;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.D();
            this.f1391g.E();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int paddingLeft;
        int paddingRight;
        int i10;
        int i11;
        boolean b7 = a1.b(this);
        if (b7) {
            paddingLeft = (i8 - i6) - getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        View view = this.f1146n;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1146n.getLayoutParams();
            if (b7) {
                i10 = marginLayoutParams.rightMargin;
            } else {
                i10 = marginLayoutParams.leftMargin;
            }
            if (b7) {
                i11 = marginLayoutParams.leftMargin;
            } else {
                i11 = marginLayoutParams.rightMargin;
            }
            int i12 = i11;
            int d6 = androidx.appcompat.widget.a.d(paddingLeft, i10, b7);
            paddingLeft = androidx.appcompat.widget.a.d(d6 + e(this.f1146n, d6, paddingTop, paddingTop2, b7), i12, b7);
        }
        int i13 = paddingLeft;
        LinearLayout linearLayout = this.f1149q;
        if (linearLayout != null && this.f1148p == null && linearLayout.getVisibility() != 8) {
            i13 += e(this.f1149q, i13, paddingTop, paddingTop2, b7);
        }
        View view2 = this.f1148p;
        if (view2 != null) {
            e(view2, i13, paddingTop, paddingTop2, b7);
        }
        if (b7) {
            paddingRight = getPaddingLeft();
        } else {
            paddingRight = (i8 - i6) - getPaddingRight();
        }
        int i14 = paddingRight;
        ActionMenuView actionMenuView = this.f1390f;
        if (actionMenuView != null) {
            e(actionMenuView, i14, paddingTop, paddingTop2, !b7);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        boolean z6;
        int i9;
        int i10 = 1073741824;
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            if (View.MeasureSpec.getMode(i7) != 0) {
                int size = View.MeasureSpec.getSize(i6);
                int i11 = this.f1392h;
                if (i11 <= 0) {
                    i11 = View.MeasureSpec.getSize(i7);
                }
                int paddingTop = getPaddingTop() + getPaddingBottom();
                int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
                int i12 = i11 - paddingTop;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
                View view = this.f1146n;
                if (view != null) {
                    int c7 = c(view, paddingLeft, makeMeasureSpec, 0);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f1146n.getLayoutParams();
                    paddingLeft = c7 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                }
                ActionMenuView actionMenuView = this.f1390f;
                if (actionMenuView != null && actionMenuView.getParent() == this) {
                    paddingLeft = c(this.f1390f, paddingLeft, makeMeasureSpec, 0);
                }
                LinearLayout linearLayout = this.f1149q;
                if (linearLayout != null && this.f1148p == null) {
                    if (this.f1154v) {
                        this.f1149q.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                        int measuredWidth = this.f1149q.getMeasuredWidth();
                        if (measuredWidth <= paddingLeft) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            paddingLeft -= measuredWidth;
                        }
                        LinearLayout linearLayout2 = this.f1149q;
                        if (z6) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        linearLayout2.setVisibility(i9);
                    } else {
                        paddingLeft = c(linearLayout, paddingLeft, makeMeasureSpec, 0);
                    }
                }
                View view2 = this.f1148p;
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    int i13 = layoutParams.width;
                    if (i13 != -2) {
                        i8 = 1073741824;
                    } else {
                        i8 = Integer.MIN_VALUE;
                    }
                    if (i13 >= 0) {
                        paddingLeft = Math.min(i13, paddingLeft);
                    }
                    int i14 = layoutParams.height;
                    if (i14 == -2) {
                        i10 = Integer.MIN_VALUE;
                    }
                    if (i14 >= 0) {
                        i12 = Math.min(i14, i12);
                    }
                    this.f1148p.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i8), View.MeasureSpec.makeMeasureSpec(i12, i10));
                }
                if (this.f1392h <= 0) {
                    int childCount = getChildCount();
                    int i15 = 0;
                    for (int i16 = 0; i16 < childCount; i16++) {
                        int measuredHeight = getChildAt(i16).getMeasuredHeight() + paddingTop;
                        if (measuredHeight > i15) {
                            i15 = measuredHeight;
                        }
                    }
                    setMeasuredDimension(size, i15);
                    return;
                }
                setMeasuredDimension(size, i11);
                return;
            }
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i6) {
        this.f1392h = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f1148p;
        if (view2 != null) {
            removeView(view2);
        }
        this.f1148p = view;
        if (view != null && (linearLayout = this.f1149q) != null) {
            removeView(linearLayout);
            this.f1149q = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f1145m = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f1144l = charSequence;
        i();
        ViewCompat.s0(this, charSequence);
    }

    public void setTitleOptional(boolean z6) {
        if (z6 != this.f1154v) {
            requestLayout();
        }
        this.f1154v = z6;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, c.a.f5430g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        p0 v6 = p0.v(context, attributeSet, c.j.f5680y, i6, 0);
        ViewCompat.t0(this, v6.g(c.j.f5685z));
        this.f1152t = v6.n(c.j.D, 0);
        this.f1153u = v6.n(c.j.C, 0);
        this.f1392h = v6.m(c.j.B, 0);
        this.f1155w = v6.n(c.j.A, c.g.f5527d);
        v6.w();
    }
}
