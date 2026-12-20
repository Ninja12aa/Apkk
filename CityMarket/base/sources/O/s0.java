package O;

import android.util.Range;
import androidx.camera.core.AbstractC1428o;
import androidx.camera.core.B0;
import androidx.camera.core.C1437y;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraInternal;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseAdditionSimulator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LO/s0;", "", "<init>", "()V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static C1437y f5409a;

    static {
        new s0();
    }

    private s0() {
    }

    @NotNull
    public static final void a(@NotNull InterfaceC0969u cameraInfoInternal, @NotNull androidx.camera.core.g0 sessionConfig, @Nullable K.a aVar) {
        S.b bVarR;
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        C1437y c1437y = f5409a;
        if (c1437y == null) {
            throw new IllegalStateException("mCameraUseCaseAdapterProvider must be initialized first!");
        }
        String cameraId = cameraInfoInternal.g();
        Intrinsics.checkNotNullExpressionValue(cameraId, "getCameraId(...)");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        CameraInternal cameraInternalG = c1437y.f13973a.g(cameraId);
        Intrinsics.checkNotNullExpressionValue(cameraInternalG, "getCamera(...)");
        C0953d c0953d = new C0953d(cameraInternalG.p(), C0966q.f5402a);
        androidx.camera.core.E DEFAULT = androidx.camera.core.E.f13456d;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        S.d dVar = new S.d(cameraInternalG, null, c0953d, null, DEFAULT, DEFAULT, c1437y.f13974b, c1437y.f13976d, c1437y.f13975c);
        B0 b10 = sessionConfig.viewPort;
        synchronized (dVar.f6682l) {
            dVar.f6678h = b10;
        }
        List<AbstractC1428o> list = sessionConfig.effects;
        synchronized (dVar.f6682l) {
            dVar.f6679i = list;
        }
        synchronized (dVar.f6682l) {
        }
        Range<Integer> range = sessionConfig.frameRateRange;
        synchronized (dVar.f6682l) {
            dVar.f6680j = range;
        }
        List<UseCase> list2 = sessionConfig.f13953f;
        androidx.camera.core.h0.a("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + list2 + ", featureGroup = " + aVar);
        synchronized (dVar.f6682l) {
            androidx.camera.core.impl.a aVar2 = dVar.f6671a;
            androidx.camera.core.impl.g gVar = dVar.f6681k;
            aVar2.e(gVar);
            androidx.camera.core.impl.a aVar3 = dVar.f6672b;
            if (aVar3 != null) {
                aVar3.e(gVar);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(dVar.f6675e);
            linkedHashSet.addAll(list2);
            HashMap mapF = S.d.f(linkedHashSet, aVar);
            try {
                try {
                    bVarR = dVar.r(linkedHashSet, dVar.f6672b != null);
                    S.d.C(mapF);
                } catch (IllegalArgumentException e10) {
                    throw new S.d.a(e10);
                }
            } catch (Throwable th) {
                S.d.C(mapF);
                throw th;
            }
        }
        Intrinsics.checkNotNullExpressionValue(bVarR, "simulateAddUseCases(...)");
    }
}
