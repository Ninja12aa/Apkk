package io.flutter.plugin.platform;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10050a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10051b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlatformViewsAccessibilityDelegate f10052c;

    public /* synthetic */ b(PlatformViewsAccessibilityDelegate platformViewsAccessibilityDelegate, int i5, int i6) {
        this.f10050a = i6;
        this.f10052c = platformViewsAccessibilityDelegate;
        this.f10051b = i5;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z2) {
        switch (this.f10050a) {
            case 0:
                ((PlatformViewsController) this.f10052c).lambda$initializePlatformViewIfNeeded$2(this.f10051b, view, z2);
                break;
            default:
                ((PlatformViewsController2) this.f10052c).lambda$initializePlatformViewIfNeeded$0(this.f10051b, view, z2);
                break;
        }
    }
}
