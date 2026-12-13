package com.google.android.material.timepicker;

import U.C0277b;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public final class c extends C0277b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f10601d;

    public c(ClockFaceView clockFaceView) {
        this.f10601d = clockFaceView;
    }

    @Override // U.C0277b
    public final void d(View view, V.g gVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f6665a;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6901a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int intValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (intValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f10601d.f10574J.get(intValue - 1));
        }
        gVar.i(L5.c.O(view.isSelected(), 0, 1, intValue, 1));
        accessibilityNodeInfo.setClickable(true);
        gVar.b(V.e.f6889e);
    }

    @Override // U.C0277b
    public final boolean g(View view, int i9, Bundle bundle) {
        if (i9 != 16) {
            return super.g(view, i9, bundle);
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f10601d;
        view.getHitRect(clockFaceView.f10571G);
        float centerX = clockFaceView.f10571G.centerX();
        float centerY = clockFaceView.f10571G.centerY();
        clockFaceView.f10570F.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, centerX, centerY, 0));
        clockFaceView.f10570F.onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 1, centerX, centerY, 0));
        return true;
    }
}
