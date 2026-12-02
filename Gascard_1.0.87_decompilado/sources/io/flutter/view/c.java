package io.flutter.view;

import android.view.accessibility.AccessibilityManager;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccessibilityManager f8360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f8361b;

    public c(k kVar, AccessibilityManager accessibilityManager) {
        this.f8361b = kVar;
        this.f8360a = accessibilityManager;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z3) {
        k kVar = this.f8361b;
        if (!kVar.f8447u) {
            boolean z4 = false;
            if (!z3) {
                kVar.j(false);
                j jVar = kVar.f8442p;
                if (jVar != null) {
                    kVar.h(jVar.f8396b, RecognitionOptions.QR_CODE);
                    kVar.f8442p = null;
                }
            }
            Q3.c cVar = kVar.f8445s;
            if (cVar != null) {
                boolean isEnabled = this.f8360a.isEnabled();
                V4.u uVar = (V4.u) cVar.f3867L;
                if (!uVar.f4757e0.f4928b.f7794a.getIsSoftwareRenderingEnabled()) {
                    if (!isEnabled && !z3) {
                        z4 = true;
                    }
                    uVar.setWillNotDraw(z4);
                    return;
                }
                uVar.setWillNotDraw(false);
            }
        }
    }
}
