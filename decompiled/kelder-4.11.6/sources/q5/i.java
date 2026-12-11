package q5;

/* loaded from: classes.dex */
public final class i implements m5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final i f11563a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final n f11564b = new n("kotlin.Long", o5.b.f11445e);

    @Override // m5.a
    public final Object deserialize(p5.b bVar) {
        return Long.valueOf(bVar.b());
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return f11564b;
    }

    @Override // m5.a
    public final void serialize(p5.c cVar, Object obj) {
        cVar.i(((Number) obj).longValue());
    }
}
