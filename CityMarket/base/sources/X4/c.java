package X4;

/* JADX INFO: compiled from: AutoValue_SendRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f9380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U4.d<?> f9382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U4.h<?, byte[]> f9383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U4.c f9384e;

    /* JADX INFO: compiled from: AutoValue_SendRequest.java */
    public static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f9385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f9386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public U4.d<?> f9387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public U4.h<?, byte[]> f9388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public U4.c f9389e;
    }

    private c(n nVar, String str, U4.d<?> dVar, U4.h<?, byte[]> hVar, U4.c cVar) {
        this.f9380a = nVar;
        this.f9381b = str;
        this.f9382c = dVar;
        this.f9383d = hVar;
        this.f9384e = cVar;
    }

    @Override // X4.m
    public final U4.c a() {
        return this.f9384e;
    }

    @Override // X4.m
    public final U4.d<?> b() {
        return this.f9382c;
    }

    @Override // X4.m
    public final U4.h<?, byte[]> c() {
        return this.f9383d;
    }

    @Override // X4.m
    public final n d() {
        return this.f9380a;
    }

    @Override // X4.m
    public final String e() {
        return this.f9381b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f9380a.equals(mVar.d()) && this.f9381b.equals(mVar.e()) && this.f9382c.equals(mVar.b()) && this.f9383d.equals(mVar.c()) && this.f9384e.equals(mVar.a());
    }

    public final int hashCode() {
        return ((((((((this.f9380a.hashCode() ^ 1000003) * 1000003) ^ this.f9381b.hashCode()) * 1000003) ^ this.f9382c.hashCode()) * 1000003) ^ this.f9383d.hashCode()) * 1000003) ^ this.f9384e.hashCode();
    }

    public final String toString() {
        return "SendRequest{transportContext=" + this.f9380a + ", transportName=" + this.f9381b + ", event=" + this.f9382c + ", transformer=" + this.f9383d + ", encoding=" + this.f9384e + "}";
    }
}
