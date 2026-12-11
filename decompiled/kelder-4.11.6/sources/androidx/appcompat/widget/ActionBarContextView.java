package androidx.appcompat.widget;

import X2.AbstractC0322s4;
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
import i.AbstractC1449a;
import mx.kelder.R;
import n.H0;
import w0.I;

/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: S, reason: collision with root package name */
    public int f5363S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f5364T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f5365U;

    /* renamed from: V, reason: collision with root package name */
    public CharSequence f5366V;

    /* renamed from: W, reason: collision with root package name */
    public CharSequence f5367W;

    /* renamed from: a0, reason: collision with root package name */
    public View f5368a0;

    /* renamed from: b0, reason: collision with root package name */
    public LinearLayout f5369b0;

    /* renamed from: c0, reason: collision with root package name */
    public TextView f5370c0;

    /* renamed from: d0, reason: collision with root package name */
    public TextView f5371d0;

    /* renamed from: e0, reason: collision with root package name */
    public final int f5372e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int f5373f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f5374g0;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        int resourceId;
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1449a.f9961d, R.attr.actionModeStyle, 0);
        setBackground((!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) ? obtainStyledAttributes.getDrawable(0) : AbstractC0322s4.b(context, resourceId));
        this.f5372e0 = obtainStyledAttributes.getResourceId(5, 0);
        this.f5373f0 = obtainStyledAttributes.getResourceId(4, 0);
        this.f5363S = obtainStyledAttributes.getLayoutDimension(3, 0);
        obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public static int b(View view, int i5, int i6, int i7, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i8 = ((i7 - measuredHeight) / 2) + i6;
        if (z2) {
            view.layout(i5 - measuredWidth, i8, i5, measuredHeight + i8);
        } else {
            view.layout(i5, i8, i5 + measuredWidth, measuredHeight + i8);
        }
        return z2 ? -measuredWidth : measuredWidth;
    }

    public final void a() {
        if (this.f5369b0 == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f5369b0 = linearLayout;
            this.f5370c0 = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f5371d0 = (TextView) this.f5369b0.findViewById(R.id.action_bar_subtitle);
            int i5 = this.f5372e0;
            if (i5 != 0) {
                this.f5370c0.setTextAppearance(getContext(), i5);
            }
            int i6 = this.f5373f0;
            if (i6 != 0) {
                this.f5371d0.setTextAppearance(getContext(), i6);
            }
        }
        this.f5370c0.setText(this.f5366V);
        this.f5371d0.setText(this.f5367W);
        boolean isEmpty = TextUtils.isEmpty(this.f5366V);
        boolean isEmpty2 = TextUtils.isEmpty(this.f5367W);
        this.f5371d0.setVisibility(!isEmpty2 ? 0 : 8);
        this.f5369b0.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.f5369b0.getParent() == null) {
            addView(this.f5369b0);
        }
    }

    @Override // android.view.View
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i5) {
        if (i5 != getVisibility()) {
            super.setVisibility(i5);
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
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f5363S;
    }

    public CharSequence getSubtitle() {
        return this.f5367W;
    }

    public CharSequence getTitle() {
        return this.f5366V;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC1449a.f9958a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5365U = false;
        }
        if (!this.f5365U) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f5365U = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f5365U = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i5, int i6, int i7, int i8) {
        boolean z6 = H0.f11056a;
        boolean z7 = getLayoutDirection() == 1;
        int paddingRight = z7 ? (i7 - i5) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
        LinearLayout linearLayout = this.f5369b0;
        if (linearLayout != null && this.f5368a0 == null && linearLayout.getVisibility() != 8) {
            paddingRight += b(this.f5369b0, paddingRight, paddingTop, paddingTop2, z7);
        }
        View view = this.f5368a0;
        if (view != null) {
            b(view, paddingRight, paddingTop, paddingTop2, z7);
        }
        if (z7) {
            getPaddingLeft();
        } else {
            getPaddingRight();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        if (View.MeasureSpec.getMode(i5) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i6) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i5);
        int i7 = this.f5363S;
        if (i7 <= 0) {
            i7 = View.MeasureSpec.getSize(i6);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i8 = i7 - paddingBottom;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE);
        LinearLayout linearLayout = this.f5369b0;
        if (linearLayout != null && this.f5368a0 == null) {
            if (this.f5374g0) {
                this.f5369b0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f5369b0.getMeasuredWidth();
                boolean z2 = measuredWidth <= paddingLeft;
                if (z2) {
                    paddingLeft -= measuredWidth;
                }
                this.f5369b0.setVisibility(z2 ? 0 : 8);
            } else {
                linearLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), makeMeasureSpec);
                paddingLeft = Math.max(0, paddingLeft - linearLayout.getMeasuredWidth());
            }
        }
        View view = this.f5368a0;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i9 = layoutParams.width;
            int i10 = i9 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i9 >= 0) {
                paddingLeft = Math.min(i9, paddingLeft);
            }
            int i11 = layoutParams.height;
            int i12 = i11 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i11 >= 0) {
                i8 = Math.min(i11, i8);
            }
            this.f5368a0.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i10), View.MeasureSpec.makeMeasureSpec(i8, i12));
        }
        if (this.f5363S > 0) {
            setMeasuredDimension(size, i7);
            return;
        }
        int childCount = getChildCount();
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            int measuredHeight = getChildAt(i14).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i13) {
                i13 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i13);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5364T = false;
        }
        if (!this.f5364T) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f5364T = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f5364T = false;
        return true;
    }

    public void setContentHeight(int i5) {
        this.f5363S = i5;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f5368a0;
        if (view2 != null) {
            removeView(view2);
        }
        this.f5368a0 = view;
        if (view != null && (linearLayout = this.f5369b0) != null) {
            removeView(linearLayout);
            this.f5369b0 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f5367W = charSequence;
        a();
    }

    public void setTitle(CharSequence charSequence) {
        this.f5366V = charSequence;
        a();
        I.f(this, charSequence);
    }

    public void setTitleOptional(boolean z2) {
        if (z2 != this.f5374g0) {
            requestLayout();
        }
        this.f5374g0 = z2;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
