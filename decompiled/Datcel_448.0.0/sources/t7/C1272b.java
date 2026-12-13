package t7;

import C0.InterfaceC0028v;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.p;
import r7.h;
import r7.w;

/* renamed from: t7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1272b extends w implements p {

    /* renamed from: g, reason: collision with root package name */
    public boolean f16325g;

    @Override // r7.w
    public final h a(InterfaceC0028v interfaceC0028v, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer) {
        if (textureRegistry$SurfaceProducer == null) {
            throw new IllegalArgumentException("surfaceProducer cannot be null to create an ExoPlayerEventListener for TextureVideoPlayer.");
        }
        return new C1271a(interfaceC0028v, this.f15812b, textureRegistry$SurfaceProducer.handlesCropAndRotation());
    }

    @Override // r7.w
    public final void b() {
        super.b();
        this.f15813c.release();
    }
}
