package androidx.camera.core.internal.compat.quirk;

import B.D;
import D.InterfaceC0119z0;
import java.util.Iterator;

/* loaded from: classes.dex */
public interface SurfaceProcessingQuirk extends InterfaceC0119z0 {
    static boolean b(D d4) {
        Iterator it = d4.d(SurfaceProcessingQuirk.class).iterator();
        while (it.hasNext()) {
            if (((SurfaceProcessingQuirk) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    default boolean a() {
        return true;
    }
}
