package V4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f4686a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f4687b;

    public L(N n6, Runnable runnable) {
        this.f4687b = n6;
        this.f4686a = runnable;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        this.f4686a.run();
        io.flutter.embedding.engine.renderer.l lVar = this.f4687b.f4689b;
        if (lVar != null) {
            lVar.g(this);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
    }
}
