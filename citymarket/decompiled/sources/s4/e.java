package s4;

import e3.c0;
import e3.h0;
import e3.q0;

/* loaded from: classes.dex */
public abstract class e {
    public static a a(z2.b bVar) {
        if ((bVar.f36699b instanceof q0) && f3.d.e(bVar.f36700c) && ((q0) bVar.f36699b).T0() != null) {
            return new s();
        }
        h0 h0Var = bVar.f36699b;
        if (h0Var instanceof c0) {
            return new n();
        }
        if (h0Var instanceof e3.g) {
            return new d();
        }
        throw new IllegalArgumentException("Cannot create a Fragment for these parameters.");
    }
}
