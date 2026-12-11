package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import i.AbstractC1449a;
import java.lang.reflect.Field;
import mx.kelder.R;
import w0.I;

/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: S, reason: collision with root package name */
    public boolean f5411S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f5412T;

    /* renamed from: U, reason: collision with root package name */
    public int f5413U;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5413U = -1;
        int[] iArr = AbstractC1449a.f9966i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        I.d(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        this.f5411S = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f5411S);
        }
    }

    private void setStacked(boolean z2) {
        if (this.f5412T != z2) {
            if (!z2 || this.f5411S) {
                this.f5412T = z2;
                setOrientation(z2 ? 1 : 0);
                setGravity(z2 ? 8388613 : 80);
                View findViewById = findViewById(R.id.spacer);
                if (findViewById != null) {
                    findViewById.setVisibility(z2 ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        boolean z2;
        int i8;
        int size = View.MeasureSpec.getSize(i5);
        int i9 = 0;
        if (this.f5411S) {
            if (size > this.f5413U && this.f5412T) {
                setStacked(false);
            }
            this.f5413U = size;
        }
        if (this.f5412T || View.MeasureSpec.getMode(i5) != 1073741824) {
            i7 = i5;
            z2 = false;
        } else {
            i7 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z2 = true;
        }
        super.onMeasure(i7, i6);
        if (this.f5411S && !this.f5412T && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z2 = true;
        }
        if (z2) {
            super.onMeasure(i5, i6);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (true) {
            i8 = -1;
            if (i10 >= childCount) {
                i10 = -1;
                break;
            } else if (getChildAt(i10).getVisibility() == 0) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            View childAt = getChildAt(i10);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (this.f5412T) {
                int i11 = i10 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i11 >= childCount2) {
                        break;
                    }
                    if (getChildAt(i11).getVisibility() == 0) {
                        i8 = i11;
                        break;
                    }
                    i11++;
                }
                i9 = i8 >= 0 ? getChildAt(i8).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight : measuredHeight;
            } else {
                i9 = getPaddingBottom() + measuredHeight;
            }
        }
        Field field = I.f12291a;
        if (getMinimumHeight() != i9) {
            setMinimumHeight(i9);
            if (i6 == 0) {
                super.onMeasure(i5, i6);
            }
        }
    }

    public void setAllowStacking(boolean z2) {
        if (this.f5411S != z2) {
            this.f5411S = z2;
            if (!z2 && this.f5412T) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
