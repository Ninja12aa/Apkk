package com.bumptech.glide.load.engine.bitmap_recycle;

import a1.k;
import java.util.Queue;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
