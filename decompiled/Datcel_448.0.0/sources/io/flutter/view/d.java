package io.flutter.view;

import O6.v;
import android.view.accessibility.AccessibilityManager;

/* loaded from: classes.dex */
public final class d implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f12882a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f12883b;

    public d(h hVar, AccessibilityManager accessibilityManager) {
        this.f12883b = hVar;
        this.f12882a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z8) {
        h hVar = this.f12883b;
        if (hVar.f12986u) {
            return;
        }
        boolean z9 = false;
        if (!z8) {
            hVar.j(false);
            g gVar = hVar.f12981p;
            if (gVar != null) {
                hVar.h(gVar.f12942b, 256);
                hVar.f12981p = null;
            }
        }
        L5.c cVar = hVar.f12984s;
        if (cVar != null) {
            boolean isEnabled = this.f12882a.isEnabled();
            v vVar = (v) cVar.f4340a;
            if (vVar.f5170w.f5320b.f12694a.getIsSoftwareRenderingEnabled()) {
                vVar.setWillNotDraw(false);
                return;
            }
            if (!isEnabled && !z8) {
                z9 = true;
            }
            vVar.setWillNotDraw(z9);
        }
    }
}
