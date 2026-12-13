package O6;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* loaded from: classes.dex */
public final class p implements TextureView.SurfaceTextureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f5132a;

    public p(q qVar) {
        this.f5132a = qVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i9, int i10) {
        q qVar = this.f5132a;
        qVar.f5133a = true;
        if ((qVar.f5135c == null || qVar.f5134b) ? false : true) {
            qVar.e();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        q qVar = this.f5132a;
        boolean z8 = false;
        qVar.f5133a = false;
        io.flutter.embedding.engine.renderer.j jVar = qVar.f5135c;
        if (jVar != null && !qVar.f5134b) {
            z8 = true;
        }
        if (z8) {
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
            Surface surface = qVar.f5136d;
            if (surface != null) {
                surface.release();
                qVar.f5136d = null;
            }
        }
        Surface surface2 = qVar.f5136d;
        if (surface2 != null) {
            surface2.release();
            qVar.f5136d = null;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i9, int i10) {
        q qVar = this.f5132a;
        io.flutter.embedding.engine.renderer.j jVar = qVar.f5135c;
        if (jVar == null || qVar.f5134b) {
            return;
        }
        if (jVar == null) {
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
        jVar.f12694a.onSurfaceChanged(i9, i10);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
