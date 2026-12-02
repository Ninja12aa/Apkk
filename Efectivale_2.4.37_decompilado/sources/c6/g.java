package c6;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Sink;
import okio.Socket;
import okio.Source;
import okio.t0;
import okio.u0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements Socket {

    /* renamed from: b, reason: collision with root package name */
    private final java.net.Socket f5770b;

    /* renamed from: e, reason: collision with root package name */
    private AtomicInteger f5771e;

    /* renamed from: f, reason: collision with root package name */
    private final Source f5772f;

    /* renamed from: g, reason: collision with root package name */
    private final Sink f5773g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class a implements Sink {

        /* renamed from: b, reason: collision with root package name */
        private final OutputStream f5774b;

        /* renamed from: e, reason: collision with root package name */
        private final m f5775e;

        public a() {
            this.f5774b = g.this.b().getOutputStream();
            this.f5775e = new m(g.this.b());
        }

        @Override // okio.Sink
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public m timeout() {
            return this.f5775e;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m mVar = this.f5775e;
            g gVar = g.this;
            mVar.enter();
            try {
                int a7 = s.a(gVar.f5771e, 1);
                if (a7 != 0) {
                    if (a7 != 3) {
                        if (!gVar.b().isClosed() && !gVar.b().isOutputShutdown()) {
                            this.f5774b.flush();
                            try {
                                gVar.b().shutdownOutput();
                            } catch (UnsupportedOperationException unused) {
                                this.f5774b.close();
                            }
                        }
                        return;
                    }
                    gVar.b().close();
                    g5.r rVar = g5.r.f11914a;
                    if (!mVar.exit()) {
                    } else {
                        throw mVar.access$newTimeoutException(null);
                    }
                }
            } catch (IOException e6) {
                if (!mVar.exit()) {
                    throw e6;
                }
                throw mVar.access$newTimeoutException(e6);
            } finally {
                mVar.exit();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() {
            m mVar = this.f5775e;
            mVar.enter();
            try {
                this.f5774b.flush();
                g5.r rVar = g5.r.f11914a;
                if (!mVar.exit()) {
                } else {
                    throw mVar.access$newTimeoutException(null);
                }
            } catch (IOException e6) {
                if (!mVar.exit()) {
                    throw e6;
                }
                throw mVar.access$newTimeoutException(e6);
            } finally {
                mVar.exit();
            }
        }

        public String toString() {
            return "sink(" + g.this.b() + ')';
        }

        @Override // okio.Sink
        public void write(okio.e eVar, long j6) {
            s5.h.f(eVar, "source");
            okio.b.b(eVar.size(), 0L, j6);
            while (j6 > 0) {
                this.f5775e.throwIfReached();
                t0 t0Var = eVar.f14166b;
                s5.h.c(t0Var);
                int min = (int) Math.min(j6, t0Var.f14248c - t0Var.f14247b);
                m mVar = this.f5775e;
                mVar.enter();
                try {
                    try {
                        this.f5774b.write(t0Var.f14246a, t0Var.f14247b, min);
                        g5.r rVar = g5.r.f11914a;
                        if (!mVar.exit()) {
                            t0Var.f14247b += min;
                            long j7 = min;
                            j6 -= j7;
                            eVar.x0(eVar.size() - j7);
                            if (t0Var.f14247b == t0Var.f14248c) {
                                eVar.f14166b = t0Var.b();
                                u0.b(t0Var);
                            }
                        } else {
                            throw mVar.access$newTimeoutException(null);
                        }
                    } catch (IOException e6) {
                        if (!mVar.exit()) {
                            throw e6;
                        }
                        throw mVar.access$newTimeoutException(e6);
                    }
                } catch (Throwable th) {
                    mVar.exit();
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class b implements Source {

        /* renamed from: b, reason: collision with root package name */
        private final InputStream f5777b;

        /* renamed from: e, reason: collision with root package name */
        private final m f5778e;

        public b() {
            this.f5777b = g.this.b().getInputStream();
            this.f5778e = new m(g.this.b());
        }

        @Override // okio.Source
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public m timeout() {
            return this.f5778e;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m mVar = this.f5778e;
            g gVar = g.this;
            mVar.enter();
            try {
                int a7 = s.a(gVar.f5771e, 2);
                if (a7 != 0) {
                    if (a7 != 3) {
                        if (!gVar.b().isClosed() && !gVar.b().isInputShutdown()) {
                            try {
                                gVar.b().shutdownInput();
                            } catch (UnsupportedOperationException unused) {
                                this.f5777b.close();
                            }
                        } else {
                            return;
                        }
                    } else {
                        gVar.b().close();
                    }
                    g5.r rVar = g5.r.f11914a;
                    if (!mVar.exit()) {
                    } else {
                        throw mVar.access$newTimeoutException(null);
                    }
                }
            } catch (IOException e6) {
                if (!mVar.exit()) {
                    throw e6;
                }
                throw mVar.access$newTimeoutException(e6);
            } finally {
                mVar.exit();
            }
        }

        @Override // okio.Source
        public long read(okio.e eVar, long j6) {
            s5.h.f(eVar, "sink");
            if (j6 == 0) {
                return 0L;
            }
            if (j6 >= 0) {
                this.f5778e.throwIfReached();
                t0 A0 = eVar.A0(1);
                int min = (int) Math.min(j6, 8192 - A0.f14248c);
                try {
                    m mVar = this.f5778e;
                    mVar.enter();
                    try {
                        int read = this.f5777b.read(A0.f14246a, A0.f14248c, min);
                        if (!mVar.exit()) {
                            if (read == -1) {
                                if (A0.f14247b == A0.f14248c) {
                                    eVar.f14166b = A0.b();
                                    u0.b(A0);
                                    return -1L;
                                }
                                return -1L;
                            }
                            A0.f14248c += read;
                            long j7 = read;
                            eVar.x0(eVar.size() + j7);
                            return j7;
                        }
                        throw mVar.access$newTimeoutException(null);
                    } catch (IOException e6) {
                        if (!mVar.exit()) {
                            throw e6;
                        }
                        throw mVar.access$newTimeoutException(e6);
                    } finally {
                        mVar.exit();
                    }
                } catch (AssertionError e7) {
                    if (t.b(e7)) {
                        throw new IOException(e7);
                    }
                    throw e7;
                }
            }
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }

        public String toString() {
            return "source(" + g.this.b() + ')';
        }
    }

    public g(java.net.Socket socket) {
        s5.h.f(socket, "socket");
        this.f5770b = socket;
        this.f5771e = new AtomicInteger();
        this.f5772f = new b();
        this.f5773g = new a();
    }

    public final java.net.Socket b() {
        return this.f5770b;
    }

    @Override // okio.Socket
    public void cancel() {
        this.f5770b.close();
    }

    @Override // okio.Socket
    public Sink getSink() {
        return this.f5773g;
    }

    @Override // okio.Socket
    public Source getSource() {
        return this.f5772f;
    }

    public String toString() {
        String socket = this.f5770b.toString();
        s5.h.e(socket, "toString(...)");
        return socket;
    }
}
