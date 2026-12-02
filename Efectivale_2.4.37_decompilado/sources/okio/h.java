package okio;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final boolean f14186b;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14187e;

    /* renamed from: f, reason: collision with root package name */
    private int f14188f;

    /* renamed from: g, reason: collision with root package name */
    private final ReentrantLock f14189g = z0.b();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class a implements Source {

        /* renamed from: b, reason: collision with root package name */
        private final h f14190b;

        /* renamed from: e, reason: collision with root package name */
        private long f14191e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f14192f;

        public a(h hVar, long j6) {
            s5.h.f(hVar, "fileHandle");
            this.f14190b = hVar;
            this.f14191e = j6;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f14192f) {
                return;
            }
            this.f14192f = true;
            ReentrantLock y6 = this.f14190b.y();
            y6.lock();
            try {
                h hVar = this.f14190b;
                hVar.f14188f--;
                if (this.f14190b.f14188f == 0 && this.f14190b.f14187e) {
                    g5.r rVar = g5.r.f11914a;
                    y6.unlock();
                    this.f14190b.B();
                }
            } finally {
                y6.unlock();
            }
        }

        @Override // okio.Source
        public long read(e eVar, long j6) {
            s5.h.f(eVar, "sink");
            if (!this.f14192f) {
                long T = this.f14190b.T(this.f14191e, eVar, j6);
                if (T != -1) {
                    this.f14191e += T;
                }
                return T;
            }
            throw new IllegalStateException("closed");
        }

        @Override // okio.Source
        public w0 timeout() {
            return w0.NONE;
        }
    }

    public h(boolean z6) {
        this.f14186b = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long T(long j6, e eVar, long j7) {
        if (j7 >= 0) {
            long j8 = j7 + j6;
            long j9 = j6;
            while (true) {
                if (j9 >= j8) {
                    break;
                }
                t0 A0 = eVar.A0(1);
                int R = R(j9, A0.f14246a, A0.f14248c, (int) Math.min(j8 - j9, 8192 - r7));
                if (R == -1) {
                    if (A0.f14247b == A0.f14248c) {
                        eVar.f14166b = A0.b();
                        u0.b(A0);
                    }
                    if (j6 == j9) {
                        return -1L;
                    }
                } else {
                    A0.f14248c += R;
                    long j10 = R;
                    j9 += j10;
                    eVar.x0(eVar.size() + j10);
                }
            }
            return j9 - j6;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j7).toString());
    }

    protected abstract void B();

    protected abstract int R(long j6, byte[] bArr, int i6, int i7);

    protected abstract long S();

    public final Source W(long j6) {
        ReentrantLock reentrantLock = this.f14189g;
        reentrantLock.lock();
        try {
            if (!this.f14187e) {
                this.f14188f++;
                reentrantLock.unlock();
                return new a(this, j6);
            }
            throw new IllegalStateException("closed");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f14189g;
        reentrantLock.lock();
        try {
            if (this.f14187e) {
                return;
            }
            this.f14187e = true;
            if (this.f14188f != 0) {
                return;
            }
            g5.r rVar = g5.r.f11914a;
            reentrantLock.unlock();
            B();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long size() {
        ReentrantLock reentrantLock = this.f14189g;
        reentrantLock.lock();
        try {
            if (!this.f14187e) {
                g5.r rVar = g5.r.f11914a;
                reentrantLock.unlock();
                return S();
            }
            throw new IllegalStateException("closed");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final ReentrantLock y() {
        return this.f14189g;
    }
}
