package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class i implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Object f6310b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6311c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6312d;

    /* renamed from: e, reason: collision with root package name */
    private final Class f6313e;

    /* renamed from: f, reason: collision with root package name */
    private final Class f6314f;

    /* renamed from: g, reason: collision with root package name */
    private final Key f6315g;

    /* renamed from: h, reason: collision with root package name */
    private final Map f6316h;

    /* renamed from: i, reason: collision with root package name */
    private final com.bumptech.glide.load.e f6317i;

    /* renamed from: j, reason: collision with root package name */
    private int f6318j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(Object obj, Key key, int i6, int i7, Map map, Class cls, Class cls2, com.bumptech.glide.load.e eVar) {
        this.f6310b = a1.j.e(obj);
        this.f6315g = (Key) a1.j.f(key, "Signature must not be null");
        this.f6311c = i6;
        this.f6312d = i7;
        this.f6316h = (Map) a1.j.e(map);
        this.f6313e = (Class) a1.j.f(cls, "Resource class must not be null");
        this.f6314f = (Class) a1.j.f(cls2, "Transcode class must not be null");
        this.f6317i = (com.bumptech.glide.load.e) a1.j.e(eVar);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f6310b.equals(iVar.f6310b) && this.f6315g.equals(iVar.f6315g) && this.f6312d == iVar.f6312d && this.f6311c == iVar.f6311c && this.f6316h.equals(iVar.f6316h) && this.f6313e.equals(iVar.f6313e) && this.f6314f.equals(iVar.f6314f) && this.f6317i.equals(iVar.f6317i)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f6318j == 0) {
            int hashCode = this.f6310b.hashCode();
            this.f6318j = hashCode;
            int hashCode2 = (((((hashCode * 31) + this.f6315g.hashCode()) * 31) + this.f6311c) * 31) + this.f6312d;
            this.f6318j = hashCode2;
            int hashCode3 = (hashCode2 * 31) + this.f6316h.hashCode();
            this.f6318j = hashCode3;
            int hashCode4 = (hashCode3 * 31) + this.f6313e.hashCode();
            this.f6318j = hashCode4;
            int hashCode5 = (hashCode4 * 31) + this.f6314f.hashCode();
            this.f6318j = hashCode5;
            this.f6318j = (hashCode5 * 31) + this.f6317i.hashCode();
        }
        return this.f6318j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f6310b + ", width=" + this.f6311c + ", height=" + this.f6312d + ", resourceClass=" + this.f6313e + ", transcodeClass=" + this.f6314f + ", signature=" + this.f6315g + ", hashCode=" + this.f6318j + ", transformations=" + this.f6316h + ", options=" + this.f6317i + '}';
    }
}
