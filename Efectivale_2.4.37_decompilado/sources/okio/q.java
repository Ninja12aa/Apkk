package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q implements Source {

    /* renamed from: b, reason: collision with root package name */
    private byte f14222b;

    /* renamed from: e, reason: collision with root package name */
    private final s0 f14223e;

    /* renamed from: f, reason: collision with root package name */
    private final Inflater f14224f;

    /* renamed from: g, reason: collision with root package name */
    private final s f14225g;

    /* renamed from: h, reason: collision with root package name */
    private final CRC32 f14226h;

    public q(Source source) {
        s5.h.f(source, "source");
        s0 s0Var = new s0(source);
        this.f14223e = s0Var;
        Inflater inflater = new Inflater(true);
        this.f14224f = inflater;
        this.f14225g = new s((BufferedSource) s0Var, inflater);
        this.f14226h = new CRC32();
    }

    private final void b(String str, int i6, int i7) {
        if (i7 == i6) {
            return;
        }
        throw new IOException(str + ": actual 0x" + kotlin.text.l.d0(b.l(i7), 8, '0') + " != expected 0x" + kotlin.text.l.d0(b.l(i6), 8, '0'));
    }

    private final void c() {
        boolean z6;
        this.f14223e.n0(10L);
        byte R = this.f14223e.f14240e.R(3L);
        if (((R >> 1) & 1) == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            m(this.f14223e.f14240e, 0L, 10L);
        }
        b("ID1ID2", 8075, this.f14223e.readShort());
        this.f14223e.skip(8L);
        if (((R >> 2) & 1) == 1) {
            this.f14223e.n0(2L);
            if (z6) {
                m(this.f14223e.f14240e, 0L, 2L);
            }
            long g02 = this.f14223e.f14240e.g0() & 65535;
            this.f14223e.n0(g02);
            if (z6) {
                m(this.f14223e.f14240e, 0L, g02);
            }
            this.f14223e.skip(g02);
        }
        if (((R >> 3) & 1) == 1) {
            long b7 = this.f14223e.b((byte) 0);
            if (b7 != -1) {
                if (z6) {
                    m(this.f14223e.f14240e, 0L, b7 + 1);
                }
                this.f14223e.skip(b7 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((R >> 4) & 1) == 1) {
            long b8 = this.f14223e.b((byte) 0);
            if (b8 != -1) {
                if (z6) {
                    m(this.f14223e.f14240e, 0L, b8 + 1);
                }
                this.f14223e.skip(b8 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z6) {
            b("FHCRC", this.f14223e.g0(), (short) this.f14226h.getValue());
            this.f14226h.reset();
        }
    }

    private final void j() {
        b("CRC", this.f14223e.Y(), (int) this.f14226h.getValue());
        b("ISIZE", this.f14223e.Y(), (int) this.f14224f.getBytesWritten());
    }

    private final void m(e eVar, long j6, long j7) {
        t0 t0Var = eVar.f14166b;
        s5.h.c(t0Var);
        while (true) {
            int i6 = t0Var.f14248c;
            int i7 = t0Var.f14247b;
            if (j6 < i6 - i7) {
                break;
            }
            j6 -= i6 - i7;
            t0Var = t0Var.f14251f;
            s5.h.c(t0Var);
        }
        while (j7 > 0) {
            int min = (int) Math.min(t0Var.f14248c - r6, j7);
            this.f14226h.update(t0Var.f14246a, (int) (t0Var.f14247b + j6), min);
            j7 -= min;
            t0Var = t0Var.f14251f;
            s5.h.c(t0Var);
            j6 = 0;
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14225g.close();
    }

    @Override // okio.Source
    public long read(e eVar, long j6) {
        q qVar;
        s5.h.f(eVar, "sink");
        if (j6 >= 0) {
            if (j6 == 0) {
                return 0L;
            }
            if (this.f14222b == 0) {
                c();
                this.f14222b = (byte) 1;
            }
            if (this.f14222b == 1) {
                long size = eVar.size();
                long read = this.f14225g.read(eVar, j6);
                if (read != -1) {
                    m(eVar, size, read);
                    return read;
                }
                qVar = this;
                qVar.f14222b = (byte) 2;
            } else {
                qVar = this;
            }
            if (qVar.f14222b == 2) {
                j();
                qVar.f14222b = (byte) 3;
                if (!qVar.f14223e.u()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }

    @Override // okio.Source
    public w0 timeout() {
        return this.f14223e.timeout();
    }
}
