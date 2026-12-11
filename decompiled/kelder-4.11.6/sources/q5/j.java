package q5;

/* loaded from: classes.dex */
public final class j implements m5.a {

    /* renamed from: a, reason: collision with root package name */
    public final m5.a f11565a;

    /* renamed from: b, reason: collision with root package name */
    public final o f11566b;

    public j(m5.a serializer) {
        kotlin.jvm.internal.l.f(serializer, "serializer");
        this.f11565a = serializer;
        this.f11566b = new o(serializer.getDescriptor());
    }

    @Override // m5.a
    public final Object deserialize(p5.b bVar) {
        if (bVar.d()) {
            return bVar.h(this.f11565a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && j.class == obj.getClass() && kotlin.jvm.internal.l.a(this.f11565a, ((j) obj).f11565a);
    }

    @Override // m5.a
    public final o5.d getDescriptor() {
        return this.f11566b;
    }

    public final int hashCode() {
        return this.f11565a.hashCode();
    }

    @Override // m5.a
    public final void serialize(p5.c cVar, Object obj) {
        if (obj != null) {
            cVar.e(this.f11565a, obj);
        } else {
            cVar.c();
        }
    }
}
