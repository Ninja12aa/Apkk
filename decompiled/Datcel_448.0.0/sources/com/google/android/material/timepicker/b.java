package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f10600a;

    public b(ClockFaceView clockFaceView) {
        this.f10600a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f10600a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f10570F.f10587d) - clockFaceView.f10578N;
        if (height != clockFaceView.f10605D) {
            clockFaceView.f10605D = height;
            clockFaceView.f();
            int i9 = clockFaceView.f10605D;
            ClockHandView clockHandView = clockFaceView.f10570F;
            clockHandView.f10595y = i9;
            clockHandView.invalidate();
        }
        return true;
    }
}
