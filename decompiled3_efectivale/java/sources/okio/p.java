package okio;

import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class p implements Sink {

    /* renamed from: b, reason: collision with root package name */
    private final r0 f14208b;

    /* renamed from: e, reason: collision with root package name */
    private final Deflater f14209e;

    /* renamed from: f, reason: collision with root package name */
    private final g f14210f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14211g;

    /* renamed from: h, reason: collision with root package name */
    private final CRC32 f14212h;

    public p(Sink sink) {
        s5.h.f(sink, "sink");
        r0 r0Var = new r0(sink);
        this.f14208b = r0Var;
        Deflater deflater = new Deflater(c6.u.b(), true);
        this.f14209e = deflater;
        this.f14210f = new g((BufferedSink) r0Var, deflater);
        this.f14212h = new CRC32();
        e eVar = r0Var.f14230e;
        eVar.writeShort(8075);
        eVar.writeByte(8);
        eVar.writeByte(0);
        eVar.writeInt(0);
        eVar.writeByte(0);
        eVar.writeByte(0);
    }

    private final void b(e eVar, long j6) {
        t0 t0Var = eVar.f14163b;
        s5.h.c(t0Var);
        while (j6 > 0) {
            int min = (int) Math.min(j6, t0Var.f14245c - t0Var.f14244b);
            this.f14212h.update(t0Var.f14243a, t0Var.f14244b, min);
            j6 -= min;
            t0Var = t0Var.f14248f;
            s5.h.c(t0Var);
        }
    }

    private final void c() {
        this.f14208b.b((int) this.f14212h.getValue());
        this.f14208b.b((int) this.f14209e.getBytesRead());
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f14211g) {
            try {
                this.f14210f.c();
                c();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f14209e.end();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            try {
                this.f14208b.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.f14211g = true;
            if (th == null) {
            } else {
                throw th;
            }
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
        this.f14210f.flush();
    }

    @Override // okio.Sink
    public w0 timeout() {
        return this.f14208b.timeout();
    }

    @Override // okio.Sink
    public void write(e eVar, long j6) {
        s5.h.f(eVar, "source");
        if (j6 >= 0) {
            if (j6 == 0) {
                return;
            }
            b(eVar, j6);
            this.f14210f.write(eVar, j6);
            return;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }
}
