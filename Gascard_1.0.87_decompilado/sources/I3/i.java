package I3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements k {

    /* renamed from: a, reason: collision with root package name */
    public final b3.j f1498a;

    public i(b3.j jVar) {
        this.f1498a = jVar;
    }

    @Override // I3.k
    public final boolean a(J3.a aVar) {
        J3.c cVar = aVar.f1570b;
        if (cVar == J3.c.UNREGISTERED || cVar == J3.c.REGISTERED || cVar == J3.c.REGISTER_ERROR) {
            this.f1498a.d(aVar.f1569a);
            return true;
        }
        return false;
    }

    @Override // I3.k
    public final boolean b(Exception exc) {
        return false;
    }
}
