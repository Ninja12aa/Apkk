package com.genexus.android.core.usercontrols.matrixgrid;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

/* loaded from: classes.dex */
public class ObservableVerticalScrollView extends ScrollView {

    /* renamed from: a, reason: collision with root package name */
    private d f7523a;

    public ObservableVerticalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7523a = null;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        d dVar = this.f7523a;
        if (dVar != null) {
            dVar.j(this, i10, i11, i12, i13);
        }
    }

    public void setScrollViewListener(d dVar) {
        this.f7523a = dVar;
    }
}
