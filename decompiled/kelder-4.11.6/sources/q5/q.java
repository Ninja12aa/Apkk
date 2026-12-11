package q5;

/* loaded from: classes.dex */
public final class q implements m5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final q f11586a = new q();

    /* renamed from: b, reason: collision with root package name */
    public static final n f11587b = new n("kotlin.String", o5.b.f11446f);

    @Override // m5.a
    public final Object deserialize(p5.b bVar) {
        return bVar.f();
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return f11587b;
    }

    @Override // m5.a
    public final void serialize(p5.c cVar, Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.l.f(value, "value");
        cVar.j(value);
    }
}
