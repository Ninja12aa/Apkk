package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.camera.core.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidImageReaderProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class C1415c implements O.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageReader f13600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13601b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13602c = true;

    public C1415c(ImageReader imageReader) {
        this.f13600a = imageReader;
    }

    @Override // O.S
    public final InterfaceC1414b0 acquireLatestImage() {
        Image imageAcquireLatestImage;
        synchronized (this.f13601b) {
            try {
                imageAcquireLatestImage = this.f13600a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (!"ImageReaderContext is not initialized".equals(e10.getMessage())) {
                    throw e10;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new C1411a(imageAcquireLatestImage);
        }
    }

    @Override // O.S
    public final int b() {
        int maxImages;
        synchronized (this.f13601b) {
            maxImages = this.f13600a.getMaxImages();
        }
        return maxImages;
    }

    @Override // O.S
    public final int c() {
        int imageFormat;
        synchronized (this.f13601b) {
            imageFormat = this.f13600a.getImageFormat();
        }
        return imageFormat;
    }

    @Override // O.S
    public final void close() {
        synchronized (this.f13601b) {
            this.f13600a.close();
        }
    }

    @Override // O.S
    public final void d() {
        synchronized (this.f13601b) {
            this.f13602c = true;
            this.f13600a.setOnImageAvailableListener(null, null);
        }
    }

    @Override // O.S
    public final void e(final O.S.a aVar, final Executor executor) {
        Handler handler;
        synchronized (this.f13601b) {
            this.f13602c = false;
            ImageReader.OnImageAvailableListener onImageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: androidx.camera.core.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    C1415c c1415c = this.f13597a;
                    Executor executor2 = executor;
                    O.S.a aVar2 = aVar;
                    synchronized (c1415c.f13601b) {
                        try {
                            if (!c1415c.f13602c) {
                                executor2.execute(new A3.f(19, c1415c, aVar2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            };
            ImageReader imageReader = this.f13600a;
            if (Q.m.f6096a != null) {
                handler = Q.m.f6096a;
            } else {
                synchronized (Q.m.class) {
                    try {
                        if (Q.m.f6096a == null) {
                            Q.m.f6096a = A0.g.a(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                handler = Q.m.f6096a;
            }
            imageReader.setOnImageAvailableListener(onImageAvailableListener, handler);
        }
    }

    @Override // O.S
    public final InterfaceC1414b0 f() {
        Image imageAcquireNextImage;
        synchronized (this.f13601b) {
            try {
                imageAcquireNextImage = this.f13600a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (!"ImageReaderContext is not initialized".equals(e10.getMessage())) {
                    throw e10;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new C1411a(imageAcquireNextImage);
        }
    }

    @Override // O.S
    public final int getHeight() {
        int height;
        synchronized (this.f13601b) {
            height = this.f13600a.getHeight();
        }
        return height;
    }

    @Override // O.S
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.f13601b) {
            surface = this.f13600a.getSurface();
        }
        return surface;
    }

    @Override // O.S
    public final int getWidth() {
        int width;
        synchronized (this.f13601b) {
            width = this.f13600a.getWidth();
        }
        return width;
    }
}
