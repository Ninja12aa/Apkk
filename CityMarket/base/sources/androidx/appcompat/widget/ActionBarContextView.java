package androidx.appcompat.widget;

import E0.L;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.k;
import com.citymarket.nuevaapp.R;
import p253q.AbstractC3156a;
import p253q.d0;
import p253q.h0;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends AbstractC3156a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f11213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f11214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f11215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f11216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f11217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f11218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f11219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f11220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f11221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f11222r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11223s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f11224t;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p221o.b f11225a;

        public a(ActionBarContextView actionBarContextView, p221o.b bVar) {
            this.f11225a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f11225a.c();
        }
    }

    public ActionBarContextView(@NonNull Context context) {
        this(context, null);
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        d0 d0VarG = d0.g(context, attributeSet, p142j.a.f30490d, i10, 0);
        setBackground(d0VarG.b(0));
        TypedArray typedArray = d0VarG.f34760b;
        this.f11221q = typedArray.getResourceId(5, 0);
        this.f11222r = typedArray.getResourceId(4, 0);
        this.f34734e = typedArray.getLayoutDimension(3, 0);
        this.f11224t = typedArray.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        d0VarG.h();
    }

    public final void f(p221o.b bVar) {
        View view = this.f11215k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f11224t, (ViewGroup) this, false);
            this.f11215k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f11215k);
        }
        View viewFindViewById = this.f11215k.findViewById(R.id.action_mode_close_button);
        this.f11216l = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(this, bVar));
        f fVarE = bVar.e();
        androidx.appcompat.widget.a aVar = this.f34733d;
        if (aVar != null) {
            aVar.m();
            androidx.appcompat.widget.a.C0156a c0156a = aVar.f11476t;
            if (c0156a != null && c0156a.b()) {
                c0156a.f11175j.dismiss();
            }
        }
        androidx.appcompat.widget.a aVar2 = new androidx.appcompat.widget.a(getContext());
        this.f34733d = aVar2;
        aVar2.f11468l = true;
        aVar2.f11469m = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        fVarE.b(this.f34733d, this.f34731b);
        androidx.appcompat.widget.a aVar3 = this.f34733d;
        k kVar = aVar3.f11055h;
        if (kVar == null) {
            k kVar2 = (k) aVar3.f11051d.inflate(aVar3.f11053f, (ViewGroup) this, false);
            aVar3.f11055h = kVar2;
            kVar2.b(aVar3.f11050c);
            aVar3.c(true);
        }
        k kVar3 = aVar3.f11055h;
        if (kVar != kVar3) {
            ((ActionMenuView) kVar3).setPresenter(aVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) kVar3;
        this.f34732c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f34732c, layoutParams);
    }

    public final void g() {
        if (this.f11218n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f11218n = linearLayout;
            this.f11219o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f11220p = (TextView) this.f11218n.findViewById(R.id.action_bar_subtitle);
            int i10 = this.f11221q;
            if (i10 != 0) {
                this.f11219o.setTextAppearance(getContext(), i10);
            }
            int i11 = this.f11222r;
            if (i11 != 0) {
                this.f11220p.setTextAppearance(getContext(), i11);
            }
        }
        this.f11219o.setText(this.f11213i);
        this.f11220p.setText(this.f11214j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f11213i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f11214j);
        this.f11220p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f11218n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f11218n.getParent() == null) {
            addView(this.f11218n);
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

    @Override // p253q.AbstractC3156a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // p253q.AbstractC3156a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f11214j;
    }

    public CharSequence getTitle() {
        return this.f11213i;
    }

    public final void h() {
        removeAllViews();
        this.f11217m = null;
        this.f34732c = null;
        this.f34733d = null;
        View view = this.f11216l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.a aVar = this.f34733d;
        if (aVar != null) {
            aVar.m();
            androidx.appcompat.widget.a.C0156a c0156a = this.f34733d.f11476t;
            if (c0156a == null || !c0156a.b()) {
                return;
            }
            c0156a.f11175j.dismiss();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11 = h0.f34779a;
        boolean z12 = getLayoutDirection() == 1;
        int paddingRight = z12 ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f11215k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11215k.getLayoutParams();
            int i14 = z12 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = z12 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i16 = z12 ? paddingRight - i14 : paddingRight + i14;
            int iD = AbstractC3156a.d(this.f11215k, i16, paddingTop, paddingTop2, z12) + i16;
            paddingRight = z12 ? iD - i15 : iD + i15;
        }
        LinearLayout linearLayout = this.f11218n;
        if (linearLayout != null && this.f11217m == null && linearLayout.getVisibility() != 8) {
            paddingRight += AbstractC3156a.d(this.f11218n, paddingRight, paddingTop, paddingTop2, z12);
        }
        View view2 = this.f11217m;
        if (view2 != null) {
            AbstractC3156a.d(view2, paddingRight, paddingTop, paddingTop2, z12);
        }
        int paddingLeft = z12 ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f34732c;
        if (actionMenuView != null) {
            AbstractC3156a.d(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z12);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f34734e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f11215k;
        if (view != null) {
            int iC = AbstractC3156a.c(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11215k.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f34732c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = AbstractC3156a.c(this.f34732c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f11218n;
        if (linearLayout != null && this.f11217m == null) {
            if (this.f11223s) {
                this.f11218n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f11218n.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f11218n.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = AbstractC3156a.c(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.f11217m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f11217m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f34734e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // p253q.AbstractC3156a
    public void setContentHeight(int i10) {
        this.f34734e = i10;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f11217m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f11217m = view;
        if (view != null && (linearLayout = this.f11218n) != null) {
            removeView(linearLayout);
            this.f11218n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f11214j = charSequence;
        g();
    }

    public void setTitle(CharSequence charSequence) {
        this.f11213i = charSequence;
        g();
        L.o(this, charSequence);
    }

    public void setTitleOptional(boolean z10) {
        if (z10 != this.f11223s) {
            requestLayout();
        }
        this.f11223s = z10;
    }

    @Override // p253q.AbstractC3156a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
