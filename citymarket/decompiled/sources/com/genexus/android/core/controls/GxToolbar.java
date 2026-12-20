package com.genexus.android.core.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final class GxToolbar extends Toolbar {

    /* renamed from: a, reason: collision with root package name */
    private boolean f6691a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GxToolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        aa.k.f(context, "context");
    }

    public final boolean getTransparentMode() {
        return this.f6691a;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        aa.k.f(motionEvent, "ev");
        if (!this.f6691a) {
            return super.onTouchEvent(motionEvent);
        }
        u3.g0.f34465j.b("App bar onTouchEvent in Transparent mode");
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 5) {
            return performClick();
        }
        return false;
    }

    public final void setTransparentMode(boolean z10) {
        this.f6691a = z10;
    }
}
