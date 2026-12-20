package io.fotoapparat.view;

import aa.k;
import aa.l;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView;
import android.widget.FrameLayout;
import h8.c;
import java.util.concurrent.CountDownLatch;
import m8.f;
import m8.g;
import n9.u;
import x8.e;

/* loaded from: classes3.dex */
public final class CameraView extends FrameLayout implements x8.a {

    /* renamed from: a, reason: collision with root package name */
    private final CountDownLatch f29477a;

    /* renamed from: b, reason: collision with root package name */
    private final TextureView f29478b;

    /* renamed from: c, reason: collision with root package name */
    private f f29479c;

    /* renamed from: d, reason: collision with root package name */
    private g f29480d;

    /* renamed from: e, reason: collision with root package name */
    private SurfaceTexture f29481e;

    static final class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f29483b;

        a(f fVar) {
            this.f29483b = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CameraView.this.f29479c = this.f29483b;
            CameraView.this.requestLayout();
        }
    }

    static final class b extends l implements z9.l {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ TextureView f29485c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(TextureView textureView) {
            super(1);
            this.f29485c = textureView;
        }

        public final void a(SurfaceTexture surfaceTexture) {
            k.g(surfaceTexture, "receiver$0");
            CameraView.this.f29481e = surfaceTexture;
            CameraView.this.f29477a.countDown();
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a((SurfaceTexture) obj);
            return u.f31761a;
        }
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    private final SurfaceTexture d(TextureView textureView) {
        SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
        if (surfaceTexture != null) {
            return surfaceTexture;
        }
        textureView.setSurfaceTextureListener(new x8.g(new b(textureView)));
        return null;
    }

    private final e.a getPreviewAfterLatch() {
        e.a a10;
        this.f29477a.await();
        SurfaceTexture surfaceTexture = this.f29481e;
        if (surfaceTexture == null || (a10 = x8.f.a(surfaceTexture)) == null) {
            throw new c();
        }
        return a10;
    }

    @Override // x8.a
    public e getPreview() {
        e.a a10;
        SurfaceTexture surfaceTexture = this.f29481e;
        return (surfaceTexture == null || (a10 = x8.f.a(surfaceTexture)) == null) ? getPreviewAfterLatch() : a10;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f29477a.countDown();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        f fVar;
        if (isInEditMode() || (fVar = this.f29479c) == null || this.f29480d == null) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        if (fVar == null) {
            k.s("previewResolution");
        }
        g gVar = this.f29480d;
        if (gVar == null) {
            k.s("scaleType");
        }
        x8.c.e(this, fVar, gVar);
    }

    @Override // x8.a
    public void setPreviewResolution(f fVar) {
        k.g(fVar, "resolution");
        post(new a(fVar));
    }

    @Override // x8.a
    public void setScaleType(g gVar) {
        k.g(gVar, "scaleType");
        this.f29480d = gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        k.g(context, "context");
        this.f29477a = new CountDownLatch(1);
        TextureView textureView = new TextureView(context);
        this.f29478b = textureView;
        this.f29481e = d(textureView);
        addView(textureView);
    }

    public /* synthetic */ CameraView(Context context, AttributeSet attributeSet, int i10, int i11, aa.g gVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
