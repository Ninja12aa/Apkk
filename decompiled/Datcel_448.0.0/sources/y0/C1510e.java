package y0;

import android.os.SystemClock;

/* renamed from: y0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1510e {

    /* renamed from: a, reason: collision with root package name */
    public final C1523r f17682a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f17683b;

    public C1510e() {
        this(C1523r.f17723a);
    }

    public final synchronized void a() {
        boolean z8 = false;
        while (!this.f17683b) {
            try {
                this.f17682a.getClass();
                wait();
            } catch (InterruptedException unused) {
                z8 = true;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
    }

    public final synchronized boolean b(long j9) {
        if (j9 <= 0) {
            return this.f17683b;
        }
        this.f17682a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = j9 + elapsedRealtime;
        if (j10 < elapsedRealtime) {
            a();
        } else {
            boolean z8 = false;
            while (!this.f17683b && elapsedRealtime < j10) {
                try {
                    this.f17682a.getClass();
                    wait(j10 - elapsedRealtime);
                } catch (InterruptedException unused) {
                    z8 = true;
                }
                this.f17682a.getClass();
                elapsedRealtime = SystemClock.elapsedRealtime();
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
        }
        return this.f17683b;
    }

    public final synchronized boolean c() {
        if (this.f17683b) {
            return false;
        }
        this.f17683b = true;
        notifyAll();
        return true;
    }

    public C1510e(C1523r c1523r) {
        this.f17682a = c1523r;
    }
}
