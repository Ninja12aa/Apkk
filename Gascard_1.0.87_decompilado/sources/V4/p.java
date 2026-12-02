package V4;

import O2.L5;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p extends TextureView implements io.flutter.embedding.engine.renderer.o {

    /* renamed from: H, reason: collision with root package name */
    public boolean f4738H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f4739L;

    /* renamed from: M, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f4740M;

    /* renamed from: Q, reason: collision with root package name */
    public Surface f4741Q;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f4742a0;

    public p(AbstractActivityC0630d abstractActivityC0630d) {
        super(abstractActivityC0630d, null);
        this.f4738H = false;
        this.f4739L = false;
        this.f4742a0 = false;
        setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC0641o(this));
        this.f4742a0 = L5.a(getContext());
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void a() {
        if (this.f4740M != null) {
            if (getWindowToken() != null) {
                io.flutter.embedding.engine.renderer.l lVar = this.f4740M;
                if (lVar != null) {
                    lVar.j();
                    Surface surface = this.f4741Q;
                    if (surface != null) {
                        surface.release();
                        this.f4741Q = null;
                    }
                } else {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
            }
            this.f4740M = null;
            return;
        }
        Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void b(io.flutter.embedding.engine.renderer.l lVar) {
        io.flutter.embedding.engine.renderer.l lVar2 = this.f4740M;
        if (lVar2 != null) {
            lVar2.j();
        }
        this.f4740M = lVar;
        resume();
    }

    public final void c() {
        if (this.f4740M != null && getSurfaceTexture() != null) {
            Surface surface = this.f4741Q;
            if (surface != null) {
                surface.release();
                this.f4741Q = null;
            }
            Surface surface2 = new Surface(getSurfaceTexture());
            this.f4741Q = surface2;
            io.flutter.embedding.engine.renderer.l lVar = this.f4740M;
            boolean z3 = this.f4739L;
            FlutterJNI flutterJNI = lVar.f7794a;
            if (!z3) {
                lVar.j();
            }
            lVar.f7796c = surface2;
            if (z3) {
                flutterJNI.onSurfaceWindowChanged(surface2);
                return;
            } else {
                flutterJNI.onSurfaceCreated(surface2);
                return;
            }
        }
        throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.f4740M;
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        if (this.f4742a0) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size2 = View.MeasureSpec.getSize(i7);
            int i9 = 0;
            if (mode2 == 0) {
                i8 = 1;
            } else {
                i8 = 0;
            }
            int max = Math.max(size2, i8);
            if (mode == 0) {
                i9 = 1;
            }
            setMeasuredDimension(Math.max(size, i9), max);
            return;
        }
        super.onMeasure(i6, i7);
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void pause() {
        if (this.f4740M == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f4739L = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void resume() {
        if (this.f4740M == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f4738H) {
            c();
        }
        this.f4739L = false;
    }

    public void setRenderSurface(Surface surface) {
        this.f4741Q = surface;
    }
}
