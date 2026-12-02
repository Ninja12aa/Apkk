package c1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private final Integer f5692a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f5693b;

    /* renamed from: c, reason: collision with root package name */
    private final d f5694c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Integer num, Object obj, d dVar) {
        this.f5692a = num;
        if (obj != null) {
            this.f5693b = obj;
            if (dVar != null) {
                this.f5694c = dVar;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }

    @Override // c1.c
    public Integer a() {
        return this.f5692a;
    }

    @Override // c1.c
    public Object b() {
        return this.f5693b;
    }

    @Override // c1.c
    public d c() {
        return this.f5694c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            Integer num = this.f5692a;
            if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
                if (this.f5693b.equals(cVar.b()) && this.f5694c.equals(cVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        Integer num = this.f5692a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return ((((hashCode ^ 1000003) * 1000003) ^ this.f5693b.hashCode()) * 1000003) ^ this.f5694c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f5692a + ", payload=" + this.f5693b + ", priority=" + this.f5694c + "}";
    }
}
