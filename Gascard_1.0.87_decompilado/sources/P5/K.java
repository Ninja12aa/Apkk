package P5;

import t5.C1727f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class K extends r {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f3757Y = 0;

    /* renamed from: M, reason: collision with root package name */
    public long f3758M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f3759Q;

    /* renamed from: X, reason: collision with root package name */
    public C1727f f3760X;

    public final void R(boolean z3) {
        long j;
        long j6 = this.f3758M;
        if (z3) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        long j7 = j6 - j;
        this.f3758M = j7;
        if (j7 <= 0 && this.f3759Q) {
            shutdown();
        }
    }

    public abstract Thread S();

    public final void T(boolean z3) {
        long j;
        long j6 = this.f3758M;
        if (z3) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        this.f3758M = j + j6;
        if (!z3) {
            this.f3759Q = true;
        }
    }

    public abstract long U();

    public final boolean V() {
        Object removeFirst;
        C1727f c1727f = this.f3760X;
        if (c1727f == null) {
            return false;
        }
        if (c1727f.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = c1727f.removeFirst();
        }
        D d6 = (D) removeFirst;
        if (d6 == null) {
            return false;
        }
        d6.run();
        return true;
    }

    public abstract void shutdown();
}
