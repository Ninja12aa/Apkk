package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class q implements Source {

    /* renamed from: b, reason: collision with root package name */
    private byte f14219b;

    /* renamed from: e, reason: collision with root package name */
    private final s0 f14220e;

    /* renamed from: f, reason: collision with root package name */
    private final Inflater f14221f;

    /* renamed from: g, reason: collision with root package name */
    private final s f14222g;

    /* renamed from: h, reason: collision with root package name */
    private final CRC32 f14223h;

    public q(Source source) {
        s5.h.f(source, "source");
        s0 s0Var = new s0(source);
        this.f14220e = s0Var;
        Inflater inflater = new Inflater(true);
        this.f14221f = inflater;
        this.f14222g = new s((BufferedSource) s0Var, inflater);
        this.f14223h = new CRC32();
    }

    private final void b(String str, int i6, int i7) {
        if (i7 == i6) {
            return;
        }
        throw new IOException(str + ": actual 0x" + kotlin.text.l.d0(b.l(i7), 8, '0') + " != expected 0x" + kotlin.text.l.d0(b.l(i6), 8, '0'));
    }

    private final void c() {
        boolean z6;
        this.f14220e.n0(10L);
        byte R = this.f14220e.f14237e.R(3L);
        if (((R >> 1) & 1) == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            m(this.f14220e.f14237e, 0L, 10L);
        }
        b("ID1ID2", 8075, this.f14220e.readShort());
        this.f14220e.skip(8L);
        if (((R >> 2) & 1) == 1) {
            this.f14220e.n0(2L);
            if (z6) {
                m(this.f14220e.f14237e, 0L, 2L);
            }
            long g02 = this.f14220e.f14237e.g0() & 65535;
            this.f14220e.n0(g02);
            if (z6) {
                m(this.f14220e.f14237e, 0L, g02);
            }
            this.f14220e.skip(g02);
        }
        if (((R >> 3) & 1) == 1) {
            long b7 = this.f14220e.b((byte) 0);
            if (b7 != -1) {
                if (z6) {
                    m(this.f14220e.f14237e, 0L, b7 + 1);
                }
                this.f14220e.skip(b7 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((R >> 4) & 1) == 1) {
            long b8 = this.f14220e.b((byte) 0);
            if (b8 != -1) {
                if (z6) {
                    m(this.f14220e.f14237e, 0L, b8 + 1);
                }
                this.f14220e.skip(b8 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z6) {
            b("FHCRC", this.f14220e.g0(), (short) this.f14223h.getValue());
            this.f14223h.reset();
        }
    }

    private final void j() {
        b("CRC", this.f14220e.Y(), (int) this.f14223h.getValue());
        b("ISIZE", this.f14220e.Y(), (int) this.f14221f.getBytesWritten());
    }

    private final void m(e eVar, long j6, long j7) {
        t0 t0Var = eVar.f14163b;
        s5.h.c(t0Var);
        while (true) {
            int i6 = t0Var.f14245c;
            int i7 = t0Var.f14244b;
            if (j6 < i6 - i7) {
                break;
            }
            j6 -= i6 - i7;
            t0Var = t0Var.f14248f;
            s5.h.c(t0Var);
        }
        while (j7 > 0) {
            int min = (int) Math.min(t0Var.f14245c - r6, j7);
            this.f14223h.update(t0Var.f14243a, (int) (t0Var.f14244b + j6), min);
            j7 -= min;
            t0Var = t0Var.f14248f;
            s5.h.c(t0Var);
            j6 = 0;
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14222g.close();
    }

    @Override // okio.Source
    public long read(e eVar, long j6) {
        q qVar;
        s5.h.f(eVar, "sink");
        if (j6 >= 0) {
            if (j6 == 0) {
                return 0L;
            }
            if (this.f14219b == 0) {
                c();
                this.f14219b = (byte) 1;
            }
            if (this.f14219b == 1) {
                long size = eVar.size();
                long read = this.f14222g.read(eVar, j6);
                if (read != -1) {
                    m(eVar, size, read);
                    return read;
                }
                qVar = this;
                qVar.f14219b = (byte) 2;
            } else {
                qVar = this;
            }
            if (qVar.f14219b == 2) {
                j();
                qVar.f14219b = (byte) 3;
                if (!qVar.f14220e.u()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }

    @Override // okio.Source
    public w0 timeout() {
        return this.f14220e.timeout();
    }
}
