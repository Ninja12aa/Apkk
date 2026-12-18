package com.bumptech.glide.manager;

import a1.k;
import com.bumptech.glide.request.target.Target;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class j implements LifecycleListener {

    /* renamed from: b, reason: collision with root package name */
    private final Set f6688b = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void b() {
        Iterator it = k.j(this.f6688b).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).b();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void f() {
        Iterator it = k.j(this.f6688b).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).f();
        }
    }

    public void k() {
        this.f6688b.clear();
    }

    public List l() {
        return k.j(this.f6688b);
    }

    public void m(Target target) {
        this.f6688b.add(target);
    }

    public void n(Target target) {
        this.f6688b.remove(target);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
        Iterator it = k.j(this.f6688b).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).onDestroy();
        }
    }
}
