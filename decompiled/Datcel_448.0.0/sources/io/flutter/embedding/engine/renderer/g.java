package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
import io.flutter.view.o;

/* loaded from: classes.dex */
public final class g implements TextureRegistry$SurfaceTextureEntry, o {

    /* renamed from: a, reason: collision with root package name */
    public final long f12667a;

    /* renamed from: b, reason: collision with root package name */
    public final SurfaceTextureWrapper f12668b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12669c;

    /* renamed from: d, reason: collision with root package name */
    public o f12670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f12671e;

    public g(j jVar, long j9, SurfaceTexture surfaceTexture) {
        this.f12671e = jVar;
        this.f12667a = j9;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new b(this, 1));
        this.f12668b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                g gVar = g.this;
                if (gVar.f12669c) {
                    return;
                }
                j jVar2 = gVar.f12671e;
                if (jVar2.f12694a.isAttached()) {
                    gVar.f12668b.markDirty();
                    jVar2.f12694a.scheduleFrame();
                }
            }
        }, new Handler());
    }

    public final void finalize() {
        try {
            if (this.f12669c) {
                return;
            }
            j jVar = this.f12671e;
            jVar.f12698e.post(new h(this.f12667a, jVar.f12694a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final long id() {
        return this.f12667a;
    }

    @Override // io.flutter.view.o
    public final void onTrimMemory(int i9) {
        o oVar = this.f12670d;
        if (oVar != null) {
            oVar.onTrimMemory(i9);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void release() {
        if (this.f12669c) {
            return;
        }
        this.f12668b.release();
        j jVar = this.f12671e;
        jVar.f12694a.unregisterTexture(this.f12667a);
        jVar.h(this);
        this.f12669c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(io.flutter.view.n nVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(o oVar) {
        this.f12670d = oVar;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f12668b.surfaceTexture();
    }
}
