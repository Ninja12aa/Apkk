package O6;

import android.content.Context;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;

/* loaded from: classes.dex */
public final class q extends TextureView implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5133a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5134b;

    /* renamed from: c, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f5135c;

    /* renamed from: d, reason: collision with root package name */
    public Surface f5136d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5137e;

    public q(Context context) {
        super(context, null);
        this.f5133a = false;
        this.f5134b = false;
        this.f5137e = false;
        setSurfaceTextureListener(new p(this));
        this.f5137e = B2.x.q(getContext());
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
        if (this.f5135c == null) {
            Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (getWindowToken() != null) {
            io.flutter.embedding.engine.renderer.j jVar = this.f5135c;
            if (jVar == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            jVar.j();
            Surface surface = this.f5136d;
            if (surface != null) {
                surface.release();
                this.f5136d = null;
            }
        }
        this.f5135c = null;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        if (this.f5135c == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f5133a) {
            e();
        }
        this.f5134b = false;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void c(io.flutter.embedding.engine.renderer.j jVar) {
        io.flutter.embedding.engine.renderer.j jVar2 = this.f5135c;
        if (jVar2 != null) {
            jVar2.j();
        }
        this.f5135c = jVar;
        b();
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void d() {
        if (this.f5135c == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f5134b = true;
        }
    }

    public final void e() {
        if (this.f5135c == null || getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface = this.f5136d;
        if (surface != null) {
            surface.release();
            this.f5136d = null;
        }
        Surface surface2 = new Surface(getSurfaceTexture());
        this.f5136d = surface2;
        io.flutter.embedding.engine.renderer.j jVar = this.f5135c;
        boolean z8 = this.f5134b;
        if (!z8) {
            jVar.j();
        }
        jVar.f12696c = surface2;
        FlutterJNI flutterJNI = jVar.f12694a;
        if (z8) {
            flutterJNI.onSurfaceWindowChanged(surface2);
        } else {
            flutterJNI.onSurfaceCreated(surface2);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.f5135c;
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        if (!this.f5137e) {
            super.onMeasure(i9, i10);
            return;
        }
        int mode = View.MeasureSpec.getMode(i9);
        setMeasuredDimension(Math.max(View.MeasureSpec.getSize(i9), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i10), View.MeasureSpec.getMode(i10) == 0 ? 1 : 0));
    }

    public void setRenderSurface(Surface surface) {
        this.f5136d = surface;
    }
}
