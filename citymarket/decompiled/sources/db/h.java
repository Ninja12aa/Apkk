package db;

import com.google.android.gms.common.api.Api;
import com.medallia.digital.mobilesdk.j3;
import db.d;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kb.d0;
import kb.e0;

/* loaded from: classes3.dex */
public final class h implements Closeable {

    /* renamed from: e, reason: collision with root package name */
    private static final Logger f26370e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f26371f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final b f26372a;

    /* renamed from: b, reason: collision with root package name */
    private final d.a f26373b;

    /* renamed from: c, reason: collision with root package name */
    private final kb.h f26374c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f26375d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final Logger a() {
            return h.f26370e;
        }

        public final int b(int i10, int i11, int i12) {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i12 + " > remaining length " + i10);
        }
    }

    public static final class b implements d0 {

        /* renamed from: a, reason: collision with root package name */
        private int f26376a;

        /* renamed from: b, reason: collision with root package name */
        private int f26377b;

        /* renamed from: c, reason: collision with root package name */
        private int f26378c;

        /* renamed from: d, reason: collision with root package name */
        private int f26379d;

        /* renamed from: e, reason: collision with root package name */
        private int f26380e;

        /* renamed from: f, reason: collision with root package name */
        private final kb.h f26381f;

        public b(kb.h hVar) {
            aa.k.f(hVar, "source");
            this.f26381f = hVar;
        }

        private final void b() {
            int i10 = this.f26378c;
            int G = wa.c.G(this.f26381f);
            this.f26379d = G;
            this.f26376a = G;
            int b10 = wa.c.b(this.f26381f.readByte(), j3.f23711c);
            this.f26377b = wa.c.b(this.f26381f.readByte(), j3.f23711c);
            a aVar = h.f26371f;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(e.f26256e.c(true, this.f26378c, this.f26376a, b10, this.f26377b));
            }
            int readInt = this.f26381f.readInt() & Api.BaseClientBuilder.API_PRIORITY_OTHER;
            this.f26378c = readInt;
            if (b10 == 9) {
                if (readInt != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(b10 + " != TYPE_CONTINUATION");
            }
        }

        @Override // kb.d0
        public long G0(kb.f fVar, long j10) {
            aa.k.f(fVar, "sink");
            while (true) {
                int i10 = this.f26379d;
                if (i10 != 0) {
                    long G0 = this.f26381f.G0(fVar, Math.min(j10, i10));
                    if (G0 == -1) {
                        return -1L;
                    }
                    this.f26379d -= (int) G0;
                    return G0;
                }
                this.f26381f.skip(this.f26380e);
                this.f26380e = 0;
                if ((this.f26377b & 4) != 0) {
                    return -1L;
                }
                b();
            }
        }

        public final int a() {
            return this.f26379d;
        }

        public final void c(int i10) {
            this.f26377b = i10;
        }

        @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public final void d(int i10) {
            this.f26379d = i10;
        }

        public final void e(int i10) {
            this.f26376a = i10;
        }

        public final void f(int i10) {
            this.f26380e = i10;
        }

        public final void g(int i10) {
            this.f26378c = i10;
        }

        @Override // kb.d0
        public e0 m() {
            return this.f26381f.m();
        }
    }

    public interface c {
        void a(int i10, db.b bVar, kb.i iVar);

        void d();

        void e(boolean z10, int i10, kb.h hVar, int i11);

        void f(int i10, db.b bVar);

        void g(boolean z10, int i10, int i11, List list);

        void i(int i10, long j10);

        void k(boolean z10, m mVar);

        void l(boolean z10, int i10, int i11);

        void m(int i10, int i11, int i12, boolean z10);

        void o(int i10, int i11, List list);
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        aa.k.e(logger, "Logger.getLogger(Http2::class.java.name)");
        f26370e = logger;
    }

    public h(kb.h hVar, boolean z10) {
        aa.k.f(hVar, "source");
        this.f26374c = hVar;
        this.f26375d = z10;
        b bVar = new b(hVar);
        this.f26372a = bVar;
        this.f26373b = new d.a(bVar, 4096, 0, 4, null);
    }

    private final void d(c cVar, int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int b10 = (i11 & 8) != 0 ? wa.c.b(this.f26374c.readByte(), j3.f23711c) : 0;
        cVar.e(z10, i12, this.f26374c, f26371f.b(i10, i11, b10));
        this.f26374c.skip(b10);
    }

    private final void e(c cVar, int i10, int i11, int i12) {
        if (i10 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int readInt = this.f26374c.readInt();
        int readInt2 = this.f26374c.readInt();
        int i13 = i10 - 8;
        db.b a10 = db.b.f26219q.a(readInt2);
        if (a10 == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + readInt2);
        }
        kb.i iVar = kb.i.f30243d;
        if (i13 > 0) {
            iVar = this.f26374c.x(i13);
        }
        cVar.a(readInt, a10, iVar);
    }

    private final List f(int i10, int i11, int i12, int i13) {
        this.f26372a.d(i10);
        b bVar = this.f26372a;
        bVar.e(bVar.a());
        this.f26372a.f(i11);
        this.f26372a.c(i12);
        this.f26372a.g(i13);
        this.f26373b.k();
        return this.f26373b.e();
    }

    private final void g(c cVar, int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        int b10 = (i11 & 8) != 0 ? wa.c.b(this.f26374c.readByte(), j3.f23711c) : 0;
        if ((i11 & 32) != 0) {
            i(cVar, i12);
            i10 -= 5;
        }
        cVar.g(z10, i12, -1, f(f26371f.b(i10, i11, b10), b10, i11, i12));
    }

    private final void h(c cVar, int i10, int i11, int i12) {
        if (i10 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.l((i11 & 1) != 0, this.f26374c.readInt(), this.f26374c.readInt());
    }

    private final void i(c cVar, int i10) {
        int readInt = this.f26374c.readInt();
        cVar.m(i10, readInt & Api.BaseClientBuilder.API_PRIORITY_OTHER, wa.c.b(this.f26374c.readByte(), j3.f23711c) + 1, (readInt & ((int) 2147483648L)) != 0);
    }

    private final void j(c cVar, int i10, int i11, int i12) {
        if (i10 == 5) {
            if (i12 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            i(cVar, i12);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i10 + " != 5");
        }
    }

    private final void k(c cVar, int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int b10 = (i11 & 8) != 0 ? wa.c.b(this.f26374c.readByte(), j3.f23711c) : 0;
        cVar.o(i12, this.f26374c.readInt() & Api.BaseClientBuilder.API_PRIORITY_OTHER, f(f26371f.b(i10 - 4, i11, b10), b10, i11, i12));
    }

    private final void n(c cVar, int i10, int i11, int i12) {
        if (i10 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i10 + " != 4");
        }
        if (i12 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int readInt = this.f26374c.readInt();
        db.b a10 = db.b.f26219q.a(readInt);
        if (a10 != null) {
            cVar.f(i12, a10);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + readInt);
    }

    private final void p(c cVar, int i10, int i11, int i12) {
        ea.d i13;
        ea.b h10;
        int readInt;
        if (i12 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i11 & 1) != 0) {
            if (i10 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.d();
            return;
        }
        if (i10 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i10);
        }
        m mVar = new m();
        i13 = ea.g.i(0, i10);
        h10 = ea.g.h(i13, 6);
        int o10 = h10.o();
        int q10 = h10.q();
        int s10 = h10.s();
        if (s10 < 0 ? o10 >= q10 : o10 <= q10) {
            while (true) {
                int c10 = wa.c.c(this.f26374c.readShort(), 65535);
                readInt = this.f26374c.readInt();
                if (c10 != 2) {
                    if (c10 == 3) {
                        c10 = 4;
                    } else if (c10 != 4) {
                        if (c10 == 5 && (readInt < 16384 || readInt > 16777215)) {
                            break;
                        }
                    } else {
                        if (readInt < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        c10 = 7;
                    }
                } else if (readInt != 0 && readInt != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                mVar.h(c10, readInt);
                if (o10 == q10) {
                    break;
                } else {
                    o10 += s10;
                }
            }
            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + readInt);
        }
        cVar.k(false, mVar);
    }

    private final void r(c cVar, int i10, int i11, int i12) {
        if (i10 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i10);
        }
        long d10 = wa.c.d(this.f26374c.readInt(), 2147483647L);
        if (d10 == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.i(i12, d10);
    }

    public final boolean b(boolean z10, c cVar) {
        aa.k.f(cVar, "handler");
        try {
            this.f26374c.M0(9L);
            int G = wa.c.G(this.f26374c);
            if (G > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + G);
            }
            int b10 = wa.c.b(this.f26374c.readByte(), j3.f23711c);
            int b11 = wa.c.b(this.f26374c.readByte(), j3.f23711c);
            int readInt = this.f26374c.readInt() & Api.BaseClientBuilder.API_PRIORITY_OTHER;
            Logger logger = f26370e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.f26256e.c(true, readInt, G, b10, b11));
            }
            if (z10 && b10 != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + e.f26256e.b(b10));
            }
            switch (b10) {
                case 0:
                    d(cVar, G, b11, readInt);
                    return true;
                case 1:
                    g(cVar, G, b11, readInt);
                    return true;
                case 2:
                    j(cVar, G, b11, readInt);
                    return true;
                case 3:
                    n(cVar, G, b11, readInt);
                    return true;
                case 4:
                    p(cVar, G, b11, readInt);
                    return true;
                case 5:
                    k(cVar, G, b11, readInt);
                    return true;
                case 6:
                    h(cVar, G, b11, readInt);
                    return true;
                case 7:
                    e(cVar, G, b11, readInt);
                    return true;
                case 8:
                    r(cVar, G, b11, readInt);
                    return true;
                default:
                    this.f26374c.skip(G);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void c(c cVar) {
        aa.k.f(cVar, "handler");
        if (this.f26375d) {
            if (!b(true, cVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        kb.h hVar = this.f26374c;
        kb.i iVar = e.f26252a;
        kb.i x10 = hVar.x(iVar.t());
        Logger logger = f26370e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(wa.c.q("<< CONNECTION " + x10.j(), new Object[0]));
        }
        if (!aa.k.a(iVar, x10)) {
            throw new IOException("Expected a connection header but was " + x10.z());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f26374c.close();
    }
}
