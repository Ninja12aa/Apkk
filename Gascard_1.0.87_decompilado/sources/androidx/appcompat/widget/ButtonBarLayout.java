package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.github.dart_lang.jni.R;
import i.AbstractC1040a;
import java.lang.reflect.Field;
import n0.z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: H, reason: collision with root package name */
    public boolean f5643H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f5644L;

    /* renamed from: M, reason: collision with root package name */
    public int f5645M;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5645M = -1;
        int[] iArr = AbstractC1040a.f7690i;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        z.d(this, context, iArr, attributeSet, obtainStyledAttributes, 0);
        this.f5643H = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f5643H);
        }
    }

    private void setStacked(boolean z3) {
        int i6;
        int i7;
        if (this.f5644L != z3) {
            if (!z3 || this.f5643H) {
                this.f5644L = z3;
                setOrientation(z3 ? 1 : 0);
                if (z3) {
                    i6 = 8388613;
                } else {
                    i6 = 80;
                }
                setGravity(i6);
                View findViewById = findViewById(R.id.spacer);
                if (findViewById != null) {
                    if (z3) {
                        i7 = 8;
                    } else {
                        i7 = 4;
                    }
                    findViewById.setVisibility(i7);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        boolean z3;
        int i9;
        int size = View.MeasureSpec.getSize(i6);
        int i10 = 0;
        if (this.f5643H) {
            if (size > this.f5645M && this.f5644L) {
                setStacked(false);
            }
            this.f5645M = size;
        }
        if (!this.f5644L && View.MeasureSpec.getMode(i6) == 1073741824) {
            i8 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z3 = true;
        } else {
            i8 = i6;
            z3 = false;
        }
        super.onMeasure(i8, i7);
        if (this.f5643H && !this.f5644L && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z3 = true;
        }
        if (z3) {
            super.onMeasure(i6, i7);
        }
        int childCount = getChildCount();
        int i11 = 0;
        while (true) {
            i9 = -1;
            if (i11 < childCount) {
                if (getChildAt(i11).getVisibility() == 0) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 >= 0) {
            View childAt = getChildAt(i11);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (this.f5644L) {
                int i12 = i11 + 1;
                int childCount2 = getChildCount();
                while (true) {
                    if (i12 >= childCount2) {
                        break;
                    }
                    if (getChildAt(i12).getVisibility() == 0) {
                        i9 = i12;
                        break;
                    }
                    i12++;
                }
                if (i9 >= 0) {
                    i10 = getChildAt(i9).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight;
                } else {
                    i10 = measuredHeight;
                }
            } else {
                i10 = getPaddingBottom() + measuredHeight;
            }
        }
        Field field = z.f12105a;
        if (getMinimumHeight() != i10) {
            setMinimumHeight(i10);
            if (i7 == 0) {
                super.onMeasure(i6, i7);
            }
        }
    }

    public void setAllowStacking(boolean z3) {
        if (this.f5643H != z3) {
            this.f5643H = z3;
            if (!z3 && this.f5644L) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
