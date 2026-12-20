package S;

import O.InterfaceC0963n;
import O.q0;
import androidx.camera.core.W;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: compiled from: CameraCaptureResultImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0963n f6670a;

    public c(InterfaceC0963n interfaceC0963n) {
        this.f6670a = interfaceC0963n;
    }

    @Override // androidx.camera.core.W
    public final q0 a() {
        return this.f6670a.a();
    }

    @Override // androidx.camera.core.W
    public final int b() {
        return 0;
    }

    @Override // androidx.camera.core.W
    public final int d() {
        return this.f6670a.d().toFlashState();
    }

    @Override // androidx.camera.core.W
    public final void e(ExifData.b bVar) {
        this.f6670a.e(bVar);
    }

    @Override // androidx.camera.core.W
    public final long getTimestamp() {
        return this.f6670a.getTimestamp();
    }
}
