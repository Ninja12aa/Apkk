package Z;

/* JADX INFO: compiled from: ResolutionSelector.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z.a f10138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10140c;

    /* JADX INFO: compiled from: ResolutionSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Z.a f10141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f10142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10143c;

        public a() {
            this.f10141a = Z.a.f10135c;
            this.f10142b = null;
            this.f10143c = 0;
        }

        private a(c cVar) {
            this.f10141a = Z.a.f10135c;
            this.f10142b = null;
            this.f10143c = 0;
            this.f10141a = cVar.f10138a;
            this.f10142b = cVar.f10139b;
            this.f10143c = cVar.f10140c;
        }

        public static a b(c cVar) {
            return new a(cVar);
        }

        public final c a() {
            return new c(this.f10141a, this.f10142b, null, this.f10143c);
        }
    }

    public c(Z.a aVar, d dVar, b bVar, int i10) {
        this.f10138a = aVar;
        this.f10139b = dVar;
        this.f10140c = i10;
    }
}
