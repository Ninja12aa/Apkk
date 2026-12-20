package com.genexus.android.core.controls;

import android.graphics.Point;
import android.view.View;

/* loaded from: classes.dex */
public class r0 extends View.DragShadowBuilder {

    /* renamed from: b, reason: collision with root package name */
    private static final int f6965b = u3.g0.f34458c.f(10);

    /* renamed from: a, reason: collision with root package name */
    private final Point f6966a;

    public r0(View view, Point point) {
        super(view);
        this.f6966a = point;
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point point, Point point2) {
        super.onProvideShadowMetrics(point, point2);
        Point point3 = this.f6966a;
        if (point3 != null) {
            point2.set(point3.x, point3.y + f6965b);
        }
    }
}
