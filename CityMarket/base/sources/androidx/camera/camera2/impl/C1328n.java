package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraInteropStateCallbackRepository.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/impl/n;", "", "<init>", "()V", "a", "b", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1328n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f12276a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f12277b = new b();

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.n$a */
    /* JADX INFO: compiled from: CameraInteropStateCallbackRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/impl/n$a;", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p300se.e<List<CameraDevice.StateCallback>> f12278a = p300se.b.d(EmptyList.f31207a);

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onClosed(@NotNull CameraDevice cameraDevice) {
            Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
            Iterator<CameraDevice.StateCallback> it = this.f12278a.value.iterator();
            while (it.hasNext()) {
                it.next().onClosed(cameraDevice);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onDisconnected(@NotNull CameraDevice cameraDevice) {
            Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
            Iterator<CameraDevice.StateCallback> it = this.f12278a.value.iterator();
            while (it.hasNext()) {
                it.next().onDisconnected(cameraDevice);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onError(@NotNull CameraDevice cameraDevice, int i10) {
            Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
            Iterator<CameraDevice.StateCallback> it = this.f12278a.value.iterator();
            while (it.hasNext()) {
                it.next().onError(cameraDevice, i10);
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public final void onOpened(@NotNull CameraDevice cameraDevice) {
            Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
            Iterator<CameraDevice.StateCallback> it = this.f12278a.value.iterator();
            while (it.hasNext()) {
                it.next().onOpened(cameraDevice);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.n$b */
    /* JADX INFO: compiled from: CameraInteropStateCallbackRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/impl/n$b;", "Landroidx/camera/camera2/pipe/f$a;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.camera.camera2.pipe.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final C0 f12279a = new C0();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final p300se.e<List<CameraCaptureSession.StateCallback>> f12280b = p300se.b.d(EmptyList.f31207a);

        /* JADX INFO: renamed from: androidx.camera.camera2.impl.n$b$a */
        /* JADX INFO: compiled from: CameraInteropStateCallbackRepository.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/impl/n$b$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int f12281a = 0;

            static {
                new a();
            }

            private a() {
            }
        }

        @Override // androidx.camera.camera2.pipe.f.a
        public final void a(@NotNull String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Iterator<CameraCaptureSession.StateCallback> it = this.f12280b.value.iterator();
            while (it.hasNext()) {
                it.next().onConfigured(this.f12279a);
            }
        }

        @Override // androidx.camera.camera2.pipe.f.a
        public final void b(@NotNull String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Iterator<CameraCaptureSession.StateCallback> it = this.f12280b.value.iterator();
            while (it.hasNext()) {
                it.next().onConfigureFailed(this.f12279a);
            }
        }

        @Override // androidx.camera.camera2.pipe.f.a
        public final void c(@NotNull String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Iterator<CameraCaptureSession.StateCallback> it = this.f12280b.value.iterator();
            while (it.hasNext()) {
                it.next().onActive(this.f12279a);
            }
        }

        @Override // androidx.camera.camera2.pipe.f.a
        public final void d(@NotNull String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Iterator<CameraCaptureSession.StateCallback> it = this.f12280b.value.iterator();
            while (it.hasNext()) {
                it.next().onClosed(this.f12279a);
            }
        }

        @Override // androidx.camera.camera2.pipe.f.a
        public final void e(@NotNull String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            C0 session = this.f12279a;
            p300se.e<List<CameraCaptureSession.StateCallback>> callbacks = this.f12280b;
            int i10 = a.f12281a;
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(callbacks, "callbacks");
            Iterator<CameraCaptureSession.StateCallback> it = callbacks.value.iterator();
            while (it.hasNext()) {
                it.next().onCaptureQueueEmpty(session);
            }
        }

        @Override // androidx.camera.camera2.pipe.f.a
        public final void f(@NotNull String cameraId) {
            Intrinsics.checkNotNullParameter(cameraId, "cameraId");
            Iterator<CameraCaptureSession.StateCallback> it = this.f12280b.value.iterator();
            while (it.hasNext()) {
                it.next().onReady(this.f12279a);
            }
        }
    }
}
