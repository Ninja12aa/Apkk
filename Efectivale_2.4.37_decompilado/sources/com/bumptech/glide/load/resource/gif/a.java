package com.bumptech.glide.load.resource.gif;

import a1.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements ResourceDecoder {

    /* renamed from: f, reason: collision with root package name */
    private static final C0081a f6607f = new C0081a();

    /* renamed from: g, reason: collision with root package name */
    private static final b f6608g = new b();

    /* renamed from: a, reason: collision with root package name */
    private final Context f6609a;

    /* renamed from: b, reason: collision with root package name */
    private final List f6610b;

    /* renamed from: c, reason: collision with root package name */
    private final b f6611c;

    /* renamed from: d, reason: collision with root package name */
    private final C0081a f6612d;

    /* renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.resource.gif.b f6613e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.bumptech.glide.load.resource.gif.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0081a {
        C0081a() {
        }

        GifDecoder a(GifDecoder.BitmapProvider bitmapProvider, com.bumptech.glide.gifdecoder.b bVar, ByteBuffer byteBuffer, int i6) {
            return new com.bumptech.glide.gifdecoder.d(bitmapProvider, bVar, byteBuffer, i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Queue f6614a = k.f(0);

        b() {
        }

        synchronized com.bumptech.glide.gifdecoder.c a(ByteBuffer byteBuffer) {
            com.bumptech.glide.gifdecoder.c cVar;
            try {
                cVar = (com.bumptech.glide.gifdecoder.c) this.f6614a.poll();
                if (cVar == null) {
                    cVar = new com.bumptech.glide.gifdecoder.c();
                }
            } catch (Throwable th) {
                throw th;
            }
            return cVar.p(byteBuffer);
        }

        synchronized void b(com.bumptech.glide.gifdecoder.c cVar) {
            cVar.a();
            this.f6614a.offer(cVar);
        }
    }

    public a(Context context, List list, BitmapPool bitmapPool, ArrayPool arrayPool) {
        this(context, list, bitmapPool, arrayPool, f6608g, f6607f);
    }

    private e c(ByteBuffer byteBuffer, int i6, int i7, com.bumptech.glide.gifdecoder.c cVar, com.bumptech.glide.load.e eVar) {
        Bitmap.Config config;
        long b7 = a1.f.b();
        try {
            com.bumptech.glide.gifdecoder.b c7 = cVar.c();
            if (c7.b() > 0 && c7.c() == 0) {
                if (eVar.c(h.f6631a) == com.bumptech.glide.load.b.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                GifDecoder a7 = this.f6612d.a(this.f6613e, c7, byteBuffer, e(c7, i6, i7));
                a7.e(config);
                a7.b();
                Bitmap a8 = a7.a();
                if (a8 == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        a1.f.a(b7);
                    }
                    return null;
                }
                e eVar2 = new e(new c(this.f6609a, a7, r0.e.c(), i6, i7, a8));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    a1.f.a(b7);
                }
                return eVar2;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                a1.f.a(b7);
            }
            return null;
        } finally {
        }
    }

    private static int e(com.bumptech.glide.gifdecoder.b bVar, int i6, int i7) {
        int highestOneBit;
        int min = Math.min(bVar.a() / i7, bVar.d() / i6);
        if (min == 0) {
            highestOneBit = 0;
        } else {
            highestOneBit = Integer.highestOneBit(min);
        }
        int max = Math.max(1, highestOneBit);
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            bVar.d();
            bVar.a();
        }
        return max;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public e b(ByteBuffer byteBuffer, int i6, int i7, com.bumptech.glide.load.e eVar) {
        com.bumptech.glide.gifdecoder.c a7 = this.f6611c.a(byteBuffer);
        try {
            return c(byteBuffer, i6, i7, a7, eVar);
        } finally {
            this.f6611c.b(a7);
        }
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, com.bumptech.glide.load.e eVar) {
        if (!((Boolean) eVar.c(h.f6632b)).booleanValue() && ImageHeaderParserUtils.g(this.f6610b, byteBuffer) == ImageHeaderParser.ImageType.GIF) {
            return true;
        }
        return false;
    }

    a(Context context, List list, BitmapPool bitmapPool, ArrayPool arrayPool, b bVar, C0081a c0081a) {
        this.f6609a = context.getApplicationContext();
        this.f6610b = list;
        this.f6612d = c0081a;
        this.f6613e = new com.bumptech.glide.load.resource.gif.b(bitmapPool, arrayPool);
        this.f6611c = bVar;
    }
}
