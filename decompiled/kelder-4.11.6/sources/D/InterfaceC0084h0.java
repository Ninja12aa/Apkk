package D;

import B.AbstractC0012e;
import android.util.Size;
import java.util.List;

/* renamed from: D.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0084h0 extends F0 {

    /* renamed from: i, reason: collision with root package name */
    public static final C0073c f1114i = new C0073c("camerax.core.imageOutput.targetAspectRatio", AbstractC0012e.class, null);
    public static final C0073c j;

    /* renamed from: k, reason: collision with root package name */
    public static final C0073c f1115k;

    /* renamed from: l, reason: collision with root package name */
    public static final C0073c f1116l;

    /* renamed from: m, reason: collision with root package name */
    public static final C0073c f1117m;

    /* renamed from: n, reason: collision with root package name */
    public static final C0073c f1118n;

    /* renamed from: o, reason: collision with root package name */
    public static final C0073c f1119o;

    /* renamed from: p, reason: collision with root package name */
    public static final C0073c f1120p;

    /* renamed from: q, reason: collision with root package name */
    public static final C0073c f1121q;

    /* renamed from: r, reason: collision with root package name */
    public static final C0073c f1122r;

    static {
        Class cls = Integer.TYPE;
        j = new C0073c("camerax.core.imageOutput.targetRotation", cls, null);
        f1115k = new C0073c("camerax.core.imageOutput.appTargetRotation", cls, null);
        f1116l = new C0073c("camerax.core.imageOutput.mirrorMode", cls, null);
        f1117m = new C0073c("camerax.core.imageOutput.targetResolution", Size.class, null);
        f1118n = new C0073c("camerax.core.imageOutput.defaultResolution", Size.class, null);
        f1119o = new C0073c("camerax.core.imageOutput.maxResolution", Size.class, null);
        f1120p = new C0073c("camerax.core.imageOutput.supportedResolutions", List.class, null);
        f1121q = new C0073c("camerax.core.imageOutput.resolutionSelector", P.b.class, null);
        f1122r = new C0073c("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void u(InterfaceC0084h0 interfaceC0084h0) {
        boolean h6 = interfaceC0084h0.h(f1114i);
        boolean z2 = ((Size) interfaceC0084h0.g(f1117m, null)) != null;
        if (h6 && z2) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (((P.b) interfaceC0084h0.g(f1121q, null)) != null) {
            if (h6 || z2) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int t(int i5) {
        return ((Integer) g(j, Integer.valueOf(i5))).intValue();
    }
}
