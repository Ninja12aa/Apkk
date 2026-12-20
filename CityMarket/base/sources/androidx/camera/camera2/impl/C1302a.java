package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.Config;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2ImplConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/impl/a;", "LD/f;", "Landroidx/camera/core/impl/Config;", "config", "<init>", "(Landroidx/camera/core/impl/Config;)V", "a", "b", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1302a extends D.f {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f12027Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f12028R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f12029S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f12030T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f12031U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f12032V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    @NotNull
    public static final androidx.camera.core.impl.d f12033W;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Camera2ImplConfig.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/impl/a$a;", "Landroidx/camera/core/G;", "Landroidx/camera/camera2/impl/a;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0161a implements androidx.camera.core.G<C1302a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final androidx.camera.core.impl.q f12034a;

        public C0161a() {
            androidx.camera.core.impl.q qVarW = androidx.camera.core.impl.q.W();
            Intrinsics.checkNotNullExpressionValue(qVarW, "create(...)");
            this.f12034a = qVarW;
        }

        @NotNull
        public final C1302a a() {
            androidx.camera.core.impl.r rVarV = androidx.camera.core.impl.r.V(this.f12034a);
            Intrinsics.checkNotNullExpressionValue(rVarV, "from(...)");
            return new C1302a(rVarV);
        }

        @Override // androidx.camera.core.G
        @NotNull
        public final androidx.camera.core.impl.p b() {
            throw null;
        }

        @NotNull
        public final void d(@NotNull Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            for (Config.a<?> aVar : config.d()) {
                Intrinsics.d(aVar, "null cannot be cast to non-null type androidx.camera.core.impl.Config.Option<kotlin.Any>");
                this.f12034a.Y(aVar, config.f(aVar), config.a(aVar));
            }
        }

        @NotNull
        public final void e(@NotNull CaptureRequest.Key key, Object obj) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f12034a.s(C1304b.a(key), obj);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.a$b */
    /* JADX INFO: compiled from: Camera2ImplConfig.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Landroidx/camera/camera2/impl/a$b;", "", "<init>", "()V", "", "CAPTURE_REQUEST_ID_STEM", "Ljava/lang/String;", "Landroidx/camera/core/impl/Config$a;", "", "TEMPLATE_TYPE_OPTION", "Landroidx/camera/core/impl/Config$a;", "Landroid/hardware/camera2/CameraDevice$StateCallback;", "DEVICE_STATE_CALLBACK_OPTION", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "SESSION_STATE_CALLBACK_OPTION", "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;", "SESSION_CAPTURE_CALLBACK_OPTION", "", "STREAM_USE_CASE_OPTION", "STREAM_USE_HINT_OPTION", "CAPTURE_REQUEST_TAG_OPTION", "SESSION_PHYSICAL_CAMERA_ID_OPTION", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new b(null);
        Class cls = Integer.TYPE;
        Intrinsics.c(cls);
        androidx.camera.core.impl.d dVarA = Config.a.a(cls, "camera2.captureRequest.templateType");
        Intrinsics.checkNotNullExpressionValue(dVarA, "create(...)");
        f12027Q = dVarA;
        androidx.camera.core.impl.d dVarA2 = Config.a.a(CameraDevice.StateCallback.class, "camera2.cameraDevice.stateCallback");
        Intrinsics.checkNotNullExpressionValue(dVarA2, "create(...)");
        f12028R = dVarA2;
        androidx.camera.core.impl.d dVarA3 = Config.a.a(CameraCaptureSession.StateCallback.class, "camera2.cameraCaptureSession.stateCallback");
        Intrinsics.checkNotNullExpressionValue(dVarA3, "create(...)");
        f12029S = dVarA3;
        androidx.camera.core.impl.d dVarA4 = Config.a.a(CameraCaptureSession.CaptureCallback.class, "camera2.cameraCaptureSession.captureCallback");
        Intrinsics.checkNotNullExpressionValue(dVarA4, "create(...)");
        f12030T = dVarA4;
        Class cls2 = Long.TYPE;
        Intrinsics.c(cls2);
        androidx.camera.core.impl.d dVarA5 = Config.a.a(cls2, "camera2.cameraCaptureSession.streamUseCase");
        Intrinsics.checkNotNullExpressionValue(dVarA5, "create(...)");
        f12031U = dVarA5;
        androidx.camera.core.impl.d dVarA6 = Config.a.a(cls2, "camera2.cameraCaptureSession.streamUseHint");
        Intrinsics.checkNotNullExpressionValue(dVarA6, "create(...)");
        f12032V = dVarA6;
        Intrinsics.checkNotNullExpressionValue(Config.a.a(Object.class, "camera2.captureRequest.tag"), "create(...)");
        androidx.camera.core.impl.d dVarA7 = Config.a.a(String.class, "camera2.cameraCaptureSession.physicalCameraId");
        Intrinsics.checkNotNullExpressionValue(dVarA7, "create(...)");
        f12033W = dVarA7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1302a(@NotNull Config config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
