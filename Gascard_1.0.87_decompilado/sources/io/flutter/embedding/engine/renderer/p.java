package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.u;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final long f7802a;

    /* renamed from: b, reason: collision with root package name */
    public int f7803b;

    /* renamed from: c, reason: collision with root package name */
    public int f7804c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7805d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f7806e;

    /* renamed from: f, reason: collision with root package name */
    public final i f7807f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f7808g;

    /* renamed from: h, reason: collision with root package name */
    public final FlutterJNI f7809h;

    public p(long j, Handler handler, FlutterJNI flutterJNI, i iVar) {
        this.f7802a = j;
        this.f7808g = handler;
        this.f7809h = flutterJNI;
        this.f7807f = iVar;
    }

    public final void finalize() {
        try {
            if (this.f7805d) {
                return;
            }
            release();
            this.f7808g.post(new j(this.f7802a, this.f7809h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getForcedNewSurface() {
        this.f7806e = null;
        return getSurface();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f7804c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        Surface surface = this.f7806e;
        if (surface == null || !surface.isValid()) {
            this.f7806e = new Surface(this.f7807f.f7763b.surfaceTexture());
        }
        return this.f7806e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f7807f.f7763b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f7803b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final long id() {
        return this.f7802a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f7807f.release();
        this.f7806e.release();
        this.f7806e = null;
        this.f7805d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f7809h.markTextureFrameAvailable(this.f7802a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i6, int i7) {
        this.f7803b = i6;
        this.f7804c = i7;
        this.f7807f.f7763b.surfaceTexture().setDefaultBufferSize(i6, i7);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(u uVar) {
    }
}
