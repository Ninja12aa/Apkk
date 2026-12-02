package io.flutter.plugin.platform;

import V4.AbstractActivityC0630d;
import android.content.Context;
import android.hardware.display.VirtualDisplay;
import io.flutter.plugins.googlemaps.C1081j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G {

    /* renamed from: i, reason: collision with root package name */
    public static final D f7893i = new VirtualDisplay.Callback();

    /* renamed from: a, reason: collision with root package name */
    public SingleViewPresentation f7894a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f7895b;

    /* renamed from: c, reason: collision with root package name */
    public final C1055a f7896c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7897d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7898e;

    /* renamed from: f, reason: collision with root package name */
    public final k f7899f;

    /* renamed from: g, reason: collision with root package name */
    public final o f7900g;

    /* renamed from: h, reason: collision with root package name */
    public VirtualDisplay f7901h;

    public G(AbstractActivityC0630d abstractActivityC0630d, C1055a c1055a, VirtualDisplay virtualDisplay, C1081j c1081j, k kVar, o oVar, int i6) {
        this.f7895b = abstractActivityC0630d;
        this.f7896c = c1055a;
        this.f7899f = kVar;
        this.f7900g = oVar;
        this.f7898e = i6;
        this.f7901h = virtualDisplay;
        this.f7897d = abstractActivityC0630d.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(abstractActivityC0630d, this.f7901h.getDisplay(), c1081j, c1055a, i6, oVar);
        this.f7894a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public final U2.f a() {
        SingleViewPresentation singleViewPresentation = this.f7894a;
        if (singleViewPresentation == null) {
            return null;
        }
        return ((C1081j) singleViewPresentation.getView()).f8175X;
    }
}
