package androidx.camera.camera2.pipe.compat;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraDeviceWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/C1;", "Landroidx/camera/camera2/pipe/compat/E0;", "Landroidx/camera/camera2/pipe/compat/e;", "androidCameraDevice", "<init>", "(Landroidx/camera/camera2/pipe/compat/e;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1 implements E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1365e f12498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f12499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12500c;

    public C1(@NotNull C1365e androidCameraDevice) {
        Intrinsics.checkNotNullParameter(androidCameraDevice, "androidCameraDevice");
        this.f12498a = androidCameraDevice;
        this.f12499b = new Object();
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final void C0() {
        this.f12498a.C0();
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final void D() {
        this.f12498a.D();
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean F0(@NotNull InputConfiguration input, @NotNull ArrayList outputs, @NotNull CaptureSessionState stateCallback) {
        boolean zF0;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createReprocessableCaptureSession failed: Virtual device disconnected");
                    }
                    stateCallback.a();
                    zF0 = false;
                } else {
                    zF0 = this.f12498a.F0(input, outputs, stateCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zF0;
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean L(@NotNull List<? extends Surface> outputs, @NotNull C0.a stateCallback) {
        boolean zL;
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createCaptureSession failed: Virtual device disconnected");
                    }
                    stateCallback.a();
                    zL = false;
                } else {
                    zL = this.f12498a.L(outputs, stateCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zL;
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    @Nullable
    public final CaptureRequest.Builder M(int i10) {
        CaptureRequest.Builder builderM;
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createCaptureRequest failed: Virtual device disconnected");
                    }
                    builderM = null;
                } else {
                    builderM = this.f12498a.M(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return builderM;
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean P0(@NotNull C1361c1 inputConfig, @NotNull List outputs, @NotNull CaptureSessionState stateCallback) {
        boolean zP0;
        Intrinsics.checkNotNullParameter(inputConfig, "inputConfig");
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createReprocessableCaptureSessionByConfigurations failed: Virtual device disconnected");
                    }
                    stateCallback.a();
                    zP0 = false;
                } else {
                    zP0 = this.f12498a.P0(inputConfig, outputs, stateCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zP0;
    }

    @Override // androidx.camera.camera2.pipe.compat.F.a
    public final void a(int i10) {
        this.f12498a.a(i10);
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    @NotNull
    /* JADX INFO: renamed from: b */
    public final String getF12853c() {
        return this.f12498a.f12853c;
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean b0(@NotNull C1355a1 config) {
        boolean zB0;
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createExtensionSession failed: Virtual device disconnected");
                    }
                    F0.a aVar = config.f12807h;
                    Intrinsics.c(aVar);
                    aVar.a();
                    zB0 = false;
                } else {
                    zB0 = this.f12498a.b0(config);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zB0;
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean g0(@NotNull y1 config) {
        boolean zG0;
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createCaptureSession failed: Virtual device disconnected");
                    }
                    config.f13113e.a();
                    zG0 = false;
                } else {
                    zG0 = this.f12498a.g0(config);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zG0;
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean k(@NotNull List outputConfigurations, @NotNull CaptureSessionState stateCallback) {
        boolean zK;
        Intrinsics.checkNotNullParameter(outputConfigurations, "outputConfigurations");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createCaptureSessionByOutputConfigurations failed: Virtual device disconnected");
                    }
                    stateCallback.a();
                    zK = false;
                } else {
                    zK = this.f12498a.k(outputConfigurations, stateCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zK;
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) this.f12498a.l(type);
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    @Nullable
    public final CaptureRequest.Builder o(@NotNull TotalCaptureResult inputResult) {
        CaptureRequest.Builder builderO;
        Intrinsics.checkNotNullParameter(inputResult, "inputResult");
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createReprocessCaptureRequest failed: Virtual device disconnected");
                    }
                    builderO = null;
                } else {
                    builderO = this.f12498a.o(inputResult);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return builderO;
    }

    @Override // androidx.camera.camera2.pipe.compat.E0
    public final boolean q0(@NotNull ArrayList outputs, @NotNull CaptureSessionState stateCallback) {
        boolean zQ0;
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        synchronized (this.f12499b) {
            try {
                if (this.f12500c) {
                    G.i.f2339a.getClass();
                    if (G.i.f2342d) {
                        Log.w("CXCP", "createConstrainedHighSpeedCaptureSession failed: Virtual device disconnected");
                    }
                    stateCallback.a();
                    zQ0 = false;
                } else {
                    zQ0 = this.f12498a.q0(outputs, stateCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zQ0;
    }
}
