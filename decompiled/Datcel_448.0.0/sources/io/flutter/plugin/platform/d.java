package io.flutter.plugin.platform;

import O6.C0212m;
import android.view.MotionEvent;

/* loaded from: classes.dex */
public final class d extends C0212m {

    /* renamed from: u, reason: collision with root package name */
    public C0833a f12781u;

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C0833a c0833a = this.f12781u;
        if (c0833a != null) {
            io.flutter.view.h hVar = c0833a.f12773a;
            if (hVar == null ? false : hVar.f(motionEvent, true)) {
                return true;
            }
        }
        return super.onHoverEvent(motionEvent);
    }
}
