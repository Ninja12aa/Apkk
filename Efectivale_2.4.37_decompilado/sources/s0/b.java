package s0;

import a1.j;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements Resource {

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f14553b;

    public b(byte[] bArr) {
        this.f14553b = (byte[]) j.e(bArr);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f14553b;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f14553b.length;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
    }
}
