package I3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements k {

    /* renamed from: a, reason: collision with root package name */
    public final l f1496a;

    /* renamed from: b, reason: collision with root package name */
    public final b3.j f1497b;

    public h(l lVar, b3.j jVar) {
        this.f1496a = lVar;
        this.f1497b = jVar;
    }

    @Override // I3.k
    public final boolean a(J3.a aVar) {
        if (aVar.f1570b == J3.c.REGISTERED && !this.f1496a.a(aVar)) {
            String str = aVar.f1571c;
            if (str != null) {
                this.f1497b.b(new a(aVar.f1573e, aVar.f1574f, str));
                return true;
            }
            throw new NullPointerException("Null token");
        }
        return false;
    }

    @Override // I3.k
    public final boolean b(Exception exc) {
        this.f1497b.c(exc);
        return true;
    }
}
