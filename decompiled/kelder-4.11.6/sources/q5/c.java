package q5;

/* loaded from: classes.dex */
public final class c implements m5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final c f11550a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final n f11551b = new n("kotlin.Double", o5.b.f11443c);

    @Override // m5.a
    public final Object deserialize(p5.b bVar) {
        return Double.valueOf(bVar.g());
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return f11551b;
    }

    @Override // m5.a
    public final void serialize(p5.c cVar, Object obj) {
        cVar.d(((Number) obj).doubleValue());
    }
}
