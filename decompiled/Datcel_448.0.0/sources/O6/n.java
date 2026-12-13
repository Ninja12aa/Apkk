package O6;

import C0.InterfaceC0028v;
import android.view.Surface;
import android.view.SurfaceHolder;

/* loaded from: classes.dex */
public final class n implements SurfaceHolder.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5126b;

    public /* synthetic */ n(Object obj, int i9) {
        this.f5125a = i9;
        this.f5126b = obj;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i9, int i10, int i11) {
        switch (this.f5125a) {
            case 0:
                o oVar = (o) this.f5126b;
                io.flutter.embedding.engine.renderer.j jVar = oVar.f5129c;
                if (jVar == null || oVar.f5128b) {
                    return;
                }
                if (jVar == null) {
                    throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
                }
                jVar.f12694a.onSurfaceChanged(i10, i11);
                return;
            default:
                return;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        switch (this.f5125a) {
            case 0:
                o oVar = (o) this.f5126b;
                oVar.f5127a = true;
                if ((oVar.f5129c == null || oVar.f5128b) ? false : true) {
                    oVar.e();
                    break;
                }
                break;
            default:
                Surface surface = surfaceHolder.getSurface();
                Object obj = (InterfaceC0028v) this.f5126b;
                ((C0.L) obj).R(surface);
                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) obj;
                gVar.getClass();
                gVar.h(((C0.L) gVar).s(), 1L, false);
                break;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        switch (this.f5125a) {
            case 0:
                o oVar = (o) this.f5126b;
                boolean z8 = false;
                oVar.f5127a = false;
                io.flutter.embedding.engine.renderer.j jVar = oVar.f5129c;
                if (jVar != null && !oVar.f5128b) {
                    z8 = true;
                }
                if (z8) {
                    if (jVar == null) {
                        throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                    }
                    jVar.j();
                    return;
                }
                return;
            default:
                ((C0.L) ((InterfaceC0028v) this.f5126b)).R(null);
                return;
        }
    }

    private final void a(SurfaceHolder surfaceHolder, int i9, int i10, int i11) {
    }
}
