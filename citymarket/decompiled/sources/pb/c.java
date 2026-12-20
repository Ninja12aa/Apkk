package pb;

import java.util.Hashtable;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected final Hashtable f32746a = new Hashtable();

    /* renamed from: b, reason: collision with root package name */
    protected b f32747b;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f32748c;

    public void a() {
        this.f32746a.clear();
        this.f32747b = null;
        this.f32748c = false;
    }

    b b() {
        return this.f32747b;
    }

    public b c(jc.c cVar) {
        return (b) this.f32746a.get((i) cVar);
    }

    boolean d() {
        return this.f32748c;
    }

    public void e(b bVar) {
        this.f32746a.put((i) bVar.q0(), bVar);
    }

    void f(b bVar) {
        this.f32747b = bVar;
    }

    void g(boolean z10) {
        this.f32748c = z10;
    }
}
