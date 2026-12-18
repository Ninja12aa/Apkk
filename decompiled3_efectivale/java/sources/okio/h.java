package okio;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class h implements Closeable {

    /* renamed from: b, reason: collision with root package name */
    private final boolean f14183b;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14184e;

    /* renamed from: f, reason: collision with root package name */
    private int f14185f;

    /* renamed from: g, reason: collision with root package name */
    private final ReentrantLock f14186g = z0.b();

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static final class a implements Source {

        /* renamed from: b, reason: collision with root package name */
        private final h f14187b;

        /* renamed from: e, reason: collision with root package name */
        private long f14188e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f14189f;

        public a(h hVar, long j6) {
            s5.h.f(hVar, "fileHandle");
            this.f14187b = hVar;
            this.f14188e = j6;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f14189f) {
                return;
            }
            this.f14189f = true;
            ReentrantLock y6 = this.f14187b.y();
            y6.lock();
            try {
                h hVar = this.f14187b;
                hVar.f14185f--;
                if (this.f14187b.f14185f == 0 && this.f14187b.f14184e) {
                    g5.r rVar = g5.r.f11911a;
                    y6.unlock();
                    this.f14187b.B();
                }
            } finally {
                y6.unlock();
            }
        }

        @Override // okio.Source
        public long read(e eVar, long j6) {
            s5.h.f(eVar, "sink");
            if (!this.f14189f) {
                long T = this.f14187b.T(this.f14188e, eVar, j6);
                if (T != -1) {
                    this.f14188e += T;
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
        this.f14183b = z6;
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
                int R = R(j9, A0.f14243a, A0.f14245c, (int) Math.min(j8 - j9, 8192 - r7));
                if (R == -1) {
                    if (A0.f14244b == A0.f14245c) {
                        eVar.f14163b = A0.b();
                        u0.b(A0);
                    }
                    if (j6 == j9) {
                        return -1L;
                    }
                } else {
                    A0.f14245c += R;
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
        ReentrantLock reentrantLock = this.f14186g;
        reentrantLock.lock();
        try {
            if (!this.f14184e) {
                this.f14185f++;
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
        ReentrantLock reentrantLock = this.f14186g;
        reentrantLock.lock();
        try {
            if (this.f14184e) {
                return;
            }
            this.f14184e = true;
            if (this.f14185f != 0) {
                return;
            }
            g5.r rVar = g5.r.f11911a;
            reentrantLock.unlock();
            B();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long size() {
        ReentrantLock reentrantLock = this.f14186g;
        reentrantLock.lock();
        try {
            if (!this.f14184e) {
                g5.r rVar = g5.r.f11911a;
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
        return this.f14186g;
    }
}
