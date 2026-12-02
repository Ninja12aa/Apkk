package okio;

import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p implements Sink {

    /* renamed from: b, reason: collision with root package name */
    private final r0 f14211b;

    /* renamed from: e, reason: collision with root package name */
    private final Deflater f14212e;

    /* renamed from: f, reason: collision with root package name */
    private final g f14213f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14214g;

    /* renamed from: h, reason: collision with root package name */
    private final CRC32 f14215h;

    public p(Sink sink) {
        s5.h.f(sink, "sink");
        r0 r0Var = new r0(sink);
        this.f14211b = r0Var;
        Deflater deflater = new Deflater(c6.u.b(), true);
        this.f14212e = deflater;
        this.f14213f = new g((BufferedSink) r0Var, deflater);
        this.f14215h = new CRC32();
        e eVar = r0Var.f14233e;
        eVar.writeShort(8075);
        eVar.writeByte(8);
        eVar.writeByte(0);
        eVar.writeInt(0);
        eVar.writeByte(0);
        eVar.writeByte(0);
    }

    private final void b(e eVar, long j6) {
        t0 t0Var = eVar.f14166b;
        s5.h.c(t0Var);
        while (j6 > 0) {
            int min = (int) Math.min(j6, t0Var.f14248c - t0Var.f14247b);
            this.f14215h.update(t0Var.f14246a, t0Var.f14247b, min);
            j6 -= min;
            t0Var = t0Var.f14251f;
            s5.h.c(t0Var);
        }
    }

    private final void c() {
        this.f14211b.b((int) this.f14215h.getValue());
        this.f14211b.b((int) this.f14212e.getBytesRead());
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f14214g) {
            try {
                this.f14213f.c();
                c();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f14212e.end();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            try {
                this.f14211b.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.f14214g = true;
            if (th == null) {
            } else {
                throw th;
            }
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
        this.f14213f.flush();
    }

    @Override // okio.Sink
    public w0 timeout() {
        return this.f14211b.timeout();
    }

    @Override // okio.Sink
    public void write(e eVar, long j6) {
        s5.h.f(eVar, "source");
        if (j6 >= 0) {
            if (j6 == 0) {
                return;
            }
            b(eVar, j6);
            this.f14213f.write(eVar, j6);
            return;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }
}
