package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class r extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final C0833a f12845a;

    /* renamed from: b, reason: collision with root package name */
    public final View f12846b;

    public r(Context context, C0833a c0833a, View view) {
        super(context);
        this.f12845a = c0833a;
        this.f12846b = view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.h hVar = this.f12845a.f12773a;
        if (hVar == null) {
            return false;
        }
        return hVar.a(this.f12846b, view, accessibilityEvent);
    }
}
