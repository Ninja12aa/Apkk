package com.bumptech.glide.load.engine.bitmap_recycle;

import a1.k;
import java.util.Queue;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final Queue f6142a = k.f(20);

    abstract Poolable a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public Poolable b() {
        Poolable poolable = (Poolable) this.f6142a.poll();
        if (poolable == null) {
            return a();
        }
        return poolable;
    }

    public void c(Poolable poolable) {
        if (this.f6142a.size() < 20) {
            this.f6142a.offer(poolable);
        }
    }
}
