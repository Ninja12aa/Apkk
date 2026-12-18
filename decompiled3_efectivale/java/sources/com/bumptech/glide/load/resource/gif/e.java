package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.load.engine.Initializable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e extends t0.e implements Initializable {
    public e(c cVar) {
        super(cVar);
    }

    @Override // t0.e, com.bumptech.glide.load.engine.Initializable
    public void a() {
        ((c) this.f14647b).e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
        ((c) this.f14647b).stop();
        ((c) this.f14647b).k();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return ((c) this.f14647b).i();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return c.class;
    }
}
