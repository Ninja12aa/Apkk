package com.bumptech.glide.load;

import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final k.a f6051b = new a1.b();

    private static void f(Option option, Object obj, MessageDigest messageDigest) {
        option.g(obj, messageDigest);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        for (int i6 = 0; i6 < this.f6051b.size(); i6++) {
            f((Option) this.f6051b.i(i6), this.f6051b.m(i6), messageDigest);
        }
    }

    public Object c(Option option) {
        if (this.f6051b.containsKey(option)) {
            return this.f6051b.get(option);
        }
        return option.c();
    }

    public void d(e eVar) {
        this.f6051b.j(eVar.f6051b);
    }

    public e e(Option option, Object obj) {
        this.f6051b.put(option, obj);
        return this;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f6051b.equals(((e) obj).f6051b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f6051b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f6051b + '}';
    }
}
