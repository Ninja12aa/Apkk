package q5;

/* loaded from: classes.dex */
public final class f implements m5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final f f11557a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final n f11558b = new n("kotlin.Int", o5.b.f11444d);

    @Override // m5.a
    public final Object deserialize(p5.b bVar) {
        return Integer.valueOf(bVar.e());
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return f11558b;
    }

    @Override // m5.a
    public final void serialize(p5.c cVar, Object obj) {
        cVar.h(((Number) obj).intValue());
    }
}
