package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.p;

/* loaded from: classes.dex */
public final class n implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final long f12702a;

    /* renamed from: b, reason: collision with root package name */
    public int f12703b;

    /* renamed from: c, reason: collision with root package name */
    public int f12704c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12705d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f12706e;

    /* renamed from: f, reason: collision with root package name */
    public final g f12707f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f12708g;

    /* renamed from: h, reason: collision with root package name */
    public final FlutterJNI f12709h;

    public n(long j9, Handler handler, FlutterJNI flutterJNI, g gVar) {
        this.f12702a = j9;
        this.f12708g = handler;
        this.f12709h = flutterJNI;
        this.f12707f = gVar;
    }

    public final void finalize() {
        try {
            if (this.f12705d) {
                return;
            }
            release();
            this.f12708g.post(new h(this.f12702a, this.f12709h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getForcedNewSurface() {
        this.f12706e = null;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f12704c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        Surface surface = this.f12706e;
        if (surface == null || !surface.isValid()) {
            this.f12706e = new Surface(this.f12707f.f12668b.surfaceTexture());
        }
        return this.f12706e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f12707f.f12668b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f12703b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final long id() {
        return this.f12702a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f12707f.release();
        this.f12706e.release();
        this.f12706e = null;
        this.f12705d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f12709h.markTextureFrameAvailable(this.f12702a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(p pVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i9, int i10) {
        this.f12703b = i9;
        this.f12704c = i10;
        this.f12707f.f12668b.surfaceTexture().setDefaultBufferSize(i9, i10);
    }
}
