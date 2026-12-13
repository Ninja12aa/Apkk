package I0;

import android.os.SystemClock;
import java.util.List;

/* loaded from: classes.dex */
public final class h extends V0.c {

    /* renamed from: g, reason: collision with root package name */
    public int f3035g;

    @Override // V0.r
    public final int k() {
        return 0;
    }

    @Override // V0.r
    public final int l() {
        return this.f3035g;
    }

    @Override // V0.r
    public final Object o() {
        return null;
    }

    @Override // V0.r
    public final void r(long j9, long j10, long j11, List list, T0.l[] lVarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (b(this.f3035g, elapsedRealtime)) {
            for (int i9 = this.f6920b - 1; i9 >= 0; i9--) {
                if (!b(i9, elapsedRealtime)) {
                    this.f3035g = i9;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }
}
