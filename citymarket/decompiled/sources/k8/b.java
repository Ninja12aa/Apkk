package k8;

import k8.a;

/* loaded from: classes3.dex */
public abstract class b {
    public static final a a(int i10) {
        if (i10 != 0) {
            if (i10 == 90) {
                return a.AbstractC0242a.C0243a.f30177b;
            }
            if (i10 == 180) {
                return a.b.C0245b.f30180b;
            }
            if (i10 == 270) {
                return a.AbstractC0242a.b.f30178b;
            }
            if (i10 != 360) {
                throw new IllegalArgumentException("Cannot convert " + i10 + " to absolute Orientation.");
            }
        }
        return a.b.C0244a.f30179b;
    }
}
