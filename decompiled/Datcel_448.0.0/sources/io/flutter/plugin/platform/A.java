package io.flutter.plugin.platform;

import android.app.Activity;
import android.hardware.display.VirtualDisplay;
import android.view.View;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: i, reason: collision with root package name */
    public static final x f12762i = new x();

    /* renamed from: a, reason: collision with root package name */
    public SingleViewPresentation f12763a;

    /* renamed from: b, reason: collision with root package name */
    public final Activity f12764b;

    /* renamed from: c, reason: collision with root package name */
    public final C0833a f12765c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12766d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12767e;

    /* renamed from: f, reason: collision with root package name */
    public final g f12768f;

    /* renamed from: g, reason: collision with root package name */
    public final k f12769g;

    /* renamed from: h, reason: collision with root package name */
    public VirtualDisplay f12770h;

    public A(Activity activity, C0833a c0833a, VirtualDisplay virtualDisplay, f fVar, g gVar, k kVar, int i9) {
        this.f12764b = activity;
        this.f12765c = c0833a;
        this.f12768f = gVar;
        this.f12769g = kVar;
        this.f12767e = i9;
        this.f12770h = virtualDisplay;
        this.f12766d = activity.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(activity, this.f12770h.getDisplay(), fVar, c0833a, i9, kVar);
        this.f12763a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public final View a() {
        SingleViewPresentation singleViewPresentation = this.f12763a;
        if (singleViewPresentation == null) {
            return null;
        }
        return singleViewPresentation.getView().getView();
    }
}
