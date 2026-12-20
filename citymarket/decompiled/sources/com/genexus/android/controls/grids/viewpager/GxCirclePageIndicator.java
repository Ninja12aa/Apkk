package com.genexus.android.controls.grids.viewpager;

import android.content.Context;
import android.util.AttributeSet;
import com.genexus.android.controls.grids.magazineviewer.c;

/* loaded from: classes.dex */
public class GxCirclePageIndicator extends w2.a {

    /* renamed from: r, reason: collision with root package name */
    private androidx.viewpager.widget.b f6454r;

    public GxCirclePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // w2.a, android.view.View
    protected void onMeasure(int i10, int i11) {
        androidx.viewpager.widget.b bVar = this.f6454r;
        if (bVar == null || bVar.getAdapter() == null) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i10, i11);
        }
    }

    public void setOptions(c cVar) {
        setFillColor(-3355444);
        setStrokeColor(-7829368);
        if (cVar.a() != null) {
            setBackgroundColor(cVar.a().intValue());
        }
        if (cVar.c() != null) {
            setFillColor(cVar.c().intValue());
        }
        if (cVar.d() != null) {
            setStrokeColor(cVar.d().intValue());
        }
        setVisibility(cVar.i() ? 0 : 8);
    }

    @Override // w2.a
    public void setViewPager(androidx.viewpager.widget.b bVar) {
        super.setViewPager(bVar);
        this.f6454r = bVar;
    }
}
