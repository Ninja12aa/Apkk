package p234oc;

import androidx.camera.core.y0;
import io.flutter.view.TextureRegistry;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: MobileScanner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"dev/steenbakker/mobile_scanner/MobileScanner$createSurfaceProvider$1$1$1", "Lio/flutter/view/TextureRegistry$SurfaceProducer$Callback;", "onSurfaceAvailable", "", "onSurfaceCleanup", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class n implements TextureRegistry.SurfaceProducer.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f34075a;

    public n(y0 y0Var) {
        this.f34075a = y0Var;
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer.Callback
    public final void onSurfaceAvailable() {
    }

    @Override // io.flutter.view.TextureRegistry.SurfaceProducer.Callback
    public final void onSurfaceCleanup() {
        y0 y0Var = this.f34075a;
        y0Var.b();
        y0Var.f13986i.a(null);
    }
}
