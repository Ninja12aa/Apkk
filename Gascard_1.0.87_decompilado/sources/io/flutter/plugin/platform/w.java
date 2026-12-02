package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w extends FrameLayout {

    /* renamed from: H, reason: collision with root package name */
    public final C1055a f7987H;

    /* renamed from: L, reason: collision with root package name */
    public final View f7988L;

    public w(Context context, C1055a c1055a, U2.f fVar) {
        super(context);
        this.f7987H = c1055a;
        this.f7988L = fVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.k kVar = this.f7987H.f7902a;
        if (kVar == null) {
            return false;
        }
        return kVar.a(this.f7988L, view, accessibilityEvent);
    }
}
