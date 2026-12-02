package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.load.engine.Initializable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends t0.e implements Initializable {
    public e(c cVar) {
        super(cVar);
    }

    @Override // t0.e, com.bumptech.glide.load.engine.Initializable
    public void a() {
        ((c) this.f14649b).e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public void b() {
        ((c) this.f14649b).stop();
        ((c) this.f14649b).k();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return ((c) this.f14649b).i();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return c.class;
    }
}
