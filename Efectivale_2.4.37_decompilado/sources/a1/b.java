package a1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
