package p000a0;

import O.InterfaceC0963n;
import O.q0;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;

/* JADX INFO: compiled from: VirtualCameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements InterfaceC0963n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0963n f10490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f10491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10492c;

    private i(InterfaceC0963n interfaceC0963n, q0 q0Var, long j10) {
        this.f10490a = interfaceC0963n;
        this.f10491b = q0Var;
        this.f10492c = j10;
    }

    public i(q0 q0Var, long j10) {
        this(null, q0Var, j10);
    }

    public i(q0 q0Var, InterfaceC0963n interfaceC0963n) {
        this(interfaceC0963n, q0Var, -1L);
    }

    @Override // O.InterfaceC0963n
    public final q0 a() {
        return this.f10491b;
    }

    @Override // O.InterfaceC0963n
    public final CameraCaptureMetaData$FlashState d() {
        InterfaceC0963n interfaceC0963n = this.f10490a;
        return interfaceC0963n != null ? interfaceC0963n.d() : CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // O.InterfaceC0963n
    public final CameraCaptureMetaData$AwbState g() {
        InterfaceC0963n interfaceC0963n = this.f10490a;
        return interfaceC0963n != null ? interfaceC0963n.g() : CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // O.InterfaceC0963n
    public final long getTimestamp() {
        InterfaceC0963n interfaceC0963n = this.f10490a;
        if (interfaceC0963n != null) {
            return interfaceC0963n.getTimestamp();
        }
        long j10 = this.f10492c;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // O.InterfaceC0963n
    public final CameraCaptureMetaData$AeState h() {
        InterfaceC0963n interfaceC0963n = this.f10490a;
        return interfaceC0963n != null ? interfaceC0963n.h() : CameraCaptureMetaData$AeState.UNKNOWN;
    }

    @Override // O.InterfaceC0963n
    public final CameraCaptureMetaData$AfState p() {
        InterfaceC0963n interfaceC0963n = this.f10490a;
        return interfaceC0963n != null ? interfaceC0963n.p() : CameraCaptureMetaData$AfState.UNKNOWN;
    }
}
