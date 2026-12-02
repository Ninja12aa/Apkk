package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements GifDecoder.BitmapProvider {

    /* renamed from: a, reason: collision with root package name */
    private final BitmapPool f6615a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayPool f6616b;

    public b(BitmapPool bitmapPool, ArrayPool arrayPool) {
        this.f6615a = bitmapPool;
        this.f6616b = arrayPool;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public Bitmap a(int i6, int i7, Bitmap.Config config) {
        return this.f6615a.e(i6, i7, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public int[] b(int i6) {
        ArrayPool arrayPool = this.f6616b;
        if (arrayPool == null) {
            return new int[i6];
        }
        return (int[]) arrayPool.d(i6, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void c(Bitmap bitmap) {
        this.f6615a.c(bitmap);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void d(byte[] bArr) {
        ArrayPool arrayPool = this.f6616b;
        if (arrayPool == null) {
            return;
        }
        arrayPool.put(bArr);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public byte[] e(int i6) {
        ArrayPool arrayPool = this.f6616b;
        if (arrayPool == null) {
            return new byte[i6];
        }
        return (byte[]) arrayPool.d(i6, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void f(int[] iArr) {
        ArrayPool arrayPool = this.f6616b;
        if (arrayPool == null) {
            return;
        }
        arrayPool.put(iArr);
    }
}
