package okio;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class p0 implements Source {

    /* renamed from: b, reason: collision with root package name */
    private final BufferedSource f14213b;

    /* renamed from: e, reason: collision with root package name */
    private final e f14214e;

    /* renamed from: f, reason: collision with root package name */
    private t0 f14215f;

    /* renamed from: g, reason: collision with root package name */
    private int f14216g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f14217h;

    /* renamed from: i, reason: collision with root package name */
    private long f14218i;

    public p0(BufferedSource bufferedSource) {
        int i6;
        s5.h.f(bufferedSource, "upstream");
        this.f14213b = bufferedSource;
        e a7 = bufferedSource.a();
        this.f14214e = a7;
        t0 t0Var = a7.f14163b;
        this.f14215f = t0Var;
        if (t0Var != null) {
            i6 = t0Var.f14244b;
        } else {
            i6 = -1;
        }
        this.f14216g = i6;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14217h = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (r3 == r4.f14244b) goto L15;
     */
    @Override // okio.Source
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(e eVar, long j6) {
        t0 t0Var;
        s5.h.f(eVar, "sink");
        if (j6 >= 0) {
            if (!this.f14217h) {
                t0 t0Var2 = this.f14215f;
                if (t0Var2 != null) {
                    t0 t0Var3 = this.f14214e.f14163b;
                    if (t0Var2 == t0Var3) {
                        int i6 = this.f14216g;
                        s5.h.c(t0Var3);
                    }
                    throw new IllegalStateException("Peek source is invalid because upstream source was used");
                }
                if (j6 == 0) {
                    return 0L;
                }
                if (!this.f14213b.request(this.f14218i + 1)) {
                    return -1L;
                }
                if (this.f14215f == null && (t0Var = this.f14214e.f14163b) != null) {
                    this.f14215f = t0Var;
                    s5.h.c(t0Var);
                    this.f14216g = t0Var.f14244b;
                }
                long min = Math.min(j6, this.f14214e.size() - this.f14218i);
                this.f14214e.y(eVar, this.f14218i, min);
                this.f14218i += min;
                return min;
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }

    @Override // okio.Source
    public w0 timeout() {
        return this.f14213b.timeout();
    }
}
