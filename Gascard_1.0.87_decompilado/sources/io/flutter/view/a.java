package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f8358a;

    public a(k kVar) {
        this.f8358a = kVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z3) {
        k kVar = this.f8358a;
        e3.m mVar = kVar.f8429b;
        if (!kVar.f8447u) {
            boolean z4 = true;
            if (z3) {
                ((FlutterJNI) mVar.f7338Q).setSemanticsEnabled(true);
            } else {
                kVar.j(false);
                ((FlutterJNI) mVar.f7338Q).setSemanticsEnabled(false);
            }
            Q3.c cVar = kVar.f8445s;
            if (cVar != null) {
                boolean isTouchExplorationEnabled = kVar.f8430c.isTouchExplorationEnabled();
                V4.u uVar = (V4.u) cVar.f3867L;
                if (!uVar.f4757e0.f4928b.f7794a.getIsSoftwareRenderingEnabled()) {
                    if (z3 || isTouchExplorationEnabled) {
                        z4 = false;
                    }
                    uVar.setWillNotDraw(z4);
                    return;
                }
                uVar.setWillNotDraw(false);
            }
        }
    }
}
