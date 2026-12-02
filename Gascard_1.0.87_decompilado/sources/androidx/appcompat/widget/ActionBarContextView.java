package androidx.appcompat.widget;

import O2.AbstractC0192d7;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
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
import com.github.dart_lang.jni.R;
import i.AbstractC1040a;
import n.K0;
import n0.z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: H, reason: collision with root package name */
    public int f5593H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f5594L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5595M;

    /* renamed from: Q, reason: collision with root package name */
    public CharSequence f5596Q;

    /* renamed from: a0, reason: collision with root package name */
    public CharSequence f5597a0;

    /* renamed from: b0, reason: collision with root package name */
    public View f5598b0;

    /* renamed from: c0, reason: collision with root package name */
    public LinearLayout f5599c0;

    /* renamed from: d0, reason: collision with root package name */
    public TextView f5600d0;

    /* renamed from: e0, reason: collision with root package name */
    public TextView f5601e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int f5602f0;

    /* renamed from: g0, reason: collision with root package name */
    public final int f5603g0;
    public boolean h0;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        Drawable drawable;
        int resourceId;
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1040a.f7685d, R.attr.actionModeStyle, 0);
        if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawable = AbstractC0192d7.b(context, resourceId);
        } else {
            drawable = obtainStyledAttributes.getDrawable(0);
        }
        setBackground(drawable);
        this.f5602f0 = obtainStyledAttributes.getResourceId(5, 0);
        this.f5603g0 = obtainStyledAttributes.getResourceId(4, 0);
        this.f5593H = obtainStyledAttributes.getLayoutDimension(3, 0);
        obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public static int b(View view, int i6, int i7, int i8, boolean z3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = ((i8 - measuredHeight) / 2) + i7;
        if (z3) {
            view.layout(i6 - measuredWidth, i9, i6, measuredHeight + i9);
        } else {
            view.layout(i6, i9, i6 + measuredWidth, measuredHeight + i9);
        }
        if (z3) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public final void a() {
        int i6;
        if (this.f5599c0 == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f5599c0 = linearLayout;
            this.f5600d0 = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f5601e0 = (TextView) this.f5599c0.findViewById(R.id.action_bar_subtitle);
            int i7 = this.f5602f0;
            if (i7 != 0) {
                this.f5600d0.setTextAppearance(getContext(), i7);
            }
            int i8 = this.f5603g0;
            if (i8 != 0) {
                this.f5601e0.setTextAppearance(getContext(), i8);
            }
        }
        this.f5600d0.setText(this.f5596Q);
        this.f5601e0.setText(this.f5597a0);
        boolean isEmpty = TextUtils.isEmpty(this.f5596Q);
        boolean isEmpty2 = TextUtils.isEmpty(this.f5597a0);
        TextView textView = this.f5601e0;
        int i9 = 8;
        if (!isEmpty2) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        textView.setVisibility(i6);
        LinearLayout linearLayout2 = this.f5599c0;
        if (!isEmpty || !isEmpty2) {
            i9 = 0;
        }
        linearLayout2.setVisibility(i9);
        if (this.f5599c0.getParent() == null) {
            addView(this.f5599c0);
        }
    }

    @Override // android.view.View
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            super.setVisibility(i6);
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
        return this.f5593H;
    }

    public CharSequence getSubtitle() {
        return this.f5597a0;
    }

    public CharSequence getTitle() {
        return this.f5596Q;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC1040a.f7682a, R.attr.actionBarStyle, 0);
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
            this.f5595M = false;
        }
        if (!this.f5595M) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f5595M = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f5595M = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i6, int i7, int i8, int i9) {
        int paddingLeft;
        boolean z4 = K0.f11864a;
        boolean z6 = true;
        if (getLayoutDirection() != 1) {
            z6 = false;
        }
        if (z6) {
            paddingLeft = (i8 - i6) - getPaddingRight();
        } else {
            paddingLeft = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        LinearLayout linearLayout = this.f5599c0;
        if (linearLayout != null && this.f5598b0 == null && linearLayout.getVisibility() != 8) {
            paddingLeft += b(this.f5599c0, paddingLeft, paddingTop, paddingTop2, z6);
        }
        View view = this.f5598b0;
        if (view != null) {
            b(view, paddingLeft, paddingTop, paddingTop2, z6);
        }
        if (z6) {
            getPaddingLeft();
        } else {
            getPaddingRight();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        boolean z3;
        int i9;
        int i10 = 1073741824;
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            if (View.MeasureSpec.getMode(i7) != 0) {
                int size = View.MeasureSpec.getSize(i6);
                int i11 = this.f5593H;
                if (i11 <= 0) {
                    i11 = View.MeasureSpec.getSize(i7);
                }
                int paddingBottom = getPaddingBottom() + getPaddingTop();
                int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
                int i12 = i11 - paddingBottom;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
                LinearLayout linearLayout = this.f5599c0;
                if (linearLayout != null && this.f5598b0 == null) {
                    if (this.h0) {
                        this.f5599c0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                        int measuredWidth = this.f5599c0.getMeasuredWidth();
                        if (measuredWidth <= paddingLeft) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            paddingLeft -= measuredWidth;
                        }
                        LinearLayout linearLayout2 = this.f5599c0;
                        if (z3) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        linearLayout2.setVisibility(i9);
                    } else {
                        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), makeMeasureSpec);
                        paddingLeft = Math.max(0, paddingLeft - linearLayout.getMeasuredWidth());
                    }
                }
                View view = this.f5598b0;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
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
                    this.f5598b0.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i8), View.MeasureSpec.makeMeasureSpec(i12, i10));
                }
                if (this.f5593H <= 0) {
                    int childCount = getChildCount();
                    int i15 = 0;
                    for (int i16 = 0; i16 < childCount; i16++) {
                        int measuredHeight = getChildAt(i16).getMeasuredHeight() + paddingBottom;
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
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5594L = false;
        }
        if (!this.f5594L) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f5594L = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f5594L = false;
        return true;
    }

    public void setContentHeight(int i6) {
        this.f5593H = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f5598b0;
        if (view2 != null) {
            removeView(view2);
        }
        this.f5598b0 = view;
        if (view != null && (linearLayout = this.f5599c0) != null) {
            removeView(linearLayout);
            this.f5599c0 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f5597a0 = charSequence;
        a();
    }

    public void setTitle(CharSequence charSequence) {
        this.f5596Q = charSequence;
        a();
        z.f(this, charSequence);
    }

    public void setTitleOptional(boolean z3) {
        if (z3 != this.h0) {
            requestLayout();
        }
        this.h0 = z3;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
