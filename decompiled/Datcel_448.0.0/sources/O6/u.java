package O6;

/* loaded from: classes.dex */
public final class u implements io.flutter.embedding.engine.renderer.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ io.flutter.embedding.engine.renderer.j f5143a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.timepicker.e f5144b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f5145c;

    public u(v vVar, io.flutter.embedding.engine.renderer.j jVar, com.google.android.material.timepicker.e eVar) {
        this.f5145c = vVar;
        this.f5143a = jVar;
        this.f5144b = eVar;
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void b() {
        C0212m c0212m;
        this.f5143a.g(this);
        this.f5144b.run();
        v vVar = this.f5145c;
        if ((vVar.f5166f instanceof C0212m) || (c0212m = vVar.f5165e) == null) {
            return;
        }
        c0212m.a();
        C0212m c0212m2 = vVar.f5165e;
        if (c0212m2 != null) {
            c0212m2.f5118a.close();
            vVar.removeView(vVar.f5165e);
            vVar.f5165e = null;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.k
    public final void a() {
    }
}
