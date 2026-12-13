package io.flutter.plugin.platform;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes.dex */
public final class w implements g {

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.g f12855a;

    /* renamed from: b, reason: collision with root package name */
    public SurfaceTexture f12856b;

    /* renamed from: c, reason: collision with root package name */
    public Surface f12857c;

    /* renamed from: d, reason: collision with root package name */
    public int f12858d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f12859e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12860f = false;

    public w(io.flutter.embedding.engine.renderer.g gVar) {
        v vVar = new v(this);
        this.f12855a = gVar;
        this.f12856b = gVar.f12668b.surfaceTexture();
        gVar.f12670d = vVar;
    }

    @Override // io.flutter.plugin.platform.g
    public final void a(int i9, int i10) {
        this.f12858d = i9;
        this.f12859e = i10;
        SurfaceTexture surfaceTexture = this.f12856b;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i9, i10);
        }
    }

    @Override // io.flutter.plugin.platform.g
    public final long d() {
        return this.f12855a.f12667a;
    }

    @Override // io.flutter.plugin.platform.g
    public final int getHeight() {
        return this.f12859e;
    }

    @Override // io.flutter.plugin.platform.g
    public final Surface getSurface() {
        boolean isReleased;
        Surface surface = this.f12857c;
        if (surface == null || this.f12860f) {
            if (surface != null) {
                surface.release();
                this.f12857c = null;
            }
            this.f12857c = new Surface(this.f12856b);
            this.f12860f = false;
        }
        SurfaceTexture surfaceTexture = this.f12856b;
        if (surfaceTexture != null) {
            isReleased = surfaceTexture.isReleased();
            if (!isReleased) {
                return this.f12857c;
            }
        }
        return null;
    }

    @Override // io.flutter.plugin.platform.g
    public final int getWidth() {
        return this.f12858d;
    }

    @Override // io.flutter.plugin.platform.g
    public final void release() {
        this.f12856b = null;
        Surface surface = this.f12857c;
        if (surface != null) {
            surface.release();
            this.f12857c = null;
        }
    }
}
