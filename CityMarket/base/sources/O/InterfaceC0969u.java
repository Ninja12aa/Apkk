package O;

import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.C1437y;
import androidx.camera.core.InterfaceC1433u;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraInfoInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0969u extends InterfaceC1433u {
    i0 B();

    List<Size> C(int i10);

    default Set<Integer> I() {
        return Collections.emptySet();
    }

    Set<Integer> J();

    boolean N();

    Set<androidx.camera.core.F> a();

    boolean e();

    String g();

    default InterfaceC0969u m() {
        return this;
    }

    Rect p();

    List<Size> t(int i10);

    default void x(C1437y c1437y) {
        C1437y c1437y2 = s0.f5409a;
        Intrinsics.checkNotNullParameter(c1437y, "<set-?>");
        s0.f5409a = c1437y;
    }

    default boolean y(K.a aVar, androidx.camera.core.g0 g0Var) {
        for (J.a aVar2 : aVar.f4103a) {
            if (!aVar2.b(this, g0Var)) {
                androidx.camera.core.h0.a("CameraInfoInternal", aVar2 + " is not supported.");
                return false;
            }
        }
        try {
            s0.a(this, g0Var, aVar);
            return true;
        } catch (S.d.a | IllegalArgumentException e10) {
            if (androidx.camera.core.h0.e(3, "CameraInfoInternal")) {
                Log.d("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e10);
            }
            return false;
        }
    }

    Object z();
}
