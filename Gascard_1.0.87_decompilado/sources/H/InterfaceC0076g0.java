package H;

import B.AbstractC0008e;
import android.util.Size;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0076g0 extends InterfaceC0113z0 {
    public static final C0075g j = new C0075g("camerax.core.imageOutput.targetAspectRatio", AbstractC0008e.class, null);

    /* renamed from: k, reason: collision with root package name */
    public static final C0075g f1316k;

    /* renamed from: l, reason: collision with root package name */
    public static final C0075g f1317l;

    /* renamed from: m, reason: collision with root package name */
    public static final C0075g f1318m;

    /* renamed from: n, reason: collision with root package name */
    public static final C0075g f1319n;

    /* renamed from: o, reason: collision with root package name */
    public static final C0075g f1320o;

    /* renamed from: p, reason: collision with root package name */
    public static final C0075g f1321p;

    /* renamed from: q, reason: collision with root package name */
    public static final C0075g f1322q;

    /* renamed from: r, reason: collision with root package name */
    public static final C0075g f1323r;

    /* renamed from: s, reason: collision with root package name */
    public static final C0075g f1324s;

    static {
        Class cls = Integer.TYPE;
        f1316k = new C0075g("camerax.core.imageOutput.targetRotation", cls, null);
        f1317l = new C0075g("camerax.core.imageOutput.appTargetRotation", cls, null);
        f1318m = new C0075g("camerax.core.imageOutput.mirrorMode", cls, null);
        f1319n = new C0075g("camerax.core.imageOutput.targetResolution", Size.class, null);
        f1320o = new C0075g("camerax.core.imageOutput.defaultResolution", Size.class, null);
        f1321p = new C0075g("camerax.core.imageOutput.maxResolution", Size.class, null);
        f1322q = new C0075g("camerax.core.imageOutput.supportedResolutions", List.class, null);
        f1323r = new C0075g("camerax.core.imageOutput.resolutionSelector", S.b.class, null);
        f1324s = new C0075g("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void n(InterfaceC0076g0 interfaceC0076g0) {
        boolean z3;
        boolean d6 = interfaceC0076g0.d(j);
        if (((Size) interfaceC0076g0.h(f1319n, null)) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (d6 && z3) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (((S.b) interfaceC0076g0.h(f1323r, null)) != null) {
            if (d6 || z3) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int l() {
        return ((Integer) h(f1316k, 0)).intValue();
    }
}
