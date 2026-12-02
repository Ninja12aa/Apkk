package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* renamed from: b, reason: collision with root package name */
    private boolean f1259b;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1260e;

    /* renamed from: f, reason: collision with root package name */
    private int f1261f;

    public ButtonBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1261f = -1;
        int[] iArr = c.j.N0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        ViewCompat.n0(this, context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        this.f1259b = obtainStyledAttributes.getBoolean(c.j.O0, true);
        obtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f1259b);
        }
    }

    private int a(int i6) {
        int childCount = getChildCount();
        while (i6 < childCount) {
            if (getChildAt(i6).getVisibility() == 0) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    private boolean b() {
        return this.f1260e;
    }

    private void setStacked(boolean z6) {
        int i6;
        int i7;
        if (this.f1260e != z6) {
            if (!z6 || this.f1259b) {
                this.f1260e = z6;
                setOrientation(z6 ? 1 : 0);
                if (z6) {
                    i6 = 8388613;
                } else {
                    i6 = 80;
                }
                setGravity(i6);
                View findViewById = findViewById(c.f.G);
                if (findViewById != null) {
                    if (z6) {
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
    protected void onMeasure(int i6, int i7) {
        int i8;
        boolean z6;
        int size = View.MeasureSpec.getSize(i6);
        int i9 = 0;
        if (this.f1259b) {
            if (size > this.f1261f && b()) {
                setStacked(false);
            }
            this.f1261f = size;
        }
        if (!b() && View.MeasureSpec.getMode(i6) == 1073741824) {
            i8 = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z6 = true;
        } else {
            i8 = i6;
            z6 = false;
        }
        super.onMeasure(i8, i7);
        if (this.f1259b && !b() && (getMeasuredWidthAndState() & (-16777216)) == 16777216) {
            setStacked(true);
            z6 = true;
        }
        if (z6) {
            super.onMeasure(i6, i7);
        }
        int a7 = a(0);
        if (a7 >= 0) {
            View childAt = getChildAt(a7);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            int paddingTop = getPaddingTop() + childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (b()) {
                int a8 = a(a7 + 1);
                if (a8 >= 0) {
                    paddingTop += getChildAt(a8).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f));
                }
                i9 = paddingTop;
            } else {
                i9 = paddingTop + getPaddingBottom();
            }
        }
        if (ViewCompat.C(this) != i9) {
            setMinimumHeight(i9);
            if (i7 == 0) {
                super.onMeasure(i6, i7);
            }
        }
    }

    public void setAllowStacking(boolean z6) {
        if (this.f1259b != z6) {
            this.f1259b = z6;
            if (!z6 && b()) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
