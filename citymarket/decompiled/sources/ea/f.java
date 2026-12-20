package ea;

import aa.k;

/* loaded from: classes3.dex */
abstract class f {
    public static final void a(boolean z10, Number number) {
        k.f(number, "step");
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }
}
