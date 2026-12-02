package com.bumptech.glide.manager;

import a1.k;
import com.bumptech.glide.request.target.Target;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
