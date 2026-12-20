package V;

import O.InterfaceC0963n;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.W;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;
import p364x.G;

/* JADX INFO: compiled from: ZslRingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a<InterfaceC1414b0> {
    public d(int i10, b<InterfaceC1414b0> bVar) {
        super(i10, bVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void b(InterfaceC1414b0 imageProxy) {
        InterfaceC1414b0 interfaceC1414b0A;
        W wP0 = imageProxy.p0();
        InterfaceC0963n interfaceC0963n = wP0 instanceof S.c ? ((S.c) wP0).f6670a : null;
        if (interfaceC0963n == null || ((interfaceC0963n.p() != CameraCaptureMetaData$AfState.LOCKED_FOCUSED && interfaceC0963n.p() != CameraCaptureMetaData$AfState.PASSIVE_FOCUSED) || interfaceC0963n.h() != CameraCaptureMetaData$AeState.CONVERGED || interfaceC0963n.g() != CameraCaptureMetaData$AwbState.CONVERGED)) {
            ((i) this.f8409d).getClass();
            int i10 = G.f37147j;
            Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
            imageProxy.close();
            return;
        }
        synchronized (this.f8408c) {
            try {
                interfaceC1414b0A = this.f8407b.size() >= this.f8406a ? a() : null;
                this.f8407b.addFirst((T) imageProxy);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f8409d == 0 || interfaceC1414b0A == null) {
            return;
        }
        InterfaceC1414b0 imageProxy2 = interfaceC1414b0A;
        int i11 = G.f37147j;
        Intrinsics.checkNotNullParameter(imageProxy2, "imageProxy");
        imageProxy2.close();
    }
}
