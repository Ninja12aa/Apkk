package x9;

import java.io.File;

/* loaded from: classes3.dex */
abstract class l extends k {
    public static final g l(File file, h hVar) {
        aa.k.f(file, "<this>");
        aa.k.f(hVar, "direction");
        return new g(file, hVar);
    }

    public static final g m(File file) {
        aa.k.f(file, "<this>");
        return l(file, h.BOTTOM_UP);
    }
}
