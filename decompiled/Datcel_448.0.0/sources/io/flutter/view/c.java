package io.flutter.view;

import O6.v;
import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public final class c implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f12881a;

    public c(h hVar) {
        this.f12881a = hVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z8) {
        h hVar = this.f12881a;
        if (hVar.f12986u) {
            return;
        }
        boolean z9 = false;
        s3.k kVar = hVar.f12969b;
        if (z8) {
            ((FlutterJNI) kVar.f16022c).setSemanticsEnabled(true);
        } else {
            hVar.j(false);
            ((FlutterJNI) kVar.f16022c).setSemanticsEnabled(false);
        }
        L5.c cVar = hVar.f12984s;
        if (cVar != null) {
            boolean isTouchExplorationEnabled = hVar.f12970c.isTouchExplorationEnabled();
            v vVar = (v) cVar.f4340a;
            if (vVar.f5170w.f5320b.f12694a.getIsSoftwareRenderingEnabled()) {
                vVar.setWillNotDraw(false);
                return;
            }
            if (!z8 && !isTouchExplorationEnabled) {
                z9 = true;
            }
            vVar.setWillNotDraw(z9);
        }
    }
}
