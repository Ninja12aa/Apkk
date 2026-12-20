package db;

import com.google.android.gms.common.api.Api;
import com.medallia.digital.mobilesdk.j3;
import db.d;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public final class j implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final kb.f f26412a;

    /* renamed from: b, reason: collision with root package name */
    private int f26413b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f26414c;

    /* renamed from: d, reason: collision with root package name */
    private final d.b f26415d;

    /* renamed from: e, reason: collision with root package name */
    private final kb.g f26416e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f26417f;

    /* renamed from: h, reason: collision with root package name */
    public static final a f26411h = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final Logger f26410g = Logger.getLogger(e.class.getName());

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public j(kb.g gVar, boolean z10) {
        aa.k.f(gVar, "sink");
        this.f26416e = gVar;
        this.f26417f = z10;
        kb.f fVar = new kb.f();
        this.f26412a = fVar;
        this.f26413b = 16384;
        this.f26415d = new d.b(0, false, fVar, 3, null);
    }

    private final void r(int i10, long j10) {
        while (j10 > 0) {
            long min = Math.min(this.f26413b, j10);
            j10 -= min;
            e(i10, (int) min, 9, j10 == 0 ? 4 : 0);
            this.f26416e.s0(this.f26412a, min);
        }
    }

    public final synchronized void a(m mVar) {
        try {
            aa.k.f(mVar, "peerSettings");
            if (this.f26414c) {
                throw new IOException("closed");
            }
            this.f26413b = mVar.e(this.f26413b);
            if (mVar.b() != -1) {
                this.f26415d.e(mVar.b());
            }
            e(0, 0, 4, 1);
            this.f26416e.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f26414c) {
                throw new IOException("closed");
            }
            if (this.f26417f) {
                Logger logger = f26410g;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(wa.c.q(">> CONNECTION " + e.f26252a.j(), new Object[0]));
                }
                this.f26416e.q0(e.f26252a);
                this.f26416e.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(boolean z10, int i10, kb.f fVar, int i11) {
        if (this.f26414c) {
            throw new IOException("closed");
        }
        d(i10, z10 ? 1 : 0, fVar, i11);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f26414c = true;
        this.f26416e.close();
    }

    public final void d(int i10, int i11, kb.f fVar, int i12) {
        e(i10, i12, 0, i11);
        if (i12 > 0) {
            kb.g gVar = this.f26416e;
            aa.k.c(fVar);
            gVar.s0(fVar, i12);
        }
    }

    public final void e(int i10, int i11, int i12, int i13) {
        Logger logger = f26410g;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(e.f26256e.c(false, i10, i11, i12, i13));
        }
        if (!(i11 <= this.f26413b)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f26413b + ": " + i11).toString());
        }
        if (!((((int) 2147483648L) & i10) == 0)) {
            throw new IllegalArgumentException(("reserved bit set: " + i10).toString());
        }
        wa.c.X(this.f26416e, i11);
        this.f26416e.writeByte(i12 & j3.f23711c);
        this.f26416e.writeByte(i13 & j3.f23711c);
        this.f26416e.writeInt(i10 & Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    public final synchronized void f(int i10, b bVar, byte[] bArr) {
        try {
            aa.k.f(bVar, "errorCode");
            aa.k.f(bArr, "debugData");
            if (this.f26414c) {
                throw new IOException("closed");
            }
            if (!(bVar.a() != -1)) {
                throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
            }
            e(0, bArr.length + 8, 7, 0);
            this.f26416e.writeInt(i10);
            this.f26416e.writeInt(bVar.a());
            if (!(bArr.length == 0)) {
                this.f26416e.write(bArr);
            }
            this.f26416e.flush();
        } finally {
        }
    }

    public final synchronized void flush() {
        if (this.f26414c) {
            throw new IOException("closed");
        }
        this.f26416e.flush();
    }

    public final synchronized void g(boolean z10, int i10, List list) {
        aa.k.f(list, "headerBlock");
        if (this.f26414c) {
            throw new IOException("closed");
        }
        this.f26415d.g(list);
        long N = this.f26412a.N();
        long min = Math.min(this.f26413b, N);
        int i11 = N == min ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        e(i10, (int) min, 1, i11);
        this.f26416e.s0(this.f26412a, min);
        if (N > min) {
            r(i10, N - min);
        }
    }

    public final int h() {
        return this.f26413b;
    }

    public final synchronized void i(boolean z10, int i10, int i11) {
        if (this.f26414c) {
            throw new IOException("closed");
        }
        e(0, 8, 6, z10 ? 1 : 0);
        this.f26416e.writeInt(i10);
        this.f26416e.writeInt(i11);
        this.f26416e.flush();
    }

    public final synchronized void j(int i10, int i11, List list) {
        aa.k.f(list, "requestHeaders");
        if (this.f26414c) {
            throw new IOException("closed");
        }
        this.f26415d.g(list);
        long N = this.f26412a.N();
        int min = (int) Math.min(this.f26413b - 4, N);
        long j10 = min;
        e(i10, min + 4, 5, N == j10 ? 4 : 0);
        this.f26416e.writeInt(i11 & Api.BaseClientBuilder.API_PRIORITY_OTHER);
        this.f26416e.s0(this.f26412a, j10);
        if (N > j10) {
            r(i10, N - j10);
        }
    }

    public final synchronized void k(int i10, b bVar) {
        aa.k.f(bVar, "errorCode");
        if (this.f26414c) {
            throw new IOException("closed");
        }
        if (!(bVar.a() != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        e(i10, 4, 3, 0);
        this.f26416e.writeInt(bVar.a());
        this.f26416e.flush();
    }

    public final synchronized void n(m mVar) {
        try {
            aa.k.f(mVar, "settings");
            if (this.f26414c) {
                throw new IOException("closed");
            }
            int i10 = 0;
            e(0, mVar.i() * 6, 4, 0);
            while (i10 < 10) {
                if (mVar.f(i10)) {
                    this.f26416e.writeShort(i10 != 4 ? i10 != 7 ? i10 : 4 : 3);
                    this.f26416e.writeInt(mVar.a(i10));
                }
                i10++;
            }
            this.f26416e.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void p(int i10, long j10) {
        if (this.f26414c) {
            throw new IOException("closed");
        }
        if (!(j10 != 0 && j10 <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        e(i10, 4, 8, 0);
        this.f26416e.writeInt((int) j10);
        this.f26416e.flush();
    }
}
