package O6;

/* loaded from: classes.dex */
public final class K implements io.flutter.embedding.engine.renderer.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f5058a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M f5059b;

    public K(M m, Runnable runnable) {
        this.f5059b = m;
        this.f5058a = runnable;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        this.f5058a.run();
        io.flutter.embedding.engine.renderer.j jVar = this.f5059b.f5061b;
        if (jVar != null) {
            jVar.g(this);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
    }
}
