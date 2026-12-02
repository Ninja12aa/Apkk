package v0;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c implements ResourceTranscoder {

    /* renamed from: a, reason: collision with root package name */
    private final BitmapPool f15306a;

    /* renamed from: b, reason: collision with root package name */
    private final ResourceTranscoder f15307b;

    /* renamed from: c, reason: collision with root package name */
    private final ResourceTranscoder f15308c;

    public c(BitmapPool bitmapPool, ResourceTranscoder resourceTranscoder, ResourceTranscoder resourceTranscoder2) {
        this.f15306a = bitmapPool;
        this.f15307b = resourceTranscoder;
        this.f15308c = resourceTranscoder2;
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource a(Resource resource, com.bumptech.glide.load.e eVar) {
        Drawable drawable = (Drawable) resource.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f15307b.a(com.bumptech.glide.load.resource.bitmap.f.f(((BitmapDrawable) drawable).getBitmap(), this.f15306a), eVar);
        }
        if (drawable instanceof com.bumptech.glide.load.resource.gif.c) {
            return this.f15308c.a(b(resource), eVar);
        }
        return null;
    }

    private static Resource b(Resource resource) {
        return resource;
    }
}
