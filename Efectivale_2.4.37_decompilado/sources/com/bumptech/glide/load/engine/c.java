package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Key f6170b;

    /* renamed from: c, reason: collision with root package name */
    private final Key f6171c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Key key, Key key2) {
        this.f6170b = key;
        this.f6171c = key2;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        this.f6170b.a(messageDigest);
        this.f6171c.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f6170b.equals(cVar.f6170b) && this.f6171c.equals(cVar.f6171c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return (this.f6170b.hashCode() * 31) + this.f6171c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f6170b + ", signature=" + this.f6171c + '}';
    }
}
