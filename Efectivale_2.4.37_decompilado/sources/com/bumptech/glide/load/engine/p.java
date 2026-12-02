package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p implements Key {

    /* renamed from: j, reason: collision with root package name */
    private static final a1.g f6349j = new a1.g(50);

    /* renamed from: b, reason: collision with root package name */
    private final ArrayPool f6350b;

    /* renamed from: c, reason: collision with root package name */
    private final Key f6351c;

    /* renamed from: d, reason: collision with root package name */
    private final Key f6352d;

    /* renamed from: e, reason: collision with root package name */
    private final int f6353e;

    /* renamed from: f, reason: collision with root package name */
    private final int f6354f;

    /* renamed from: g, reason: collision with root package name */
    private final Class f6355g;

    /* renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.load.e f6356h;

    /* renamed from: i, reason: collision with root package name */
    private final Transformation f6357i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(ArrayPool arrayPool, Key key, Key key2, int i6, int i7, Transformation transformation, Class cls, com.bumptech.glide.load.e eVar) {
        this.f6350b = arrayPool;
        this.f6351c = key;
        this.f6352d = key2;
        this.f6353e = i6;
        this.f6354f = i7;
        this.f6357i = transformation;
        this.f6355g = cls;
        this.f6356h = eVar;
    }

    private byte[] c() {
        a1.g gVar = f6349j;
        byte[] bArr = (byte[]) gVar.g(this.f6355g);
        if (bArr == null) {
            byte[] bytes = this.f6355g.getName().getBytes(Key.f5986a);
            gVar.k(this.f6355g, bytes);
            return bytes;
        }
        return bArr;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f6350b.c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f6353e).putInt(this.f6354f).array();
        this.f6352d.a(messageDigest);
        this.f6351c.a(messageDigest);
        messageDigest.update(bArr);
        Transformation transformation = this.f6357i;
        if (transformation != null) {
            transformation.a(messageDigest);
        }
        this.f6356h.a(messageDigest);
        messageDigest.update(c());
        this.f6350b.put(bArr);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f6354f == pVar.f6354f && this.f6353e == pVar.f6353e && a1.k.d(this.f6357i, pVar.f6357i) && this.f6355g.equals(pVar.f6355g) && this.f6351c.equals(pVar.f6351c) && this.f6352d.equals(pVar.f6352d) && this.f6356h.equals(pVar.f6356h)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int hashCode = (((((this.f6351c.hashCode() * 31) + this.f6352d.hashCode()) * 31) + this.f6353e) * 31) + this.f6354f;
        Transformation transformation = this.f6357i;
        if (transformation != null) {
            hashCode = (hashCode * 31) + transformation.hashCode();
        }
        return (((hashCode * 31) + this.f6355g.hashCode()) * 31) + this.f6356h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f6351c + ", signature=" + this.f6352d + ", width=" + this.f6353e + ", height=" + this.f6354f + ", decodedResourceClass=" + this.f6355g + ", transformation='" + this.f6357i + "', options=" + this.f6356h + '}';
    }
}
