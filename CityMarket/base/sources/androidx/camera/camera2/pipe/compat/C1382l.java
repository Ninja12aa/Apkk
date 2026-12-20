package androidx.camera.camera2.pipe.compat;

import android.util.Log;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/pipe/compat/l;", "Landroidx/camera/camera2/pipe/compat/R0;", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "LH/y;", "streamGraph", "Landroidx/camera/camera2/pipe/compat/y0;", "camera2MetadataProvider", "LE/S;", "strictMode", "<init>", "(LG/y;Landroidx/camera/camera2/pipe/CameraGraph$a;LH/y;Landroidx/camera/camera2/pipe/compat/y0;LE/S;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1382l implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G.y f12970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f12971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final H.y f12972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final InterfaceC1408y0 f12973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final E.S f12974e;

    public C1382l(@NotNull G.y threads, @NotNull CameraGraph.a graphConfig, @NotNull H.y streamGraph, @NotNull InterfaceC1408y0 camera2MetadataProvider, @NotNull E.S strictMode) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(camera2MetadataProvider, "camera2MetadataProvider");
        Intrinsics.checkNotNullParameter(strictMode, "strictMode");
        this.f12970a = threads;
        this.f12971b = graphConfig;
        this.f12972c = streamGraph;
        this.f12973d = camera2MetadataProvider;
        this.f12974e = strictMode;
    }

    @Override // androidx.camera.camera2.pipe.compat.R0
    @NotNull
    public final R0.a a(@NotNull E0 cameraDevice, @NotNull Map<E.Q, ? extends Surface> surfaces, @NotNull CaptureSessionState captureSessionState) throws Exception {
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        Intrinsics.checkNotNullParameter(surfaces, "surfaces");
        Intrinsics.checkNotNullParameter(captureSessionState, "captureSessionState");
        CameraGraph.a aVar = this.f12971b;
        int i10 = aVar.f12449h;
        CameraGraph.d.f12474b.getClass();
        if (!CameraGraph.d.a(i10, CameraGraph.d.f12476d)) {
            throw new IllegalArgumentException("Unsupported session mode: " + ((Object) CameraGraph.d.b(aVar.f12449h)) + " for Extension CameraGraph");
        }
        H0.f12566a.getClass();
        Object obj = aVar.f12448g.get(H0.f12567b);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num == null) {
            throw new IllegalStateException("The CameraPipeKeys.camera2ExtensionMode must be set in the sessionParameters of the CameraGraph.Config when creating an Extension CameraGraph.");
        }
        int iIntValue = num.intValue();
        if (aVar.f12445d != null) {
            throw new IllegalStateException("Reprocessing is not supported for Extensions");
        }
        androidx.camera.camera2.pipe.g gVarA = this.f12973d.a(cameraDevice.getF12853c());
        Set<Integer> setO0 = gVarA.o0();
        boolean zContains = setO0.contains(Integer.valueOf(iIntValue));
        E.S s10 = this.f12974e;
        if (!zContains) {
            String str = cameraDevice + " does not support extension mode " + iIntValue + ". Supported extensions are " + setO0;
            if (s10.f1386a) {
                throw new IllegalStateException(str);
            }
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", str);
            }
        }
        androidx.camera.camera2.pipe.k.a aVar2 = aVar.f12446e;
        if (aVar2 != null) {
            if (!gVarA.i0(iIntValue).u()) {
                String str2 = cameraDevice + " does not support Postview streams";
                if (s10.f1386a) {
                    throw new IllegalStateException(str2);
                }
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", str2);
                }
            }
            if (aVar2.f13292a.size() != 1) {
                throw new IllegalStateException("Postview streams can only have one OutputStream.config object");
            }
        }
        C1373g1 c1373g1B = S0.b(aVar, this.f12972c, surfaces);
        if (c1373g1B.f12903a.isEmpty()) {
            G.i.f2339a.getClass();
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to create OutputConfigurations for " + aVar);
            }
            captureSessionState.a();
            return R0.a.C0168a.f12722a;
        }
        Map<E.Q, InterfaceC1370f1> map = c1373g1B.f12904b;
        if (!map.isEmpty()) {
            throw new IllegalStateException("Deferred output is not supported for Extensions");
        }
        if (cameraDevice.b0(new C1355a1(2, c1373g1B.f12903a, new G.h(this.f12970a.a()), captureSessionState, aVar.f12447f, aVar.f12448g, Integer.valueOf(iIntValue), new C1358b1(captureSessionState), c1373g1B.f12905c))) {
            return new R0.a.b(map, c1373g1B.f12906d);
        }
        G.i.f2339a.getClass();
        if (G.i.f2342d) {
            Log.w("CXCP", "Failed to create ExtensionCaptureSession from " + cameraDevice + " for " + captureSessionState + '!');
        }
        captureSessionState.a();
        return R0.a.C0168a.f12722a;
    }
}
