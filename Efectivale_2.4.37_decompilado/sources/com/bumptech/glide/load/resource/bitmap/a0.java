package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a0 implements Resource, Initializable {

    /* renamed from: b, reason: collision with root package name */
    private final Resources f6528b;

    /* renamed from: e, reason: collision with root package name */
    private final Resource f6529e;

    private a0(Resources resources, Resource resource) {
        this.f6528b = (Resources) a1.j.e(resources);
        this.f6529e = (Resource) a1.j.e(resource);
    }

    public static Resource f(Resources resources, Resource resource) {
        if (resource == null) {
            return null;
        }
        return new a0(resources, resource);
    }

    @Override // com.bumptech.glide.load.engine.Initializable
    public void a() {
        Resource resource = this.f6529e;
        if (resource instanceof Initializable) {
            ((Initializable) resource).a();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
        this.f6529e.b();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f6529e.c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return BitmapDrawable.class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f6528b, (Bitmap) this.f6529e.get());
    }
}
