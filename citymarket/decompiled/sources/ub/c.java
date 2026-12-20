package ub;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected final ArrayList f34536a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    protected boolean f34537b = false;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f34538c = false;

    public final void a(d dVar) {
        this.f34536a.add(dVar);
    }

    public final boolean b() {
        return this.f34538c;
    }

    public final boolean c() {
        return this.f34537b;
    }

    public final void d() {
        this.f34536a.clear();
        this.f34537b = false;
        this.f34538c = false;
    }

    public final void e(boolean z10) {
        this.f34538c = z10;
    }

    public final void f(b bVar) {
        for (int size = this.f34536a.size() - 1; size >= 0; size--) {
            ((d) this.f34536a.get(size)).i(bVar);
        }
    }

    public final void g(boolean z10) {
        this.f34537b = z10;
    }
}
