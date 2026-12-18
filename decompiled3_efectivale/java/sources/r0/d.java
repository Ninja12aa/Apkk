package r0;

import a1.j;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class d implements Resource {

    /* renamed from: b, reason: collision with root package name */
    protected final Object f14475b;

    public d(Object obj) {
        this.f14475b = j.e(obj);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int c() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return this.f14475b.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Object get() {
        return this.f14475b;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
    }
}
