package io.flutter.plugin.platform;

import android.media.ImageReader;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import io.flutter.view.TextureRegistry$ImageTextureEntry;

/* loaded from: classes.dex */
public final class c implements g {

    /* renamed from: a, reason: collision with root package name */
    public int f12775a;

    /* renamed from: b, reason: collision with root package name */
    public int f12776b;

    /* renamed from: c, reason: collision with root package name */
    public Object f12777c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12778d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f12779e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f12780f;

    public c(Bundle bundle) {
        this.f12777c = bundle.getString("positiveButton");
        this.f12778d = bundle.getString("negativeButton");
        this.f12779e = bundle.getString("rationaleMsg");
        this.f12775a = bundle.getInt("theme");
        this.f12776b = bundle.getInt("requestCode");
        this.f12780f = bundle.getStringArray("permissions");
    }

    @Override // io.flutter.plugin.platform.g
    public void a(int i9, int i10) {
        ImageReader newInstance;
        ImageReader imageReader = (ImageReader) this.f12778d;
        if (imageReader != null && this.f12775a == i9 && this.f12776b == i10) {
            return;
        }
        if (imageReader != null) {
            ((TextureRegistry$ImageTextureEntry) this.f12777c).pushImage(null);
            ((ImageReader) this.f12778d).close();
            this.f12778d = null;
        }
        this.f12775a = i9;
        this.f12776b = i10;
        int i11 = Build.VERSION.SDK_INT;
        Handler handler = (Handler) this.f12779e;
        C0834b c0834b = (C0834b) this.f12780f;
        if (i11 >= 33) {
            A6.g.q();
            ImageReader.Builder g2 = A6.g.g(this.f12775a, this.f12776b);
            g2.setMaxImages(4);
            g2.setImageFormat(34);
            g2.setUsage(256L);
            newInstance = g2.build();
            newInstance.setOnImageAvailableListener(c0834b, handler);
        } else {
            if (i11 < 29) {
                throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
            }
            newInstance = ImageReader.newInstance(i9, i10, 34, 4, 256L);
            newInstance.setOnImageAvailableListener(c0834b, handler);
        }
        this.f12778d = newInstance;
    }

    @Override // io.flutter.plugin.platform.g
    public long d() {
        return ((TextureRegistry$ImageTextureEntry) this.f12777c).id();
    }

    @Override // io.flutter.plugin.platform.g
    public int getHeight() {
        return this.f12776b;
    }

    @Override // io.flutter.plugin.platform.g
    public Surface getSurface() {
        return ((ImageReader) this.f12778d).getSurface();
    }

    @Override // io.flutter.plugin.platform.g
    public int getWidth() {
        return this.f12775a;
    }

    @Override // io.flutter.plugin.platform.g
    public void release() {
        if (((ImageReader) this.f12778d) != null) {
            ((TextureRegistry$ImageTextureEntry) this.f12777c).pushImage(null);
            ((ImageReader) this.f12778d).close();
            this.f12778d = null;
        }
        this.f12777c = null;
    }

    public c(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        this.f12775a = 0;
        this.f12776b = 0;
        this.f12779e = new Handler();
        this.f12780f = new C0834b(this);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f12777c = textureRegistry$ImageTextureEntry;
            return;
        }
        throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
    }
}
