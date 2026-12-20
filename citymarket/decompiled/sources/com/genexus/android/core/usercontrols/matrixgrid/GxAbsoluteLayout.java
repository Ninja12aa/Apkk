package com.genexus.android.core.usercontrols.matrixgrid;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsoluteLayout;

/* loaded from: classes.dex */
public class GxAbsoluteLayout extends AbsoluteLayout {
    public GxAbsoluteLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(View view, AbsoluteLayout.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
    }

    @Override // android.widget.AbsoluteLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }
}
