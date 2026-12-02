package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
import io.flutter.view.r;
import io.flutter.view.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements TextureRegistry$SurfaceTextureEntry, s {

    /* renamed from: a, reason: collision with root package name */
    public final long f7762a;

    /* renamed from: b, reason: collision with root package name */
    public final SurfaceTextureWrapper f7763b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7764c;

    /* renamed from: d, reason: collision with root package name */
    public s f7765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f7766e;

    public i(l lVar, long j, SurfaceTexture surfaceTexture) {
        this.f7766e = lVar;
        this.f7762a = j;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new d(this, 1));
        this.f7763b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                i iVar = i.this;
                FlutterJNI flutterJNI = iVar.f7766e.f7794a;
                if (!iVar.f7764c && flutterJNI.isAttached()) {
                    iVar.f7763b.markDirty();
                    flutterJNI.scheduleFrame();
                }
            }
        }, new Handler());
    }

    public final void finalize() {
        try {
            if (this.f7764c) {
                return;
            }
            l lVar = this.f7766e;
            lVar.f7798e.post(new j(this.f7762a, lVar.f7794a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final long id() {
        return this.f7762a;
    }

    @Override // io.flutter.view.s
    public final void onTrimMemory(int i6) {
        s sVar = this.f7765d;
        if (sVar != null) {
            sVar.onTrimMemory(i6);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void release() {
        if (this.f7764c) {
            return;
        }
        this.f7763b.release();
        long j = this.f7762a;
        l lVar = this.f7766e;
        lVar.f7794a.unregisterTexture(j);
        lVar.h(this);
        this.f7764c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(s sVar) {
        this.f7765d = sVar;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f7763b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(r rVar) {
    }
}
