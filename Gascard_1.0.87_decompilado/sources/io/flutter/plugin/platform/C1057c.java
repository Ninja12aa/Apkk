package io.flutter.plugin.platform;

import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.view.TextureRegistry$ImageTextureEntry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.flutter.plugin.platform.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1057c implements k {

    /* renamed from: H, reason: collision with root package name */
    public TextureRegistry$ImageTextureEntry f7904H;

    /* renamed from: L, reason: collision with root package name */
    public ImageReader f7905L;

    /* renamed from: M, reason: collision with root package name */
    public int f7906M = 0;

    /* renamed from: Q, reason: collision with root package name */
    public int f7907Q = 0;

    /* renamed from: X, reason: collision with root package name */
    public final Handler f7908X = new Handler();

    /* renamed from: Y, reason: collision with root package name */
    public final C1056b f7909Y = new C1056b(this);

    public C1057c(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f7904H = textureRegistry$ImageTextureEntry;
            return;
        }
        throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
    }

    @Override // io.flutter.plugin.platform.k
    public final void c(int i6, int i7) {
        ImageReader newInstance;
        ImageReader imageReader = this.f7905L;
        if (imageReader != null && this.f7906M == i6 && this.f7907Q == i7) {
            return;
        }
        if (imageReader != null) {
            this.f7904H.pushImage(null);
            this.f7905L.close();
            this.f7905L = null;
        }
        this.f7906M = i6;
        this.f7907Q = i7;
        int i8 = Build.VERSION.SDK_INT;
        Handler handler = this.f7908X;
        C1056b c1056b = this.f7909Y;
        if (i8 >= 33) {
            ImageReader.Builder builder = new ImageReader.Builder(this.f7906M, this.f7907Q);
            builder.setMaxImages(4);
            builder.setImageFormat(34);
            builder.setUsage(256L);
            newInstance = builder.build();
            newInstance.setOnImageAvailableListener(c1056b, handler);
        } else if (i8 >= 29) {
            newInstance = ImageReader.newInstance(i6, i7, 34, 4, 256L);
            newInstance.setOnImageAvailableListener(c1056b, handler);
        } else {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f7905L = newInstance;
    }

    @Override // io.flutter.plugin.platform.k
    public final int getHeight() {
        return this.f7907Q;
    }

    @Override // io.flutter.plugin.platform.k
    public final long getId() {
        return this.f7904H.id();
    }

    @Override // io.flutter.plugin.platform.k
    public final Surface getSurface() {
        return this.f7905L.getSurface();
    }

    @Override // io.flutter.plugin.platform.k
    public final int getWidth() {
        return this.f7906M;
    }

    @Override // io.flutter.plugin.platform.k
    public final void release() {
        if (this.f7905L != null) {
            this.f7904H.pushImage(null);
            this.f7905L.close();
            this.f7905L = null;
        }
        this.f7904H = null;
    }
}
