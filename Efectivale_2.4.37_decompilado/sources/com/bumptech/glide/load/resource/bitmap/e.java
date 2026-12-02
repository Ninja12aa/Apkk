package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements ResourceDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final BitmapPool f6544a = new com.bumptech.glide.load.engine.bitmap_recycle.b();

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object obj, com.bumptech.glide.load.e eVar) {
        return d(d.a(obj), eVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object obj, int i6, int i7, com.bumptech.glide.load.e eVar) {
        return c(d.a(obj), i6, i7, eVar);
    }

    public Resource c(ImageDecoder.Source source, int i6, int i7, com.bumptech.glide.load.e eVar) {
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new r0.c(i6, i7, eVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            decodeBitmap.getWidth();
            decodeBitmap.getHeight();
        }
        return new f(decodeBitmap, this.f6544a);
    }

    public boolean d(ImageDecoder.Source source, com.bumptech.glide.load.e eVar) {
        return true;
    }
}
