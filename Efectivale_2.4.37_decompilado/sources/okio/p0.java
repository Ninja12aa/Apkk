package okio;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p0 implements Source {

    /* renamed from: b, reason: collision with root package name */
    private final BufferedSource f14216b;

    /* renamed from: e, reason: collision with root package name */
    private final e f14217e;

    /* renamed from: f, reason: collision with root package name */
    private t0 f14218f;

    /* renamed from: g, reason: collision with root package name */
    private int f14219g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f14220h;

    /* renamed from: i, reason: collision with root package name */
    private long f14221i;

    public p0(BufferedSource bufferedSource) {
        int i6;
        s5.h.f(bufferedSource, "upstream");
        this.f14216b = bufferedSource;
        e a7 = bufferedSource.a();
        this.f14217e = a7;
        t0 t0Var = a7.f14166b;
        this.f14218f = t0Var;
        if (t0Var != null) {
            i6 = t0Var.f14247b;
        } else {
            i6 = -1;
        }
        this.f14219g = i6;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14220h = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r3 == r4.f14247b) goto L15;
     */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(e eVar, long j6) {
        t0 t0Var;
        s5.h.f(eVar, "sink");
        if (j6 >= 0) {
            if (!this.f14220h) {
                t0 t0Var2 = this.f14218f;
                if (t0Var2 != null) {
                    t0 t0Var3 = this.f14217e.f14166b;
                    if (t0Var2 == t0Var3) {
                        int i6 = this.f14219g;
                        s5.h.c(t0Var3);
                    }
                    throw new IllegalStateException("Peek source is invalid because upstream source was used");
                }
                if (j6 == 0) {
                    return 0L;
                }
                if (!this.f14216b.request(this.f14221i + 1)) {
                    return -1L;
                }
                if (this.f14218f == null && (t0Var = this.f14217e.f14166b) != null) {
                    this.f14218f = t0Var;
                    s5.h.c(t0Var);
                    this.f14219g = t0Var.f14247b;
                }
                long min = Math.min(j6, this.f14217e.size() - this.f14221i);
                this.f14217e.y(eVar, this.f14221i, min);
                this.f14221i += min;
                return min;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }

    @Override // okio.Source
    public w0 timeout() {
        return this.f14216b.timeout();
    }
}
