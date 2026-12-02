package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C implements k {

    /* renamed from: H, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.i f7883H;

    /* renamed from: L, reason: collision with root package name */
    public SurfaceTexture f7884L;

    /* renamed from: M, reason: collision with root package name */
    public Surface f7885M;

    /* renamed from: Q, reason: collision with root package name */
    public int f7886Q = 0;

    /* renamed from: X, reason: collision with root package name */
    public int f7887X = 0;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f7888Y = false;

    public C(io.flutter.embedding.engine.renderer.i iVar) {
        B b6 = new B(this);
        this.f7883H = iVar;
        this.f7884L = iVar.f7763b.surfaceTexture();
        iVar.f7765d = b6;
    }

    @Override // io.flutter.plugin.platform.k
    public final void c(int i6, int i7) {
        this.f7886Q = i6;
        this.f7887X = i7;
        SurfaceTexture surfaceTexture = this.f7884L;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i6, i7);
        }
    }

    @Override // io.flutter.plugin.platform.k
    public final int getHeight() {
        return this.f7887X;
    }

    @Override // io.flutter.plugin.platform.k
    public final long getId() {
        return this.f7883H.f7762a;
    }

    @Override // io.flutter.plugin.platform.k
    public final Surface getSurface() {
        Surface surface = this.f7885M;
        if (surface == null || this.f7888Y) {
            if (surface != null) {
                surface.release();
                this.f7885M = null;
            }
            this.f7885M = new Surface(this.f7884L);
            this.f7888Y = false;
        }
        SurfaceTexture surfaceTexture = this.f7884L;
        if (surfaceTexture == null || surfaceTexture.isReleased()) {
            return null;
        }
        return this.f7885M;
    }

    @Override // io.flutter.plugin.platform.k
    public final int getWidth() {
        return this.f7886Q;
    }

    @Override // io.flutter.plugin.platform.k
    public final void release() {
        this.f7884L = null;
        Surface surface = this.f7885M;
        if (surface != null) {
            surface.release();
            this.f7885M = null;
        }
    }
}
