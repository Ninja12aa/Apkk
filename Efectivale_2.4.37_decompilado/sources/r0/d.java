package r0;

import a1.j;
import com.bumptech.glide.load.engine.Resource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d implements Resource {

    /* renamed from: b, reason: collision with root package name */
    protected final Object f14478b;

    public d(Object obj) {
        this.f14478b = j.e(obj);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int c() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return this.f14478b.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Object get() {
        return this.f14478b;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
    }
}
