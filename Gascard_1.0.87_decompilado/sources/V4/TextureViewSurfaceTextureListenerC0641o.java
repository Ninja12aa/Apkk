package V4;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC0641o implements TextureView.SurfaceTextureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f4737a;

    public TextureViewSurfaceTextureListenerC0641o(p pVar) {
        this.f4737a = pVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i7) {
        p pVar = this.f4737a;
        pVar.f4738H = true;
        if (pVar.f4740M != null && !pVar.f4739L) {
            pVar.c();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        p pVar = this.f4737a;
        pVar.f4738H = false;
        io.flutter.embedding.engine.renderer.l lVar = pVar.f4740M;
        if (lVar != null && !pVar.f4739L) {
            if (lVar != null) {
                lVar.j();
                Surface surface = pVar.f4741Q;
                if (surface != null) {
                    surface.release();
                    pVar.f4741Q = null;
                }
            } else {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
        }
        Surface surface2 = pVar.f4741Q;
        if (surface2 != null) {
            surface2.release();
            pVar.f4741Q = null;
            return true;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i7) {
        p pVar = this.f4737a;
        io.flutter.embedding.engine.renderer.l lVar = pVar.f4740M;
        if (lVar != null && !pVar.f4739L) {
            if (lVar != null) {
                lVar.f7794a.onSurfaceChanged(i6, i7);
                return;
            }
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
