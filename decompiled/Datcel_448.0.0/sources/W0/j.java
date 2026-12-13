package W0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class j extends Handler implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final int f7209a;

    /* renamed from: b, reason: collision with root package name */
    public final k f7210b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7211c;

    /* renamed from: d, reason: collision with root package name */
    public i f7212d;

    /* renamed from: e, reason: collision with root package name */
    public IOException f7213e;

    /* renamed from: f, reason: collision with root package name */
    public int f7214f;

    /* renamed from: t, reason: collision with root package name */
    public Thread f7215t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f7216u;

    /* renamed from: v, reason: collision with root package name */
    public volatile boolean f7217v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ n f7218w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, Looper looper, k kVar, i iVar, int i9, long j9) {
        super(looper);
        this.f7218w = nVar;
        this.f7210b = kVar;
        this.f7212d = iVar;
        this.f7209a = i9;
        this.f7211c = j9;
    }

    public final void a(boolean z8) {
        this.f7217v = z8;
        this.f7213e = null;
        if (hasMessages(1)) {
            this.f7216u = true;
            removeMessages(1);
            if (!z8) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f7216u = true;
                    this.f7210b.b();
                    Thread thread = this.f7215t;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z8) {
            this.f7218w.f7223b = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            i iVar = this.f7212d;
            iVar.getClass();
            iVar.i(this.f7210b, elapsedRealtime, elapsedRealtime - this.f7211c, true);
            this.f7212d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j9 = elapsedRealtime - this.f7211c;
        i iVar = this.f7212d;
        iVar.getClass();
        iVar.d(this.f7210b, elapsedRealtime, j9, this.f7214f);
        this.f7213e = null;
        n nVar = this.f7218w;
        X0.a aVar = nVar.f7222a;
        j jVar = nVar.f7223b;
        jVar.getClass();
        aVar.execute(jVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f7217v) {
            return;
        }
        int i9 = message.what;
        if (i9 == 1) {
            b();
            return;
        }
        if (i9 == 4) {
            throw ((Error) message.obj);
        }
        this.f7218w.f7223b = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j9 = elapsedRealtime - this.f7211c;
        i iVar = this.f7212d;
        iVar.getClass();
        if (this.f7216u) {
            iVar.i(this.f7210b, elapsedRealtime, j9, false);
            return;
        }
        int i10 = message.what;
        if (i10 == 2) {
            try {
                iVar.r(this.f7210b, elapsedRealtime, j9);
                return;
            } catch (RuntimeException e9) {
                AbstractC1506a.n("LoadTask", "Unexpected exception handling load completed", e9);
                this.f7218w.f7224c = new m(e9);
                return;
            }
        }
        if (i10 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f7213e = iOException;
        int i11 = this.f7214f + 1;
        this.f7214f = i11;
        I1.f p9 = iVar.p(this.f7210b, elapsedRealtime, j9, iOException, i11);
        int i12 = p9.f3234a;
        if (i12 == 3) {
            this.f7218w.f7224c = this.f7213e;
            return;
        }
        if (i12 != 2) {
            if (i12 == 1) {
                this.f7214f = 1;
            }
            long j10 = p9.f3235b;
            if (j10 == -9223372036854775807L) {
                j10 = Math.min((this.f7214f - 1) * PipesIterator.DEFAULT_QUEUE_SIZE, 5000);
            }
            n nVar = this.f7218w;
            AbstractC1506a.i(nVar.f7223b == null);
            nVar.f7223b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(1, j10);
            } else {
                b();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z8;
        try {
            synchronized (this) {
                z8 = this.f7216u;
                this.f7215t = Thread.currentThread();
            }
            if (!z8) {
                Trace.beginSection("load:".concat(this.f7210b.getClass().getSimpleName()));
                try {
                    this.f7210b.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.f7215t = null;
                Thread.interrupted();
            }
            if (this.f7217v) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e9) {
            if (this.f7217v) {
                return;
            }
            obtainMessage(3, e9).sendToTarget();
        } catch (Exception e10) {
            if (this.f7217v) {
                return;
            }
            AbstractC1506a.n("LoadTask", "Unexpected exception loading stream", e10);
            obtainMessage(3, new m(e10)).sendToTarget();
        } catch (OutOfMemoryError e11) {
            if (this.f7217v) {
                return;
            }
            AbstractC1506a.n("LoadTask", "OutOfMemory error loading stream", e11);
            obtainMessage(3, new m(e11)).sendToTarget();
        } catch (Error e12) {
            if (!this.f7217v) {
                AbstractC1506a.n("LoadTask", "Unexpected error loading stream", e12);
                obtainMessage(4, e12).sendToTarget();
            }
            throw e12;
        }
    }
}
