package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class s implements Transformation {

    /* renamed from: b, reason: collision with root package name */
    private final Transformation f6569b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f6570c;

    public s(Transformation transformation, boolean z6) {
        this.f6569b = transformation;
        this.f6570c = z6;
    }

    private Resource d(Context context, Resource resource) {
        return a0.f(context.getResources(), resource);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        this.f6569b.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource b(Context context, Resource resource, int i6, int i7) {
        BitmapPool f6 = Glide.c(context).f();
        Drawable drawable = (Drawable) resource.get();
        Resource a7 = r.a(f6, drawable, i6, i7);
        if (a7 == null) {
            if (!this.f6570c) {
                return resource;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        Resource b7 = this.f6569b.b(context, a7, i6, i7);
        if (b7.equals(a7)) {
            b7.b();
            return resource;
        }
        return d(context, b7);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f6569b.equals(((s) obj).f6569b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f6569b.hashCode();
    }

    public Transformation c() {
        return this;
    }
}
