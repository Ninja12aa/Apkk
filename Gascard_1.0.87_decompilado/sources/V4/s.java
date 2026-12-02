package V4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.embedding.engine.renderer.l f4746a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.G f4747b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f4748c;

    public s(u uVar, io.flutter.embedding.engine.renderer.l lVar, androidx.lifecycle.G g6) {
        this.f4748c = uVar;
        this.f4746a = lVar;
        this.f4747b = g6;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        C0638l c0638l;
        this.f4746a.g(this);
        this.f4747b.run();
        u uVar = this.f4748c;
        if (!(uVar.f4753a0 instanceof C0638l) && (c0638l = uVar.f4752Q) != null) {
            c0638l.a();
            C0638l c0638l2 = uVar.f4752Q;
            if (c0638l2 != null) {
                c0638l2.f4724H.close();
                uVar.removeView(uVar.f4752Q);
                uVar.f4752Q = null;
            }
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a() {
    }
}
