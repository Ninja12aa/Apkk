package v0;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c implements ResourceTranscoder {

    /* renamed from: a, reason: collision with root package name */
    private final BitmapPool f15294a;

    /* renamed from: b, reason: collision with root package name */
    private final ResourceTranscoder f15295b;

    /* renamed from: c, reason: collision with root package name */
    private final ResourceTranscoder f15296c;

    public c(BitmapPool bitmapPool, ResourceTranscoder resourceTranscoder, ResourceTranscoder resourceTranscoder2) {
        this.f15294a = bitmapPool;
        this.f15295b = resourceTranscoder;
        this.f15296c = resourceTranscoder2;
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource a(Resource resource, com.bumptech.glide.load.e eVar) {
        Drawable drawable = (Drawable) resource.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f15295b.a(com.bumptech.glide.load.resource.bitmap.f.f(((BitmapDrawable) drawable).getBitmap(), this.f15294a), eVar);
        }
        if (drawable instanceof com.bumptech.glide.load.resource.gif.c) {
            return this.f15296c.a(b(resource), eVar);
        }
        return null;
    }

    private static Resource b(Resource resource) {
        return resource;
    }
}
