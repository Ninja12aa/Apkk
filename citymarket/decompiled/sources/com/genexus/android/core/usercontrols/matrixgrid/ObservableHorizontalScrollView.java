package com.genexus.android.core.usercontrols.matrixgrid;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;

/* loaded from: classes.dex */
public class ObservableHorizontalScrollView extends HorizontalScrollView {

    /* renamed from: a, reason: collision with root package name */
    private d f7522a;

    public ObservableHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7522a = null;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        d dVar = this.f7522a;
        if (dVar != null) {
            dVar.j(this, i10, i11, i12, i13);
        }
    }

    public void setScrollViewListener(d dVar) {
        this.f7522a = dVar;
    }
}
