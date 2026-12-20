package com.genexus.android.controls.grids.viewpager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.common.primitives.Ints;

/* loaded from: classes.dex */
public class AutoGrowViewPager extends androidx.viewpager.widget.b {

    /* renamed from: k0, reason: collision with root package name */
    private boolean f6453k0;

    public AutoGrowViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6453k0 = false;
    }

    @Override // androidx.viewpager.widget.b, android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f6453k0) {
            super.onMeasure(i10, i11);
            int i12 = 0;
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                childAt.measure(i10, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i12) {
                    i12 = measuredHeight;
                }
            }
            i11 = View.MeasureSpec.makeMeasureSpec(i12, Ints.MAX_POWER_OF_TWO);
        }
        super.onMeasure(i10, i11);
    }

    public void setAutoGrow(boolean z10) {
        this.f6453k0 = z10;
    }
}
