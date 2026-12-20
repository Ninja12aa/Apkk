package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import G.C0628f;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceCloser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\nB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/q0;", "Landroidx/camera/camera2/pipe/compat/p0;", "LG/y;", "threads", "Landroidx/camera/camera2/pipe/compat/z0;", "camera2Quirks", "Landroidx/camera/camera2/pipe/compat/t1;", "retryingCameraStateOpener", "<init>", "(LG/y;Landroidx/camera/camera2/pipe/compat/z0;Landroidx/camera/camera2/pipe/compat/t1;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1393q0 implements InterfaceC1391p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G.y f13037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C1410z0 f13038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final t1 f13039c;

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.q0$a */
    /* JADX INFO: compiled from: Camera2DeviceCloser.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/compat/q0$a;", "", "<init>", "()V", "", "CAMERA_CLOSE_TIMEOUT_MS", "J", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.q0$b */
    /* JADX INFO: compiled from: Camera2DeviceCloser.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2DeviceCloserImpl$closeCameraDevice$2", f = "Camera2DeviceCloser.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CameraDevice f13040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.F f13041b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CameraDevice cameraDevice, p174kotlin.jvm.internal.F f10, p045cd.b<? super b> bVar) {
            super(1, bVar);
            this.f13040a = cameraDevice;
            this.f13041b = f10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return new b(this.f13040a, this.f13041b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            CameraDevice cameraDevice = this.f13040a;
            if (cameraDevice != null) {
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", "Closing Camera " + cameraDevice.getId());
                }
                C0628f c0628f = C0628f.f2334a;
                String str = "CXCP#CameraDevice-" + cameraDevice.getId() + "#close";
                c0628f.getClass();
                C0628f.f2335b.getClass();
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                try {
                    Trace.beginSection(str);
                    try {
                        cameraDevice.close();
                    } catch (NullPointerException e10) {
                        G.i.f2339a.getClass();
                        if (G.i.f2342d) {
                            Log.w("CXCP", "NPE encountered during CameraDevice.close()", e10);
                        }
                    }
                    Unit unit = Unit.f31176a;
                    Trace.endSection();
                    long jE = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                    int i10 = G.g.f2336b;
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        StringBuilder sbL = B.l.l(str, " - ");
                        int i11 = G.B.f2310a;
                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL);
                    }
                } catch (Throwable th) {
                    Trace.endSection();
                    long jE2 = E.z.e(C0628f.f2335b, jElapsedRealtimeNanos);
                    int i12 = G.g.f2336b;
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        StringBuilder sbL2 = B.l.l(str, " - ");
                        int i13 = G.B.f2310a;
                        p246p8.a.l(p246p8.a.j(new Object[]{Double.valueOf(jE2 / 1000000.0d)}, 1, null, "%.3f ms", "format(...)"), "CXCP", sbL2);
                    }
                    throw th;
                }
            }
            this.f13041b.f31217a = true;
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
    }

    public C1393q0(@NotNull G.y threads, @NotNull C1410z0 camera2Quirks, @NotNull t1 retryingCameraStateOpener) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(camera2Quirks, "camera2Quirks");
        Intrinsics.checkNotNullParameter(retryingCameraStateOpener, "retryingCameraStateOpener");
        this.f13037a = threads;
        this.f13038b = camera2Quirks;
        this.f13039c = retryingCameraStateOpener;
    }

    public static final void b(C1393q0 c1393q0, E0 e10) throws InterruptedException {
        c1393q0.getClass();
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        Surface surface = new Surface(surfaceTexture);
        p300se.a aVarA = p300se.b.a(false);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        if (e10.L(C2979o.c(surface), new C1394r0(countDownLatch, aVarA, surface, surfaceTexture))) {
            countDownLatch.await();
            return;
        }
        G.i.f2339a.getClass();
        if (G.i.f2343e) {
            Log.e("CXCP", "Failed to create a blank capture session! Surfaces may not be disconnected properly.");
        }
        if (aVarA.a()) {
            surface.release();
            surfaceTexture.release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1391p0
    public final void a(@Nullable E0 e10, @Nullable CameraDevice cameraDevice, @NotNull C1371g androidCameraState, @NotNull F audioRestrictionController, boolean z10, boolean z11) {
        J j10;
        C1371g c1371g;
        Intrinsics.checkNotNullParameter(androidCameraState, "androidCameraState");
        Intrinsics.checkNotNullParameter(audioRestrictionController, "audioRestrictionController");
        Pair pair = null;
        CameraDevice cameraDevice2 = e10 != null ? (CameraDevice) e10.l(p174kotlin.jvm.internal.J.f31221a.b(CameraDevice.class)) : null;
        if (cameraDevice2 == null) {
            if (cameraDevice != null) {
                c(cameraDevice, androidCameraState);
                return;
            }
            return;
        }
        int i10 = C0575p.f1441b;
        String id2 = cameraDevice2.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        C0575p.b(id2);
        if (cameraDevice != null && !id2.equals(cameraDevice.getId())) {
            StringBuilder sbQ = C1443e.q("Unwrapped camera device has camera ID ", id2, ", but the wrapped camera device has camera ID ");
            sbQ.append(cameraDevice.getId());
            sbQ.append('!');
            throw new IllegalStateException(sbQ.toString().toString());
        }
        if (Build.VERSION.SDK_INT >= 30) {
            audioRestrictionController.a(e10);
        }
        G.i.f2339a.getClass();
        boolean z12 = G.i.f2340b;
        if (z12) {
            Log.d("CXCP", "handleQuirksBeforeClosing(" + cameraDevice2 + ')');
        }
        String f12853c = e10.getF12853c();
        if (z10) {
            C0628f c0628f = C0628f.f2334a;
            try {
                Trace.beginSection("Camera2DeviceCloserImpl#reopenCameraDevice");
                if (z12) {
                    Log.d("CXCP", "Reopening camera device");
                }
                c(cameraDevice2, androidCameraState);
                j10 = this.f13039c.b(f12853c, this);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            j10 = new J(e10, androidCameraState);
        }
        E0 e11 = j10.f12575a;
        if (e11 != null && (c1371g = j10.f12576b) != null) {
            if (z11) {
                C0628f c0628f2 = C0628f.f2334a;
                try {
                    Trace.beginSection("Camera2DeviceCloserImpl#createCaptureSession");
                    if (z12) {
                        Log.d("CXCP", "Creating an empty capture session before closing " + ((Object) C0575p.c(f12853c)));
                    }
                    b(this, e11);
                    if (z12) {
                        Log.d("CXCP", "Created an empty capture session.");
                    }
                    Unit unit = Unit.f31176a;
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            pair = new Pair(e11, c1371g);
        } else if (G.i.f2343e) {
            Log.e("CXCP", "Failed to retain an opened camera device!");
        }
        if (pair == null) {
            if (G.i.f2343e) {
                Log.e("CXCP", "Failed to handle quirks before closing the camera device!");
            }
            e10.D();
            e10.C0();
            androidCameraState.d(cameraDevice2);
            return;
        }
        E0 e12 = (E0) pair.f31174a;
        C1371g c1371g2 = (C1371g) pair.f31175b;
        Object objL = e12.l(p174kotlin.jvm.internal.J.f31221a.b(CameraDevice.class));
        if (objL == null) {
            throw new IllegalStateException("Required value was null.");
        }
        e10.D();
        c((CameraDevice) objL, c1371g2);
        e10.C0();
        if (z10) {
            androidCameraState.d(cameraDevice2);
        }
    }

    public final void c(CameraDevice cameraDevice, C1371g c1371g) {
        boolean zC;
        String id2 = cameraDevice.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        G.i.f2339a.getClass();
        boolean z10 = G.i.f2340b;
        if (z10) {
            Log.d("CXCP", "closeCameraDevice(" + id2 + ')');
        }
        p174kotlin.jvm.internal.F f10 = new p174kotlin.jvm.internal.F();
        if (((Unit) this.f13037a.b(7000L, new b(cameraDevice, f10, null))) == null && G.i.f2343e) {
            Log.e("CXCP", "Failed to close CameraDevice(" + id2 + ") after 7000ms. The camera is likely in a bad state.");
        }
        int i10 = C0575p.f1441b;
        String cameraId = cameraDevice.getId();
        Intrinsics.checkNotNullExpressionValue(cameraId, "getId(...)");
        C0575p.b(cameraId);
        C1410z0 c1410z0 = this.f13038b;
        c1410z0.getClass();
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (c1410z0.f13122b.f1386a) {
            zC = false;
        } else {
            androidx.camera.camera2.pipe.g.a aVar = androidx.camera.camera2.pipe.g.f13131T2;
            androidx.camera.camera2.pipe.g gVarA = c1410z0.f13121a.a(cameraId);
            aVar.getClass();
            zC = androidx.camera.camera2.pipe.g.a.c(gVarA);
        }
        if (zC && f10.f31217a) {
            if (z10) {
                Log.d("CXCP", "Waiting for OnClosed from " + ((Object) C0575p.c(cameraId)));
            }
            if (c1371g.f12892r.await(2000L, TimeUnit.MILLISECONDS)) {
                if (z10) {
                    Log.d("CXCP", "Received OnClosed for " + ((Object) C0575p.c(cameraId)));
                    return;
                }
                return;
            }
            if (G.i.f2342d) {
                Log.w("CXCP", "Failed to close " + ((Object) C0575p.c(cameraId)) + " after 2000ms!");
            }
        }
    }
}
