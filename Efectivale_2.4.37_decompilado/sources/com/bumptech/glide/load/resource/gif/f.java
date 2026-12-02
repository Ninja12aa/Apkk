package com.bumptech.glide.load.resource.gif;

import a1.j;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f implements Transformation {

    /* renamed from: b, reason: collision with root package name */
    private final Transformation f6629b;

    public f(Transformation transformation) {
        this.f6629b = (Transformation) j.e(transformation);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        this.f6629b.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource b(Context context, Resource resource, int i6, int i7) {
        c cVar = (c) resource.get();
        Resource fVar = new com.bumptech.glide.load.resource.bitmap.f(cVar.e(), Glide.c(context).f());
        Resource b7 = this.f6629b.b(context, fVar, i6, i7);
        if (!fVar.equals(b7)) {
            fVar.b();
        }
        cVar.m(this.f6629b, (Bitmap) b7.get());
        return resource;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f6629b.equals(((f) obj).f6629b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f6629b.hashCode();
    }
}
