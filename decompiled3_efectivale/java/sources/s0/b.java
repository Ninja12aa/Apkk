package s0;

import a1.j;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b implements Resource {

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f14551b;

    public b(byte[] bArr) {
        this.f14551b = (byte[]) j.e(bArr);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.f14551b;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f14551b.length;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
    }
}
