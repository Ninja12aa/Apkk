package q5;

/* loaded from: classes.dex */
public final class a implements m5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f11548a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final n f11549b = new n("kotlin.Boolean", o5.b.f11442b);

    @Override // m5.a
    public final Object deserialize(p5.b bVar) {
        return Boolean.valueOf(bVar.c());
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return f11549b;
    }

    @Override // m5.a
    public final void serialize(p5.c cVar, Object obj) {
        cVar.g(((Boolean) obj).booleanValue());
    }
}
