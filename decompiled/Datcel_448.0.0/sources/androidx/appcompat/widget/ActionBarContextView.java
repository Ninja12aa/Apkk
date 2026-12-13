package androidx.appcompat.widget;

import U.L;
import U.P;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.datepicker.j;
import com.linn.datcel.R;
import j.AbstractC0847a;
import o.AbstractC1019a;
import p.l;
import p.z;
import q.C1100a;
import q.C1112g;
import q.C1120k;
import q.j1;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: A, reason: collision with root package name */
    public LinearLayout f8591A;

    /* renamed from: B, reason: collision with root package name */
    public TextView f8592B;

    /* renamed from: C, reason: collision with root package name */
    public TextView f8593C;

    /* renamed from: D, reason: collision with root package name */
    public final int f8594D;

    /* renamed from: E, reason: collision with root package name */
    public final int f8595E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f8596F;

    /* renamed from: G, reason: collision with root package name */
    public final int f8597G;

    /* renamed from: a, reason: collision with root package name */
    public final C1100a f8598a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f8599b;

    /* renamed from: c, reason: collision with root package name */
    public ActionMenuView f8600c;

    /* renamed from: d, reason: collision with root package name */
    public C1120k f8601d;

    /* renamed from: e, reason: collision with root package name */
    public int f8602e;

    /* renamed from: f, reason: collision with root package name */
    public P f8603f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8604t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f8605u;

    /* renamed from: v, reason: collision with root package name */
    public CharSequence f8606v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f8607w;

    /* renamed from: x, reason: collision with root package name */
    public View f8608x;

    /* renamed from: y, reason: collision with root package name */
    public View f8609y;

    /* renamed from: z, reason: collision with root package name */
    public View f8610z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        int resourceId;
        C1100a c1100a = new C1100a();
        c1100a.f15241c = this;
        c1100a.f15240b = false;
        this.f8598a = c1100a;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f8599b = context;
        } else {
            this.f8599b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0847a.f13279d, R.attr.actionModeStyle, 0);
        setBackground((!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) ? obtainStyledAttributes.getDrawable(0) : AbstractC1404c.l(context, resourceId));
        this.f8594D = obtainStyledAttributes.getResourceId(5, 0);
        this.f8595E = obtainStyledAttributes.getResourceId(4, 0);
        this.f8602e = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f8597G = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public static int f(View view, int i9, int i10) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE), i10);
        return Math.max(0, i9 - view.getMeasuredWidth());
    }

    public static int g(View view, int i9, int i10, int i11, boolean z8) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i12 = ((i11 - measuredHeight) / 2) + i10;
        if (z8) {
            view.layout(i9 - measuredWidth, i12, i9, measuredHeight + i12);
        } else {
            view.layout(i9, i12, i9 + measuredWidth, measuredHeight + i12);
        }
        return z8 ? -measuredWidth : measuredWidth;
    }

    public final void c(AbstractC1019a abstractC1019a) {
        View view = this.f8608x;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f8597G, (ViewGroup) this, false);
            this.f8608x = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f8608x);
        }
        View findViewById = this.f8608x.findViewById(R.id.action_mode_close_button);
        this.f8609y = findViewById;
        findViewById.setOnClickListener(new j(abstractC1019a, 2));
        l d4 = abstractC1019a.d();
        C1120k c1120k = this.f8601d;
        if (c1120k != null) {
            c1120k.c();
            C1112g c1112g = c1120k.f15309G;
            if (c1112g != null && c1112g.b()) {
                c1112g.f14889i.dismiss();
            }
        }
        C1120k c1120k2 = new C1120k(getContext());
        this.f8601d = c1120k2;
        c1120k2.f15324y = true;
        c1120k2.f15325z = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        d4.b(this.f8601d, this.f8599b);
        C1120k c1120k3 = this.f8601d;
        z zVar = c1120k3.f15320u;
        if (zVar == null) {
            z zVar2 = (z) c1120k3.f15316d.inflate(c1120k3.f15318f, (ViewGroup) this, false);
            c1120k3.f15320u = zVar2;
            zVar2.a(c1120k3.f15315c);
            c1120k3.d();
        }
        z zVar3 = c1120k3.f15320u;
        if (zVar != zVar3) {
            ((ActionMenuView) zVar3).setPresenter(c1120k3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) zVar3;
        this.f8600c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f8600c, layoutParams);
    }

    public final void d() {
        if (this.f8591A == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f8591A = linearLayout;
            this.f8592B = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f8593C = (TextView) this.f8591A.findViewById(R.id.action_bar_subtitle);
            int i9 = this.f8594D;
            if (i9 != 0) {
                this.f8592B.setTextAppearance(getContext(), i9);
            }
            int i10 = this.f8595E;
            if (i10 != 0) {
                this.f8593C.setTextAppearance(getContext(), i10);
            }
        }
        this.f8592B.setText(this.f8606v);
        this.f8593C.setText(this.f8607w);
        boolean isEmpty = TextUtils.isEmpty(this.f8606v);
        boolean isEmpty2 = TextUtils.isEmpty(this.f8607w);
        this.f8593C.setVisibility(!isEmpty2 ? 0 : 8);
        this.f8591A.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.f8591A.getParent() == null) {
            addView(this.f8591A);
        }
    }

    public final void e() {
        removeAllViews();
        this.f8610z = null;
        this.f8600c = null;
        this.f8601d = null;
        View view = this.f8609y;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f8603f != null ? this.f8598a.f15239a : getVisibility();
    }

    public int getContentHeight() {
        return this.f8602e;
    }

    public CharSequence getSubtitle() {
        return this.f8607w;
    }

    public CharSequence getTitle() {
        return this.f8606v;
    }

    @Override // android.view.View
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i9) {
        if (i9 != getVisibility()) {
            P p9 = this.f8603f;
            if (p9 != null) {
                p9.b();
            }
            super.setVisibility(i9);
        }
    }

    public final P i(int i9, long j9) {
        P p9 = this.f8603f;
        if (p9 != null) {
            p9.b();
        }
        C1100a c1100a = this.f8598a;
        if (i9 != 0) {
            P a2 = L.a(this);
            a2.a(0.0f);
            a2.c(j9);
            ((ActionBarContextView) c1100a.f15241c).f8603f = a2;
            c1100a.f15239a = i9;
            a2.d(c1100a);
            return a2;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        P a4 = L.a(this);
        a4.a(1.0f);
        a4.c(j9);
        ((ActionBarContextView) c1100a.f15241c).f8603f = a4;
        c1100a.f15239a = i9;
        a4.d(c1100a);
        return a4;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC0847a.f13276a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        C1120k c1120k = this.f8601d;
        if (c1120k != null) {
            Configuration configuration2 = c1120k.f15314b.getResources().getConfiguration();
            int i9 = configuration2.screenWidthDp;
            int i10 = configuration2.screenHeightDp;
            c1120k.f15305C = (configuration2.smallestScreenWidthDp > 600 || i9 > 600 || (i9 > 960 && i10 > 720) || (i9 > 720 && i10 > 960)) ? 5 : (i9 >= 500 || (i9 > 640 && i10 > 480) || (i9 > 480 && i10 > 640)) ? 4 : i9 >= 360 ? 3 : 2;
            l lVar = c1120k.f15315c;
            if (lVar != null) {
                lVar.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1120k c1120k = this.f8601d;
        if (c1120k != null) {
            c1120k.c();
            C1112g c1112g = this.f8601d.f15309G;
            if (c1112g == null || !c1112g.b()) {
                return;
            }
            c1112g.f14889i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f8605u = false;
        }
        if (!this.f8605u) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f8605u = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f8605u = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z8, int i9, int i10, int i11, int i12) {
        boolean z9 = j1.f15300a;
        boolean z10 = getLayoutDirection() == 1;
        int paddingRight = z10 ? (i11 - i9) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
        View view = this.f8608x;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f8608x.getLayoutParams();
            int i13 = z10 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i14 = z10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i15 = z10 ? paddingRight - i13 : paddingRight + i13;
            int g2 = g(this.f8608x, i15, paddingTop, paddingTop2, z10) + i15;
            paddingRight = z10 ? g2 - i14 : g2 + i14;
        }
        LinearLayout linearLayout = this.f8591A;
        if (linearLayout != null && this.f8610z == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.f8591A, paddingRight, paddingTop, paddingTop2, z10);
        }
        View view2 = this.f8610z;
        if (view2 != null) {
            g(view2, paddingRight, paddingTop, paddingTop2, z10);
        }
        int paddingLeft = z10 ? getPaddingLeft() : (i11 - i9) - getPaddingRight();
        ActionMenuView actionMenuView = this.f8600c;
        if (actionMenuView != null) {
            g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        if (View.MeasureSpec.getMode(i9) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i10) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i9);
        int i11 = this.f8602e;
        if (i11 <= 0) {
            i11 = View.MeasureSpec.getSize(i10);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i12 = i11 - paddingBottom;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        View view = this.f8608x;
        if (view != null) {
            int f9 = f(view, paddingLeft, makeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f8608x.getLayoutParams();
            paddingLeft = f9 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f8600c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f8600c, paddingLeft, makeMeasureSpec);
        }
        LinearLayout linearLayout = this.f8591A;
        if (linearLayout != null && this.f8610z == null) {
            if (this.f8596F) {
                this.f8591A.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f8591A.getMeasuredWidth();
                boolean z8 = measuredWidth <= paddingLeft;
                if (z8) {
                    paddingLeft -= measuredWidth;
                }
                this.f8591A.setVisibility(z8 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, makeMeasureSpec);
            }
        }
        View view2 = this.f8610z;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i13 = layoutParams.width;
            int i14 = i13 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i13 >= 0) {
                paddingLeft = Math.min(i13, paddingLeft);
            }
            int i15 = layoutParams.height;
            int i16 = i15 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i15 >= 0) {
                i12 = Math.min(i15, i12);
            }
            this.f8610z.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i14), View.MeasureSpec.makeMeasureSpec(i12, i16));
        }
        if (this.f8602e > 0) {
            setMeasuredDimension(size, i11);
            return;
        }
        int childCount = getChildCount();
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            int measuredHeight = getChildAt(i18).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i17) {
                i17 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i17);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f8604t = false;
        }
        if (!this.f8604t) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f8604t = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f8604t = false;
        return true;
    }

    public void setContentHeight(int i9) {
        this.f8602e = i9;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f8610z;
        if (view2 != null) {
            removeView(view2);
        }
        this.f8610z = view;
        if (view != null && (linearLayout = this.f8591A) != null) {
            removeView(linearLayout);
            this.f8591A = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f8607w = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f8606v = charSequence;
        d();
        L.n(this, charSequence);
    }

    public void setTitleOptional(boolean z8) {
        if (z8 != this.f8596F) {
            requestLayout();
        }
        this.f8596F = z8;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
