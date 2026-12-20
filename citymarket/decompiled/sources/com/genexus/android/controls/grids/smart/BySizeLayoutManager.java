package com.genexus.android.controls.grids.smart;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import com.google.common.primitives.Ints;

/* loaded from: classes.dex */
public class BySizeLayoutManager extends GridLayoutManager {

    /* renamed from: j, reason: collision with root package name */
    private int f6450j;

    /* renamed from: k, reason: collision with root package name */
    private int f6451k;

    /* renamed from: l, reason: collision with root package name */
    private RecyclerView f6452l;

    public BySizeLayoutManager(RecyclerView recyclerView, Context context, int i10, int i11, int i12, boolean z10) {
        super(context, 1, i12, z10);
        this.f6450j = i10 == 0 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : i10;
        this.f6451k = i11 == 0 ? Api.BaseClientBuilder.API_PRIORITY_OTHER : i11;
        this.f6452l = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void onMeasure(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i10, int i11) {
        int width;
        int i12;
        super.onMeasure(vVar, a0Var, i10, i11);
        int measuredWidth = this.f6452l.getMeasuredWidth();
        int measuredHeight = this.f6452l.getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            measuredWidth = 0;
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                if (getOrientation() == 1) {
                    if (childAt.getWidth() > measuredWidth) {
                        measuredWidth = childAt.getWidth();
                    }
                } else if (childAt.getHeight() > measuredWidth) {
                    measuredWidth = childAt.getHeight();
                }
            }
        } else if (getOrientation() != 1) {
            measuredWidth = measuredHeight;
        }
        int max = Math.max(1, measuredWidth / this.f6450j);
        int min = Math.min(this.f6451k, measuredWidth / max);
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt2 = getChildAt(i14);
            if (getOrientation() == 1) {
                i12 = (childAt2.getHeight() * min) / childAt2.getWidth();
                width = min;
            } else {
                width = (childAt2.getWidth() * min) / childAt2.getHeight();
                i12 = min;
            }
            childAt2.measure(View.MeasureSpec.makeMeasureSpec(width, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(i12, Ints.MAX_POWER_OF_TWO));
        }
        b0(max);
    }
}
