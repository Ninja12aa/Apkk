package kb;

/* loaded from: classes3.dex */
public final class v implements d0 {

    /* renamed from: a, reason: collision with root package name */
    private final f f30271a;

    /* renamed from: b, reason: collision with root package name */
    private y f30272b;

    /* renamed from: c, reason: collision with root package name */
    private int f30273c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f30274d;

    /* renamed from: e, reason: collision with root package name */
    private long f30275e;

    /* renamed from: f, reason: collision with root package name */
    private final h f30276f;

    public v(h hVar) {
        aa.k.f(hVar, "upstream");
        this.f30276f = hVar;
        f l10 = hVar.l();
        this.f30271a = l10;
        y yVar = l10.f30232a;
        this.f30272b = yVar;
        this.f30273c = yVar != null ? yVar.f30287b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (r5 == r6.f30287b) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    @Override // kb.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long G0(f fVar, long j10) {
        y yVar;
        aa.k.f(fVar, "sink");
        boolean z10 = false;
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (!(!this.f30274d)) {
            throw new IllegalStateException("closed".toString());
        }
        y yVar2 = this.f30272b;
        if (yVar2 != null) {
            y yVar3 = this.f30271a.f30232a;
            if (yVar2 == yVar3) {
                int i10 = this.f30273c;
                aa.k.c(yVar3);
            }
            if (z10) {
                throw new IllegalStateException("Peek source is invalid because upstream source was used".toString());
            }
            if (j10 == 0) {
                return 0L;
            }
            if (!this.f30276f.t0(this.f30275e + 1)) {
                return -1L;
            }
            if (this.f30272b == null && (yVar = this.f30271a.f30232a) != null) {
                this.f30272b = yVar;
                aa.k.c(yVar);
                this.f30273c = yVar.f30287b;
            }
            long min = Math.min(j10, this.f30271a.N() - this.f30275e);
            this.f30271a.e(fVar, this.f30275e, min);
            this.f30275e += min;
            return min;
        }
        z10 = true;
        if (z10) {
        }
    }

    @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30274d = true;
    }

    @Override // kb.d0
    public e0 m() {
        return this.f30276f.m();
    }
}
