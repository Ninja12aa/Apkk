package androidx.camera.camera2.pipe.internal;

import E.C0564e;
import E.C0575p;
import E.InterfaceC0565f;
import E.InterfaceC0572m;
import G.C0628f;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: CameraDevicesImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/internal/b;", "LE/m;", "LE/f;", "cameraBackends", "<init>", "(LE/f;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements InterfaceC0572m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC0565f f13199a;

    public b(@NotNull InterfaceC0565f cameraBackends) {
        Intrinsics.checkNotNullParameter(cameraBackends, "cameraBackends");
        this.f13199a = cameraBackends;
    }

    @Override // E.InterfaceC0572m
    @NotNull
    public final InterfaceC3325e<List<C0575p>> a(@Nullable String str) {
        return e(str).f();
    }

    @Override // E.InterfaceC0572m
    @Nullable
    public final List<C0575p> b(@Nullable String str) {
        androidx.camera.camera2.pipe.b bVarE = e(str);
        ArrayList arrayListG = bVarE.g();
        if (arrayListG == null) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                StringBuilder sb2 = new StringBuilder("Failed to load cameraIds from ");
                bVarE.d();
                sb2.append((Object) C0564e.b("CXCP-Camera2"));
                Log.w("CXCP", sb2.toString());
            }
        }
        return arrayListG;
    }

    @Override // E.InterfaceC0572m
    @Nullable
    public final androidx.camera.camera2.pipe.g c(@NotNull String cameraId, @Nullable String str) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        return e(str).a(cameraId);
    }

    @Override // E.InterfaceC0572m
    @Nullable
    public final Set<Set<C0575p>> d(@Nullable String str) {
        return e(str).c();
    }

    public final androidx.camera.camera2.pipe.b e(String str) {
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection("getCameraBackend");
            InterfaceC0565f interfaceC0565f = this.f13199a;
            if (str == null) {
                interfaceC0565f.getF13195f().d();
                str = "CXCP-Camera2";
            }
            androidx.camera.camera2.pipe.b bVarB = interfaceC0565f.b(str);
            if (bVarB != null) {
                Trace.endSection();
                return bVarB;
            }
            throw new IllegalStateException(("Failed to load CameraBackend " + ((Object) C0564e.b(str))).toString());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
