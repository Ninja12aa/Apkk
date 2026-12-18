package a1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b extends k.a {

    /* renamed from: l, reason: collision with root package name */
    private int f30l;

    @Override // k.g, java.util.Map
    public void clear() {
        this.f30l = 0;
        super.clear();
    }

    @Override // k.g, java.util.Map
    public int hashCode() {
        if (this.f30l == 0) {
            this.f30l = super.hashCode();
        }
        return this.f30l;
    }

    @Override // k.g
    public void j(k.g gVar) {
        this.f30l = 0;
        super.j(gVar);
    }

    @Override // k.g
    public Object k(int i6) {
        this.f30l = 0;
        return super.k(i6);
    }

    @Override // k.g
    public Object l(int i6, Object obj) {
        this.f30l = 0;
        return super.l(i6, obj);
    }

    @Override // k.g, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f30l = 0;
        return super.put(obj, obj2);
    }
}
